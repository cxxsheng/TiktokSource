package com.bytedance.timon.clipboard.cert.check.bpea.v4.impl;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.bpea.basics.EntryCategory;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.timon.clipboard.cert.check.api.IClipboardSuiteCertChecker;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public final class ClipboardSuiteCertChecker implements IClipboardSuiteCertChecker {
    public static volatile ClipboardSuiteCertChecker LIZ;

    public static ClipboardSuiteCertChecker LIZIZ() {
        if (LIZ == null) {
            synchronized (ClipboardSuiteCertChecker.class) {
                if (LIZ == null) {
                    LIZ = new ClipboardSuiteCertChecker();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.clipboard.cert.check.api.IClipboardSuiteCertChecker
    public final CheckResult LIZ(int i, String str, Cert cert) {
        CertContext certContext = new CertContext(cert, str, i, new String[]{"clipboard"}, Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()), "Collect");
        BaseAuthEntry.Companion companion = BaseAuthEntry.Companion;
        CheckResult checkResultCheck = companion.check(certContext);
        companion.call(certContext, checkResultCheck, AFLambdaS318S0000000_20.get$arr$(139));
        return checkResultCheck;
    }
}
