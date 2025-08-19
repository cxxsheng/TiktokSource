package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1349370l6q;
import X.C1670090tS8;
import X.C19452010wl;
import X.C8244033v;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.experiment.FeedMusicAndRightButtonHideAB;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.cocreate.FeedCocreateStatusTitleModule;
import com.ss.android.ugc.aweme.feed.cocreate.FeedCocreatorsGroupModule;
import com.ss.android.ugc.aweme.feed.ecom.EcomTagGroupModule;
import com.ss.android.ugc.aweme.feed.ecom.store.EcomStoreModule;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionGroupModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.PositionInViewHolder;
import com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedPoiDouTagRootModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedPoiInfoRootModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.pineapple.FeedRedPacketModule;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class FeedLeftModule extends QUIModule {
    public final int a = 2;
    public final View b;
    public final BaseFeedPageParams c;
    public final FeedRootModuleConfig d;
    public final int e;
    public final String f;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedLeftModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        QUIModule orderVideoPurchaseModule;
        int i;
        ArrayList arrayList = new ArrayList();
        int i2 = this.a;
        if (i2 == 1 || i2 == 2) {
            FeedRootModuleConfig feedRootModuleConfig = this.d;
            if (feedRootModuleConfig.LJJI && !feedRootModuleConfig.LIZIZ()) {
                arrayList.add(new FeedDescRootModule(this.d, R.id._4lb_res_0x7f0ac672));
            }
            if (this.d.LJJIIJ) {
                arrayList.add(new FeedCocreatorsGroupModule());
                arrayList.add(new FeedCocreateStatusTitleModule(R.id.d1t));
            }
            arrayList.add(new EcomStoreModule());
            if (this.d.LJJIFFI) {
                arrayList.add(new FeedTitleModule(R.id.mb8));
            }
            if (this.d.LJ() && !((Boolean) FeedMusicAndRightButtonHideAB.LIZJ.getValue()).booleanValue()) {
                FeedRootModuleConfig feedRootModuleConfig2 = this.d;
                FeedParam feedParamLJ = this.c.LJ();
                feedRootModuleConfig2.getClass();
                if (!FeedRootModuleConfig.LJII(feedParamLJ)) {
                    arrayList.add(new FeedMusicTitleModule());
                }
            }
            FeedRootModuleConfig feedRootModuleConfig3 = this.d;
            if (Intrinsics.areEqual(feedRootModuleConfig3.LJIILLIIL, "from_search") || Intrinsics.areEqual(feedRootModuleConfig3.LJIILLIIL, "from_search_mix")) {
                arrayList.add(new FeedVideoJumpModule());
            }
            if (this.d.LJI()) {
                arrayList.add(new FeedVideoAbstractRealModule());
                arrayList.add(new FeedVideoAbstractSectionRealModule());
            }
        }
        arrayList.add(new FeedGeneralParentModule(PositionInViewHolder.LEFT_TOP, this.a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.ihv), this.c, this.d));
        arrayList.add(new FeedGeneralParentModule(PositionInViewHolder.LEFT_BOTTOM, this.a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.ihs), this.c, this.d));
        arrayList.add(new FeedGeneralParentModule(PositionInViewHolder.LEFT_BELOW_DESC, this.a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.if1), this.c, this.d));
        int i3 = this.a;
        if (i3 == 1 || i3 == 3) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.hs_);
            if (viewStub != null) {
                arrayList.add(EnterpriseServiceImpl.LJJJJLL().LJJJJJL(viewStub));
            }
            if (this.d.LIZLLL()) {
                FeedRootModuleConfig feedRootModuleConfig4 = this.d;
                FeedParam feedParamLJ2 = this.c.LJ();
                feedRootModuleConfig4.getClass();
                if (!FeedRootModuleConfig.LJII(feedParamLJ2)) {
                    arrayList.add(C1349370l6q.LIZLLL().LIZJ(R.id.ikv));
                }
            }
            FeedRootModuleConfig feedRootModuleConfig5 = this.d;
            if (!feedRootModuleConfig5.LJ && !feedRootModuleConfig5.LIZLLL && !feedRootModuleConfig5.LJFF && !feedRootModuleConfig5.LJIILIIL) {
                arrayList.add(FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIJ());
            }
            if (this.d.LIZJ()) {
                arrayList.add(MomentService.INSTANCE.LJJIIZ());
            }
            if (this.d.LIZJ()) {
                arrayList.add(MomentService.INSTANCE.LJIL());
            }
            FeedRootModuleConfig feedRootModuleConfig6 = this.d;
            if (!feedRootModuleConfig6.LJ && !feedRootModuleConfig6.LIZLLL && !feedRootModuleConfig6.LJFF && !feedRootModuleConfig6.LJIILIIL && !feedRootModuleConfig6.LJJIIZI) {
                FeedParam feedParamLJ3 = this.c.LJ();
                int i4 = this.e;
                String str = this.f;
                FeedRootModuleConfig feedRootModuleConfig7 = this.d;
                arrayList.add(new FeedBottomActionGroupModule(feedParamLJ3, i4, str, feedRootModuleConfig7.LJIILLIIL, feedRootModuleConfig7.LIZJ, R.id.b37, false));
            }
            if (this.d.LJFF()) {
                arrayList.add(new FeedTagRootModule(this.f, R.id._4jn_res_0x7f0ac62e));
            }
            arrayList.add(new EcomTagGroupModule());
            FeedRootModuleConfig feedRootModuleConfig8 = this.d;
            feedRootModuleConfig8.getClass();
            if ((NunkiOptAB.LIZ() || !BizDegradeStrategy.LIZ("enable_feed_anchor_degrade")) && !feedRootModuleConfig8.LIZLLL && !feedRootModuleConfig8.LJIILIIL) {
                arrayList.add(NunkiKt.LJ(new FeedPoiDouTagRootModule(), "FeedPoiDouTagRootModule"));
            }
            FeedRootModuleConfig feedRootModuleConfig9 = this.d;
            feedRootModuleConfig9.getClass();
            if ((NunkiOptAB.LIZ() || !BizDegradeStrategy.LIZ("enable_feed_anchor_degrade")) && !feedRootModuleConfig9.LIZLLL && !feedRootModuleConfig9.LJIILIIL) {
                arrayList.add(NunkiKt.LJ(new FeedPoiInfoRootModule(), "FeedPoiInfoRootModule"));
            }
            this.d.getClass();
            ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
            if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null) {
                orderVideoPurchaseModule = iCommerceServiceCreateICommerceServicebyMonsterPlugin.getOrderVideoPurchaseModule(R.id.gzd);
            } else {
                orderVideoPurchaseModule = null;
            }
            arrayList.add(orderVideoPurchaseModule);
        }
        if (!C8244033v.LIZ()) {
            if (this.d.LIZJ) {
                i = R.id.ijw;
            } else {
                i = R.id.ijx;
            }
            FeedRedPacketModule feedRedPacketModuleLJ = RelationService.INSTANCE.feedService().LJ(i);
            if (feedRedPacketModuleLJ != null) {
                arrayList.add(feedRedPacketModuleLJ);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        C1670090tS8.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u6z));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel != null && qModel.getClass() == VideoItemParams.class && C19452010wl.LIZIZ.LJFF().LJ(((VideoItemParams) qModel).getAweme())) {
            return 8;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        return this.b;
    }

    public FeedLeftModule(int i, View view, BaseFeedPageParams baseFeedPageParams, FeedRootModuleConfig feedRootModuleConfig, String str) {
        this.b = view;
        this.c = baseFeedPageParams;
        this.d = feedRootModuleConfig;
        this.e = i;
        this.f = str;
    }
}
