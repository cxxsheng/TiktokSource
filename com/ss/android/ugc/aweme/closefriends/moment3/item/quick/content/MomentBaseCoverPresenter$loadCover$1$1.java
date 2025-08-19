package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content;

import X.AbstractC1400490mRI;
import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final /* synthetic */ class MomentBaseCoverPresenter$loadCover$1$1 extends FunctionReferenceImpl implements Function2<Drawable, ImageInfo, Unit> {
    public MomentBaseCoverPresenter$loadCover$1$1(Object obj) {
        super(2, obj, AbstractC1400490mRI.class, "onImageLoadSuccess", "onImageLoadSuccess(Landroid/graphics/drawable/Drawable;Lcom/facebook/imagepipeline/image/ImageInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable, ImageInfo imageInfo) {
        invoke2(drawable, imageInfo);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Drawable p0, ImageInfo imageInfo) {
        Integer numValueOf;
        int iLJIJ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        MomentSyncPresenter momentSyncPresenter = (MomentSyncPresenter) this.receiver;
        momentSyncPresenter.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onImageLoadSuccess: ");
        Integer numValueOf2 = null;
        if (imageInfo != null) {
            numValueOf = Integer.valueOf(imageInfo.getWidth());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("  ");
        if (imageInfo != null) {
            numValueOf2 = Integer.valueOf(imageInfo.getHeight());
        }
        sb.append(numValueOf2);
        StringBuilderCache.release(sb);
        VideoItemParams videoItemParams = momentSyncPresenter.h;
        if (videoItemParams != null) {
            iLJIJ = videoItemParams.LJIJ();
        } else {
            iLJIJ = -1;
        }
        MomentUtilsInnerKt.LJIIJJI(iLJIJ, momentSyncPresenter.a.LJFF, p0, imageInfo, new MomentBaseCoverPresenter$onImageLoadSuccess$1(momentSyncPresenter));
    }
}
