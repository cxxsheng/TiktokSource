package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.C1776250wDM;
import X.C1826230xVy;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipStickerSourceManager;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.InfiniSlideGroupComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class InfiniGenericEffectPanelComponent$_sceneActions$2$9 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniGenericEffectPanelComponent$_sceneActions$2$9(Object obj) {
        super(0, obj, C1826230xVy.class, "retry", "retry()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C1826230xVy c1826230xVy = (C1826230xVy) this.receiver;
        c1826230xVy.D0().LJ(true, false);
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponentX0 = c1826230xVy.X0();
        if (infiniSlideSlipBottomStickerComponentX0 != null) {
            ToolsLogUtil.i(C1776250wDM.LIZIZ, "generic panel retryFetchData by manual");
            SlideSlipStickerSourceManager.fetchStickerWithTimeMill$default(infiniSlideSlipBottomStickerComponentX0.p1(), null, true, false, false, false, null, 61, null);
        }
        InfiniSlideGroupComponent infiniSlideGroupComponentZ0 = c1826230xVy.Z0();
        if (infiniSlideGroupComponentZ0 != null) {
            infiniSlideGroupComponentZ0.F4(null);
        }
    }
}
