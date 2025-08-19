package com.ss.android.ugc.aweme.search.ai.entrance.feedpause;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory;
import com.ss.android.ugc.aweme.search.ai.ab.SearchAiFeedPauseExperiment;
import com.ss.ugc.aweme.PauseModalInfo;
import com.ss.ugc.aweme.PauseSearchStruct;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class FeedPauseModeSearchAiModuleFactory implements IFeedPauseModeBizModuleFactory {
    public static FeedPauseModeSearchAiModuleFactory LJJIIJ() {
        return new FeedPauseModeSearchAiModuleFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory
    public final IFeedPauseModeBizModule createModule() {
        return new IFeedPauseModeBizModule() { // from class: X.03bm
            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final InterfaceC904903Yu LIZLLL() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final IFeedPauseModeBizModule.ModuleName name() {
                return IFeedPauseModeBizModule.ModuleName.AI_SEARCH;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final IFeedPauseModeBizModule.PositionType position() {
                return IFeedPauseModeBizModule.PositionType.BOTTOM_TAB;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final C03XX LIZJ() {
                return new AbsFeedPauseModePresenter() { // from class: X.1FMW
                    public C1FMV LIZLLL;

                    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
                    public final void onShow() {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
                    public final void onUnBind() {
                        C1FMV c1fmv = this.LIZLLL;
                        if (c1fmv != null) {
                            c1fmv.LIZIZ();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
                    public final boolean LJIIL() {
                        C1FMV c1fmv = this.LIZLLL;
                        if (c1fmv != null) {
                            return c1fmv.getViewModel().a;
                        }
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
                    public final void LIZIZ(String str) {
                        C1FMV c1fmv = this.LIZLLL;
                        if (c1fmv != null) {
                            c1fmv.getViewModel().a = false;
                            c1fmv.getViewModel().Zk1();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
                    public final void LIZLLL(View view, VideoItemParams params) {
                        C1FMV c1fmv;
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(params, "params");
                        super.LIZLLL(view, params);
                        if (view instanceof C1FMV) {
                            c1fmv = (C1FMV) view;
                            if (c1fmv != null) {
                                c1fmv.LIZ(params);
                            }
                        } else {
                            c1fmv = null;
                        }
                        this.LIZLLL = c1fmv;
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final boolean LIZIZ(VideoItemParams params) {
                PauseSearchStruct pauseSearchStruct;
                Intrinsics.checkNotNullParameter(params, "params");
                PauseModalInfo pauseModalInfo = params.getAweme().pauseModalInfo;
                if (pauseModalInfo != null && (pauseSearchStruct = pauseModalInfo.pauseSearchInfo) != null && pauseSearchStruct.showAisearchEntrance == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final View createView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                C1FMV c1fmv = new C1FMV(context);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
                marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1fmv, marginLayoutParams);
                return c1fmv;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory
    public final boolean LJJII(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Lazy lazy = SearchAiFeedPauseExperiment.LIZ;
        return ((Boolean) SearchAiFeedPauseExperiment.LIZ.getValue()).booleanValue();
    }
}
