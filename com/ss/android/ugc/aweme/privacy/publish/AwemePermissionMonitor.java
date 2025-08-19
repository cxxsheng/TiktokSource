package com.ss.android.ugc.aweme.privacy.publish;

import X.C1758270vkM;
import X.C1FT7;
import X.C1FT8;
import X.C1FTD;
import X.C502010Jfg;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.performance.PublishPrivacyParamsOpt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1032S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes47.dex */
public final class AwemePermissionMonitor {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Function3 function3) {
        if (!ABManager.getInstance().getBooleanValue(true, "should_upload_permission_change_fallback", 31744, false)) {
            function3.invoke("", "", "");
            return;
        }
        String stackTraceString = Log.getStackTraceString(new Exception());
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AwemePermissionMonitor$getCompressorStackTrace$1(stackTraceString, function3, null), 2, null);
    }

    public static void LIZJ(String str, Map map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.publish.AwemePermissionMonitor", "com.ss.android.ugc.aweme.privacy.publish.AwemePermissionMonitor", "mob", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public static void LIZ(String creationId, Map map) {
        Object obj;
        Object obj2;
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "should_report_permission_with_publish_state", 31744, true)) {
            return;
        }
        C1FT7 c1ft7 = C1FT8.LIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C1FT7 c1ft72 = C1FT8.LIZ;
        c1ft72.getClass();
        C1758270vkM c1758270vkM = c1ft72.LJI.get(creationId);
        if (c1758270vkM == null) {
            return;
        }
        if (!c1758270vkM.LIZ || c1758270vkM.LIZIZ || System.currentTimeMillis() - c1758270vkM.LIZJ <= ((Number) ClickToStartPublishIntervalTime.LIZ.getValue()).longValue()) {
            z = false;
        }
        boolean z2 = c1758270vkM.LIZ;
        String str = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("click_publish", obj);
        if (!c1758270vkM.LIZIZ) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("start_publish_task", obj2);
        if (!z) {
            str = "0";
        }
        map.put("is_cancel_publish", str);
    }

    public static void LJI(String creationId, String time, String reason) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(reason, "reason");
        LIZJ("privacy_publish_check_failed", MapsKt__MapsKt.mapOf(TuplesKt.to("creationId", creationId), TuplesKt.to("time", time), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
    }

    public static void LJ(C502010Jfg trackInfo, String time, boolean z) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(time, "time");
        LIZJ("privacy_model_set_null", MapsKt__MapsKt.mapOf(TuplesKt.to("id", trackInfo.LIZIZ), TuplesKt.to(Scene.SCENE_SERVICE, trackInfo.LIZIZ()), TuplesKt.to("time", time), TuplesKt.to("is_story", String.valueOf(z))));
    }

    public static void LJFF(C1FTD trackInfo, Integer num, Integer num2, String routesRecord, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(routesRecord, "routesRecord");
        if (str == null) {
            str = "";
        }
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("id", trackInfo.LIZIZ);
        pairArr[1] = TuplesKt.to("story_tag", trackInfo.LIZ());
        pairArr[2] = TuplesKt.to("permission_tag", trackInfo.LIZ.name());
        pairArr[3] = TuplesKt.to("origin_type", String.valueOf(num));
        pairArr[4] = TuplesKt.to("downgrade_type", String.valueOf(num2));
        if (trackInfo.LIZJ()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[5] = TuplesKt.to("is_story", str2);
        pairArr[6] = TuplesKt.to("router_records", routesRecord);
        pairArr[7] = TuplesKt.to("shoot_way", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        LIZ(trackInfo.LIZIZ, mapMutableMapOf);
        LIZIZ(new ALambdaS1032S0100000_50(mapMutableMapOf, (Map<String, String>) 8));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("权限降级publish_permission_type_downgrade_trackisStory = ");
        sb.append(trackInfo.LIZJ());
        StringBuilderCache.release(sb);
    }

    public static void LIZLLL(Triple originPermissionData, Triple latestPermissionData, boolean z, Pair checkData, String str, String creationId, String checkStack, String scene) {
        String str2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Intrinsics.checkNotNullParameter(originPermissionData, "originPermissionData");
        Intrinsics.checkNotNullParameter(latestPermissionData, "latestPermissionData");
        Intrinsics.checkNotNullParameter(checkData, "checkData");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(checkStack, "checkStack");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Pair[] pairArr = new Pair[15];
        pairArr[0] = TuplesKt.to("id", creationId);
        pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, scene);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        pairArr[2] = TuplesKt.to("shoot_way", str2);
        boolean zBooleanValue = ((Boolean) checkData.getFirst()).booleanValue();
        String str3 = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("should_check", obj);
        if (!((Boolean) checkData.getSecond()).booleanValue()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("check_failed", obj2);
        if (!PublishPrivacyParamsOpt.LIZ(str)) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        pairArr[5] = TuplesKt.to("hit_exp", obj3);
        pairArr[6] = TuplesKt.to("check_stack", checkStack);
        if (!z) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        pairArr[7] = TuplesKt.to("is_same_list", obj4);
        pairArr[8] = TuplesKt.to("origin_story_permission", String.valueOf(originPermissionData.getFirst()));
        pairArr[9] = TuplesKt.to("origin_permission_type", String.valueOf(originPermissionData.getSecond()));
        Object third = originPermissionData.getThird();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(third, bool)) {
            obj5 = "0";
        } else {
            obj5 = ProfileManager.VERSION;
        }
        pairArr[10] = TuplesKt.to("origin_is_story", obj5);
        pairArr[11] = TuplesKt.to("target_story_permission", String.valueOf(latestPermissionData.getFirst()));
        pairArr[12] = TuplesKt.to("target_permission_type", String.valueOf(latestPermissionData.getSecond()));
        if (!Intrinsics.areEqual(latestPermissionData.getThird(), bool)) {
            str3 = "0";
        }
        pairArr[13] = TuplesKt.to("target_is_story", str3);
        pairArr[14] = TuplesKt.to("router_record", C1FT8.LJFF(creationId));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        LIZ(creationId, mapMutableMapOf);
        LIZIZ(new ALambdaS1032S0100000_50(mapMutableMapOf, (Map<String, String>) 7));
    }
}
