package com.ss.android.ugc.aweme.legoImp.dex2oat;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.FixFailCondition;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class Dex2oatRecorder {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((Dex2oatRecorder$repo$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatRecorder$repo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            if (((Boolean) FixFailCondition.LIZ.getValue()).booleanValue()) {
                return Keva.getRepo("dex2oat_recorder_new_v2");
            }
            return Keva.getRepo("dex2oat_recorder_new");
        }
    });
    public static boolean LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(int r5) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatRecorder.LIZIZ
            if (r0 == 0) goto L5
            return
        L5:
            kotlin.Lazy r4 = com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatRecorder.LIZ
            java.lang.Object r0 = r4.getValue()
            com.bytedance.keva.Keva r0 = (com.bytedance.keva.Keva) r0
            java.lang.String r3 = "fail_count"
            r2 = 0
            int r1 = r0.getInt(r3, r2)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.FixFailCondition.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L78
            int r0 = com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils.LIZ
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            boolean r0 = com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils.LJII(r0)
        L2e:
            if (r0 == 0) goto L81
        L30:
            int r1 = r1 + (-1)
        L32:
            r0 = 16
            int r2 = kotlin.ranges.RangesKt.coerceIn(r1, r2, r0)
            java.lang.Object r0 = r4.getValue()
            com.bytedance.keva.Keva r0 = (com.bytedance.keva.Keva) r0
            r0.storeInt(r3, r2)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.ConsecutiveFailShuntExp.LIZ
            boolean r0 = X.C709802j7.LIZIZ()
            if (r0 == 0) goto L77
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.experiment.ConsecutiveFailCondition.LIZ
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == 0) goto L77
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r2 < r0) goto L77
            java.lang.String r0 = "consecutive_fail_shunt_vid"
            com.bytedance.keva.Keva r2 = com.bytedance.keva.Keva.getRepo(r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.ConsecutiveFailShuntExp.LIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = "vid"
            r2.storeString(r0, r1)
        L77:
            return
        L78:
            boolean r0 = com.ss.android.ugc.aweme.experiment.AOTRetryOptimizeExperiment.LIZIZ()
            if (r0 == 0) goto L84
            if (r5 != 0) goto L81
            goto L30
        L81:
            int r1 = r1 + 1
            goto L32
        L84:
            int r0 = com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils.LIZ
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            boolean r0 = com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils.LJII(r0)
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatRecorder.LIZ(int):void");
    }
}
