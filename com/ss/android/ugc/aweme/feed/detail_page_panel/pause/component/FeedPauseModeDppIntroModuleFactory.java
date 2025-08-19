package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.component;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppPauseBottomWordExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppPauseModeConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DPPPauseModeWordsLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory;
import com.ss.ugc.aweme.PauseModalInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class FeedPauseModeDppIntroModuleFactory implements IFeedPauseModeBizModuleFactory {
    public static FeedPauseModeDppIntroModuleFactory LJJIIJ() {
        return new FeedPauseModeDppIntroModuleFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory
    public final IFeedPauseModeBizModule createModule() {
        return new IFeedPauseModeBizModule() { // from class: X.0Xdc
            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final IFeedPauseModeBizModule.ModuleName name() {
                return IFeedPauseModeBizModule.ModuleName.C2_RELATED_INTRO;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final IFeedPauseModeBizModule.PositionType position() {
                return IFeedPauseModeBizModule.PositionType.INTRO;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final C03XX LIZJ() {
                return new AbsFeedPauseModePresenter() { // from class: X.0Xdh
                    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
                    public final void LIZLLL(View view, VideoItemParams params) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(params, "params");
                        super.LIZLLL(view, params);
                        ((DPPPauseModeWordsLayout) view).LIZ(params);
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final InterfaceC904903Yu LIZLLL() {
                return new InterfaceC904903Yu() { // from class: X.0Xdb
                    @Override // X.InterfaceC904903Yu
                    public final void LIZ(VideoItemParams params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.InterfaceC904903Yu
                    public final Map<String, String> LIZIZ(VideoItemParams params) {
                        List<String> listEmptyList;
                        PauseModalInfo pauseModalInfo;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Aweme aweme = params.getAweme();
                        if (aweme == null || (pauseModalInfo = aweme.pauseModalInfo) == null || (listEmptyList = pauseModalInfo.relatedKeyPhrases) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        if (DppPauseBottomWordExp.LIZLLL() != 0 && !listEmptyList.isEmpty()) {
                            return MapsKt__MapsKt.mapOf(TuplesKt.to("pause_content_num", String.valueOf(listEmptyList.size())), TuplesKt.to("pause_content", CollectionsKt___CollectionsKt.joinToString$default(listEmptyList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)));
                        }
                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pause_content_num", "0"));
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final boolean LIZIZ(VideoItemParams params) {
                List<String> listEmptyList;
                int iIntValue;
                PauseModalInfo pauseModalInfo;
                Intrinsics.checkNotNullParameter(params, "params");
                Aweme aweme = params.getAweme();
                if (aweme == null || (pauseModalInfo = aweme.pauseModalInfo) == null || (listEmptyList = pauseModalInfo.relatedKeyPhrases) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                int size = listEmptyList.size();
                Integer enableShowWordsCount = DppPauseBottomWordExp.LJ().getEnableShowWordsCount();
                if (enableShowWordsCount != null) {
                    iIntValue = enableShowWordsCount.intValue();
                } else {
                    iIntValue = 0;
                }
                if (size < iIntValue) {
                    return false;
                }
                return C857380XdV.LIZ(params.getAweme(), params.LJJ().getEventType());
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final View createView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                DPPPauseModeWordsLayout dPPPauseModeWordsLayout = new DPPPauseModeWordsLayout(context, IFeedPauseModeBizModule.ModuleName.C2_RELATED_INTRO.getValue(), true, 24);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dPPPauseModeWordsLayout, new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 45, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                float f = 5;
                dPPPauseModeWordsLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return dPPPauseModeWordsLayout;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory
    public final boolean LJJII(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        DppPauseModeConfig dppPauseModeConfig = DppPauseBottomWordExp.LIZ;
        if (DppPauseBottomWordExp.LJFF(feedParam.getEventType()) && DppPauseBottomWordExp.LIZJ() == 2) {
            return true;
        }
        return false;
    }
}
