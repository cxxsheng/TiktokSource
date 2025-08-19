package com.ss.android.ugc.aweme.feed.event;

import X.C032S;
import X.C03B7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class FeedEventTagIdExt extends C032S {
    public static volatile FeedEventTagIdExt LIZ;

    public static FeedEventTagIdExt LJ() {
        if (LIZ == null) {
            synchronized (FeedEventTagIdExt.class) {
                if (LIZ == null) {
                    LIZ = new FeedEventTagIdExt();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!Intrinsics.areEqual(eventName, "video_play") && !Intrinsics.areEqual(eventName, "video_play_finish") && !Intrinsics.areEqual(eventName, "play_time") && !Intrinsics.areEqual(eventName, "like") && !Intrinsics.areEqual(eventName, "like_cancel") && !Intrinsics.areEqual(eventName, "favourite_video") && !Intrinsics.areEqual(eventName, "cancel_favourite_video") && !Intrinsics.areEqual(eventName, "share_video") && !Intrinsics.areEqual(eventName, "share_video_success") && !Intrinsics.areEqual(eventName, "click_comment_button") && !Intrinsics.areEqual(eventName, "post_comment")) {
            return false;
        }
        return true;
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (Intrinsics.areEqual(eventName, "video_play")) {
            try {
                JSONObject videoTagsV2Json = aweme.getVideoTagsV2Json();
                if (videoTagsV2Json != null && (jSONObjectOptJSONObject = videoTagsV2Json.optJSONObject("level3")) != null && (strOptString = jSONObjectOptJSONObject.optString("tag_id")) != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                    params.LIZJ(strOptString, "fj_tag_id", true, "default");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ev.fee150", "apfeep", "java/lang/Exception", ProfileManager.VERSION);
                Ensure.ensureNotReachHere(e, "shishuo.erus's Exception, get tag_id failed.");
            }
        }
        try {
            String extra = aweme.getExtra();
            if (extra != null && !StringsKt__StringsKt.isBlank(extra)) {
                String extra2 = aweme.getExtra();
                Intrinsics.checkNotNull(extra2);
                if (Intrinsics.areEqual(new JSONObject(extra2).optString("is_from_homed_poi"), ProfileManager.VERSION)) {
                    params.LIZJ("page_poi_case_detail", "page_name", true, "default");
                    params.LIZJ("be_null", "element_type", true, "default");
                    params.LIZJ("be_null", "position", true, "default");
                    params.LIZJ("be_null", "extra_params", true, "default");
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ev.fee150", "apfeep", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e2, "shishuo.erus's Exception, parse extra failed.");
        }
    }
}
