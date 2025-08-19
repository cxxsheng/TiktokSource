package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class StickerPanelUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public StickerPanelUIComponent$sceneActions$1$2(Object obj) {
        super(0, obj, StickerPanelUIComponent.class, "searchEtOnFocus", "searchEtOnFocus()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        StickerPanelUIComponent stickerPanelUIComponent = (StickerPanelUIComponent) this.receiver;
        stickerPanelUIComponent.p = 2;
        stickerPanelUIComponent.r = true;
        stickerPanelUIComponent.setState(AFLambdaS387S0000000_29.get$arr$(365));
        stickerPanelUIComponent.U0(0, false);
        stickerPanelUIComponent.s0().TH();
    }
}
