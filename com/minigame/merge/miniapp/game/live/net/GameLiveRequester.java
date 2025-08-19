package com.minigame.merge.miniapp.game.live.net;

import X.C0IU8;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCommonRequester;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.scene.Scene;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GameLiveRequester extends AbsCommonRequester {
    public final Chain<NetResult<Unit>> LIZIZ() {
        return AbsCommonRequester.requestNetApi$default(this, "dislikeLiveGuide", "/pop/api/v2/live_guide/dislike", "POST", null, null, null, false, (GameLiveRequester$requestDislikeLiveGuide$1) new Function1<JSONObject, Integer>() { // from class: com.minigame.merge.miniapp.game.live.net.GameLiveRequester$requestDislikeLiveGuide$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(JSONObject jSONObject) {
                JSONObject it = jSONObject;
                Intrinsics.checkNotNullParameter(it, "it");
                return Integer.valueOf(JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(it, "base_resp"), "status_code"));
            }
        }, (GameLiveRequester$requestDislikeLiveGuide$2) new Function1<JSONObject, String>() { // from class: com.minigame.merge.miniapp.game.live.net.GameLiveRequester$requestDislikeLiveGuide$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(JSONObject jSONObject) {
                String strOptString;
                JSONObject it = jSONObject;
                Intrinsics.checkNotNullParameter(it, "it");
                JSONObject jSONObjectOptJSONObject = it.optJSONObject("base_resp");
                if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("status_message")) == null) {
                    return "";
                }
                return strOptString;
            }
        }, AFLambdaS364S0000000_11.get$arr$(64), 120, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameLiveRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final Chain<NetResult<C0IU8>> LIZ(String guideFrom, String abTestGroup) {
        Intrinsics.checkNotNullParameter(guideFrom, "guideFrom");
        Intrinsics.checkNotNullParameter(abTestGroup, "abTestGroup");
        return AbsCommonRequester.requestNetApi$default(this, "checkLiveGuidePermission", "/pop/api/v2/live_guide/get", "GET", null, MapsKt__MapsKt.mapOf(TuplesKt.to("mpid", getAppIdParam()), TuplesKt.to("guide_from", guideFrom), TuplesKt.to("ab_test_group", abTestGroup), TuplesKt.to("launch_from", ((AbsCommonRequester) this).appContext.getAppInfo().getLaunchFrom()), TuplesKt.to("location", ((AbsCommonRequester) this).appContext.getAppInfo().getLocation()), TuplesKt.to(Scene.SCENE_SERVICE, ((AbsCommonRequester) this).appContext.getAppInfo().getScene())), null, false, (GameLiveRequester$requestCheckLiveGuidePermission$1) new Function1<JSONObject, Integer>() { // from class: com.minigame.merge.miniapp.game.live.net.GameLiveRequester$requestCheckLiveGuidePermission$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(JSONObject jSONObject) {
                JSONObject it = jSONObject;
                Intrinsics.checkNotNullParameter(it, "it");
                return Integer.valueOf(JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(it, "base_resp"), "status_code"));
            }
        }, (GameLiveRequester$requestCheckLiveGuidePermission$2) new Function1<JSONObject, String>() { // from class: com.minigame.merge.miniapp.game.live.net.GameLiveRequester$requestCheckLiveGuidePermission$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(JSONObject jSONObject) {
                String strOptString;
                JSONObject it = jSONObject;
                Intrinsics.checkNotNullParameter(it, "it");
                JSONObject jSONObjectOptJSONObject = it.optJSONObject("base_resp");
                if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("status_message")) == null) {
                    return "";
                }
                return strOptString;
            }
        }, AFLambdaS364S0000000_11.get$arr$(63), 104, null);
    }
}
