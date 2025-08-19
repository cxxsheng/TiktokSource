package com.ss.android.ugc.aweme.familiar.pitaya;

import X.C2250851Cwa;
import X.C2253641D2p;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.ugc.aweme.FriendRecommendInfoStruct;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class FamiliarRecommendPitayaEntranceLabel {
    public static final /* synthetic */ int LIZ = 0;

    public static final class FamiliarRecommendEntranceMessageHandler implements PTYMessageHandler {
        public static final FamiliarRecommendEntranceMessageHandler INSTANCE = new FamiliarRecommendEntranceMessageHandler();

        @Override // com.bytedance.pitaya.api.PTYMessageHandler
        public JSONObject onMessage(JSONObject message) throws JSONException {
            C2250851Cwa c2250851Cwa;
            Double dValueOf;
            Double dValueOf2;
            Intrinsics.checkNotNullParameter(message, "message");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessage ");
            sb.append(message);
            CrashlyticsWrapper.log("FamiliarRecommendPitayaEntranceLabel", StringBuilderCache.release(sb));
            try {
                c2250851Cwa = new C2250851Cwa(message.optString("action_name"), message.optString("pitaya_trace_id"), message.optString("enter_from"), message.optString("gid"), message.optString("trigger_name"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.pit.fam31", "res5entlabres", "java/lang/Exception", ProfileManager.VERSION);
                c2250851Cwa = new C2250851Cwa(null, null, null, null, null);
            }
            String str = c2250851Cwa.LIZ;
            if (Intrinsics.areEqual(str, "request")) {
                String str2 = c2250851Cwa.LIZLLL;
                if (str2 == null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ret", "0");
                    return jSONObject;
                }
                Aweme awemeById = AwemeService.LJIJI().getAwemeById(str2);
                if (awemeById == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("ret", "0");
                    return jSONObject2;
                }
                boolean zLJJJLL = C2253641D2p.LIZIZ.LJJJLL(awemeById);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("gid", awemeById.getAid());
                jSONObject3.put("enter_from", c2250851Cwa.LIZJ);
                jSONObject3.put("enable_show", zLJJJLL);
                JSONObject jSONObject4 = new JSONObject();
                FriendRecommendInfoStruct friendRecommendInfoStruct = awemeById.friendRecommendInfo;
                Boolean boolValueOf = null;
                if (friendRecommendInfoStruct != null) {
                    dValueOf = Double.valueOf(friendRecommendInfoStruct.recommendPredictRate);
                } else {
                    dValueOf = null;
                }
                jSONObject4.put("recommend_predict_rate", dValueOf);
                FriendRecommendInfoStruct friendRecommendInfoStruct2 = awemeById.friendRecommendInfo;
                if (friendRecommendInfoStruct2 != null) {
                    dValueOf2 = Double.valueOf(friendRecommendInfoStruct2.recommendPredictScore);
                } else {
                    dValueOf2 = null;
                }
                jSONObject4.put("recommend_predict_score", dValueOf2);
                jSONObject3.put("friend_recommend_info", jSONObject4);
                AwemeStatus status = awemeById.getStatus();
                if (status != null) {
                    boolValueOf = Boolean.valueOf(status.allowFriendRecommendGuide);
                }
                jSONObject3.put("allow_friend_recommend_guide", boolValueOf);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getPitayaEntranceLabelAwemeInfo ");
                sb2.append(jSONObject3);
                CrashlyticsWrapper.log("FamiliarRecommendPitayaEntranceLabel", StringBuilderCache.release(sb2));
                return jSONObject3;
            }
            if (Intrinsics.areEqual(str, "result")) {
                CrashlyticsWrapper.log("FamiliarRecommendPitayaEntranceLabel", "tryShowEntrance");
                C2253641D2p.LIZIZ.LJJIIJ(AwemeService.LJIJI().getAwemeById(c2250851Cwa.LIZLLL), c2250851Cwa.LIZJ, c2250851Cwa.LJ, c2250851Cwa.LIZIZ);
            }
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("ret", ProfileManager.VERSION);
            return jSONObject5;
        }
    }
}
