package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content;

import android.graphics.drawable.Drawable;
import com.facebook.imagepipeline.image.ImageInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final /* synthetic */ class CloseFriendsBasePhotoPresenter$loadImage$1 extends FunctionReferenceImpl implements Function2<Drawable, ImageInfo, Unit> {
    public CloseFriendsBasePhotoPresenter$loadImage$1(Object obj) {
        super(2, obj, CloseFriendsBasePhotoPresenter.class, "onImageLoadSuccess", "onImageLoadSuccess(Landroid/graphics/drawable/Drawable;Lcom/facebook/imagepipeline/image/ImageInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable, ImageInfo imageInfo) {
        invoke2(drawable, imageInfo);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Drawable p0, ImageInfo imageInfo) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((CloseFriendsBasePhotoPresenter) this.receiver).e0(p0, imageInfo);
    }
}
