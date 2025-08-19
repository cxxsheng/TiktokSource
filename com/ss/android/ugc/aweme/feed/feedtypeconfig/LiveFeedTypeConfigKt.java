package com.ss.android.ugc.aweme.feed.feedtypeconfig;

import O.O;
import X.C0ZUQ;
import X.C1EWD;
import X.C904940ZVh;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.monitor.PreviewScene;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.AFLambdaS435S0000000_22;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveFeedTypeConfigKt {
    public static final Function1<TypeParams, Boolean> LIZ = AFLambdaS377S0000000_19.get$arr$(332);
    public static final Function1<TypeParams, Boolean> LIZIZ;
    public static final Function1<Aweme, Boolean> LIZJ;
    public static final Function1<Aweme, Boolean> LIZLLL;
    public static final Function1<Aweme, Boolean> LJ;
    public static final Function1<Aweme, Boolean> LJFF;
    public static final Function2<Aweme, String, Boolean> LJI;

    static {
        AFLambdaS377S0000000_19.get$arr$(330);
        LIZIZ = AFLambdaS380S0000000_22.get$arr$(157);
        LIZJ = AFLambdaS356S0000000_4.get$arr$(295);
        LIZLLL = AFLambdaS377S0000000_19.get$arr$(331);
        LJ = AFLambdaS362S0000000_9.get$arr$(132);
        LJFF = AFLambdaS356S0000000_4.get$arr$(294);
        LJI = AFLambdaS435S0000000_22.get$arr$(85);
    }

    public static final boolean LIZIZ(Aweme aweme, String str) {
        IRoom liveRoom;
        IPreviewExposeData exposeData;
        if (aweme == null || aweme.getAwemeType() != 101 || !LIZ(aweme, str) || str != "homepage_hot" || (liveRoom = aweme.getLiveRoom()) == null || (exposeData = liveRoom.getExposeData()) == null || exposeData.getGrowthTask() == null) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(Aweme aweme, String str) throws JSONException {
        Pair pair;
        String str2 = "";
        if (AwemeUtilsKt.LIZ(aweme) == null) {
            pair = TuplesKt.to(Boolean.FALSE, "room is null");
        } else {
            pair = TuplesKt.to(Boolean.TRUE, "");
        }
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        String str3 = (String) pair.getSecond();
        if (zBooleanValue) {
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("event_type", str);
            String requestId = aweme.getRequestId();
            if (requestId != null) {
                str2 = requestId;
            }
            jSONObject.put("request_id", str2);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.fee197.liv436", "molivder", "java/lang/Exception", ProfileManager.VERSION);
        }
        C904940ZVh.LIZ.LIZLLL(PreviewScene.OTHER_FEED, "room data error", jSONObject);
        C0ZUQ.LIZIZ().monitorStatus("ttlive_live_preview_data_error", 1, jSONObject);
        C1EWD.LIZJ(6, "LiveFeedTypeConfig", O.C("valid room reason:room:", str3, "、eventType:", str, "、rid:", aweme.getRequestId()));
        return false;
    }
}
