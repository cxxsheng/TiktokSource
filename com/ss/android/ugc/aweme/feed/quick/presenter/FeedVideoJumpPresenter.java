package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C039F;
import X.C1IUN;
import X.C792870Uwk;
import Y.ACListenerS4S0500000_19;
import android.content.Intent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SegmentJump;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class FeedVideoJumpPresenter extends FeedKtAsyncPresenter {
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 468));

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() throws JSONException {
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("anchor_type", "related_video_clips");
            eventMapBuilderNewBuilder.appendParam("enter_from", "general_search");
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_search_anchor");
            JSONObject jSONObject = new JSONObject();
            String str = "";
            jSONObject.put("search_id", C1IUN.LIZJ.getSearchId(""));
            String aid = awemeLJJIJLIJ.getAid();
            if (aid != null) {
                str = aid;
            }
            jSONObject.put("search_result_id", str);
            jSONObject.put("is_fullscreen", ProfileManager.VERSION);
            eventMapBuilderNewBuilder.appendParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoJumpPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoJumpPresenter", "mobAnchorEntranceShow", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        int duration;
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || (aweme = videoItemParams.getAweme()) == null) {
            return;
        }
        Video video = aweme.getVideo();
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        Ref.FloatRef floatRef = new Ref.FloatRef();
        SegmentJump segmentJump = aweme.getSegmentJump();
        if (segmentJump != null) {
            if (duration > 0 && segmentJump.getStartTime() < duration) {
                floatRef.element = (segmentJump.getStartTime() * 100.0f) / duration;
            }
            if (!segmentJump.isInnerShowIcon()) {
                getQuery().LJIIJ(R.id.ntp).LJIIL();
            }
            if (!segmentJump.isInnerShowStartTime()) {
                getQuery().LJIIJ(R.id._3jv_res_0x7f0abfe7).LJIIL();
            } else {
                C792870Uwk c792870Uwk = C792870Uwk.LIZ;
                int startTime = segmentJump.getStartTime() / 1000;
                if (segmentJump.getStartTime() >= 3600000) {
                    z = true;
                } else {
                    z = false;
                }
                getQuery().LJIIJ(R.id._3jv_res_0x7f0abfe7).LJJIII(c792870Uwk.LIZ(startTime, z));
            }
            getQuery().LJIIJ(R.id._3ju_res_0x7f0abfe6).LJJIII(segmentJump.getText());
        }
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id._4f2_res_0x7f0ac59b);
        asyncQueryLJIIJ.LJJIJLIJ(0);
        asyncQueryLJIIJ.LJFF(new ACListenerS4S0500000_19(this, videoItemParams, aweme, view, floatRef, 0));
        Intent intent = getQContext().activity().getIntent();
        if (intent != null && intent.getBooleanExtra("needAutoRecordAnchorDuration", false)) {
            C039F.LIZJ(aweme);
        }
    }
}
