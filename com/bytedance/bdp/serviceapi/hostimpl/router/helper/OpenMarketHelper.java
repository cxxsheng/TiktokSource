package com.bytedance.bdp.serviceapi.hostimpl.router.helper;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public final class OpenMarketHelper {
    public static final OpenMarketHelper INSTANCE = new OpenMarketHelper();

    public final String createMarketSchema(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("market://details?id=");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    @JvmStatic
    public static final String getMarketPackage(Uri uri) {
        String scheme;
        String host;
        Set<String> queryParameterNames;
        if (uri == null) {
            scheme = null;
        } else {
            try {
                scheme = uri.getScheme();
            } catch (UnsupportedOperationException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ser2.hos1.ro.h.ope91", "gmar3pac", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
            }
        }
        boolean z = false;
        if (StringsKt__StringsJVMKt.equals$default(scheme, "market", false, 2, null)) {
            if (uri == null) {
                host = null;
            } else {
                host = uri.getHost();
            }
            if (StringsKt__StringsJVMKt.equals$default(host, "details", false, 2, null)) {
                if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null && queryParameterNames.contains("id")) {
                    z = true;
                }
                if (z) {
                    return uri.getQueryParameter("id");
                }
            }
        }
        return null;
    }
}
