package app.ringbook.dialer;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import com.getcapacitor.Plugin;
import com.getcapacitor.annotation.CapacitorPlugin;

/** Opens Android "intent:" links (used to target WhatsApp Business), falling back to the link's browser URL. */
@CapacitorPlugin(name = "IntentLink")
public class IntentLinkPlugin extends Plugin {

    @Override
    public Boolean shouldOverrideLoad(Uri url) {
        if (!"intent".equals(url.getScheme())) return null;
        try {
            Intent intent = Intent.parseUri(url.toString(), Intent.URI_INTENT_SCHEME);
            intent.addCategory(Intent.CATEGORY_BROWSABLE);
            intent.setComponent(null);
            intent.setSelector(null);
            try {
                getActivity().startActivity(intent);
            } catch (ActivityNotFoundException e) {
                String fallback = intent.getStringExtra("browser_fallback_url");
                if (fallback != null) getActivity().startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(fallback)));
            }
        } catch (Exception ignored) {}
        return true;
    }
}
