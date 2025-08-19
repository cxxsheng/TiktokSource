package com.ss.android.ugc.aweme.payment.qmodule.lVideoAds;

import X.C792102wO;
import X.C792602wT;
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
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.FeedAds2BtnPaymentBottomActionPresenter;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.experiment.FeedEntertainmentBtnSetting;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedLVideoIAABtnFactory implements IFeedBottomBtnFactory {
    public static volatile FeedLVideoIAABtnFactory LIZJ;
    public final C792602wT LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.02wT
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "lvideo_iaa";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
        }
    };

    public static FeedLVideoIAABtnFactory LIZ() {
        if (LIZJ == null) {
            synchronized (FeedLVideoIAABtnFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new FeedLVideoIAABtnFactory();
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
        return new IFeedBottomBtnBizModule() { // from class: X.0u1H
            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final List<String> LIZ(QModel qModel) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final IFeedBottomBtnPresenter createPresenter(IFeedBottomBtnAbility ability) {
                Intrinsics.checkNotNullParameter(ability, "ability");
                return new FeedAds2BtnPaymentBottomActionPresenter(ability);
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                if (videoItemParams.getAweme() == null || PaymentStatusUtils.INSTANCE.isAwemeChargeContent(videoItemParams.getAweme())) {
                    return false;
                }
                IBottomActionDelegate.LIZ.getClass();
                if (C1691830u1C.LIZ(videoItemParams) == IBottomActionDelegate.IBottomActionDelegateType.NONE && !C1693090u3E.LJIILL(videoItemParams.getAweme())) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final View createView(Context context, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                FrameLayout frameLayout = new FrameLayout(context);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout.getContext()), R.layout.__res_0x7f0d0949, frameLayout, true);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return CollectionsKt__CollectionsJVMKt.listOf("lvideo_iaa");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        boolean z;
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        C792102wO c792102wOLIZ = FeedEntertainmentBtnSetting.LIZ();
        if (c792102wOLIZ != null && !c792102wOLIZ.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }
}
