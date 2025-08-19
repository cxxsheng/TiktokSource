package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class StickerPanelUIComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function0<Unit> {
    public StickerPanelUIComponent$sceneActions$1$9(Object obj) {
        super(0, obj, StickerPanelUIComponent.class, "clickBackIcon", "clickBackIcon()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        StickerPanelUIComponent stickerPanelUIComponent = (StickerPanelUIComponent) this.receiver;
        int iLLJJJIL = stickerPanelUIComponent.z0().LLJJJIL();
        stickerPanelUIComponent.s0().Yl(iLLJJJIL + 1, stickerPanelUIComponent.t0(iLLJJJIL, stickerPanelUIComponent.u0()), "click");
        stickerPanelUIComponent.D0(true);
    }
}
