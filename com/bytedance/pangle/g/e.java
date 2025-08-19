package com.bytedance.pangle.g;

import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public final class e {
    public static boolean a(String str, String str2) throws Throwable {
        o oVarA;
        Signature[] signatureArr;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (com.bytedance.pangle.util.i.a()) {
                oVarA = d.a(str);
            } else {
                oVarA = a.a(str);
            }
            if (oVarA != null) {
                signatureArr = oVarA.b;
            } else {
                signatureArr = null;
            }
            byte[] bArrDecode = Base64.decode(Zeus.getPlugin(str2).mSignature, 0);
            if (bArrDecode != null && bArrDecode.length != 0) {
                int length = 0;
                for (Signature signature : signatureArr) {
                    length += signature.toByteArray().length;
                }
                byte[] bArr = new byte[length];
                int length2 = 0;
                for (Signature signature2 : signatureArr) {
                    System.arraycopy(signature2.toByteArray(), 0, bArr, length2, signature2.toByteArray().length);
                    length2 += signature2.toByteArray().length;
                }
                boolean zA = o.a(bArr, bArrDecode);
                if (!zA) {
                    ZeusLogger.w("Zeus/install_pangle", "ApkSignatureVerify verify plugin signature error : ".concat(String.valueOf(str)));
                }
                return zA;
            }
            ZeusLogger.w("Zeus/install_pangle", "ApkSignatureVerify get hostSignature error : ".concat(String.valueOf(str)));
            return false;
        } catch (q e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.g.e", "a", "com/bytedance/pangle/g/q", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/install_pangle", "ApkSignatureVerify verify plugin signature error : ".concat(String.valueOf(str)), e);
            return false;
        }
    }
}
