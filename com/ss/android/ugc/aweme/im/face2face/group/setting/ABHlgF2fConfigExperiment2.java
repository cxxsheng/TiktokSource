package com.ss.android.ugc.aweme.im.face2face.group.setting;

import X.C1376770lp2;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

@ABKey("hlg_f2f_ui_config_for_default")
/* loaded from: classes24.dex */
public final class ABHlgF2fConfigExperiment2 {

    @Group(isDefault = true, value = "无优化")
    public static final C1376770lp2 LIZ = new C1376770lp2();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(322));

    public static C1376770lp2 LIZIZ() {
        return (C1376770lp2) LIZIZ.getValue();
    }

    public static void LIZ(EnterF2fParams.HlgParamsFor2023 hlg) {
        Intrinsics.checkNotNullParameter(hlg, "hlg");
        hlg.setGroupCountLimitFor2023SpringFestival(LIZIZ().LIZ().LIZIZ());
        hlg.setTitle(LIZIZ().LIZ().LJ());
        hlg.setSubTitle(LIZIZ().LIZ().LIZLLL());
        hlg.setBgUrl(LIZIZ().LIZ().LIZ());
        hlg.setSmallBgUrl(LIZIZ().LIZ().LIZJ());
        hlg.setWorkList(LIZIZ().LIZIZ());
        hlg.setFromLibra(true);
    }
}
