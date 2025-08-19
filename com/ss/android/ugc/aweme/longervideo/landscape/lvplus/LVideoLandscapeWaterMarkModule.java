package com.ss.android.ugc.aweme.longervideo.landscape.lvplus;

import X.C1501905na;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.WaterMarkInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LVideoLandscapeWaterMarkModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LVideoLandscapeWaterMarkModule";
    }

    public LVideoLandscapeWaterMarkModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new LandscapeSimplePresenter(fragment) { // from class: X.08sr
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter
            public final void LLJZ(LandscapeFeedItem model) {
                LVideoBriefStruct lVideoBriefStruct;
                EpisodeInfoStructNew episodeInfoStructNew;
                Aweme aweme;
                LVideoBriefStruct lVideoBriefStruct2;
                EpisodeInfoStructNew episodeInfoStructNew2;
                WaterMarkInfo waterMarkInfo;
                LVideoBriefStruct lVideoBriefStruct3;
                EpisodeInfoStructNew episodeInfoStructNew3;
                WaterMarkInfo waterMarkInfo2;
                LVideoBriefStruct lVideoBriefStruct4;
                EpisodeInfoStructNew episodeInfoStructNew4;
                WaterMarkInfo waterMarkInfo3;
                LVideoBriefStruct lVideoBriefStruct5;
                EpisodeInfoStructNew episodeInfoStructNew5;
                WaterMarkInfo waterMarkInfo4;
                Intrinsics.checkNotNullParameter(model, "model");
                View view = getView();
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
                SmartImageView smartImageView = (SmartImageView) view;
                UrlModel urlModel = null;
                Aweme aweme2 = model.getAweme();
                if (aweme2 != null && (lVideoBriefStruct = aweme2.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && episodeInfoStructNew.waterMark != null && (aweme = model.getAweme()) != null && (lVideoBriefStruct2 = aweme.lvideoBrief) != null && (episodeInfoStructNew2 = lVideoBriefStruct2.episodeInfo) != null && (waterMarkInfo = episodeInfoStructNew2.waterMark) != null && waterMarkInfo.icon != null) {
                    if (model.getAweme() != null) {
                        Aweme aweme3 = model.getAweme();
                        if (aweme3 != null && (lVideoBriefStruct5 = aweme3.lvideoBrief) != null && (episodeInfoStructNew5 = lVideoBriefStruct5.episodeInfo) != null && (waterMarkInfo4 = episodeInfoStructNew5.waterMark) != null) {
                            urlModel = waterMarkInfo4.icon;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                        FragmentActivity fragmentActivityActivity = getQContext().activity();
                        Aweme aweme4 = model.getAweme();
                        Intrinsics.checkNotNull(aweme4);
                        C2298008sh c2298008shLIZ = C2297808sf.LIZ(fragmentActivityActivity, aweme4);
                        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        Aweme aweme5 = model.getAweme();
                        if (aweme5 != null && (lVideoBriefStruct4 = aweme5.lvideoBrief) != null && (episodeInfoStructNew4 = lVideoBriefStruct4.episodeInfo) != null && (waterMarkInfo3 = episodeInfoStructNew4.waterMark) != null && waterMarkInfo3.position == 1) {
                            layoutParams2.gravity = 8388659;
                            layoutParams2.topMargin = (c2298008shLIZ.LIZIZ * 92) / 1080;
                            layoutParams2.leftMargin = ((c2298008shLIZ.LIZ * 100) / 1920) + C2297808sf.LIZJ(getQContext().activity());
                            layoutParams2.width = (c2298008shLIZ.LIZ * 230) / 1920;
                            layoutParams2.height = (c2298008shLIZ.LIZIZ * 48) / 1080;
                        } else {
                            Aweme aweme6 = model.getAweme();
                            if (aweme6 != null && (lVideoBriefStruct3 = aweme6.lvideoBrief) != null && (episodeInfoStructNew3 = lVideoBriefStruct3.episodeInfo) != null && (waterMarkInfo2 = episodeInfoStructNew3.waterMark) != null && waterMarkInfo2.position == 2) {
                                layoutParams2.gravity = 8388661;
                                layoutParams2.topMargin = (c2298008shLIZ.LIZIZ * 92) / 1080;
                                layoutParams2.rightMargin = ((c2298008shLIZ.LIZ * 100) / 1920) + C2297808sf.LIZJ(getQContext().activity());
                                layoutParams2.width = (c2298008shLIZ.LIZ * 230) / 1920;
                                layoutParams2.height = (c2298008shLIZ.LIZIZ * 48) / 1080;
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams2);
                        smartImageView.setVisibility(0);
                        return;
                    }
                    return;
                }
                smartImageView.setVisibility(8);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        if (landscapeFeedItem == null) {
            return 8;
        }
        ILongVideoPlusService.LIZ.getClass();
        if (!ILongVideoPlusService.Companion.LIZ().LJJ(landscapeFeedItem.getAweme()) || (aweme = landscapeFeedItem.getAweme()) == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) == null || episodeInfoStructNew.waterMark == null) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        SmartImageView smartImageView = new SmartImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(C1501905na.LIZ(82.0f), C1501905na.LIZ(26.0f)));
        return smartImageView;
    }
}
