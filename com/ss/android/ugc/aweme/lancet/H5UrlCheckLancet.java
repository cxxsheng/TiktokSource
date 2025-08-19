package com.ss.android.ugc.aweme.lancet;

import android.text.TextUtils;
import android.util.Patterns;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.experiment.AdH5OptSlowMethodAB;
import com.ss.android.ugc.aweme.lancet.H5UrlCheckLancet;
import java.util.Map;
import java.util.concurrent.Callable;
import me.ele.lancet.base.Origin;

/* loaded from: classes26.dex */
public class H5UrlCheckLancet {
    public void loadUrl(String str) {
        safeCheckUrl(str);
        Origin.callVoid();
    }

    public static /* synthetic */ Void lambda$safeCheckUrl$0(String str) {
        try {
            checkUrl(str);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.h5u2", "lam123churl3", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(th, "H5UrlCheckLancet checkError");
            return null;
        }
    }

    public static void safeCheckUrl(final String str) {
        if (((Boolean) AdH5OptSlowMethodAB.LIZ.getValue()).booleanValue()) {
            Task.callInBackground(new Callable() { // from class: X.0qlC
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return H5UrlCheckLancet.lambda$safeCheckUrl$0(str);
                }
            });
            return;
        }
        try {
            checkUrl(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.h5u2", "safchur", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(th, "H5UrlCheckLancet checkError");
        }
    }

    public static void checkUrl(String str) {
        boolean zMatches;
        int i;
        if (!TextUtils.isEmpty(str) && !TextUtils.equals("about:blank", str)) {
            try {
                zMatches = Patterns.WEB_URL.matcher(str).matches();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.h5u2", "chur", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                zMatches = false;
            }
            if (!zMatches) {
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("errorDesc", str);
                TerminalMonitor.monitorCommonLog("h5_invalid_url", eventJsonBuilderNewBuilder.build());
                return;
            }
            int length = str.length();
            char c = '0';
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                char cCharAt = str.charAt(i2);
                if (cCharAt == '?') {
                    i = 1;
                } else {
                    i = 0;
                }
                i3 += i;
                if (i3 > 1 || (cCharAt == c && (cCharAt == '&' || cCharAt == '?' || cCharAt == '='))) {
                    EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
                    eventJsonBuilderNewBuilder2.addValuePair("errorDesc", str);
                    TerminalMonitor.monitorCommonLog("h5_invalid_url", eventJsonBuilderNewBuilder2.build());
                    return;
                }
                i2++;
                c = cCharAt;
            }
        }
    }

    public void loadUrl(String str, Map<String, String> map) {
        safeCheckUrl(str);
        Origin.callVoid();
    }
}
