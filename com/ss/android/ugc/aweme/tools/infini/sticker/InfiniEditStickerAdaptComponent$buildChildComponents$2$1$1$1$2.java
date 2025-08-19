package com.ss.android.ugc.aweme.tools.infini.sticker;

import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditStickerAdaptComponent$buildChildComponents$2$1$1$1$2 extends FunctionReferenceImpl implements Function1<String, StickerContainer> {
    public InfiniEditStickerAdaptComponent$buildChildComponents$2$1$1$1$2(Object obj) {
        super(1, obj, InfiniEditStickerAdaptComponent.class, "findPackStickerContainer", "findPackStickerContainer(Ljava/lang/String;)Lcom/ss/android/ugc/tools/sticker/container/StickerContainer;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final StickerContainer invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((InfiniEditStickerAdaptComponent) this.receiver).E0(p0);
    }
}
