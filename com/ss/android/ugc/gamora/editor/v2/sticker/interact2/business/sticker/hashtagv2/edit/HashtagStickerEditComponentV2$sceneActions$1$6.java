package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit;

import com.bytedance.als.ui.UISlotComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public /* synthetic */ class HashtagStickerEditComponentV2$sceneActions$1$6 extends FunctionReferenceImpl implements Function0<Unit> {
    public HashtagStickerEditComponentV2$sceneActions$1$6(Object obj) {
        super(0, obj, HashtagStickerEditComponentV2.class, "hide", "hide()V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((UISlotComponent) this.receiver).hide();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }
}
