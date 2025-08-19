package com.ss.android.ugc.gamora.editor.image;

import com.ss.android.ugc.aweme.graphics.ScaleRectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class ImageEditItemScene$addStickerImpl$op$1 extends FunctionReferenceImpl implements Function0<ScaleRectF> {
    public ImageEditItemScene$addStickerImpl$op$1(Object obj) {
        super(0, obj, ImageEditItemScene.class, "getCurrentImageRectF", "getCurrentImageRectF()Lcom/ss/android/ugc/aweme/graphics/ScaleRectF;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ScaleRectF invoke() {
        return ((ImageEditItemScene) this.receiver).B6();
    }
}
