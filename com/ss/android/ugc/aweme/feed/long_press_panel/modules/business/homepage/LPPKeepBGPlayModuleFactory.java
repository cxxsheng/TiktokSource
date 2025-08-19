package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1671290tU4;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayOptConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPKeepBGPlayModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPKeepBGPlayModuleFactory LIZ;

    public static LPPKeepBGPlayModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPKeepBGPlayModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPKeepBGPlayModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPKeepBGPlayModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.BG_PLAY_AUDIO;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        boolean z = false;
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (BgAudioPlayOptConfig.LIZIZ() && KeepBgPlayServiceImpl.LJFF().LIZIZ() && C1671290tU4.LJIIZILJ(lppParams.getAweme())) {
                z = true;
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return z;
    }
}
