package okhttp3.ttnet;

import android.text.TextUtils;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.Request;

/* loaded from: classes21.dex */
public class TTNetDnsRetryHelper {
    public static volatile TTNetDnsRetryHelper sInstance;
    public final CopyOnWriteArrayList<String> mRetryForceHttpDnsHostList = new CopyOnWriteArrayList<>();

    public static TTNetDnsRetryHelper inst() {
        if (sInstance == null) {
            synchronized (TTNetDnsRetryHelper.class) {
                if (sInstance == null) {
                    sInstance = new TTNetDnsRetryHelper();
                }
            }
        }
        return sInstance;
    }

    public boolean checkForceHttpDns(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.mRetryForceHttpDnsHostList.contains(str);
    }

    public void setForceHttpDns(Request request, boolean z) {
        if (request != null && request.url() != null && !TextUtils.isEmpty(request.url().host())) {
            String strHost = request.url().host();
            if (z) {
                this.mRetryForceHttpDnsHostList.add(strHost);
            } else {
                this.mRetryForceHttpDnsHostList.remove(strHost);
            }
        }
    }
}
