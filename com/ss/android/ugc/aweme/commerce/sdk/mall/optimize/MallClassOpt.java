package com.ss.android.ugc.aweme.commerce.sdk.mall.optimize;

import X.C0NFR;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.common.jato.JatoXL;
import com.ss.android.ugc.aweme.experiment.JatoDisableClassVerifyExperiment;
import com.ss.android.ugc.aweme.experiment.JatoGlobalDisableNonVerifyReset;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes7.dex */
public final class MallClassOpt {
    public boolean LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(553));

    public final void LIZ() {
        if (!((Boolean) this.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C0NFR.LIZIZ, "close verify class");
        if (((Boolean) JatoDisableClassVerifyExperiment.LIZ.getValue()).booleanValue()) {
            JatoXL.disableClassVerify();
        }
        this.LIZ = true;
    }

    public final void LIZIZ() {
        if (((Boolean) this.LIZIZ.getValue()).booleanValue() && this.LIZ) {
            if (((Boolean) JatoGlobalDisableNonVerifyReset.LIZ.getValue()).booleanValue()) {
                JatoXL.enableClassVerify();
            }
            this.LIZ = false;
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C0NFR.LIZIZ, " enable verify class");
        }
    }
}
