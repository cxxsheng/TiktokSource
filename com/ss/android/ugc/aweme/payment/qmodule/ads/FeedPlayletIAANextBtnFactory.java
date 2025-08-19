package com.ss.android.ugc.aweme.payment.qmodule.ads;

import X.C792102wO;
import X.C792302wQ;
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
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.FeedAds2BtnPaymentBottomActionPresenter;
import com.ss.android.ugc.aweme.payment.experiment.FeedEntertainmentBtnSetting;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedPlayletIAANextBtnFactory implements IFeedBottomBtnFactory {
    public static volatile FeedPlayletIAANextBtnFactory LIZJ;
    public final C792302wQ LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.02wQ
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "playlet_iaa_next";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
        }
    };

    public static FeedPlayletIAANextBtnFactory LIZ() {
        if (LIZJ == null) {
            synchronized (FeedPlayletIAANextBtnFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new FeedPlayletIAANextBtnFactory();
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
        return new IFeedBottomBtnBizModule() { // from class: X.0u1F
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

            /* JADX WARN: Removed duplicated region for block: B:61:0x00cb A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:62:0x00cc A[RETURN] */
            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r6, java.lang.String r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "btnName"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "videoItemParams"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    X.0tB6 r0 = r6.mFeedContext
                    java.lang.String r3 = ""
                    if (r0 == 0) goto L1c
                    com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.getFeedParamP()
                    if (r0 == 0) goto L1c
                    java.lang.String r1 = r0.getPreviousPage()
                    if (r1 != 0) goto L1d
                L1c:
                    r1 = r3
                L1d:
                    java.lang.String r0 = "gold_page"
                    boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    X.0tB6 r0 = r6.mFeedContext
                    if (r0 == 0) goto L34
                    com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.getFeedParamP()
                    if (r0 == 0) goto L34
                    java.lang.String r0 = r0.getEventType()
                    if (r0 == 0) goto L34
                    r3 = r0
                L34:
                    java.lang.String r0 = "others_homepage"
                    boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                    java.lang.String r0 = "playlet"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                    r4 = 0
                    if (r2 == 0) goto L44
                    return r4
                L44:
                    if (r1 != 0) goto L49
                    if (r0 != 0) goto L49
                    return r4
                L49:
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
                    boolean r0 = X.C1692470u2E.LJII(r0)
                    if (r0 == 0) goto L54
                    return r4
                L54:
                    com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils r1 = com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils.INSTANCE
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
                    boolean r0 = r1.isAwemeChargeContent(r0)
                    if (r0 == 0) goto L61
                    return r4
                L61:
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
                    boolean r0 = r0.isSeriesAweme()
                    if (r0 == 0) goto L76
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
                    boolean r0 = X.C1697640uAZ.LIZ(r0)
                    if (r0 != 0) goto L76
                    return r4
                L76:
                    X.0tB6 r3 = r6.mFeedContext
                    boolean r0 = r3 instanceof com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
                    if (r0 == 0) goto Lae
                    com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r3 = (com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel) r3
                    if (r3 == 0) goto Laf
                    X.140i r0 = r3.getAdapter()
                    if (r0 == 0) goto Laf
                    java.util.List r1 = r0.getItems()
                    if (r1 == 0) goto Laf
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
                    int r0 = r1.indexOf(r0)
                L94:
                    r2 = 1
                    if (r0 < 0) goto Lbe
                    if (r3 == 0) goto Lbe
                    X.140i r1 = r3.getAdapter()
                    if (r1 == 0) goto Lbe
                    int r0 = r0 + 1
                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = r1.getItem(r0)
                    if (r1 == 0) goto Lbe
                    boolean r0 = r1.isSeriesAweme()
                    if (r0 != 0) goto Lb1
                    return r4
                Lae:
                    r3 = 0
                Laf:
                    r0 = -1
                    goto L94
                Lb1:
                    boolean r0 = X.C1692470u2E.LJ(r1)
                    if (r0 == 0) goto Lbd
                    boolean r0 = X.C1693090u3E.LJFF(r1)
                    if (r0 == 0) goto Lbe
                Lbd:
                    return r4
                Lbe:
                    X.0u1C r0 = com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate.LIZ
                    r0.getClass()
                    com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate$IBottomActionDelegateType r1 = X.C1691830u1C.LIZ(r6)
                    com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate$IBottomActionDelegateType r0 = com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate.IBottomActionDelegateType.NONE
                    if (r1 == r0) goto Lcc
                    return r2
                Lcc:
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1691860u1F.LIZIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, java.lang.String):boolean");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return CollectionsKt__CollectionsJVMKt.listOf("playlet_iaa_next");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        boolean z;
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        C792102wO c792102wOLIZ = FeedEntertainmentBtnSetting.LIZ();
        if (c792102wOLIZ != null && !c792102wOLIZ.LJ()) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }
}
