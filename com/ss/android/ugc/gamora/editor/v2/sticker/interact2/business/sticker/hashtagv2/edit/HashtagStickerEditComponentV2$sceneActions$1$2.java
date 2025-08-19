package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public /* synthetic */ class HashtagStickerEditComponentV2$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public HashtagStickerEditComponentV2$sceneActions$1$2(Object obj) {
        super(1, obj, HashtagStickerEditComponentV2.class, "searchHashtag", "searchHashtag(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        ((HashtagStickerEditComponentV2) this.receiver).u0(str);
    }
}
