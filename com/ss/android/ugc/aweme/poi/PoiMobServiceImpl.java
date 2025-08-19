package com.ss.android.ugc.aweme.poi;

import X.AbstractC1023460cdB;
import X.C1002310c54;
import X.C1489200okN;
import X.C1489940olZ;
import X.C1504080p8N;
import X.C1534150pus;
import X.C1534170puu;
import X.C160M;
import X.C167J;
import X.C168Y;
import X.C16EO;
import X.C18S2;
import X.C20745915zy;
import X.C207613165w;
import X.C439640H5r;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.poi.model.PoiOperationType;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.monitor.PoiMonitorScenes;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSettingEntity;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.PoiPureAwemeFeedModel;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiMobServiceImpl implements IPoiMobService {
    public static volatile PoiMobServiceImpl LIZIZ;
    public String LIZ = "";

    public static PoiMobServiceImpl LJJIJL() {
        if (LIZIZ == null) {
            synchronized (PoiMobServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PoiMobServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final String LJJIIJ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJIIJ() {
        String strLIZ = C439640H5r.LIZ(PoiMonitorScenes.POI_DETAIL_PAGE_MONITOR);
        C1489200okN.LIZ.getClass();
        C1489200okN.LIZIZ = strLIZ;
    }

    public static IPoiMobService LJJIJIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiMobService.class, false);
        if (serviceFromMap != null) {
            return (IPoiMobService) serviceFromMap;
        }
        return LJJIJL();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LIZ() {
        C1534150pus.LIZJ.getClass();
        C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
        c1534150pusLIZ.getClass();
        c1534150pusLIZ.LIZ(PoiOperationType.SAVE_DRAFT, "");
        c1534150pusLIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LIZIZ() {
        C1534150pus.LIZJ.getClass();
        C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
        c1534150pusLIZ.getClass();
        c1534150pusLIZ.LIZ(PoiOperationType.GIVE_UP_POST, "");
        c1534150pusLIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LIZJ() {
        C1534150pus.LIZJ.getClass();
        C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
        c1534150pusLIZ.getClass();
        c1534150pusLIZ.LIZ(PoiOperationType.POST, "");
        c1534150pusLIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final Boolean LJIJI() {
        PoiVideoSetting.LIZ.getClass();
        PoiVideoSettingEntity poiVideoSettingEntityLJFF = PoiVideoSetting.LJFF();
        if (poiVideoSettingEntityLJFF != null) {
            return poiVideoSettingEntityLJFF.LJII();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJIILL(Aweme aweme) {
        PoiMobUtils.LJJIJIIJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final String LJIIZILJ(String str) {
        return C18S2.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJIJJLI(Aweme aweme) {
        C167J.LIZ.LJI(aweme, "comment_ad");
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void setUserType(String userTypeLabel) {
        Intrinsics.checkNotNullParameter(userTypeLabel, "userTypeLabel");
        this.LIZ = userTypeLabel;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final String LJIILJJIL(String srcStr) {
        Intrinsics.checkNotNullParameter(srcStr, "srcStr");
        return C18S2.LIZIZ(srcStr, true);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJIILLIIL(C20745915zy params) {
        Intrinsics.checkNotNullParameter(params, "params");
        PoiMobUtils.LJJII(params);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJJ(C20745915zy params) {
        Intrinsics.checkNotNullParameter(params, "params");
        PoiMobUtils.LJJIFFI(params);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJJIIJZLJL(C20745915zy params) {
        Intrinsics.checkNotNullParameter(params, "params");
        PoiMobUtils.LJJIII(params);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final EventMapBuilder LJI(Aweme aweme) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1489940olZ c1489940olZ = new C1489940olZ(aweme);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        PoiMobUtils.LJFF(c1489940olZ, new C168Y("", eventMapBuilderNewBuilder), true);
        return eventMapBuilderNewBuilder;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final String LJIIJJI(Aweme aweme) {
        if (PoiMobUtils.LJIILL(aweme) != null) {
            return String.valueOf(PoiMobUtils.LJIILL(aweme));
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJII(C20745915zy params) {
        Intrinsics.checkNotNullParameter(params, "params");
        PoiMobUtils poiMobUtils = PoiMobUtils.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("city_info", C16EO.LJI());
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, params.LJIJI);
        eventMapBuilderNewBuilder.appendParam("display", params.LJIJJ);
        eventMapBuilderNewBuilder.appendParam("enter_from", params.LIZLLL);
        if (!TextUtils.isEmpty(params.LJIJ)) {
            eventMapBuilderNewBuilder.appendParam("poi_channel", params.LJIJ);
        }
        eventMapBuilderNewBuilder.appendParam("rank_index", params.LJIJJLI);
        if (!TextUtils.isEmpty(params.LJIL)) {
            eventMapBuilderNewBuilder.appendParam("banner_id", params.LJIL);
        }
        eventMapBuilderNewBuilder.appendParam("insert_task_id", params.LJJJI);
        C207613165w.LIZJ(params, "dual_card_click", eventMapBuilderNewBuilder);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final HashMap<String, String> LJJIII(Aweme aweme) {
        String str;
        String lifeShareExt;
        if (aweme == null) {
            return new HashMap<>();
        }
        HashMap<String, String> map = new HashMap<>();
        PoiStruct poiStruct = aweme.getPoiStruct();
        if (poiStruct != null) {
            Pair[] pairArr = new Pair[3];
            String str2 = poiStruct.poiId;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            pairArr[0] = TuplesKt.to("poi_id", str2);
            pairArr[1] = TuplesKt.to("poi_backend_type", poiStruct.getBackendTypeCode());
            if (C160M.LIZIZ(poiStruct)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[2] = TuplesKt.to("poi_device_samecity", str);
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            ShareInfo shareInfo = poiStruct.shareInfo;
            if (shareInfo != null && (lifeShareExt = shareInfo.getLifeShareExt()) != null) {
                str3 = lifeShareExt;
            }
            mapHashMapOf.put("life_share_ext", str3);
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e7 A[PHI: r12
      0x00e7: PHI (r12v3 java.lang.String) = (r12v1 java.lang.String), (r12v1 java.lang.String), (r12v1 java.lang.String), (r12v4 java.lang.String) binds: [B:23:0x006c, B:30:0x008f, B:37:0x00c7, B:43:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00e7 -> B:49:0x00f0). Please report as a decompilation issue!!! */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> LJFF(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.PoiMobServiceImpl.LJFF(java.lang.String):java.util.HashMap");
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final String LJIJ(LocationResult locationResult, PoiStruct poiStruct) {
        return PoiMobUtils.LJIILLIIL(locationResult, poiStruct);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final String[] LJJIIZ(LocationResult locationResult, PoiStruct poiStruct) {
        return PoiMobUtils.LJIJ(locationResult, poiStruct);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJIJJ(EventMapBuilder builder, Aweme aweme) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        PoiMobUtils.LJFF(new C1489940olZ(aweme), new C168Y("", builder), true);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJJI(Bundle bundle, JSONObject builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        PoiMobUtils.LJFF(new C1489940olZ(bundle), new C168Y("", builder), true);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJJII(Aweme aweme, Map builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        PoiMobUtils.LJFF(new C1489940olZ(aweme), new C168Y("", (Map<String, String>) builder), true);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJJIIZI(JSONObject builder, Aweme aweme) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        PoiMobUtils.LJFF(new C1489940olZ(aweme), new C168Y("", builder), true);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJJIJIIJIL(EventMapBuilder builder, PoiStruct poiStruct) {
        String str;
        String lifeShareExt;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (poiStruct == null) {
            return;
        }
        ShareInfo shareInfo = poiStruct.shareInfo;
        if (shareInfo != null && (lifeShareExt = shareInfo.getLifeShareExt()) != null) {
            builder.appendParam("life_share_ext", lifeShareExt);
        }
        builder.appendParam("poi_id", poiStruct.poiId);
        builder.appendParam("poi_backend_type", poiStruct.getBackendTypeCode());
        if (C160M.LIZIZ(poiStruct)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        builder.appendParam("poi_device_samecity", str);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LIZLLL(JSONObject builder, Aweme aweme) throws JSONException {
        JSONObject jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(builder, "builder");
        PoiMobUtils poiMobUtils = PoiMobUtils.LIZ;
        if (aweme != null && aweme.isLifeItem) {
            try {
                String strOptString = builder.optString("life_extra_info");
                if (ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(strOptString)) {
                    jSONObject = new JSONObject(strOptString);
                } else {
                    jSONObject = new JSONObject("{}");
                }
                JSONObject jSONObjectLJIIIIZZ = PoiMobUtils.LJIIIIZZ(jSONObject, aweme);
                if (jSONObjectLJIIIIZZ != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIIIZZ);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                builder.put("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mob.poi17", "buildLifeExtraInfoParams", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(com.ss.android.ugc.aweme.feed.model.Aweme r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.poi.mob.PoiMobUtils r0 = com.ss.android.ugc.aweme.poi.mob.PoiMobUtils.LIZ
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r5 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            r5.appendParam(r0, r8)
            if (r7 == 0) goto L5a
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r7.getAnchorInfo()
            if (r0 == 0) goto L51
            java.lang.String r0 = r0.getLogExtra()
            if (r0 == 0) goto L4f
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L40
            r3.<init>(r0)     // Catch: java.lang.Exception -> L40
            java.util.Iterator r2 = r3.keys()
            java.lang.String r0 = "keys(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
        L2c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4f
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = r3.optString(r1)
            r5.appendParam(r1, r0)
            goto L2c
        L40:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.p.mob.poi17"
            java.lang.String r0 = "mobCommentSuperviewShow"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L4f:
            if (r7 == 0) goto L5a
        L51:
            java.lang.String r1 = "aweme_type"
            int r0 = r7.getAwemeType()
            r5.appendParam(r1, r0)
        L5a:
            java.util.Map r1 = r5.builder()
            java.lang.String r0 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "life_comment_superview_show"
            X.C1002310c54.LIZJ(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.PoiMobServiceImpl.LJIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJJIJ(AbstractC1023460cdB<?, ?> abstractC1023460cdB, String str) {
        PoiPureAwemeFeedModel poiPureAwemeFeedModel;
        String str2;
        if ((abstractC1023460cdB instanceof PoiPureAwemeFeedModel) && (poiPureAwemeFeedModel = (PoiPureAwemeFeedModel) abstractC1023460cdB) != null) {
            if (str == null) {
                str = "";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("poi_id", (String) null);
            eventMapBuilderNewBuilder.appendParam("poi_backend_type", (String) null);
            if (TextUtils.isEmpty(poiPureAwemeFeedModel.b)) {
                str2 = "0";
            } else {
                str2 = poiPureAwemeFeedModel.b;
            }
            eventMapBuilderNewBuilder.appendParam("has_self_video", str2);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("enter_poi_detail_self_video", mapBuilder);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJIILIIL(PoiStruct poiStruct, String str, EventMapBuilder eventMapBuilder) {
        C207613165w.LJ(poiStruct, str, eventMapBuilder);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void onEventV3IncludingPoiParams(Aweme aweme, String str, EventMapBuilder eventMapBuilder) {
        C207613165w.LIZIZ(aweme, str, eventMapBuilder);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJIIIZ(Aweme aweme, String str, String str2) throws JSONException {
        C167J.LIZ.LJFF(aweme, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJIIL(Aweme aweme, String str, String str2) {
        C167J.LIZ.LJ(aweme, "comment_ad", str, str2);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJJIFFI(SimplePoiInfoStruct simplePoiInfoStruct, String str, EventMapBuilder eventMapBuilder) {
        if (simplePoiInfoStruct != null) {
            if (!TextUtils.isEmpty(simplePoiInfoStruct.getPoiBackendType())) {
                eventMapBuilder.appendParam("poi_backend_type", simplePoiInfoStruct.getPoiBackendType());
            }
            C207613165w.LIZ(simplePoiInfoStruct.getCityCode(), eventMapBuilder);
        }
        C1002310c54.LIZJ(str, eventMapBuilder.builder());
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJIIIIZZ(Aweme aweme, String str, boolean z) {
        String str2;
        PoiMobUtils.LIZ.getClass();
        String strLJIILJJIL = PoiMobUtils.LJIILJJIL(aweme);
        int i = 0;
        if ((strLJIILJJIL != null && ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(strLJIILJJIL)) || aweme.isLifeItem) {
            if (z) {
                i = 2;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str);
            eventMapBuilderNewBuilder.appendParam("item_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("hide_reason", i);
            eventMapBuilderNewBuilder.appendParam("life_anchor_type", strLJIILJJIL);
            if (aweme.isLifeItem) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("has_life_anchor", str2);
            eventMapBuilderNewBuilder.appendParam("aweme_type", Integer.valueOf(aweme.getAwemeType()));
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("life_anchor_superview_show", mapBuilder);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void onEventV3JsonIncludingPoiParams(Aweme aweme, String eventName, EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (aweme != null) {
            builder.appendParam("poi_backend_type", C16EO.LJFF(aweme));
            if (aweme.getPoiStruct() != null) {
                C1504080p8N.LIZ(aweme.getPoiStruct().getCityCode(), builder);
                builder.appendParam("poi_id", aweme.getPoiStruct().getPoiId());
                builder.appendParam("poi_type", aweme.getPoiStruct().getTypeCode());
            }
        }
        C1002310c54.LIZLLL(eventName, C16EO.LJJJJLL(builder.builder()));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJ(Aweme aweme, String str, String str2, String str3) throws JSONException {
        C167J.LIZ.LIZLLL(aweme, str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMobService
    public final void LJJIJIIJI(String str, int i, Aweme aweme, String str2) {
        CommonAnchorStruct commonAnchorStruct;
        if (aweme == null || (commonAnchorStruct = aweme.commonAnchor) == null || commonAnchorStruct.basicInfo == null) {
            PoiMobUtils.LJJIIZI(str, i, aweme, str2);
        }
    }
}
