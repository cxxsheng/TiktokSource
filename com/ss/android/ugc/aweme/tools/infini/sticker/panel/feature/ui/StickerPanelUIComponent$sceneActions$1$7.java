package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class StickerPanelUIComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function2<Integer, String, Unit> {
    public StickerPanelUIComponent$sceneActions$1$7(Object obj) {
        super(2, obj, StickerPanelUIComponent.class, "searchListLoadMore", "searchListLoadMore(ILjava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
        invoke(num.intValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, String p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        StickerPanelUIComponent stickerPanelUIComponent = (StickerPanelUIComponent) this.receiver;
        if (stickerPanelUIComponent.r && !stickerPanelUIComponent.s) {
            stickerPanelUIComponent.s = true;
            if (stickerPanelUIComponent.A0().d) {
                stickerPanelUIComponent.U0(i, true);
            } else {
                stickerPanelUIComponent.W0(p1, true);
            }
        }
    }
}
