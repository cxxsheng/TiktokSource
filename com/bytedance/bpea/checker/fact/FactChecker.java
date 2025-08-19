package com.bytedance.bpea.checker.fact;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertChecker;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FactChecker implements CertChecker {
    public static final Companion Companion = new Companion();

    public static final class Code {
        public static final Companion Companion = new Companion();

        public static final class Companion {
        }
    }

    public static final class Companion {
    }

    @Override // com.bytedance.bpea.basics.CertChecker
    public String name() {
        return "FactChecker";
    }

    @Override // com.bytedance.bpea.basics.CertChecker
    public CheckResult check(CertContext certContext) {
        String str;
        String[] entryDataTypes = certContext.getEntryDataTypes();
        String strCertToken = null;
        if (entryDataTypes != null) {
            str = entryDataTypes[0];
        } else {
            str = null;
        }
        CertStatementsManager certStatementsManager = CertStatementsManager.INSTANCE;
        Cert cert = certContext.getCert();
        if (cert != null) {
            strCertToken = cert.certToken();
        }
        Object certStatement = certStatementsManager.getCertStatement(strCertToken, str);
        if (str != null && certStatement != null) {
            String[] permissions = ((PermissionStatement) certStatement).getPermissions();
            if (permissions != null && permissions.length != 0 && certContext.getExtraInfo(str) != null) {
                Object extraInfo = certContext.getExtraInfo(str);
                if (extraInfo != null) {
                    for (String str2 : (String[]) extraInfo) {
                        boolean z = false;
                        for (String str3 : permissions) {
                            if (Intrinsics.areEqual(str3, str2)) {
                                z = true;
                            }
                        }
                        if (!z) {
                            CheckResult checkResult = new CheckResult(-5001, "fact check fail, actionTypes not match");
                            checkResult.setNeedAbnormalHandler(true);
                            return checkResult;
                        }
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                }
            }
            return new CheckResult(0, "");
        }
        CheckResult checkResult2 = new CheckResult(-5002, "fact check fail, dataTypes not match");
        checkResult2.setNeedAbnormalHandler(true);
        return checkResult2;
    }
}
