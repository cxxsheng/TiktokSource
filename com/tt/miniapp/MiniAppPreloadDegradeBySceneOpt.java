package com.tt.miniapp;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppPreloadDegradeBySceneOpt {
    public static final MiniAppPreloadDegradeBySceneOpt INSTANCE = new MiniAppPreloadDegradeBySceneOpt();
    public static final Lazy preloadDegradeBySceneJo$delegate = LazyKt__LazyJVMKt.lazy((MiniAppPreloadDegradeBySceneOpt$preloadDegradeBySceneJo$2) new Function0<JSONObject>() { // from class: com.tt.miniapp.MiniAppPreloadDegradeBySceneOpt$preloadDegradeBySceneJo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            if (bdpHostSettingService != null) {
                return bdpHostSettingService.getSettingJson("bdp_preload_degrade_by_scene");
            }
            return null;
        }
    });
    public static final Lazy lynxCommonDegradeEnable$delegate = LazyKt__LazyJVMKt.lazy((MiniAppPreloadDegradeBySceneOpt$lynxCommonDegradeEnable$2) new Function0<Boolean>() { // from class: com.tt.miniapp.MiniAppPreloadDegradeBySceneOpt$lynxCommonDegradeEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zOptBoolean;
            JSONObject settingJson;
            BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            if (bdpHostSettingService != null && (settingJson = bdpHostSettingService.getSettingJson("bdp_preload_degrade_by_lynx")) != null) {
                zOptBoolean = settingJson.optBoolean("common_degrade_enable");
            } else {
                zOptBoolean = false;
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy bdpHostProcessAb$delegate = LazyKt__LazyJVMKt.lazy((MiniAppPreloadDegradeBySceneOpt$bdpHostProcessAb$2) new Function0<JSONObject>() { // from class: com.tt.miniapp.MiniAppPreloadDegradeBySceneOpt$bdpHostProcessAb$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_host_process_ab");
        }
    });
    public static final Lazy hostProcessAbOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(493));

    private final boolean getLynxCommonDegradeEnable() {
        return ((Boolean) lynxCommonDegradeEnable$delegate.getValue()).booleanValue();
    }

    private final JSONObject getPreloadDegradeBySceneJo() {
        return (JSONObject) preloadDegradeBySceneJo$delegate.getValue();
    }

    public final JSONObject getBdpHostProcessAb() {
        return (JSONObject) bdpHostProcessAb$delegate.getValue();
    }

    public final boolean getHostProcessAbOpt() {
        return ((Boolean) hostProcessAbOpt$delegate.getValue()).booleanValue();
    }

    public final boolean switchHostModeByScene(SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        JSONObject bdpHostProcessAb = getBdpHostProcessAb();
        if (bdpHostProcessAb == null) {
            return false;
        }
        JSONArray jSONArrayOptJSONArray = bdpHostProcessAb.optJSONArray("list");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String key = jSONArrayOptJSONArray.optString(i);
                MiniAppPreloadDegradeBySceneOpt miniAppPreloadDegradeBySceneOpt = INSTANCE;
                Intrinsics.checkNotNullExpressionValue(key, "key");
                if (miniAppPreloadDegradeBySceneOpt.matchSceneTemplate(key, schemaInfo)) {
                    return true;
                }
            }
        }
        if (!exists(bdpHostProcessAb, Scene.SCENE_SERVICE, schemaInfo.getScene()) && !exists(bdpHostProcessAb, "launch_from", schemaInfo.getLaunchFrom()) && !exists(bdpHostProcessAb, "location", schemaInfo.getLocation())) {
            return false;
        }
        return true;
    }

    public final void configPreloadDegrade(BdpAppPreloadEntity bdpAppPreloadEntity, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        if (configPreloadDegradeByLynx(bdpAppPreloadEntity, extraParams)) {
            return;
        }
        configPreloadDegradeByScene(bdpAppPreloadEntity, extraParams);
    }

    private final boolean configPreloadDegradeByLynx(BdpAppPreloadEntity bdpAppPreloadEntity, ExtraParams extraParams) {
        SchemaInfo schemaInfo;
        if (!getLynxCommonDegradeEnable() || extraParams.isDegrade() || bdpAppPreloadEntity == null || (schemaInfo = bdpAppPreloadEntity.getSchemaInfo()) == null) {
            return false;
        }
        if (schemaInfo.isAnnieApp()) {
            extraParams.updatePreloadDegradeReason("_pure_annie__strategy_common_");
            return true;
        }
        Map<String, String> startPageQuery = schemaInfo.getStartPageQuery();
        if (startPageQuery != null && Intrinsics.areEqual(startPageQuery.get("page_render_type"), "annie")) {
            extraParams.updatePreloadDegradeReason("_mix_annie__strategy_common_");
            return true;
        }
        return false;
    }

    private final boolean strEq(String str, String str2) {
        if (!Intrinsics.areEqual("*", str) || !TextUtils.isEmpty(str2)) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && TextUtils.equals(str, str2)) {
                return true;
            }
            return false;
        }
        return true;
    }

    private final boolean matchScene(JSONObject jSONObject, SchemaInfo schemaInfo) {
        if (!strEq(jSONObject.optString(Scene.SCENE_SERVICE), schemaInfo.getScene()) || !strEq(jSONObject.optString("launch_from"), schemaInfo.getLaunchFrom()) || !strEq(jSONObject.optString("location"), schemaInfo.getLocation())) {
            if (strEq(jSONObject.optString("entrance_from"), schemaInfo.getEntranceForm()) && strEq(jSONObject.optString("enter_from_merge"), schemaInfo.getEnterFromMerge()) && strEq(jSONObject.optString("enter_position"), schemaInfo.getEnterPosition())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void configPreloadDegradeByScene(BdpAppPreloadEntity bdpAppPreloadEntity, ExtraParams extraParams) {
        JSONObject preloadDegradeBySceneJo;
        SchemaInfo schemaInfo;
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        if (bdpAppPreloadEntity == null || (preloadDegradeBySceneJo = getPreloadDegradeBySceneJo()) == null || (schemaInfo = bdpAppPreloadEntity.getSchemaInfo()) == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = preloadDegradeBySceneJo.optJSONObject("list");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "degradeJo.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && INSTANCE.matchSceneTemplate(next, schemaInfo)) {
                    String reason = jSONObjectOptJSONObject.optString(next);
                    if (!TextUtils.isEmpty(reason)) {
                        Intrinsics.checkNotNullExpressionValue(reason, "reason");
                        extraParams.updatePreloadDegradeReason(reason);
                        return;
                    }
                }
            }
        }
        JSONArray jSONArrayOptJSONArray = preloadDegradeBySceneJo.optJSONArray("scene_list");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject2 != null && matchScene(jSONObjectOptJSONObject2, schemaInfo)) {
                String reason2 = jSONObjectOptJSONObject2.optString(MiPushCommandMessage.KEY_REASON);
                if (!TextUtils.isEmpty(reason2)) {
                    Intrinsics.checkNotNullExpressionValue(reason2, "reason");
                    extraParams.updatePreloadDegradeReason(reason2);
                    return;
                }
            }
        }
    }

    private final boolean matchSceneTemplate(String str, SchemaInfo schemaInfo) {
        List listSplit$default;
        try {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"#"}, false, 0, 6, (Object) null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.min145", "matscetem", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (listSplit$default.size() < 3) {
            return false;
        }
        if (strEq((String) listSplit$default.get(0), schemaInfo.getScene()) && strEq((String) listSplit$default.get(1), schemaInfo.getLaunchFrom()) && strEq((String) listSplit$default.get(2), schemaInfo.getLocation())) {
            return true;
        }
        if (strEq((String) listSplit$default.get(0), schemaInfo.getEntranceForm()) && strEq((String) listSplit$default.get(1), schemaInfo.getEnterFromMerge())) {
            if (strEq((String) listSplit$default.get(2), schemaInfo.getEnterPosition())) {
                return true;
            }
        }
        return false;
    }

    private final boolean exists(JSONObject jSONObject, String str, String str2) {
        JSONArray jSONArrayOptJSONArray;
        if (str2.length() > 0 && (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                if (TextUtils.equals(str2, jSONArrayOptJSONArray.optString(i))) {
                    return true;
                }
            }
        }
        return false;
    }
}
