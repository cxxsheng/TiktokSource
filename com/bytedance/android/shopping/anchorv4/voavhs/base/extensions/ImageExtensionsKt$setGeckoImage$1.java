package com.bytedance.android.shopping.anchorv4.voavhs.base.extensions;

import android.graphics.Bitmap;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes12.dex */
public final class ImageExtensionsKt$setGeckoImage$1 extends Lambda implements Function1<Bitmap, Unit> {
    public final /* synthetic */ SimpleDraweeView $this_setGeckoImage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageExtensionsKt$setGeckoImage$1(SimpleDraweeView simpleDraweeView) {
        super(1);
        this.$this_setGeckoImage = simpleDraweeView;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        this.$this_setGeckoImage.setImageBitmap(bitmap);
        return Unit.INSTANCE;
    }
}
