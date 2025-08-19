package com.ss.android.ugc.aweme.im.quickshare;

import X.C1D95;
import X.C1D9D;
import X.C792802wV;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.im.ab.ImFeedQuickShareNewFrameworkExp;
import com.ss.android.ugc.aweme.im.feedguide.mob.FeedImShareGuideStatistics;
import com.ss.android.ugc.aweme.im.quickshare.FeedGuideShareBtnBizPresenter;
import com.ss.android.ugc.aweme.im.quickshare.logic.FeedShareGuideBtnType12Logic;
import com.ss.android.ugc.aweme.im.quickshare.logic.FeedShareGuideBtnType7Logic;
import com.ss.android.ugc.aweme.im.quickshare.logic.ForceFeedGuideShareLogic;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedShareGuideFactory implements IFeedBottomBtnFactory {
    public static volatile FeedShareGuideFactory LIZLLL;
    public List<? extends C1D9D> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public final C792802wV LIZJ = new IFeedBottomBtnProtocol() { // from class: X.02wV
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "im_share_to_friend";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
        }
    };

    public static FeedShareGuideFactory LIZ() {
        if (LIZLLL == null) {
            synchronized (FeedShareGuideFactory.class) {
                if (LIZLLL == null) {
                    LIZLLL = new FeedShareGuideFactory();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnProtocol getProtocol() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnBizModule createModule() {
        final List<? extends C1D9D> list = this.LIZIZ;
        return new IFeedBottomBtnBizModule(list) { // from class: X.19gI
            public final List<C1D9D> LIZ;

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final List<String> LIZ(QModel qModel) {
                return null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(list, "logicComponents");
                this.LIZ = list;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final IFeedBottomBtnPresenter createPresenter(IFeedBottomBtnAbility ability) {
                Intrinsics.checkNotNullParameter(ability, "ability");
                return new FeedGuideShareBtnBizPresenter(ability, this.LIZ);
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final View createView(Context context, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d17f0, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
                Aweme aweme;
                String aid;
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
                boolean zLIZIZ = BottomActionReverseConfig.LIZIZ(videoItemParams.getAweme(), 17, videoItemParams.getEventType(), "friend_fast_share");
                if (zLIZIZ) {
                    Object obj = FeedImShareGuideStatistics.LIZ;
                    Aweme aweme2 = videoItemParams.getAweme();
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    FeedImShareGuideStatistics.LIZ("hit_reverse", aid, null, null, null, C21643119gI.class.getSimpleName(), 24);
                }
                if (!(!zLIZIZ) || (aweme = videoItemParams.getAweme()) == null || C193E.LIZIZ(aweme) || CoCreatorUtils.LJI(aweme) != -1) {
                    return false;
                }
                for (Object obj2 : this.LIZ) {
                    if (((C1D9D) obj2).shouldShow(videoItemParams)) {
                        if (obj2 != null) {
                            return true;
                        }
                        return false;
                    }
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return CollectionsKt__CollectionsJVMKt.listOf("im_share_to_friend");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        if (((Number) ImFeedQuickShareNewFrameworkExp.LIZ.getValue()).intValue() != 1) {
            return false;
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C1D95[]{new FeedShareGuideBtnType12Logic(), new FeedShareGuideBtnType7Logic(), new ForceFeedGuideShareLogic()});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((C1D95) obj).shouldCreateModule(feedParams)) {
                arrayList.add(obj);
            }
        }
        this.LIZIZ = arrayList;
        return !arrayList.isEmpty();
    }
}
