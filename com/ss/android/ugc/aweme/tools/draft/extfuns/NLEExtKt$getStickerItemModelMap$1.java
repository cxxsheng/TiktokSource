package com.ss.android.ugc.aweme.tools.draft.extfuns;

import X.C0TXF;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final /* synthetic */ class NLEExtKt$getStickerItemModelMap$1 extends FunctionReferenceImpl implements Function1<StickerItemModel, Boolean> {
    public static final NLEExtKt$getStickerItemModelMap$1 INSTANCE = new NLEExtKt$getStickerItemModelMap$1();

    public NLEExtKt$getStickerItemModelMap$1() {
        super(1, C0TXF.class, "support2NLE", "support2NLE(Lcom/ss/android/ugc/aweme/editSticker/model/StickerItemModel;)Z", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(StickerItemModel p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(C0TXF.LJFF(p0));
    }
}
