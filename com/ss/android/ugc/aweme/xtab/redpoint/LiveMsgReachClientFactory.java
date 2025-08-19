package com.ss.android.ugc.aweme.xtab.redpoint;

import X.InterfaceC1021410cZs;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.base.model.moreliveentrance.LiveTabForceRefreshStyle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.touch.ClientEnableTabType;
import com.ss.android.ugc.aweme.homepage.touch.DismissReason;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachClientFactory;
import com.ss.android.ugc.aweme.live.ILiveChannelService;
import com.ss.android.ugc.aweme.xtab.newtab.service.LiveChannelServiceImpl;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public final class LiveMsgReachClientFactory implements IMsgReachClientFactory {
    public static volatile LiveMsgReachClientFactory LIZIZ;

    public static LiveMsgReachClientFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (LiveMsgReachClientFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LiveMsgReachClientFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachClientFactory
    public final InterfaceC1021410cZs LIZ() {
        return new InterfaceC1021410cZs() { // from class: X.0cMy
            @Override // X.InterfaceC1021410cZs
            public final String getTabId() {
                return "homepage_tablive";
            }

            @Override // X.InterfaceC1021410cZs
            public final ClientEnableTabType LJIIZILJ() {
                return ClientEnableTabType.TOP_AND_BOTTOM_BAR;
            }

            @Override // X.InterfaceC1021410cZs
            public final void LIZ(C1021510ca2 data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIILIIL(C1021060cZJ entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
            }

            @Override // X.InterfaceC1021410cZs
            public final Map<String, Object> LJIIIIZZ(C1006820cCL context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1021410cZs
            public final Object LJIIIZ(C1021060cZJ entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Result.m1866constructorimpl("success");
                return "success";
            }

            @Override // X.InterfaceC1021410cZs
            public final boolean LJIIJ(AbstractC1021500ca1 trigger) {
                String curUserId;
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                if (!AccountProxyService.userService().isLogin() || (curUserId = AccountProxyService.userService().getCurUserId()) == null || StringsKt__StringsKt.isBlank(curUserId)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1021410cZs
            public final Map<String, String> LJI(C1021060cZJ entity) {
                String asString;
                String asString2;
                Intrinsics.checkNotNullParameter(entity, "entity");
                try {
                    JsonObject jsonObject = (JsonObject) Json.INSTANCE.getGson().fromJson(entity.LIZJ, JsonObject.class);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    JsonElement jsonElement = jsonObject.get("follow_relation");
                    String str = "";
                    if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                        asString = "";
                    }
                    linkedHashMap.put("live_follow_type", asString);
                    JsonElement jsonElement2 = jsonObject.get("anchor_user_id");
                    if (jsonElement2 != null && (asString2 = jsonElement2.getAsString()) != null) {
                        str = asString2;
                    }
                    linkedHashMap.put("bubble_anchor_id", str);
                    return linkedHashMap;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.red27.liv500", "ocol1mp", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.w("LiveMsgReachClient", "onCollectMobParams, parse error", e);
                    return MapsKt__MapsKt.emptyMap();
                }
            }

            @Override // X.InterfaceC1021410cZs
            public final boolean LJIILJJIL(C1021060cZJ entity) {
                int asInt;
                String str;
                String asString;
                Uri uriBuild;
                String string;
                Intrinsics.checkNotNullParameter(entity, "entity");
                try {
                    Json json = Json.INSTANCE;
                    JsonObject jsonObject = (JsonObject) json.getGson().fromJson(entity.LIZJ, JsonObject.class);
                    JsonElement jsonElement = jsonObject.get("follow_relation");
                    if (jsonElement != null) {
                        asInt = jsonElement.getAsInt();
                    } else {
                        asInt = 0;
                    }
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty("live_follow_type", String.valueOf(asInt));
                    if (asInt > 0) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    jsonObject2.addProperty("follow_status", str);
                    Gson gson = json.getGson();
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject3.add("click", jsonObject2);
                    String json2 = gson.toJson((JsonElement) jsonObject3);
                    JsonElement jsonElement2 = jsonObject.get("room_schema");
                    if (jsonElement2 != null && (asString = jsonElement2.getAsString()) != null && (uriBuild = Uri.parse(asString).buildUpon().appendQueryParameter("event_params", json2).build()) != null && (string = uriBuild.toString()) != null && string.length() > 0) {
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        String queryParameter = uriBuild.getQueryParameter("enter_method");
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                        ILiveChannelService iLiveChannelServiceLIZIZ = LiveChannelServiceImpl.LIZIZ();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("enter_method", queryParameter);
                        iLiveChannelServiceLIZIZ.enterLiveChannel(applicationContext, linkedHashMap, queryParameter, null, true, true, LiveTabForceRefreshStyle.REFRESH_FULL);
                        SmartRouter.buildRoute(applicationContext, uriBuild.toString()).open();
                        return true;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.red27.liv500", "onComponentClicked", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.w("LiveMsgReachClient", "onComponentClicked, parse error", e);
                }
                return false;
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIILL(C1013470cN4 c1013470cN4, Object mrContext) {
                Intrinsics.checkNotNullParameter(mrContext, "mrContext");
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIJ(C1021060cZJ entity, int i) {
                Intrinsics.checkNotNullParameter(entity, "entity");
            }

            @Override // X.InterfaceC1021410cZs
            public final String LIZIZ(AbstractC1021500ca1 trigger, C964830b6c params) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                Intrinsics.checkNotNullParameter(params, "params");
                return null;
            }

            @Override // X.InterfaceC1021410cZs
            public final Map<String, Object> LIZJ(C1021350cZm component, C1013470cN4 c1013470cN4) {
                Intrinsics.checkNotNullParameter(component, "component");
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1021410cZs
            public final Map<String, Object> LIZLLL(C1021060cZJ entity, boolean z) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJFF(C1021060cZJ entity, AbstractC1007290cD6 reason) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(reason, "reason");
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIILLIIL(C1021060cZJ entity, DismissReason reason) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(reason, "reason");
            }

            public static void LJIJI(JsonObject jsonObject, C1021060cZJ c1021060cZJ) {
                String asString;
                String asString2;
                String asString3;
                if (Intrinsics.areEqual(c1021060cZJ.LIZ, "tablive_follow_live_bubble")) {
                    String str = c1021060cZJ.LIZLLL;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from_merge", "homepage_tablive");
                    eventMapBuilderNewBuilder.appendParam("enter_method", "homepage_tablive_bubble");
                    eventMapBuilderNewBuilder.appendParam("follow_status", ProfileManager.VERSION);
                    JsonElement jsonElement = jsonObject.get("follow_relation");
                    if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                        asString = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("live_follow_type", asString);
                    JsonElement jsonElement2 = jsonObject.get("room_id");
                    if (jsonElement2 == null || (asString2 = jsonElement2.getAsString()) == null) {
                        asString2 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("room_id", asString2);
                    JsonElement jsonElement3 = jsonObject.get("anchor_user_id");
                    if (jsonElement3 != null && (asString3 = jsonElement3.getAsString()) != null) {
                        str2 = asString3;
                    }
                    eventMapBuilderNewBuilder.appendParam("anchor_id", str2);
                    eventMapBuilderNewBuilder.appendParam("request_id", str);
                    eventMapBuilderNewBuilder.appendParam("action_type", "click");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.xtab.redpoint.LiveMsgReachClient", "com.ss.android.ugc.aweme.xtab.redpoint.LiveMsgReachClient", "logOftenBubbleShow", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)V", "0");
                }
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIIJJI(C1021060cZJ entity, AbstractC1005910cAs result) {
                String insertRoomIds;
                String asString;
                String asString2;
                String strLIZLLL;
                int asInt;
                String asString3;
                String asString4;
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(result, "result");
                try {
                    Json json = Json.INSTANCE;
                    JsonObject jsonObject = (JsonObject) json.getGson().fromJson(entity.LIZJ, JsonObject.class);
                    List listEmptyList = (List) json.getGson().fromJson(jsonObject.get("interpose_room_id"), new TypeToken<List<? extends String>>() { // from class: X.0884
                    }.getType());
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    JsonElement jsonElement = jsonObject.get("insert_room_id_str");
                    String str = "";
                    if (jsonElement == null || (insertRoomIds = jsonElement.getAsString()) == null) {
                        insertRoomIds = "";
                    }
                    boolean z = true;
                    if (insertRoomIds.length() == 0) {
                        insertRoomIds = CollectionsKt___CollectionsKt.joinToString$default(listEmptyList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    }
                    Integer numLJIIZILJ = entity.LJFF.LJIIZILJ();
                    if (numLJIIZILJ == null || numLJIIZILJ.intValue() != 101) {
                        z = false;
                    }
                    String str2 = C932460aGP.LIZ;
                    JsonElement jsonElement2 = jsonObject.get("insert_type");
                    if (jsonElement2 == null || (asString = jsonElement2.getAsString()) == null) {
                        asString = "";
                    }
                    JsonElement jsonElement3 = jsonObject.get("ack_type");
                    if (jsonElement3 == null || (asString2 = jsonElement3.getAsString()) == null) {
                        asString2 = "";
                    }
                    C409410Fui c409410FuiLJIILJJIL = entity.LJFF.LJIILJJIL();
                    if (c409410FuiLJIILJJIL == null || (strLIZLLL = c409410FuiLJIILJJIL.LIZLLL()) == null) {
                        strLIZLLL = "";
                    }
                    Intrinsics.checkNotNullParameter(insertRoomIds, "insertRoomIds");
                    C932460aGP.LIZ = insertRoomIds;
                    C932460aGP.LIZIZ = asString;
                    C932460aGP.LJFF = strLIZLLL;
                    if (!z) {
                        C932460aGP.LIZJ = asString2;
                    }
                    JsonElement jsonElement4 = jsonObject.get("tab_live_sub_id");
                    if (jsonElement4 != null) {
                        asInt = jsonElement4.getAsInt();
                    } else {
                        asInt = -1;
                    }
                    JsonElement jsonElement5 = jsonObject.get("tab_live_sub_name");
                    if (jsonElement5 == null || (asString3 = jsonElement5.getAsString()) == null) {
                        asString3 = "";
                    }
                    JsonElement jsonElement6 = jsonObject.get("tab_live_sub_event");
                    if (jsonElement6 != null && (asString4 = jsonElement6.getAsString()) != null) {
                        str = asString4;
                    }
                    C932460aGP.LIZIZ(asInt, asString3, str);
                    if (Intrinsics.areEqual(entity.LJFF.LJIJ(), "bubble")) {
                        Intrinsics.checkNotNull(jsonObject);
                        LJIJI(jsonObject, entity);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.red27.liv500", "ocom2sho7", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.w("LiveMsgReachClient", "onComponentShown, parse error", e);
                }
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJ(C1021060cZJ oldEntity, C1021060cZJ newEntity, AbstractC1005910cAs result) {
                Intrinsics.checkNotNullParameter(oldEntity, "oldEntity");
                Intrinsics.checkNotNullParameter(newEntity, "newEntity");
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJII(C1021060cZJ entity, int i, C1021070cZK blocked) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(blocked, "blocked");
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIIL(List<String> fetchTabs, C1013470cN4 c1013470cN4, Object mrContext) {
                Intrinsics.checkNotNullParameter(fetchTabs, "fetchTabs");
                Intrinsics.checkNotNullParameter(mrContext, "mrContext");
            }
        };
    }
}
