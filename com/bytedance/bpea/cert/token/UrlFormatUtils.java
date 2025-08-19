package com.bytedance.bpea.cert.token;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class UrlFormatUtils {
    public static final UrlFormatUtils INSTANCE = new UrlFormatUtils();
    public static final String OFFLINE_X_DIR = "/offlineX/";

    private final String formatFileUrl(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file:/");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    private final String formatHttpUrl(String str) {
        return (String) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"?"}, false, 0, 6, (Object) null).get(0);
    }

    private final boolean isFileUrl(String str) {
        if (StringsKt__StringsJVMKt.startsWith(str, "/data/", true) || StringsKt__StringsJVMKt.startsWith(str, "/storage/", true)) {
            return true;
        }
        return false;
    }

    private final boolean isGeckoUrl(String str) {
        if (StringsKt__StringsJVMKt.startsWith(str, "/data/user/0/", true) && StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) OFFLINE_X_DIR, true)) {
            return true;
        }
        return false;
    }

    private final boolean isHttpUrl(String str) {
        if (StringsKt__StringsJVMKt.startsWith(str, "http://", true) || StringsKt__StringsJVMKt.startsWith(str, "https://", true)) {
            return true;
        }
        return false;
    }

    private final String formatGeckoUrl(String str) {
        String str2 = OFFLINE_X_DIR;
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, 0, true, 2, (Object) null);
        if (iIndexOf$default <= 0) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gecko://");
        sb.append(str.subSequence(iIndexOf$default + str2.length(), str.length()));
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final String formatUrl(String str) {
        if (str != null && str.length() != 0) {
            UrlFormatUtils urlFormatUtils = INSTANCE;
            if (urlFormatUtils.isHttpUrl(str)) {
                return urlFormatUtils.formatHttpUrl(str);
            }
            if (urlFormatUtils.isGeckoUrl(str)) {
                return urlFormatUtils.formatGeckoUrl(str);
            }
            if (!urlFormatUtils.isFileUrl(str)) {
                return str;
            }
            return urlFormatUtils.formatFileUrl(str);
        }
        return str;
    }
}
