package com.bytedance.locallife.dito.common.settings;

import X.C1912680zlP;
import X.C1912700zlR;
import X.InterfaceC1912710zlS;
import com.bytedance.locallife.dito.Dito;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* loaded from: classes32.dex */
public final class DitoCommonSettings {
    public static DitoCommonSetting LIZIZ;
    public static DitoImmediateSetting LIZJ;
    public static long LIZLLL;
    public static final DitoCommonSetting LIZ = new DitoCommonSetting();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(ReportExperiment.MASK_REPORT));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(241));

    public static DitoCommonSetting LIZ() {
        DitoCommonSetting ditoCommonSetting = LIZIZ;
        if (ditoCommonSetting == null) {
            Dito dito = Dito.LIZ;
            InterfaceC1912710zlS interfaceC1912710zlSLJIIJJI = C1912680zlP.LJIIJJI();
            if (interfaceC1912710zlSLJIIJJI != null && (ditoCommonSetting = (DitoCommonSetting) ((C1912700zlR) interfaceC1912710zlSLJIIJJI).LIZ(DitoCommonSetting.class, "aweme_dito_settings")) != null) {
                LIZIZ = ditoCommonSetting;
            } else {
                return LIZ;
            }
        }
        return ditoCommonSetting;
    }
}
