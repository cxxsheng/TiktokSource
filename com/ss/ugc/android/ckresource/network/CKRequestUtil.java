package com.ss.ugc.android.ckresource.network;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.ckresource.CKConfig;
import com.ss.ugc.android.ckresource.CkABConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class CKRequestUtil {
    public static final CKRequestUtil LIZ = new CKRequestUtil();

    public static void LIZ(HashMap map, CKConfig cKConfig) {
        if (!TextUtils.isEmpty(cKConfig.LIZJ)) {
            String str = cKConfig.LIZJ;
            if (str == null) {
                Intrinsics.throwNpe();
            }
            map.put("access_key", str);
        }
        if (!TextUtils.isEmpty(cKConfig.LJFF)) {
            String str2 = cKConfig.LJFF;
            if (str2 == null) {
                Intrinsics.throwNpe();
            }
            map.put("device_id", str2);
        }
        if (!TextUtils.isEmpty(cKConfig.LJIIIIZZ)) {
            String str3 = cKConfig.LJIIIIZZ;
            if (str3 == null) {
                Intrinsics.throwNpe();
            }
            map.put("device_type", str3);
        }
        if (!TextUtils.isEmpty(cKConfig.LJIIIZ)) {
            String str4 = cKConfig.LJIIIZ;
            if (str4 == null) {
                Intrinsics.throwNpe();
            }
            map.put("os_version", str4);
        }
        if (!TextUtils.isEmpty(cKConfig.LJII)) {
            String str5 = cKConfig.LJII;
            if (str5 == null) {
                Intrinsics.throwNpe();
            }
            map.put("device_platform", str5);
        }
        if (!TextUtils.isEmpty(cKConfig.LJIIJ)) {
            String str6 = cKConfig.LJIIJ;
            if (str6 == null) {
                Intrinsics.throwNpe();
            }
            map.put("region", str6);
        }
        if (!TextUtils.isEmpty(cKConfig.LIZLLL)) {
            String str7 = cKConfig.LIZLLL;
            if (str7 == null) {
                Intrinsics.throwNpe();
            }
            map.put("sdk_version", str7);
        }
        if (!TextUtils.isEmpty(cKConfig.LJ)) {
            String str8 = cKConfig.LJ;
            if (str8 == null) {
                Intrinsics.throwNpe();
            }
            map.put(Constants.EXTRA_KEY_APP_VERSION, str8);
        }
        if (!TextUtils.isEmpty(cKConfig.LJI)) {
            String str9 = cKConfig.LJI;
            if (str9 == null) {
                Intrinsics.throwNpe();
            }
            map.put("channel", str9);
        }
        if (!TextUtils.isEmpty(cKConfig.LJIIJJI)) {
            String str10 = cKConfig.LJIIJJI;
            if (str10 == null) {
                Intrinsics.throwNpe();
            }
            map.put("aid", Long.valueOf(Long.parseLong(str10)));
        }
        if (!TextUtils.isEmpty(cKConfig.LJIIL)) {
            String str11 = cKConfig.LJIIL;
            if (str11 == null) {
                Intrinsics.throwNpe();
            }
            map.put("app_language", str11);
        }
        CkABConfig.INSTANCE.getClass();
        map.put("allow_common_resource", Integer.valueOf(CkABConfig.LIZIZ));
    }

    public final String concatUrl(String str, String str2, BaseRequestModel baseRequestModel) {
        String customHost = baseRequestModel.getCustomHost();
        if (!StringsKt__StringsKt.isBlank(customHost)) {
            str = customHost;
        }
        String customPath = baseRequestModel.getCustomPath();
        if (!StringsKt__StringsKt.isBlank(customPath)) {
            str2 = customPath;
        }
        if (StringsKt__StringsKt.endsWith$default((CharSequence) str, '/', false, 2, (Object) null)) {
            StringBuilder sb = new StringBuilder();
            String strSubstring = str.substring(0, str.length() - 1);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            sb.append(strSubstring);
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(str2);
        return StringBuilderCache.release(sb2);
    }
}
