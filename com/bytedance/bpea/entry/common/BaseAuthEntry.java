package com.bytedance.bpea.entry.common;

import X.C1243830iMc;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS423S0000000_10;

/* loaded from: classes3.dex */
public final class BaseAuthEntry {
    public static final Companion Companion = new Companion();

    public static final class Companion {
        public final CheckResult check(CertContext certContext) {
            return CertCheckerHolder.LIZ(certContext);
        }

        public final <T> T checkAndCall(CertContext certContext, Function0<? extends T> function0) {
            return (T) call(certContext, CertCheckerHolder.LIZ(certContext), function0);
        }

        public final <T> T call(CertContext certContext, CheckResult checkResult, Function0<? extends T> function0) {
            try {
                return function0.invoke();
            } finally {
                C1243830iMc.LIZ(certContext, AFLambdaS423S0000000_10.get$arr$(1));
            }
        }
    }
}
