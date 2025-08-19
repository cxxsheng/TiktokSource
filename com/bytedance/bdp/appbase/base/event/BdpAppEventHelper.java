package com.bytedance.bdp.appbase.base.event;

import X.C5644021v;
import android.app.Application;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpAppEventHelper {
    public static final BdpAppEventHelper INSTANCE = new BdpAppEventHelper();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BdpAppEventHelper$baseContext$2) new Function0<Application>() { // from class: com.bytedance.bdp.appbase.base.event.BdpAppEventHelper$baseContext$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Application invoke() {
            return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((BdpAppEventHelper$compensateEntranceForm$2) new Function0<Boolean>() { // from class: com.bytedance.bdp.appbase.base.event.BdpAppEventHelper$compensateEntranceForm$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zOptBoolean;
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_event_new_scene_config");
            if (settingJson != null) {
                zOptBoolean = settingJson.optBoolean("compensate_entrance_form");
            } else {
                zOptBoolean = true;
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((BdpAppEventHelper$removeCommonKeySet$2) new Function0<HashSet<C5644021v>>() { // from class: com.bytedance.bdp.appbase.base.event.BdpAppEventHelper$removeCommonKeySet$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashSet<C5644021v> invoke() {
            JSONArray jSONArrayOptJSONArray;
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_plugin_sdk_experiment_ab_v2");
            HashSet<C5644021v> hashSet = new HashSet<>();
            if (settingJson != null && (jSONArrayOptJSONArray = settingJson.optJSONArray("remove_common_params")) != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String entrance = jSONObjectOptJSONObject.optString("entrance");
                        String scene = jSONObjectOptJSONObject.optString(Scene.SCENE_SERVICE);
                        String position = jSONObjectOptJSONObject.optString("position");
                        String key = jSONObjectOptJSONObject.optString("key");
                        Intrinsics.checkNotNullExpressionValue(entrance, "entrance");
                        Intrinsics.checkNotNullExpressionValue(scene, "scene");
                        Intrinsics.checkNotNullExpressionValue(position, "position");
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        hashSet.add(new C5644021v(entrance, scene, position, key));
                    }
                }
            }
            return hashSet;
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:28:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x02d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x028b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x027e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LJFF(com.bytedance.bdp.bdpbase.schema.SchemaInfo r48, com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r49) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.base.event.BdpAppEventHelper.LJFF(com.bytedance.bdp.bdpbase.schema.SchemaInfo, com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo):java.util.Map");
    }

    public static boolean LJI() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static String LJII() throws IOException {
        String curProcessName = ProcessUtil.getCurProcessName(BdpBaseApp.getApplication());
        if (curProcessName == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(curProcessName);
        sb.append('(');
        sb.append(Process.myPid());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final JSONObject getNetworkCommonParams() throws JSONException {
        int i;
        int i2;
        try {
            Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            boolean zCheckIsVpnOn = ((BdpBpeaDeviceInfoService) BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class)).checkIsVpnOn();
            BdpBpeaDeviceInfoService bdpBpeaDeviceInfoService = (BdpBpeaDeviceInfoService) BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
            Intrinsics.checkNotNullExpressionValue(context, "context");
            String newNetType = bdpBpeaDeviceInfoService.getNewNetType(context, "bpea-miniapp_bdpAppEventHelper_getNetworkType");
            JSONObject jSONObject = new JSONObject();
            if (zCheckIsVpnOn) {
                i = 1;
            } else {
                i = 0;
            }
            JSONObject jSONObjectPut = jSONObject.put("is_vpn_on", i);
            if (NetUtil.isNetworkAvailable(context)) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("net_available", i2).put("net_type", newNetType);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "JSONObject()\n           …PARAMS_NET_TYPE, netType)");
            return jSONObjectPut2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ev.bdp29", "gnetcomp", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("BdpAppEventHelper", e);
            return new JSONObject();
        }
    }

    public static String LJIIIIZZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    @JvmStatic
    public static final JSONObject getCommonParamsJSON(IAppInfo iAppInfo) {
        JSONObject jSONObject = new JSONObject();
        combineCommonParamsToJson(iAppInfo, jSONObject);
        return jSONObject;
    }

    @JvmStatic
    public static final void combineCommonParamsToJson(IAppInfo iAppInfo, JSONObject o) {
        SchemaInfo schemeInfo;
        Intrinsics.checkNotNullParameter(o, "o");
        MetaInfo metaInfo = null;
        if (iAppInfo != null) {
            schemeInfo = iAppInfo.getSchemeInfo();
            metaInfo = iAppInfo.getMetaInfo();
        } else {
            schemeInfo = null;
        }
        combineCommonParamsToJson(schemeInfo, metaInfo, o);
    }

    @JvmStatic
    public static final JSONObject getCommonParamsJSON(SchemaInfo schemaInfo, MetaInfo metaInfo) {
        JSONObject jSONObject = new JSONObject();
        combineCommonParamsToJson(schemaInfo, metaInfo, jSONObject);
        return jSONObject;
    }

    @JvmStatic
    public static final boolean isMicroGame(MetaInfo metaInfo, SchemaInfo schemaInfo) {
        int techType = getTechType(metaInfo, schemaInfo);
        if (techType != 2 && techType != 7 && techType != 17 && techType != 30) {
            return false;
        }
        return true;
    }

    public static void LIZ(Map map, JSONObject jSONObject) {
        ArrayList<String> commonParamsList = ((BdpEventService) BdpManager.getInst().getService(BdpEventService.class)).getCommonParamsList();
        Intrinsics.checkNotNullExpressionValue(commonParamsList, "commonParamsList");
        Iterator<String> it = commonParamsList.iterator();
        while (it.hasNext()) {
            String it2 = it.next();
            if (jSONObject.has(it2)) {
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                ((HashMap) map).put(it2, jSONObject.opt(it2));
            }
        }
    }

    public static void LIZJ(Map map, JSONObject jSONObject) {
        if (jSONObject.has("user_task_state")) {
            ((HashMap) map).put("user_task_state", jSONObject.optString("user_task_state"));
        }
        if (jSONObject.has("btn_state")) {
            ((HashMap) map).put("btn_state", jSONObject.optString("btn_state"));
        }
    }

    public static void LIZLLL(Map map, JSONObject jSONObject) {
        if (jSONObject.has("is_widget_badget")) {
            ((HashMap) map).put("is_widget_badget", jSONObject.opt("is_widget_badget"));
        }
        if (jSONObject.has("badge_info")) {
            ((HashMap) map).put("badge_info", jSONObject.opt("badge_info"));
        }
    }

    @JvmStatic
    public static final String getParamsForSpecial(int i, SchemaInfo schemaInfo) {
        if (schemaInfo != null && schemaInfo.getSandboxMode()) {
            return "sandbox";
        }
        if (i != 2 && i != 7 && i != 30) {
            if (i != 16) {
                if (i != 17) {
                    return "micro_app";
                }
                return "micro_game";
            }
            return "sonic_game";
        }
        return "micro_game";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int getTechType(com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r3, com.bytedance.bdp.bdpbase.schema.SchemaInfo r4) {
        /*
            r2 = 2
            if (r3 == 0) goto Ld
            int r0 = r3.mixType
            if (r0 <= 0) goto L8
            return r2
        L8:
            int r0 = r3.type
            if (r0 <= 0) goto L22
            return r0
        Ld:
            if (r4 == 0) goto L33
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.minigame.merge.appbase.core.IBdpInfraGameService> r0 = com.bytedance.minigame.merge.appbase.core.IBdpInfraGameService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.minigame.merge.appbase.core.IBdpInfraGameService r0 = (com.bytedance.minigame.merge.appbase.core.IBdpInfraGameService) r0
            int r0 = r0.getTechType(r4)
            if (r0 <= 0) goto L28
            return r0
        L22:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 == 0) goto Ld
            if (r4 == 0) goto L33
        L28:
            int r0 = r4.getTechType()
            if (r0 <= 0) goto L33
            int r0 = r4.getTechType()
            return r0
        L33:
            com.bytedance.bdp.appbase.base.event.BdpAppEventHelper r0 = com.bytedance.bdp.appbase.base.event.BdpAppEventHelper.INSTANCE
            r0.getClass()
            kotlin.Lazy r0 = com.bytedance.bdp.appbase.base.event.BdpAppEventHelper.LIZ
            java.lang.Object r0 = r0.getValue()
            android.content.Context r0 = (android.content.Context) r0
            boolean r0 = com.bytedance.bdp.bdpbase.util.ProcessUtil.isMiniGameProcess(r0)
            if (r0 == 0) goto L47
            return r2
        L47:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.base.event.BdpAppEventHelper.getTechType(com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo, com.bytedance.bdp.bdpbase.schema.SchemaInfo):int");
    }

    public static void LIZIZ(Map map, JSONObject jSONObject) {
        if (jSONObject.has("has_product_pic")) {
            ((HashMap) map).put("has_product_pic", jSONObject.opt("has_product_pic"));
        }
        if (jSONObject.has("has_product_title")) {
            ((HashMap) map).put("has_product_title", jSONObject.opt("has_product_title"));
        }
        if (jSONObject.has("price_tag")) {
            ((HashMap) map).put("price_tag", jSONObject.opt("price_tag"));
        }
        if (jSONObject.has("category_rank")) {
            ((HashMap) map).put("category_rank", jSONObject.opt("category_rank"));
        }
        if (jSONObject.has("expiration_date")) {
            ((HashMap) map).put("expiration_date", jSONObject.opt("expiration_date"));
        }
        if (jSONObject.has("available_cnt")) {
            ((HashMap) map).put("available_cnt", jSONObject.opt("available_cnt"));
        }
        if (jSONObject.has("has_complement")) {
            ((HashMap) map).put("has_complement", jSONObject.opt("has_complement"));
        }
        if (jSONObject.has("original_price")) {
            ((HashMap) map).put("original_price", jSONObject.opt("original_price"));
        }
    }

    public static void LJ(SchemaInfo schemaInfo, Map map) {
        String entranceForm = schemaInfo.getEntranceForm();
        String scene = schemaInfo.getScene();
        String enterPosition = schemaInfo.getEnterPosition();
        Set set = (Set) LIZJ.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            C5644021v c5644021v = (C5644021v) obj;
            if (Intrinsics.areEqual(c5644021v.LIZ, "*") || Intrinsics.areEqual(c5644021v.LIZ, entranceForm)) {
                if (Intrinsics.areEqual(c5644021v.LIZIZ, "*") || Intrinsics.areEqual(c5644021v.LIZIZ, scene)) {
                    if (Intrinsics.areEqual(c5644021v.LIZJ, "*") || Intrinsics.areEqual(c5644021v.LIZJ, enterPosition)) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(((C5644021v) it.next()).LIZLLL);
        }
        Iterator it2 = ((HashMap) map).entrySet().iterator();
        while (it2.hasNext()) {
            if (hashSet.contains(((Map.Entry) it2.next()).getKey())) {
                it2.remove();
            }
        }
    }

    @JvmStatic
    public static final void combineCommonParamsToJson(SchemaInfo schemaInfo, MetaInfo metaInfo, JSONObject o) {
        Intrinsics.checkNotNullParameter(o, "o");
        INSTANCE.getClass();
        for (Map.Entry entry : ((HashMap) LJFF(schemaInfo, metaInfo)).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                value = "";
            }
            try {
                o.put(str, value);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ev.bdp29", "com14comptj", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("BdpAppEventHelper", e);
            }
        }
    }
}
