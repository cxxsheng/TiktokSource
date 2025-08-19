package com.bytedance.bpea.entry.auth;

import X.C1244030iMw;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.bpea.basics.EntryCategory;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS570S0200000_45;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CertAuthEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final CheckResult checkCert(Cert cert, String[] strArr, String str, String str2, String str3) {
        return Companion.checkCert(cert, strArr, str, str2, str3);
    }

    @Deprecated(message = "use checkCert instead")
    @JvmStatic
    public static final CheckResult checkSDKCert(Cert cert, String[] strArr, String str, String str2) {
        return Companion.checkSDKCert(cert, strArr, str, str2);
    }

    @JvmStatic
    public static final JSONObject getTranslateResult(CheckResult checkResult) {
        return Companion.getTranslateResult(checkResult);
    }

    /* loaded from: classes41.dex */
    public static final class Companion {
        @JvmStatic
        public final JSONObject getTranslateResult(CheckResult checkResult) {
            return C1244030iMw.LIZJ(checkResult);
        }

        @Deprecated(message = "use checkCert instead")
        @JvmStatic
        public final CheckResult checkSDKCert(Cert cert, String[] strArr, String str, String str2) {
            return checkCert(cert, strArr, str, str2, "Collect");
        }

        @JvmStatic
        public final CheckResult checkCert(Cert cert, String[] strArr, String str, String str2, String str3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(str2);
            CertContext certContext = new CertContext(cert, StringBuilderCache.release(sb), strArr, Integer.valueOf(EntryCategory.DIRECT_AUTH.getType()), str3);
            certContext.addExtraInfo("sdkName", str);
            certContext.addExtraInfo("methodName", str2);
            return BaseAuthEntry.Companion.check(certContext);
        }

        public final <T> T checkCertAndCall(Cert cert, String[] strArr, String str, String str2, String str3, Function1<? super CheckResult, ? extends T> function1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(str2);
            CertContext certContext = new CertContext(cert, StringBuilderCache.release(sb), strArr, Integer.valueOf(EntryCategory.DIRECT_AUTH.getType()), str3);
            certContext.addExtraInfo("sdkName", str);
            certContext.addExtraInfo("methodName", str2);
            BaseAuthEntry.Companion companion = BaseAuthEntry.Companion;
            CheckResult checkResultCheck = companion.check(certContext);
            return (T) companion.call(certContext, checkResultCheck, new ALambdaS570S0200000_45(function1, checkResultCheck, 0));
        }
    }
}
