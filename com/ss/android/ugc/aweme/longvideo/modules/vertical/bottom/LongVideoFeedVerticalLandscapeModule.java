package com.ss.android.ugc.aweme.longvideo.modules.vertical.bottom;

import Y.ACListenerS3S0400000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongVideoFeedVerticalLandscapeModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongVideoFeedVerticalLandscapeModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 4;
    }

    public LongVideoFeedVerticalLandscapeModule() {
        super(R.id.p_i);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbsLVFeedPresenter() { // from class: X.086A
            @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
            public final void bind(VideoItemParams videoItemParams) {
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Aweme aweme = videoItemParams.getAweme();
                if (!videoItemParams.isFeedLongVideoCardInLandscape) {
                    View view = getQuery().view();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS3S0400000_4(view, this, aweme, videoItemParams, 12));
                    Intrinsics.checkNotNull(aweme);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    String aid = aweme.getAid();
                    String str = "";
                    if (aid == null) {
                        aid = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid);
                    String eventType = videoItemParams.getEventType();
                    if (eventType == null) {
                        eventType = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                    eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
                    String authorUid = aweme.getAuthorUid();
                    if (authorUid != null) {
                        str = authorUid;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", str);
                    eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
                    eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C2379609Dz.LJFF(aweme));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_mode_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedLandscapePresenter", "com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedLandscapePresenter", "mobShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;)V", "0");
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2c88, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
