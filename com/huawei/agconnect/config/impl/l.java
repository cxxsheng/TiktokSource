package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public class l {
    public static String a(Context context, String str, String str2) {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        if (TextUtils.isEmpty(str2) || (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), str2, "string", str)) == 0) {
            return null;
        }
        try {
            return context.getResources().getString(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    public static String a(Context context, String str, String str2, String str3) {
        try {
            byte[] bArrA = a(str3.getBytes("utf-8"));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(Hex.encodeHexString(bArrA));
            return a(context, str, StringBuilderCache.release(sb));
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static byte[] a(byte[] bArr) {
        return MessageDigest.getInstance("SHA-256").digest(bArr);
    }
}
