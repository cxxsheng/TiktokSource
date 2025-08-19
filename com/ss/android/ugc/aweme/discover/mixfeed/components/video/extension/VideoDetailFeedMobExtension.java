package com.ss.android.ugc.aweme.discover.mixfeed.components.video.extension;

import X.C03B7;
import X.C1972707hK;
import X.C21629519e6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class VideoDetailFeedMobExtension extends DetailFeedMobExtension<DetailFeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean enableStayTime() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) throws JSONException {
        JSONObject jSONObject;
        String searchParams;
        String aid;
        String str;
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.provideViewHolderParams(trackParams, aweme, viewHolder);
        String aid2 = null;
        try {
            searchParams = ((DetailFeedParam) getFeedParam()).getSearchParams();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.com7.vi.ext1.vid147", "pro12vholp", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (searchParams != null && searchParams.length() != 0) {
            jSONObject = new JSONObject(((DetailFeedParam) getFeedParam()).getSearchParams());
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            jSONObject.put("list_item_id", aid);
            jSONObject.put("log_pb", C1972707hK.LIZ.LIZIZ(getFeedParam().getmImprId()));
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            jSONObject.put("search_result_id", aid2);
            if (C21629519e6.LJJJJI(aweme)) {
                str = "ai_chat_single_aweme_images";
            } else {
                str = "ai_chat_single_aweme_video";
            }
            jSONObject.put("list_result_type", str);
        } else {
            jSONObject = null;
        }
        trackParams.LIZJ(jSONObject, "search_params", false, "default");
        trackParams.LIZJ(ProfileManager.VERSION, "is_fullscreen", false, "default");
    }
}
