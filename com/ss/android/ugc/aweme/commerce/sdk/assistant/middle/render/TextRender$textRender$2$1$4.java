package com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes47.dex */
public /* synthetic */ class TextRender$textRender$2$1$4 extends FunctionReferenceImpl implements Function1<Integer, Bitmap> {
    public TextRender$textRender$2$1$4(Object obj) {
        super(1, obj, TextRender.class, "getBitmap", "getBitmap(I)Landroid/graphics/Bitmap;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Bitmap invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Bitmap invoke(int i) {
        return ((TextRender) this.receiver).LIZIZ(i);
    }
}
