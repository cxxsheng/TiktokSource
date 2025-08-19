package com.bytedance.bpea.entry.api.location.sdk;

import X.C1244030iMw;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.bpea.basics.EntryCategory;
import com.bytedance.bpea.entry.auth.CertAuthEntry;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ropa.encrypt.RopaEncrypt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class LocationSDKEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final LocationCertCheckResult checkAndTranslateCert(Cert cert, String str) {
        return Companion.checkAndTranslateCert(cert, str);
    }

    @JvmStatic
    public static final DecryptLocation decryptLocation(String str, String str2, Cert cert) {
        return Companion.decryptLocation(str, str2, cert);
    }

    @JvmStatic
    public static final EncryptLocation encryptLocation(double d, double d2) {
        return Companion.encryptLocation(d, d2);
    }

    public static final class Companion {
        @JvmStatic
        public final LocationCertCheckResult checkAndTranslateCert(Cert cert, String str) {
            JSONObject jSONObjectLIZJ;
            int code;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("locationSDK_");
            sb.append(str);
            CertContext certContext = new CertContext(cert, StringBuilderCache.release(sb), new String[]{"locationSDK"}, Integer.valueOf(EntryCategory.DIRECT_AUTH.getType()), "Collect");
            certContext.addExtraInfo("sdkName", "locationSDK");
            certContext.addExtraInfo("methodName", str);
            CheckResult checkResultCheck = BaseAuthEntry.Companion.check(certContext);
            String msg = null;
            if (checkResultCheck != null) {
                jSONObjectLIZJ = C1244030iMw.LIZJ(checkResultCheck);
            } else {
                jSONObjectLIZJ = null;
            }
            LocationParams locationParams = new LocationParams(jSONObjectLIZJ);
            if (checkResultCheck != null) {
                code = checkResultCheck.getCode();
                msg = checkResultCheck.getMsg();
            } else {
                code = 0;
            }
            return new LocationCertCheckResult(code, msg, locationParams);
        }

        @JvmStatic
        public final EncryptLocation encryptLocation(double d, double d2) throws BPEAException {
            try {
                Double dValueOf = Double.valueOf(d);
                int i = RopaEncrypt.LIZ;
                String encryptSeq = RopaEncrypt.getEncryptSeq(dValueOf.toString(), true);
                Intrinsics.checkExpressionValueIsNotNull(encryptSeq, "RopaEncrypt.getEncryptSeq(latitude, true)");
                String encryptSeq2 = RopaEncrypt.getEncryptSeq(Double.valueOf(d2).toString(), true);
                Intrinsics.checkExpressionValueIsNotNull(encryptSeq2, "RopaEncrypt.getEncryptSeq(longitude, true)");
                return new EncryptLocation(encryptSeq, encryptSeq2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bp.ent53.api.loc2.sd.LocationSDKEntry$Companion", "encryptLocation", "java/lang/Throwable", ProfileManager.VERSION);
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                throw new BPEAException(-1, message);
            }
        }

        @JvmStatic
        public final DecryptLocation decryptLocation(String str, String str2, Cert cert) throws BPEAException {
            CertAuthEntry.Companion.checkCert(cert, new String[]{"locationSDK"}, "locationSDK", "Decrypt", "Collect");
            try {
                String decryptLatitude = RopaEncrypt.getDecryptSeq(str);
                String decryptLongitude = RopaEncrypt.getDecryptSeq(str2);
                Intrinsics.checkExpressionValueIsNotNull(decryptLatitude, "decryptLatitude");
                double d = Double.parseDouble(decryptLatitude);
                Intrinsics.checkExpressionValueIsNotNull(decryptLongitude, "decryptLongitude");
                return new DecryptLocation(d, Double.parseDouble(decryptLongitude));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bp.ent53.api.loc2.sd.LocationSDKEntry$Companion", "decryptLocation", "java/lang/Throwable", ProfileManager.VERSION);
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                throw new BPEAException(-1, message);
            }
        }
    }
}
