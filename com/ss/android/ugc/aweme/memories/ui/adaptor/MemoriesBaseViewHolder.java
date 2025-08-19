package com.ss.android.ugc.aweme.memories.ui.adaptor;

import X.C1425705bI;
import X.C2226908hE;
import X.C2227308hI;
import android.graphics.Bitmap;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.memories.utils.MemoUtils;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MementoExtKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class MemoriesBaseViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final ImageDecodeOptions b;

    public SmartImageView getCoverView() {
        return null;
    }

    public void i2(MemoriesAdapter memoriesAdapter, Memento memento, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(memento, "memento");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
    }

    public abstract void j2(MemoriesAdapter memoriesAdapter, Memento memento, int i);

    public void k2() {
    }

    public void l2() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesBaseViewHolder(View itemViw) {
        super(itemViw);
        Intrinsics.checkNotNullParameter(itemViw, "itemViw");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 343));
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
        imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        this.b = imageDecodeOptionsBuilderNewBuilder.build();
    }

    public final void m2(C2226908hE c2226908hE) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
        lightenImageRequestBuilderLoad.into(getCoverView());
        int iIntValue = ((Number) ((Pair) this.a.getValue()).getFirst()).intValue();
        int iIntValue2 = ((Number) ((Pair) this.a.getValue()).getSecond()).intValue();
        lightenImageRequestBuilderLoad.LJIILIIL = iIntValue;
        lightenImageRequestBuilderLoad.LJIILJJIL = iIntValue2;
        lightenImageRequestBuilderLoad.resize(((Number) ((Pair) this.a.getValue()).getFirst()).intValue(), ((Number) ((Pair) this.a.getValue()).getSecond()).intValue());
        lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f082896;
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.LJJJ = true;
        lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
        lightenImageRequestBuilderLoad.LJJJJI = "tools_fresco_disk_cache";
        lightenImageRequestBuilderLoad.display();
    }

    public void h2(Memento item) {
        Pair<Integer, Integer> thumbnailSize;
        Pair<Integer, Integer> thumbnailSize2;
        Video video;
        UrlModel cover;
        UrlModel cover2;
        UrlModel cover3;
        UrlModel cover4;
        C2226908hE c2226908hE;
        Intrinsics.checkNotNullParameter(item, "item");
        if (MementoExtKt.isAweme(item)) {
            if (item.getImageUrlStruct() != null) {
                ImageUrlStruct imageUrlStruct = item.getImageUrlStruct();
                if (imageUrlStruct == null) {
                    c2226908hE = new C2226908hE("", CollectionsKt__CollectionsKt.emptyList());
                } else {
                    c2226908hE = new C2226908hE(imageUrlStruct.uri, imageUrlStruct.urlList);
                }
                m2(c2226908hE);
                return;
            }
            Aweme playerAweme = item.getPlayerAweme();
            if (playerAweme == null || (video = playerAweme.getVideo()) == null) {
                return;
            }
            if (video.getResetCover() != null) {
                if (C1425705bI.LIZ(video.getResetCover())) {
                    cover4 = video.getResetCover();
                } else {
                    cover4 = video.getCover();
                }
                m2(C2227308hI.LIZ(cover4));
                return;
            }
            if (playerAweme.isMeteor()) {
                if (C1425705bI.LIZ(video.blurCover)) {
                    cover3 = video.blurCover;
                } else {
                    cover3 = video.getCover();
                }
                m2(C2227308hI.LIZ(cover3));
                return;
            }
            if (C1425705bI.LIZ(video.getOptimizedCover())) {
                cover = video.getOptimizedCover();
            } else {
                cover = video.getCover();
            }
            if (C1425705bI.LIZ(cover)) {
                if (C1425705bI.LIZ(video.getOptimizedCover())) {
                    cover2 = video.getOptimizedCover();
                } else {
                    cover2 = video.getCover();
                }
                m2(C2227308hI.LIZ(cover2));
                return;
            }
            if (item.getUrlModel() != null) {
                UrlModel urlModel = item.getUrlModel();
                Intrinsics.checkNotNull(urlModel);
                m2(C2227308hI.LIZ(urlModel));
                return;
            } else {
                SmartImageView coverView = getCoverView();
                if (coverView == null) {
                    return;
                }
                coverView.setImageResource(R.drawable.__res_0x7f082896);
                return;
            }
        }
        Pair pair = (Pair) this.a.getValue();
        if (item.getThumbnailSize() != null && (((thumbnailSize = item.getThumbnailSize()) == null || thumbnailSize.getFirst().intValue() != 0) && ((thumbnailSize2 = item.getThumbnailSize()) == null || thumbnailSize2.getSecond().intValue() != 0))) {
            int iIntValue = ((Number) pair.getFirst()).intValue();
            Intrinsics.checkNotNull(item.getThumbnailSize());
            float fIntValue = iIntValue / r0.getFirst().intValue();
            Intrinsics.checkNotNull(item.getThumbnailSize());
            pair = new Pair(Integer.valueOf(iIntValue), Integer.valueOf((int) (fIntValue * r0.getSecond().intValue())));
        }
        Lazy lazy = MemoUtils.LIZ;
        MemoUtils.LIZIZ(getCoverView(), item.getThumbnail(), MementoExtKt.isVideo(item), pair, this.b);
    }
}
