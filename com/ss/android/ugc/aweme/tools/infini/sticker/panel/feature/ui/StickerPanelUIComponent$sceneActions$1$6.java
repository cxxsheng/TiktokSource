package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public /* synthetic */ class StickerPanelUIComponent$sceneActions$1$6 extends AdaptedFunctionReference implements Function1<String, Unit> {
    public StickerPanelUIComponent$sceneActions$1$6(Object obj) {
        super(1, obj, StickerPanelUIComponent.class, "searchSticker", "searchSticker(Ljava/lang/String;Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        StickerPanelUIComponent stickerPanelUIComponent = (StickerPanelUIComponent) this.receiver;
        KProperty<Object>[] kPropertyArr = StickerPanelUIComponent.z;
        stickerPanelUIComponent.W0(p0, false);
    }
}
