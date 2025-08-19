package com.bytedance.android.shopping.store.slicecard;

import X.C337400D4l;
import android.net.Uri;
import com.facebook.imagepipeline.request.ImageRequest;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final /* synthetic */ class ShopSlcImageLoaderHook$fetchImage$1 extends FunctionReferenceImpl implements Function1<Uri, ImageRequest> {
    public ShopSlcImageLoaderHook$fetchImage$1(Object obj) {
        super(1, obj, C337400D4l.class, "createImageRequest", "createImageRequest(Landroid/net/Uri;)Lcom/facebook/imagepipeline/request/ImageRequest;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ImageRequest invoke(Uri p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((C337400D4l) this.receiver).LIZIZ(p0);
    }
}
