package com.larus.business.markdown.api.extplugin.image;

import android.view.View;
import android.widget.TextView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ImageLoaderInfo {
    public final TextView LIZ;
    public final AtomicInteger LIZIZ;
    public final List<ImageInfo> imageInfoList;
    public final View imageView;
    public final List<Pair<Integer, View>> imageViewList;
    public final ICustomImgSpan span;
    public final int targetHeight;
    public final int targetWidth;

    public final Object[] LIZ() {
        return new Object[]{this.imageView, this.LIZ, this.span, this.imageViewList, this.imageInfoList, this.LIZIZ, Integer.valueOf(this.targetWidth), Integer.valueOf(this.targetHeight)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageLoaderInfo) {
            return CheckNpe.checkEqual(((ImageLoaderInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageLoaderInfo:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final AtomicInteger getImageIndex() {
        return this.LIZIZ;
    }

    public final List<ImageInfo> getImageInfoList() {
        return this.imageInfoList;
    }

    public final View getImageView() {
        return this.imageView;
    }

    public final List<Pair<Integer, View>> getImageViewList() {
        return this.imageViewList;
    }

    public final ICustomImgSpan getSpan() {
        return this.span;
    }

    public final int getTargetHeight() {
        return this.targetHeight;
    }

    public final int getTargetWidth() {
        return this.targetWidth;
    }

    public ImageLoaderInfo(SimpleDraweeView imageView, TextView textView, ICustomImgSpan span, List imageViewList, List imageInfoList, AtomicInteger imageIndex, int i, int i2) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(span, "span");
        Intrinsics.checkNotNullParameter(imageViewList, "imageViewList");
        Intrinsics.checkNotNullParameter(imageInfoList, "imageInfoList");
        Intrinsics.checkNotNullParameter(imageIndex, "imageIndex");
        this.imageView = imageView;
        this.LIZ = textView;
        this.span = span;
        this.imageViewList = imageViewList;
        this.imageInfoList = imageInfoList;
        this.LIZIZ = imageIndex;
        this.targetWidth = i;
        this.targetHeight = i2;
    }
}
