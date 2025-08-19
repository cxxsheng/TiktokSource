package com.ss.android.ugc.aweme.commercialize.button;

import X.C789502vy;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.TriggerStrategy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LiveVideoSoftAdBtnFactory implements IFeedBottomBtnFactory {
    public static volatile LiveVideoSoftAdBtnFactory LIZJ;
    public final C789502vy LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.02vy
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "ad_basic_button";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
        }
    };

    public static LiveVideoSoftAdBtnFactory LIZ() {
        if (LIZJ == null) {
            synchronized (LiveVideoSoftAdBtnFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new LiveVideoSoftAdBtnFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return null;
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
        return new IFeedBottomBtnBizModule() { // from class: X.0Vlt
            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final List<String> LIZ(QModel qModel) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final IFeedBottomBtnPresenter createPresenter(final IFeedBottomBtnAbility ability) {
                Intrinsics.checkNotNullParameter(ability, "ability");
                return new FeedBottomBtnTemplatePresenter(ability) { // from class: X.0aR4
                    public final IAdLogService A;

                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
                    public final void LJJJLIIL(boolean z) {
                        if (z) {
                            LJJJZ(TriggerStrategy.DIRECT_SHOW);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ability);
                        Intrinsics.checkNotNullParameter(ability, "ability");
                        this.A = AdLogService.LJI();
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
                    public final void N(String btnName) {
                        AwemeRawAd awemeRawAdLIZIZ;
                        Intrinsics.checkNotNullParameter(btnName, "btnName");
                        IAdLogService iAdLogService = this.A;
                        Aweme awemeLJJIJLIJ = LJJIJLIJ();
                        if (awemeLJJIJLIJ != null) {
                            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ);
                        } else {
                            awemeRawAdLIZIZ = null;
                        }
                        iAdLogService.onAdEventWithRefer("draw_ad", "othershow", awemeRawAdLIZIZ, "liveroom_button").LJIIIZ();
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
                    public final void LJJJJLI(View view, C20273214Ed config) {
                        AwemeRawAd awemeRawAdLIZIZ;
                        IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLJIILIIL;
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(config, "config");
                        Aweme awemeLJJIJLIJ = LJJIJLIJ();
                        if (awemeLJJIJLIJ != null) {
                            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ);
                        } else {
                            awemeRawAdLIZIZ = null;
                        }
                        this.A.onAdEventWithRefer("draw_ad", "otherclick", awemeRawAdLIZIZ, "liveroom_button").LJIIIZ();
                        this.A.onAdEventWithRefer("draw_ad", "realtime_click", awemeRawAdLIZIZ, "liveroom_button").LJIIIZ();
                        String str = config.LIZ.schema;
                        if (StringUtilKt.isNotNullOrEmpty(str) && (iAdRouterTaskFactoryServiceLJIILIIL = AdRouterTaskFactoryServiceImpl.LJIILIIL()) != null) {
                            iAdRouterTaskFactoryServiceLJIILIIL.LIZLLL(getQContext().context(), LJJIJLIJ(), str, 83);
                        }
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final View createView(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new FeedBottomBtnTemplateView(context);
            }
        };
    }
}
