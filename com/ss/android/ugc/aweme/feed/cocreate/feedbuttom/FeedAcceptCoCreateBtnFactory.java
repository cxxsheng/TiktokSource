package com.ss.android.ugc.aweme.feed.cocreate.feedbuttom;

import X.C790402w7;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView;
import com.ss.android.ugc.aweme.feed.cocreate.FeedAcceptCocreatePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAcceptCoCreateBtnFactory implements IFeedBottomBtnFactory {
    public static volatile FeedAcceptCoCreateBtnFactory LIZJ;
    public final C790402w7 LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.02w7
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "accept_cocreate";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
        }
    };

    public static FeedAcceptCoCreateBtnFactory LIZ() {
        if (LIZJ == null) {
            synchronized (FeedAcceptCoCreateBtnFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new FeedAcceptCoCreateBtnFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnProtocol getProtocol() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnBizModule createModule() {
        return new IFeedBottomBtnBizModule() { // from class: X.0Vx3
            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final List<String> LIZ(QModel qModel) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final IFeedBottomBtnPresenter createPresenter(IFeedBottomBtnAbility ability) {
                Intrinsics.checkNotNullParameter(ability, "ability");
                return new FeedAcceptCocreatePresenter(ability);
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final View createView(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new FeedBottomBtnTemplateView(context);
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
                CooperationInfoStruct cooperationInfoStruct;
                List<CoCreatorStruct> list;
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                String eventType = videoItemParams.getEventType();
                Aweme aweme = videoItemParams.getAweme();
                if (aweme == null) {
                    return false;
                }
                C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
                if (BottomActionReverseConfig.LIZIZ(aweme, 16, eventType, null) || !CoCreatorUtils.LJFF(aweme) || (cooperationInfoStruct = aweme.cooperationInfo) == null || (list = cooperationInfoStruct.coCreators) == null) {
                    return false;
                }
                for (CoCreatorStruct coCreatorStruct : list) {
                    if (TextUtils.equals(coCreatorStruct.uid, AccountProxyService.userService().getCurUserId()) && coCreatorStruct.inviteStatus == 0) {
                        return true;
                    }
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return CollectionsKt__CollectionsJVMKt.listOf("accept_cocreate");
    }
}
