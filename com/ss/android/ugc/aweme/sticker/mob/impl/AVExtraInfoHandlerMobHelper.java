package com.ss.android.ugc.aweme.sticker.mob.impl;

import X.InterfaceC684860Qmv;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS37S2100000_16;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AVExtraInfoHandlerMobHelper implements InterfaceC684860Qmv {
    public final ShortVideoContext LIZ;

    public AVExtraInfoHandlerMobHelper(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ = shortVideoContext;
    }

    @Override // X.InterfaceC684860Qmv
    public final void LIZ(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        CreativeMonitorExperiment.LJII("click_transform_link", new ALambdaS37S2100000_16(effectId, this, "prop_panel", 7));
    }

    @Override // X.InterfaceC684860Qmv
    public final void LIZIZ(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        CreativeMonitorExperiment.LJII("show_toast", new ALambdaS60S1000000_9(effectId, 37));
    }

    @Override // X.InterfaceC684860Qmv
    public final void LIZJ(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        CreativeMonitorExperiment.LJII("show_transform_link", new ALambdaS37S2100000_16(effectId, this, "prop_panel", 8));
    }
}
