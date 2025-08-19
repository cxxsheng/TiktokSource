package com.ss.android.ugc.aweme.live.combine.roomenter.enterparam;

import X.C02GP;
import X.C142S;
import X.C1484260ocP;
import X.C2401111IsM;
import X.C909400ZfD;
import X.C921610Zyu;
import X.C922010ZzY;
import X.C924930a4G;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.HeadBubble;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.utils.NearbyStateMobHelper;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.TreasureBoxView;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.live.experiments.ECMountCartVideoOpt;
import com.ss.android.ugc.aweme.live.experiments.ECNotMountCartVideoOpt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class AwemeEnterParam extends C921610Zyu {
    public final Aweme LJIJJLI;

    /* JADX WARN: Removed duplicated region for block: B:138:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x04e6 A[Catch: all -> 0x04fd, TryCatch #3 {all -> 0x04fd, blocks: (B:273:0x04da, B:275:0x04e0, B:278:0x04eb, B:277:0x04e6), top: B:557:0x04da }] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x051f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:568:0x03d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0379 A[SYNTHETIC] */
    @Override // X.C921610Zyu, com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.LiveRoomEnterParam, X.AbstractC922670a0c, X.AbstractC922680a0d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle LIZ(android.os.Bundle r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.AwemeEnterParam.LIZ(android.os.Bundle):android.os.Bundle");
    }

    @Override // X.C921610Zyu, com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.LiveRoomEnterParam, X.AbstractC922680a0d
    public final String LIZIZ() {
        String authorUid = this.LJIJJLI.getAuthorUid();
        if (authorUid == null) {
            User author = this.LJIJJLI.getAuthor();
            if (author != null) {
                authorUid = author.getUid();
            } else {
                authorUid = null;
            }
        }
        if (!StringUtilsKt.isNonNullOrEmpty(authorUid)) {
            return super.LIZIZ();
        }
        return authorUid;
    }

    public final void LJ(Bundle bundle) {
        String str;
        if (Intrinsics.areEqual(this.LJ, "homepage_hot") && (str = this.LJIJJLI.respFrom) != null && LoaderUtils.INSTANCE.isNotNullOrEmpty(str)) {
            bundle.putString("feed_resp_from", this.LJIJJLI.respFrom);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeEnterParam(Aweme aweme) {
        long id;
        Room room;
        super(aweme.getAuthor());
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LJIJJLI = aweme;
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
            this.LJIJ = room;
        }
        Room room2 = this.LJIJ;
        if (room2 != null) {
            id = room2.getId();
        } else {
            User author = aweme.getAuthor();
            if (author != null) {
                id = author.roomId;
            } else {
                id = 0;
            }
        }
        this.LIZ = id;
        if (StringUtilsKt.isNonNullOrEmpty(this.LJI)) {
            this.LJI = aweme.getRequestId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set requestid ");
            sb.append(aweme.getRequestId());
            C1484260ocP.LIZLLL("live_enter_params", StringBuilderCache.release(sb), false);
        }
    }

    public final void LIZLLL(Bundle bundle) throws JSONException {
        String strJoinToString$default;
        JSONObject jSONObject;
        C922010ZzY c922010ZzY;
        List<CoCreatorStruct> list;
        Map<String, String> map;
        RoomAppearance roomAppearance;
        HeadBubble headBubble;
        HeadBubble headBubble2;
        RoomAppearance roomAppearance2;
        List<String> simpleProductIds;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        String uid;
        User author;
        Unit unit;
        String strOptString;
        String uid2;
        User author2;
        bundle.putString("live_reason", this.LJIJJLI.getLiveReaSon());
        User author3 = this.LJIJJLI.getAuthor();
        if (author3 != null && author3.liveStatus == 2) {
            bundle.putString("user_distribution_source", "friend_delegate");
            Aweme aweme = this.LJIJJLI;
            if (aweme == null || (author2 = aweme.getAuthor()) == null || (uid2 = author2.getUid()) == null) {
                uid2 = "";
            }
            bundle.putString("link_user_id", uid2);
        }
        try {
            JSONObject extraInfoJson = this.LJIJJLI.getExtraInfoJson();
            if (extraInfoJson != null && (strOptString = extraInfoJson.optString("hourly_arrived_live_info")) != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("hourly_arrived_live_info", strOptString);
                C909400ZfD.LIZ(bundle, bundle2);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.com14.roo2.ent2.awe15", "pacfeheapar", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Room room = this.LJIJ;
        if (room != null && (roomSpecificSceneTypeInfo = room.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isUnionLiveRoom()) {
            Aweme aweme2 = this.LJIJJLI;
            if (aweme2 == null || (author = aweme2.getAuthor()) == null || (uid = author.getUid()) == null) {
                uid = "";
            }
            bundle.putString("joint_anchor_id", uid);
            bundle.putString("is_joint_room", ProfileManager.VERSION);
        }
        List<String> list2 = C909400ZfD.LIZ;
        C909400ZfD.LIZJ(bundle, new Pair("insert_task_id", this.LJIJJLI.libfinsertTaskId));
        bundle.putString("live.intent.extra.EXTRA_ROOM_ENTER_ACTION", "native");
        ArgumentsBuilder.buildCustomizeAudioRoomArgs(this.LJIJ, bundle);
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
        if (iCommerceServiceCreateICommerceServicebyMonsterPlugin == null || (simpleProductIds = iCommerceServiceCreateICommerceServicebyMonsterPlugin.getSimpleProductIds(this.LJIJJLI)) == null || simpleProductIds.isEmpty()) {
            strJoinToString$default = "";
        } else {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(simpleProductIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            bundle.putString("video_goods_ids", strJoinToString$default);
        }
        String string = bundle.getString("ecom_live_params");
        if (string == null || (jSONObject = C02GP.LIZ(string)) == null) {
            jSONObject = new JSONObject();
        }
        String strOptString2 = jSONObject.optString("favorite_product_id");
        jSONObject.remove("favorite_product_id");
        LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
        if (loaderUtils.isNotNullOrEmpty(strJoinToString$default)) {
            c922010ZzY = (C922010ZzY) ECMountCartVideoOpt.LIZIZ.getValue();
        } else {
            c922010ZzY = (C922010ZzY) ECNotMountCartVideoOpt.LIZIZ.getValue();
        }
        if (!jSONObject.has("related_info")) {
            JSONObject jSONObject2 = new JSONObject();
            LIZJ(strOptString2, strJoinToString$default, jSONObject2, c922010ZzY);
            jSONObject.put("related_info", jSONObject2);
        } else if (jSONObject.optJSONObject("related_info") != null) {
            LIZJ(strOptString2, strJoinToString$default, jSONObject.optJSONObject("related_info"), c922010ZzY);
        }
        String strLIZ = c922010ZzY.LIZ();
        if (strLIZ != null) {
            jSONObject.put("params_version", ProfileManager.VERSION);
            jSONObject.put("jump_schema", strLIZ);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (loaderUtils.isNotNullOrEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            bundle.putString("ecom_live_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        if (bundle.containsKey("homepage_hot_scene")) {
            C909400ZfD.LIZJ(bundle, TuplesKt.to("homepage_hot_scene", bundle.getString("homepage_hot_scene", "")));
        }
        if (!CoCreatorUtils.LJ(this.LJIJJLI)) {
            C909400ZfD.LIZJ(bundle, new Pair("is_co_publish", "0"));
        } else {
            C909400ZfD.LIZJ(bundle, new Pair("is_co_publish", ProfileManager.VERSION));
            CooperationInfoStruct cooperationInfoStruct = this.LJIJJLI.cooperationInfo;
            if (cooperationInfoStruct != null && (list = cooperationInfoStruct.coCreators) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((CoCreatorStruct) obj).inviteStatus == 1) {
                        arrayList.add(obj);
                    }
                }
                List<String> list3 = C909400ZfD.LIZ;
                C909400ZfD.LIZJ(bundle, new Pair("co_publish_author_list", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(400), 30, null)));
            }
        }
        String string2 = bundle.getString("nearby_event_type", "");
        if (LoaderUtils.INSTANCE.isNotNullOrEmpty(string2) && string2 != null) {
            final HashMap map2 = new HashMap();
            C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
            c2401111IsM.LLLLLILLIL().LJFF();
            NearbyStateMobHelper nearbyStateMobHelper = NearbyStateMobHelper.LIZ;
            nearbyStateMobHelper.LJIIJ(string2, this.LJIJJLI, true, new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.AwemeEnterParam$packageFeedHeaderParam$9$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                    String key = str;
                    Intrinsics.checkNotNullParameter(key, "key");
                    map2.put(key, str2);
                    return Unit.INSTANCE;
                }
            });
            c2401111IsM.LLLLLILLIL().LJFF();
            nearbyStateMobHelper.LJIIIIZZ(string2, this.LJIJJLI, true, new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.AwemeEnterParam$packageFeedHeaderParam$9$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                    String key = str;
                    Intrinsics.checkNotNullParameter(key, "key");
                    map2.put(key, str2);
                    return Unit.INSTANCE;
                }
            });
            C909400ZfD.LIZIZ(bundle, map2);
            c2401111IsM.LLLLLILLIL().LJFF();
            nearbyStateMobHelper.LJFF(string2, String.valueOf(this.LIZ), this.LJIJJLI.getAid(), this.LJIJJLI, true, new ALambdaS939S0100000_2(bundle, 51));
            c2401111IsM.LLLLLILLIL().LJFF();
            nearbyStateMobHelper.LIZLLL(string2, String.valueOf(this.LIZ), this.LJIJJLI.getAid(), this.LJIJJLI, true, new ALambdaS939S0100000_2(bundle, 52));
        }
        Room room2 = this.LJIJ;
        if (room2 != null && (roomAppearance = room2.appearance) != null && (headBubble = roomAppearance.bubble) != null) {
            C924930a4G c924930a4G = TreasureBoxView.u;
            if (room2 != null && (roomAppearance2 = room2.appearance) != null) {
                headBubble2 = roomAppearance2.bubble;
            } else {
                headBubble2 = null;
            }
            c924930a4G.getClass();
            if (headBubble2 != null && headBubble2.getType() == 1) {
                Bundle bundle3 = new Bundle();
                bundle3.putString("from_box_area", ProfileManager.VERSION);
                C909400ZfD.LIZ(bundle, bundle3);
                if (C924930a4G.LIZ(headBubble)) {
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("auto_open_task_panel_source", "feed_livehead");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.com14.roo2.ent2.awe15", "pacfeheapar", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    C909400ZfD.LJFF(bundle, jSONObject3);
                }
            }
        }
        LJ(bundle);
        if (Intrinsics.areEqual(this.LJ, "homepage_follow") && (map = C142S.LIZIZ) != null) {
            C909400ZfD.LIZIZ(bundle, map);
        }
    }

    public static void LIZJ(String str, String str2, JSONObject jSONObject, C922010ZzY c922010ZzY) throws JSONException {
        if (jSONObject != null) {
            if (str != null && LoaderUtils.INSTANCE.isNotNullOrEmpty(str)) {
                jSONObject.put("favorite_product_id", str);
            }
            Map<String, Object> mapLIZIZ = c922010ZzY.LIZIZ();
            if (mapLIZIZ != null) {
                jSONObject.put("video_product_id", str2);
                jSONObject.put("related_config", new JSONArray().put(new JSONObject(mapLIZIZ)));
            }
        }
    }
}
