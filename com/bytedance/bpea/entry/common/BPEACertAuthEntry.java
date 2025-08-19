package com.bytedance.bpea.entry.common;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.bpea.basics.EntryCategory;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;

@Deprecated(message = "remove")
/* loaded from: classes21.dex */
public final class BPEACertAuthEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final CheckResult checkBPEAEntryCert(Cert cert, String[] strArr, String str) {
        return Companion.checkBPEAEntryCert(cert, strArr, str);
    }

    @JvmStatic
    public static final void checkSDKCert(Cert cert, String[] strArr, String str, String str2) {
        Companion.checkSDKCert(cert, strArr, str, str2);
    }

    public static final class Companion {
        @JvmStatic
        public final CheckResult checkBPEAEntryCert(Cert cert, String[] strArr, String str) {
            return CertCheckerHolder.LIZ(createCertContext(cert, strArr, str, EntryCategory.BPEA_ENTRY.getType()));
        }

        private final CertContext createCertContext(Cert cert, String[] strArr, String str, int i) {
            return new CertContext(cert, str, strArr, Integer.valueOf(i), "Collect");
        }

        @JvmStatic
        public final void checkSDKCert(Cert cert, String[] strArr, String str, String str2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(str2);
            CertContext certContextCreateCertContext = createCertContext(cert, strArr, StringBuilderCache.release(sb), EntryCategory.DIRECT_AUTH.getType());
            certContextCreateCertContext.addExtraInfo("sdkName", str);
            certContextCreateCertContext.addExtraInfo("methodName", str2);
            CertCheckerHolder.LIZ(certContextCreateCertContext);
        }
    }
}
