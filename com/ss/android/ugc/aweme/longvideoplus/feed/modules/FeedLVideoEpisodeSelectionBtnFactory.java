package com.ss.android.ugc.aweme.longvideoplus.feed.modules;

import X.C792002wN;
import X.C792102wO;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderLeftAdapterExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedEpisodeActionPresenter;
import com.ss.android.ugc.aweme.payment.experiment.FeedEntertainmentBtnSetting;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedLVideoEpisodeSelectionBtnFactory implements IFeedBottomBtnFactory {
    public static volatile FeedLVideoEpisodeSelectionBtnFactory LIZJ;
    public final C792002wN LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.02wN
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "lvideo_selection";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
        }
    };

    public static FeedLVideoEpisodeSelectionBtnFactory LIZ() {
        if (LIZJ == null) {
            synchronized (FeedLVideoEpisodeSelectionBtnFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new FeedLVideoEpisodeSelectionBtnFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnProtocol getProtocol() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnBizModule createModule() {
        return new IFeedBottomBtnBizModule() { // from class: X.0tzx
            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final List<String> LIZ(QModel qModel) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final IFeedBottomBtnPresenter createPresenter(IFeedBottomBtnAbility ability) {
                Intrinsics.checkNotNullParameter(ability, "ability");
                return new FeedEpisodeActionPresenter(ability);
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final View createView(Context context, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                FrameLayout frameLayout = new FrameLayout(context);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout.getContext()), R.layout.__res_0x7f0d22d8, frameLayout, true);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                if (JxVideoHolderLeftAdapterExp.LIZ(8, videoItemParams.getEventType(), C1671410tUG.LIZIZ(videoItemParams), videoItemParams.LJJ().getGdLabel())) {
                    return false;
                }
                ILongVideoPlusService.LIZ.getClass();
                if (!ILongVideoPlusService.Companion.LIZ().LIZLLL(videoItemParams.getAweme())) {
                    return false;
                }
                if (C1693090u3E.LJIILL(videoItemParams.getAweme()) && !C1697760uAl.LIZIZ.LJIIL(videoItemParams.getAweme())) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return CollectionsKt__CollectionsJVMKt.listOf("lvideo_selection");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        boolean z;
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        C792102wO c792102wOLIZ = FeedEntertainmentBtnSetting.LIZ();
        if (c792102wOLIZ != null && !c792102wOLIZ.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }
}
