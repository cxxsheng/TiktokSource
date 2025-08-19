package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import X.InterfaceC1380650lvI;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelDataComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final /* synthetic */ class StickerPanelUIComponent$provideMyStickerListUIAction$2 extends FunctionReferenceImpl implements Function2<String, InterfaceC1380650lvI, Unit> {
    public StickerPanelUIComponent$provideMyStickerListUIAction$2(Object obj) {
        super(2, obj, StickerPanelUIComponent.class, "onCustomStickerDelete", "onCustomStickerDelete(Ljava/lang/String;Lcom/ss/android/ugc/gamora/editor/sticker/panel/data/DeleteCustomStickerListener;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, InterfaceC1380650lvI interfaceC1380650lvI) {
        invoke2(str, interfaceC1380650lvI);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, InterfaceC1380650lvI p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        StickerPanelUIComponent stickerPanelUIComponent = (StickerPanelUIComponent) this.receiver;
        StickerPanelDataComponent stickerPanelDataComponentA0 = stickerPanelUIComponent.A0();
        stickerPanelDataComponentA0.getClass();
        stickerPanelDataComponentA0.t0().LJIILL(p0, p1);
        stickerPanelUIComponent.s0().MA0(p0);
    }
}
