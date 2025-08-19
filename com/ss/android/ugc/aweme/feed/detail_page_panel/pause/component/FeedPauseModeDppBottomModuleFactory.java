package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.component;

import android.content.Context;
import android.view.View;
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

/* loaded from: classes14.dex */
public final class FeedPauseModeDppBottomModuleFactory implements IFeedPauseModeBizModuleFactory {
    public static FeedPauseModeDppBottomModuleFactory LJJIIJ() {
        return new FeedPauseModeDppBottomModuleFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory
    public final IFeedPauseModeBizModule createModule() {
        return new IFeedPauseModeBizModule() { // from class: X.0Xdd
            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final IFeedPauseModeBizModule.ModuleName name() {
                return IFeedPauseModeBizModule.ModuleName.C2_RELATED_BOTTOM_TAB;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final IFeedPauseModeBizModule.PositionType position() {
                return IFeedPauseModeBizModule.PositionType.BOTTOM_TAB;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final C03XX LIZJ() {
                return new AbsFeedPauseModePresenter() { // from class: X.0Xdg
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
                return new InterfaceC904903Yu() { // from class: X.0Xda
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
                Intrinsics.checkNotNullParameter(params, "params");
                return C857380XdV.LIZ(params.getAweme(), params.LJJ().getEventType());
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final View createView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new DPPPauseModeWordsLayout(context, IFeedPauseModeBizModule.ModuleName.C2_RELATED_BOTTOM_TAB.getValue(), false, 28);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory
    public final boolean LJJII(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        DppPauseModeConfig dppPauseModeConfig = DppPauseBottomWordExp.LIZ;
        if (DppPauseBottomWordExp.LJFF(feedParam.getEventType()) && DppPauseBottomWordExp.LIZJ() == 1) {
            return true;
        }
        return false;
    }
}
