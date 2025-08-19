package com.ss.android.ugc.aweme.payment.qmodule.ads;

import X.C792102wO;
import X.C792202wP;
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
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedPlayletIAABtnFactory implements IFeedBottomBtnFactory {
    public static volatile FeedPlayletIAABtnFactory LIZJ;
    public final C792202wP LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.02wP
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "playlet_iaa";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
        }
    };

    public static FeedPlayletIAABtnFactory LIZ() {
        if (LIZJ == null) {
            synchronized (FeedPlayletIAABtnFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new FeedPlayletIAABtnFactory();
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
        return new IFeedBottomBtnBizModule() { // from class: X.0u1D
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
            public final View createView(Context context, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                FrameLayout frameLayout = new FrameLayout(context);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout.getContext()), R.layout.__res_0x7f0d07cc, frameLayout, true);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
                String previousPage;
                List<EntertainmentButtonInfo> list;
                FeedParam feedParamP;
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
                if (interfaceC1659530tB6 == null || (feedParamP = interfaceC1659530tB6.getFeedParamP()) == null || (previousPage = feedParamP.getPreviousPage()) == null) {
                    previousPage = "";
                }
                boolean zAreEqual = Intrinsics.areEqual(previousPage, "gold_page");
                EntertainmentUIConfig entertainmentUIConfig = videoItemParams.getAweme().entertainmentUiConfig;
                if (entertainmentUIConfig != null) {
                    list = entertainmentUIConfig.flowBottomButtons;
                } else {
                    list = null;
                }
                if (list == null || list.isEmpty() || C1692470u2E.LJII(videoItemParams.getAweme()) || PaymentStatusUtils.INSTANCE.isAwemeChargeContent(videoItemParams.getAweme())) {
                    return false;
                }
                IBottomActionDelegate.LIZ.getClass();
                IBottomActionDelegate.IBottomActionDelegateType iBottomActionDelegateTypeLIZ = C1691830u1C.LIZ(videoItemParams);
                if (iBottomActionDelegateTypeLIZ == IBottomActionDelegate.IBottomActionDelegateType.NONE) {
                    return false;
                }
                if (!zAreEqual || iBottomActionDelegateTypeLIZ == IBottomActionDelegate.IBottomActionDelegateType.IAA) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return CollectionsKt__CollectionsJVMKt.listOf("playlet_iaa");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        boolean z;
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        C792102wO c792102wOLIZ = FeedEntertainmentBtnSetting.LIZ();
        if (c792102wOLIZ != null && !c792102wOLIZ.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }
}
