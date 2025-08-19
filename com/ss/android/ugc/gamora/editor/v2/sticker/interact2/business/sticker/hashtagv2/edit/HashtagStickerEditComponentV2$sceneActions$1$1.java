package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit;

import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.HashtagStickerOperationType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class HashtagStickerEditComponentV2$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public HashtagStickerEditComponentV2$sceneActions$1$1(Object obj) {
        super(0, obj, HashtagStickerEditComponentV2.class, "cancelEdit", "cancelEdit()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        HashtagStickerEditComponentV2 hashtagStickerEditComponentV2 = (HashtagStickerEditComponentV2) this.receiver;
        hashtagStickerEditComponentV2.s0(hashtagStickerEditComponentV2.getState().LIZ, HashtagStickerOperationType.CANCEL_OPERATION.getType());
    }
}
