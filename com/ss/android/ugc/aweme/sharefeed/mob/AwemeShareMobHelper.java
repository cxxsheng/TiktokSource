package com.ss.android.ugc.aweme.sharefeed.mob;

import X.AbstractC1069140dor;
import X.C03BK;
import X.C0YR2;
import X.C0YWG;
import X.C1027220cjF;
import X.C1067040dlT;
import X.C1067490dmC;
import X.C1079320e5H;
import X.C1084990eEQ;
import X.C1390260mAn;
import X.C16EO;
import X.C1972707hK;
import X.C1994307ko;
import X.C20668315nS;
import X.C21629519e6;
import X.C2401111IsM;
import X.C562730LvQ;
import X.C785020Uk5;
import X.C8398039t;
import X.InterfaceC1067450dm8;
import X.InterfaceC1067480dmB;
import X.InterfaceC1992507kW;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.metrics.ShareVideoEvent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class AwemeShareMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(C1084990eEQ awemeShareMobModel, Context context) {
        String str;
        String str2;
        String str3;
        Bundle extras;
        String string;
        HashMap<String, String> mapBuildParams;
        Object obj;
        HashMap map;
        HashMap<String, String> priceTrackerParam;
        Intrinsics.checkNotNullParameter(awemeShareMobModel, "awemeShareMobModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Aweme aweme = awemeShareMobModel.LIZIZ;
        String str4 = awemeShareMobModel.LJIIIZ;
        String str5 = awemeShareMobModel.LJII;
        String str6 = awemeShareMobModel.LJI;
        String str7 = awemeShareMobModel.LJIIJ;
        String str8 = awemeShareMobModel.LJIIIIZZ;
        String str9 = awemeShareMobModel.LJIIJJI;
        String str10 = awemeShareMobModel.LJ;
        String str11 = awemeShareMobModel.LJFF;
        String str12 = awemeShareMobModel.LJIIL;
        String str13 = awemeShareMobModel.LJIILIIL;
        int i = awemeShareMobModel.LJIILJJIL;
        boolean z = awemeShareMobModel.LJIILL;
        String str14 = awemeShareMobModel.LIZLLL;
        C1994307ko.b.getClass();
        String previousPage = C562730LvQ.LIZ(context).getPreviousPage();
        String str15 = (String) awemeShareMobModel.LIZ.get("sort_method");
        INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
        ShareVideoEvent shareVideoEvent = new ShareVideoEvent();
        for (Map.Entry<String, String> entry : C1027220cjF.LIZIZ().getCommerceEventParams(aweme).entrySet()) {
            shareVideoEvent.LIZLLL(entry.getKey(), entry.getValue());
        }
        shareVideoEvent.LJIJJLI = str7;
        shareVideoEvent.LIZJ = str4;
        shareVideoEvent.LJJLIIIIJ = str4;
        C1994307ko.b.getClass();
        shareVideoEvent.LJJJJI(C562730LvQ.LIZ(context));
        C21629519e6.LJJJJLI(aweme);
        shareVideoEvent.LJJJZ = str6;
        shareVideoEvent.LJJJLIIL = str5;
        shareVideoEvent.LJJJJIZL(aweme);
        shareVideoEvent.LJJJLL = str8;
        shareVideoEvent.LJJJJI = str14;
        boolean zLIZ = iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(aweme);
        String str16 = ProfileManager.VERSION;
        if (!zLIZ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        shareVideoEvent.LJJJJLI = str;
        shareVideoEvent.LJJJJJL = iNearbyServiceLIZIZ.LLLLLILLIL().LIZLLL(aweme, TokenCert.Companion.with("bpea-nearby_aweme_share_mob_helper_share_get_mob_distance_from_cache"));
        shareVideoEvent.LJJJJL = iNearbyServiceLIZIZ.getCurrentCityCode();
        shareVideoEvent.LJJLIIJ = z;
        shareVideoEvent.LJIIIZ = str9;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        shareVideoEvent.LJ("circle_name", str10, c8398039t);
        shareVideoEvent.LJ("sub_page", str11, c8398039t);
        shareVideoEvent.LJ("compilation_id", aweme.getMixId(), c8398039t);
        shareVideoEvent.LJ("impr_type", C16EO.LJIIJ(aweme), c8398039t);
        shareVideoEvent.LJ("from_group_id", C562730LvQ.LIZ(context).getFromGroupId(), c8398039t);
        String scene = C562730LvQ.LIZ(context).getScene();
        String str17 = "";
        if (scene == null) {
            scene = "";
        }
        shareVideoEvent.LJ(Scene.SCENE_SERVICE, scene, c8398039t);
        String previousPage2 = C562730LvQ.LIZ(context).getPreviousPage();
        if (previousPage2 != null) {
            str17 = previousPage2;
        }
        shareVideoEvent.LJ("fresh_previous_page", str17, c8398039t);
        shareVideoEvent.LJ("aweme_type", String.valueOf(aweme.getAwemeType()), c8398039t);
        if (!aweme.isEcomVideo().booleanValue()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        shareVideoEvent.LJ("is_ecom_video", str2, c8398039t);
        if (!aweme.isEcomLive().booleanValue()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        shareVideoEvent.LJ("is_ecom_live", str3, c8398039t);
        shareVideoEvent.LJ("ecom_json_str", aweme.getEcomJsonStr(), c8398039t);
        shareVideoEvent.LJ("ecom_pitaya_json_str", AwemeRawAdExtensions.LIZ(aweme), c8398039t);
        shareVideoEvent.LJ("g_duration", C16EO.LJ(aweme), c8398039t);
        SimplePromotion promotion = aweme.getPromotion();
        String str18 = null;
        if ((promotion instanceof SimplePromotion) && promotion != null && (priceTrackerParam = promotion.getPriceTrackerParam()) != null) {
            shareVideoEvent.appendExtraParams(priceTrackerParam);
        }
        shareVideoEvent.LJ("pre_enter_from", awemeShareMobModel.LIZJ.getExtras().getString("pre_enter_from"), c8398039t);
        shareVideoEvent.LJ("pre_enter_method", awemeShareMobModel.LIZJ.getExtras().getString("pre_enter_method"), c8398039t);
        shareVideoEvent.LJ("is_self_publish", awemeShareMobModel.LIZJ.getExtras().getString("is_self_publish"), c8398039t);
        shareVideoEvent.LJ("btm_id", awemeShareMobModel.LIZJ.getExtras().getString("btm_id"), c8398039t);
        shareVideoEvent.LJ("task_id", awemeShareMobModel.LIZJ.getExtras().getString("task_id"), c8398039t);
        shareVideoEvent.LJ("activity_name", awemeShareMobModel.LIZJ.getExtras().getString("activity_name"), c8398039t);
        shareVideoEvent.LJ("is_from_graphic_detail", String.valueOf(awemeShareMobModel.LIZJ.getExtras().getInt("is_from_graphic_detail", 0)), c8398039t);
        shareVideoEvent.appendExtraParams(C0YR2.LIZLLL(aweme, "share_video", str4));
        if (!TextUtils.isEmpty(str15)) {
            shareVideoEvent.LIZLLL("sort_method", str15);
        }
        if (Intrinsics.areEqual(awemeShareMobModel.LJIIIZ, "related_video_page")) {
            Serializable serializable = awemeShareMobModel.LIZ.getSerializable(MiPushMessage.KEY_EXTRA);
            if ((serializable instanceof HashMap) && (map = (HashMap) serializable) != null) {
                obj = map.get("log_pb");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str18 = (String) obj;
            }
            shareVideoEvent.LIZLLL("log_pb", str18);
        }
        shareVideoEvent.LIZLLL("panel_type", awemeShareMobModel.LIZJ.getExtras().getString("panel_type"));
        try {
            Serializable serializable2 = awemeShareMobModel.LIZ.getSerializable(MiPushMessage.KEY_EXTRA);
            if (serializable2 != null) {
                Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                HashMap map2 = (HashMap) serializable2;
                if (!map2.isEmpty()) {
                    for (Map.Entry entry2 : map2.entrySet()) {
                        shareVideoEvent.LIZLLL((String) entry2.getKey(), (String) entry2.getValue());
                    }
                }
            }
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null && (mapBuildParams = C0YWG.LIZIZ(currentActivity).buildParams()) != null) {
                for (Map.Entry<String, String> entry3 : mapBuildParams.entrySet()) {
                    shareVideoEvent.LIZLLL(entry3.getKey(), entry3.getValue());
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha27.mob.awe98", "rm", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (StringUtilsKt.isNonNullOrEmpty(str12)) {
            JSONObject jSONObject = new JSONObject(str12);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                shareVideoEvent.LIZLLL(next, jSONObject.optString(next));
            }
        }
        if (Intrinsics.areEqual(str4, "landscape_mode") || Intrinsics.areEqual(str13, "type_landscape")) {
            shareVideoEvent.LIZLLL("is_landscape_first", String.valueOf(i));
            shareVideoEvent.LIZLLL("is_landscape_status", ProfileManager.VERSION);
        }
        C1390260mAn.LIZ(aweme, new ALambdaS941S0100000_4(shareVideoEvent, 96));
        Intrinsics.checkNotNull(shareVideoEvent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.metrics.ShareVideoEvent");
        shareVideoEvent.LJJLIIIIJ = previousPage;
        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
        InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(context, str4, aweme.getAid());
        c1067490dmC.getClass();
        shareVideoEvent.LJIJJ(C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ), new String[0]);
        ILongVideoPlusService.LIZ.getClass();
        ILongVideoPlusService iLongVideoPlusServiceLIZ = ILongVideoPlusService.Companion.LIZ();
        Intrinsics.checkNotNull(shareVideoEvent);
        iLongVideoPlusServiceLIZ.LJJIJIIJI(aweme, shareVideoEvent, str4);
        if (MusicCardExtKt.LIZIZ(aweme)) {
            shareVideoEvent.appendExtraParams(C03BK.LIZ(aweme));
            shareVideoEvent.LIZLLL("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
        }
        C2401111IsM.LIZIZ.LJIJJLI().LIZIZ(aweme, str4, "share_video", new ALambdaS961S0100000_24(shareVideoEvent, 70));
        Bundle extras2 = awemeShareMobModel.LIZJ.getExtras();
        if (extras2 != null) {
            if (extras2.getInt("chapter_share_index", 999) == 999) {
                str16 = "0";
            }
            shareVideoEvent.LIZLLL("is_share_chapter", str16);
            shareVideoEvent.LIZLLL("is_chapter_author", extras2.getString("is_chapter_author", "0"));
        }
        Map<String, String> map3 = C1067040dlT.LIZ;
        SharePackage sharePackage = awemeShareMobModel.LIZJ;
        for (String str19 : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"poi_inner_poi_enter_page", "poi_inner_poi_enter_method", "poi_inner_personal_enter_page", "poi_inner_poi_enter_method"})) {
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(str19)) != null && StringExtKt.isNotNullOrEmpty(string)) {
                shareVideoEvent.LIZLLL(str19, string);
            }
        }
        for (Map.Entry entry4 : C785020Uk5.LIZJ(aweme, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"author_id", "group_id"})).entrySet()) {
            shareVideoEvent.LIZLLL((String) entry4.getKey(), (String) entry4.getValue());
        }
        shareVideoEvent.LIZLLL("share_id", C20668315nS.LIZJ(awemeShareMobModel.LIZJ));
        shareVideoEvent.post();
    }

    public static void LIZLLL(Aweme aweme, String str, String itemName, Map map, boolean z) {
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        if (str == null || aweme == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("function_name", itemName);
        eventMapBuilderNewBuilder.appendParam("firstscreen_if_show", ObjectExtKt.toInt(z));
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("more_button_function_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper", "com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper", "trackSharePanelItemClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;ZLjava/util/Map;)V", "0");
    }

    public static void LJ(Aweme aweme, String str, String itemName, Map map, boolean z) {
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        if (str == null || aweme == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("function_name", itemName);
        eventMapBuilderNewBuilder.appendParam("firstscreen_if_show", ObjectExtKt.toInt(z));
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("more_button_function_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper", "com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper", "trackSharePanelItemShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;ZLjava/util/Map;)V", "0");
    }

    public static void LIZ(String panelName, List channelList, boolean z, List actionList, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        Intrinsics.checkNotNullParameter(actionList, "actionList");
        ArrayList arrayList = new ArrayList();
        Iterator it = channelList.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC1069140dor) it.next()).LJIIJ().getValue());
        }
        Iterator it2 = actionList.iterator();
        while (it2.hasNext()) {
            arrayList.add(((AbstractC1069140dor) it2.next()).LJIIJ().getValue());
        }
        CrashlyticsWrapper.log("reportChannels", "reportChannels " + arrayList + " schemeType " + i + " isLand " + z);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("panel_name", panelName);
        eventMapBuilderNewBuilder.appendParam("channel_keys", arrayList.toString());
        eventMapBuilderNewBuilder.appendParam("schema_type", i);
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_land", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_share_channel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper", "com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper", "reportChannels", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;IZ)V", "0");
    }

    public static void LJFF(String panelName, String functionName, String schemaType, String enterFrom, String objectId, boolean z) {
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        Intrinsics.checkNotNullParameter(schemaType, "schemaType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(objectId, "objectId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("object_id", objectId);
        eventMapBuilderNewBuilder.appendParam("function_name", functionName);
        eventMapBuilderNewBuilder.appendParam("share_scene", (String) null);
        eventMapBuilderNewBuilder.appendParam("schema_type", schemaType);
        eventMapBuilderNewBuilder.appendParam("panel_name", panelName);
        eventMapBuilderNewBuilder.appendParam("is_land", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_share_client_share_function_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper", "com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper", "ugShareFunctionShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }

    public static void LIZIZ(Aweme aweme, String str, Long l, boolean z, SharePackage sharePackage, int i, String str2, int i2) {
        long jLongValue;
        String str3;
        String str4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilderNewBuilder.appendParam("cell_cnt", i);
        eventMapBuilderNewBuilder.appendParam("button_list", str2);
        eventMapBuilderNewBuilder.appendParam("button_cnt", i2);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("duration", jLongValue);
        if (z) {
            str3 = "button";
        } else {
            str3 = "direct_exit";
        }
        eventMapBuilderNewBuilder.appendParam("exit_method", str3);
        Bundle extras = sharePackage.getExtras();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        if (extras != null) {
            int i3 = extras.getInt("chapter_share_index", 999);
            if (i3 != 999) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_share_chapter", str4);
            eventMapBuilderNewBuilder.appendParam("chapter_share_index_key", String.valueOf(i3));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_more_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper", "com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper", "reportExitEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/Long;ZLcom/ss/android/ugc/aweme/sharer/ui/SharePackage;ILjava/lang/String;I)V", "0");
    }
}
