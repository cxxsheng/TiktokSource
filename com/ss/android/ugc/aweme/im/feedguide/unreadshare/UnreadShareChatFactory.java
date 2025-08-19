package com.ss.android.ugc.aweme.im.feedguide.unreadshare;

import X.C1079410e5Q;
import X.C796602x7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UnreadShareChatFactory implements IFeedBottomBtnFactory {
    public static volatile UnreadShareChatFactory LIZJ;
    public final C796602x7 LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.02x7
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "unread_video_im";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
        }
    };

    public static UnreadShareChatFactory LIZ() {
        if (LIZJ == null) {
            synchronized (UnreadShareChatFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new UnreadShareChatFactory();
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
    public final List<String> createQIMustId() {
        return CollectionsKt__CollectionsJVMKt.listOf("unread_video_im");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnBizModule createModule() {
        C1079410e5Q c1079410e5QLJIILL = IMProxy.get().getFeedService().LJIILL();
        if (!(c1079410e5QLJIILL instanceof IFeedBottomBtnBizModule) || c1079410e5QLJIILL == null) {
            return new IFeedBottomBtnBizModule() { // from class: X.0Vlv
                @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
                public final List<String> LIZ(QModel qModel) {
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
                public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
                    Intrinsics.checkNotNullParameter(btnName, "btnName");
                    Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
                public final IFeedBottomBtnPresenter createPresenter(IFeedBottomBtnAbility ability) {
                    Intrinsics.checkNotNullParameter(ability, "ability");
                    return new IFeedBottomBtnPresenter() { // from class: X.0Vlw
                        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
                        public final void bind(QModel qModel, View view, QUIManager qUIManager) {
                            Intrinsics.checkNotNullParameter(view, "view");
                        }

                        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
                        public final boolean hasBind() {
                            return true;
                        }

                        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
                        public final void unbind() {
                        }

                        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
                        public final Map<String, String> provideShowTrackParams() {
                            return IFeedBottomBtnPresenter.DefaultImpls.provideShowTrackParams(this);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
                        public final void N(String btnName) {
                            Intrinsics.checkNotNullParameter(btnName, "btnName");
                        }
                    };
                }

                @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
                public final View createView(Context context, ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    return new View(context);
                }
            };
        }
        return c1079410e5QLJIILL;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        return ArraysKt___ArraysKt.contains((String[]) IMFeedBottomBtnMigrateExp.LIZIZ.getValue(), "unread_video_im");
    }
}
