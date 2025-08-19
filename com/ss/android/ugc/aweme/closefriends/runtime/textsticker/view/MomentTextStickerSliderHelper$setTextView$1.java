package com.ss.android.ugc.aweme.closefriends.runtime.textsticker.view;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes42.dex */
public final /* synthetic */ class MomentTextStickerSliderHelper$setTextView$1 extends FunctionReferenceImpl implements Function1<Float, Unit> {
    public MomentTextStickerSliderHelper$setTextView$1(Object obj) {
        super(1, obj, MomentTextStickerSliderHelper.class, "restoreProgress", "restoreProgress(F)V", 0);
    }

    public final void invoke(float f) {
        ((MomentTextStickerSliderHelper) this.receiver).LIZ(f);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }
}
