package com.oplus.phonemanager.appselfclean;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import com.GlobalProxyLancet;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class VerifyUtilKt {
    public static final String LIZ(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr != null) {
            for (byte b : bArr) {
                String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                sb.append(str);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "hexSb.toString()");
        return string;
    }

    public static final boolean LIZIZ(Context context, String str) {
        byte[] bArrDigest;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Intrinsics.areEqual(str, "com.coloros.phonemanager")) {
            return false;
        }
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 134217728);
            Intrinsics.checkNotNullExpressionValue(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo, "context.packageManager.g…IGNING_CERTIFICATES\n    )");
            Signature[] apkContentsSigners = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signingInfo.getApkContentsSigners();
            if (apkContentsSigners != null && apkContentsSigners.length != 0) {
                Intrinsics.checkNotNull(apkContentsSigners);
                byte[] byteArray = apkContentsSigners[0].toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "signatures!![0].toByteArray()");
                try {
                    bArrDigest = MessageDigest.getInstance("SHA256").digest(byteArray);
                } catch (NoSuchAlgorithmException unused) {
                    bArrDigest = null;
                }
                return Intrinsics.areEqual(LIZ(bArrDigest), "64AAFAF1D5BC9155A9E417A849E4F8EDA1D0D1341667C28ED7C443C76F820B9A");
            }
        } catch (Throwable unused2) {
        }
        return false;
    }
}
