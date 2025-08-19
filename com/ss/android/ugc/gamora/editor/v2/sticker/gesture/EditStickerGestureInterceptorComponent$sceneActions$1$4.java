package com.ss.android.ugc.gamora.editor.v2.sticker.gesture;

import android.graphics.RectF;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class EditStickerGestureInterceptorComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<Boolean, RectF> {
    public EditStickerGestureInterceptorComponent$sceneActions$1$4(Object obj) {
        super(1, obj, EditStickerAdaptApi.class, "calCurImageRectF", "calCurImageRectF(Z)Landroid/graphics/RectF;", 0);
    }

    public final RectF invoke(boolean z) {
        return ((EditStickerAdaptApi) this.receiver).F91(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ RectF invoke(Boolean bool) {
        return invoke(bool.booleanValue());
    }
}
