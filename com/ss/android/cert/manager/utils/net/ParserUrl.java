package com.ss.android.cert.manager.utils.net;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URL;

/* loaded from: classes3.dex */
public class ParserUrl {
    public String mBaseUrl;
    public String mPath;
    public String mUrl;

    public String getBaseUrl() {
        return this.mBaseUrl;
    }

    public String getPath() {
        return this.mPath;
    }

    public ParserUrl invoke() {
        String str;
        if (!isHttpUrl(this.mUrl)) {
            return this;
        }
        try {
            URL url = new URL(this.mUrl);
            String protocol = url.getProtocol();
            String host = url.getHost();
            int port = url.getPort();
            StringBuilder sb = new StringBuilder();
            if (host != null) {
                if (protocol != null) {
                    sb.append(protocol);
                    sb.append("://");
                }
                sb.append(host);
                if (port > 0) {
                    sb.append(':');
                    sb.append(port);
                }
                sb.append("/");
            }
            this.mBaseUrl = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(url.getPath());
            if (url.getQuery() == null) {
                str = "";
            } else {
                str = "?" + url.getQuery();
            }
            sb2.append(str);
            this.mPath = sb2.toString();
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.cer.man.ut.ne.ParserUrl", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return this;
        }
    }

    public ParserUrl(String str) {
        this.mUrl = str;
    }

    public static boolean isHttpUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.startsWith("http") && !str.startsWith("https")) {
            return false;
        }
        return true;
    }
}
