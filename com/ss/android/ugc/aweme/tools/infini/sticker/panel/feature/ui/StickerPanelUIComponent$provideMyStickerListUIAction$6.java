package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import X.C1380090luO;
import X.C1380230luc;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final /* synthetic */ class StickerPanelUIComponent$provideMyStickerListUIAction$6 extends FunctionReferenceImpl implements Function4<C1380230luc, Boolean, Integer, Function0<? extends Unit>, Unit> {
    public StickerPanelUIComponent$provideMyStickerListUIAction$6(Object obj) {
        super(4, obj, StickerPanelUIComponent.class, "clickLruSticker", "clickLruSticker(Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/feature/model/InfoStickerContentModel;ZILkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(C1380230luc c1380230luc, Boolean bool, Integer num, Function0<? extends Unit> function0) {
        invoke(c1380230luc, bool.booleanValue(), num.intValue(), (Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    public final void invoke(C1380230luc p0, boolean z, int i, Function0<Unit> p3) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p3, "p3");
        StickerPanelUIComponent stickerPanelUIComponent = (StickerPanelUIComponent) this.receiver;
        stickerPanelUIComponent.B0().wr(z, p0, i, stickerPanelUIComponent.d, new C1380090luO(p0, p3, stickerPanelUIComponent));
    }
}
