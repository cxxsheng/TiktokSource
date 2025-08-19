package com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter;

import X.C1348700l5l;
import X.C2379409Dx;
import android.view.View;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoPreviewConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;

/* loaded from: classes45.dex */
public final class PaidFormatPicturesPresenter extends C1348700l5l {
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 228));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 224));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 225));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS835S0100000_4(this, 226));
    public C2379409Dx y;

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS835S0100000_4(this, 227));
    }

    public final SmartImageView LJJJIL() {
        return (SmartImageView) this.v.getValue();
    }

    public final SmartImageView LJJJJ() {
        return (SmartImageView) this.u.getValue();
    }

    public final void LJJJJI() {
        int width;
        int height;
        SmartImageView smartImageViewLJJJJ;
        SmartImageView smartImageViewLJJJIL;
        LVideoPreviewConfig lVideoPreviewConfig;
        UrlModel urlModel;
        List<String> urlList;
        LVideoPreviewConfig lVideoPreviewConfig2;
        UrlModel urlModel2;
        List<String> urlList2;
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        if (iPadCommonServiceDelegate.isPad() && iPadCommonServiceDelegate.LIZIZ()) {
            SmartImageView smartImageViewLJJJJ2 = LJJJJ();
            if (smartImageViewLJJJJ2 != null) {
                smartImageViewLJJJJ2.setVisibility(8);
            }
            SmartImageView smartImageViewLJJJIL2 = LJJJIL();
            if (smartImageViewLJJJIL2 != null) {
                smartImageViewLJJJIL2.setVisibility(8);
            }
        } else {
            SmartImageView smartImageViewLJJJJ3 = LJJJJ();
            if (smartImageViewLJJJJ3 != null) {
                smartImageViewLJJJJ3.setVisibility(0);
            }
            SmartImageView smartImageViewLJJJIL3 = LJJJIL();
            if (smartImageViewLJJJIL3 != null) {
                smartImageViewLJJJIL3.setVisibility(0);
            }
            Video video = this.g.getAweme().getVideo();
            if (video != null) {
                width = video.getWidth();
            } else {
                width = 0;
            }
            Video video2 = this.g.getAweme().getVideo();
            if (video2 != null) {
                height = video2.getHeight();
            } else {
                height = 0;
            }
            if (VideoViewHolder.LJJLIIIIJ(this.g) > 0 && width > 0 && height > 0 && width / height < 1.7777778f) {
                if ((height * VideoViewHolder.LJJLIIIIJ(this.g)) / width > VideoViewHolder.LJJLIIIIJ(this.g)) {
                    SmartImageView smartImageViewLJJJIL4 = LJJJIL();
                    if (smartImageViewLJJJIL4 != null) {
                        smartImageViewLJJJIL4.setVisibility(4);
                    }
                } else {
                    SmartImageView smartImageViewLJJJIL5 = LJJJIL();
                    if (smartImageViewLJJJIL5 != null) {
                        smartImageViewLJJJIL5.setVisibility(0);
                    }
                }
            }
        }
        LVideoBriefStruct lVideoBriefStruct = this.g.getAweme().lvideoBrief;
        if ((lVideoBriefStruct == null || (lVideoPreviewConfig2 = lVideoBriefStruct.config) == null || (urlModel2 = lVideoPreviewConfig2.upCover) == null || (urlList2 = urlModel2.getUrlList()) == null || urlList2.isEmpty()) && (smartImageViewLJJJJ = LJJJJ()) != null) {
            smartImageViewLJJJJ.setVisibility(8);
        }
        LVideoBriefStruct lVideoBriefStruct2 = this.g.getAweme().lvideoBrief;
        if ((lVideoBriefStruct2 == null || (lVideoPreviewConfig = lVideoBriefStruct2.config) == null || (urlModel = lVideoPreviewConfig.downCover) == null || (urlList = urlModel.getUrlList()) == null || urlList.isEmpty()) && (smartImageViewLJJJIL = LJJJIL()) != null) {
            smartImageViewLJJJIL.setVisibility(8);
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS279S0300000_4(videoItemParams, this, view, 5));
    }
}
