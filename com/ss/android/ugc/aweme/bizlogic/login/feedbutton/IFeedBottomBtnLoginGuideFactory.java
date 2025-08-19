package com.ss.android.ugc.aweme.bizlogic.login.feedbutton;

import X.C789402vx;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.bizlogic.login.feedbutton.LoginGuideButtonPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class IFeedBottomBtnLoginGuideFactory implements IFeedBottomBtnFactory {
    public static volatile IFeedBottomBtnLoginGuideFactory LIZJ;
    public final C789402vx LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.02vx
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "log_in_guidance";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
        }
    };

    public static IFeedBottomBtnLoginGuideFactory LIZ() {
        if (LIZJ == null) {
            synchronized (IFeedBottomBtnLoginGuideFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new IFeedBottomBtnLoginGuideFactory();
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
        return new IFeedBottomBtnBizModule() { // from class: X.0Vlr
            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final List<String> LIZ(QModel qModel) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final IFeedBottomBtnPresenter createPresenter(IFeedBottomBtnAbility ability) {
                Intrinsics.checkNotNullParameter(ability, "ability");
                return new LoginGuideButtonPresenter(ability);
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final View createView(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new FeedBottomBtnTemplateView(context);
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Set<String> set = C807860Vfp.LIZ;
                return C807860Vfp.LIZJ(videoItemParams.getAweme(), videoItemParams.getEventType(), false, true);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return CollectionsKt__CollectionsJVMKt.listOf("log_in_guidance");
    }
}
