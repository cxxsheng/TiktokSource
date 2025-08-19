package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* loaded from: classes3.dex */
public class s0 {
    public static String a(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str2)) {
            return a(str, str2, str3) ? str2 : str4;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkStrParameter() Parameter verification failure! Parameter:");
        sb.append(str);
        y.f("hmsSdk", StringBuilderCache.release(sb));
        return str4;
    }

    public static boolean a(String str) {
        return !a("eventId", str, 256);
    }

    public static boolean a(String str, String str2, int i) {
        StringBuilder sb;
        String str3;
        if (TextUtils.isEmpty(str2)) {
            sb = StringBuilderCache.get();
            str3 = "checkString() Parameter is empty : ";
        } else {
            if (str2.length() <= i) {
                return true;
            }
            sb = StringBuilderCache.get();
            str3 = "checkString() Failure of parameter length check! Parameter:";
        }
        sb.append(str3);
        sb.append(str);
        y.f("hmsSdk", StringBuilderCache.release(sb));
        return false;
    }

    public static boolean a(String str, String str2, String str3) {
        StringBuilder sb;
        String str4;
        if (TextUtils.isEmpty(str2)) {
            sb = StringBuilderCache.get();
            str4 = "checkString() Parameter is null! Parameter:";
        } else {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str3).matcher(str2).matches()) {
                return true;
            }
            sb = StringBuilderCache.get();
            str4 = "checkString() Parameter verification failure! Parameter:";
        }
        sb.append(str4);
        sb.append(str);
        y.f("hmsSdk", StringBuilderCache.release(sb));
        return false;
    }

    public static boolean a(Map<String, String> map) {
        String strRelease;
        if (map == null || map.size() == 0) {
            strRelease = "onEvent() mapValue has not data.so,The data will be empty";
        } else if (map.size() == 1 && (map.get("constants") != null || map.get("_constants") != null)) {
            strRelease = "checkMap() the key can't be constants or _constants";
        } else {
            if (map.size() <= 2048 && map.toString().length() <= 204800) {
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkMap Map data is too big! size: ");
            sb.append(map.size());
            sb.append(" length: ");
            sb.append(map.toString().length());
            strRelease = StringBuilderCache.release(sb);
        }
        y.f("hmsSdk", strRelease);
        return false;
    }
}
