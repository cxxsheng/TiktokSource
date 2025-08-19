package com.tt.miniapphost;

import X.C483300Iqb;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.util.MiniAppSchemaParseHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleBizPair;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.distribute.BdpDistributeMobParam;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.process.HostProcessBridge;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class EventHelper {
    public static final List<String> COPY_KEY_LIST;
    public static String sProcessFlag;

    public static void mpFsTransferStart() {
        Event.Builder builder = Event.builder("mp_fs_transfer_start");
        builder.kv("_param_for_special", "micro_app");
        builder.flush();
    }

    public static String getProcess() {
        if (sProcessFlag == null) {
            synchronized ("tma_EventHelper") {
                if (sProcessFlag == null) {
                    String curProcessName = ProcessUtils.getCurProcessName(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());
                    if (curProcessName == null) {
                        curProcessName = "";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(curProcessName);
                    sb.append("(");
                    sb.append(Process.myPid());
                    sb.append(")");
                    sProcessFlag = StringBuilderCache.release(sb);
                }
            }
        }
        return sProcessFlag;
    }

    static {
        ArrayList arrayList = new ArrayList();
        COPY_KEY_LIST = arrayList;
        arrayList.add("lib_version");
        arrayList.add("lib_version");
        arrayList.add("miniapp_sdk_version");
        arrayList.add("js_engine_version");
        arrayList.add("dora_version");
        arrayList.add("_param_for_special");
        arrayList.add("mp_id");
        arrayList.add("mp_gid");
        arrayList.add("mp_name");
        arrayList.add("launch_from");
        arrayList.add(Scene.SCENE_SERVICE);
        arrayList.add("sub_scene");
        arrayList.add("bdp_log");
        arrayList.add("location");
        arrayList.add("biz_location");
        arrayList.add("tech_type");
        arrayList.add("group_id");
        arrayList.add("room_id");
        arrayList.add("poi_id");
        arrayList.add("ad_id");
        arrayList.add("cid");
        arrayList.add("entrance_spu_id");
        arrayList.add("entrance_product_id");
        arrayList.add("enter_source");
        arrayList.add("poi_enter_page");
        arrayList.add("detail_enter_page");
        arrayList.add("detail_enter_method");
    }

    public static void mpPermissionAccessRecordClick(BdpAppContext bdpAppContext) {
        Event.builder("mp_permission_access_record_click", bdpAppContext, null, null).flush();
    }

    public static void mpScreenShotRequest(BdpAppContext bdpAppContext) {
        Event.builder("mp_screenshot_request", bdpAppContext, null, null).flush();
    }

    public static void mpVideoEffectShootStart(BdpAppContext bdpAppContext) {
        Event.builder("mp_video_effect_shoot_start", bdpAppContext, null, null).flush();
    }

    public static String null2Empty(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    public static void mpManageLocalCache(JSONObject jSONObject) {
        Event.Builder builder = Event.builder("mp_manage_local_cache");
        builder.kv("_param_for_special", "micro_app");
        builder.addKVJsonObject(jSONObject);
        builder.flush();
    }

    public static UnisusBaseBundleBizPair[] getBizLibVersion(BdpAppContext bdpAppContext) {
        if (bdpAppContext == null) {
            MiniAppBaseBundleManager.INSTANCE.getClass();
            synchronized (MiniAppBaseBundleManager.LIZLLL) {
                BaseBundleModel baseBundleModel = MiniAppBaseBundleManager.LIZJ;
                if (baseBundleModel == null) {
                    return null;
                }
                return baseBundleModel.getBizVersionList();
            }
        }
        BaseBundleModel baseBundle = ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).getBaseBundle();
        if (baseBundle == null) {
            return null;
        }
        return baseBundle.getBizVersionList();
    }

    public static String getLibVersion(BdpAppContext bdpAppContext) throws NumberFormatException {
        IBaseBundleVersionInfo currentVersionInfo;
        if (bdpAppContext == null) {
            return MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionStr();
        }
        BaseBundleModel baseBundle = ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).getBaseBundle();
        if (baseBundle == null || (currentVersionInfo = baseBundle.getVersionInfo()) == null) {
            currentVersionInfo = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo();
        }
        return currentVersionInfo.getUpdateVersionStr();
    }

    public static void mpVideoEffectShootResult(BdpAppContext bdpAppContext, String str) {
        Event.Builder builder = Event.builder("mp_video_effect_shoot_result", bdpAppContext, null, null);
        builder.kv("result", str);
        builder.flush();
    }

    public static void copyBasicCommonParams(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null) {
            try {
                for (String str : COPY_KEY_LIST) {
                    jSONObject2.put(str, jSONObject.opt(str));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.EventHelper", "copyBasicCommonParams", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("tma_EventHelper", "fetchCommonParams exp!", e);
            }
        }
    }

    public static void mpFsOpenWithDir(boolean z, boolean z2) {
        String str;
        String str2;
        Event.Builder builder = Event.builder("mp_fs_open_with_dir");
        if (z2) {
            str = "micro_game";
        } else {
            str = "micro_app";
        }
        builder.kv("_param_for_special", str);
        if (z) {
            str2 = "new";
        } else {
            str2 = "old";
        }
        builder.kv("user_dir", str2);
        builder.flush();
    }

    public static void reportGetLocalPhoneNumberEvent(BdpAppContext bdpAppContext, boolean z) {
        String str;
        Event.Builder builder = Event.builder("mp_get_local_phone_num_result", bdpAppContext, null, null);
        if (z) {
            str = "success";
        } else {
            str = "fail";
        }
        builder.kv("result", str);
        if (!z) {
            builder.kv("err_msg", "can't complete this operation");
            builder.kv("err_code", 4);
        }
        builder.flush();
    }

    public static void reportGetLocalPhoneNumberTokenEvent(BdpAppContext bdpAppContext, boolean z) {
        String str;
        Event.Builder builder = Event.builder("mp_get_local_phone_num_token_result", bdpAppContext, null, null);
        if (z) {
            str = "success";
        } else {
            str = "fail";
        }
        builder.kv("result", str);
        if (!z) {
            builder.kv("err_msg", "can't complete this operation");
            builder.kv("err_code", 4);
        }
        builder.flush();
    }

    public static JSONObject getCommonParams(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo) {
        return getCommonParams(bdpAppContext, schemaInfo, metaInfo, null);
    }

    public static void mpAuthPageShow(BdpAppContext bdpAppContext, boolean z, int i) {
        Event.Builder builder = Event.builder("mp_auth_page_show", bdpAppContext, null, null);
        builder.kv("support_user_defined", Integer.valueOf(z ? 1 : 0));
        builder.kv("phone_nums", Integer.valueOf(i));
        builder.flush();
    }

    public static void reportComponentAttrMultLevel(BdpAppContext bdpAppContext, String str, String str2) {
        Event.Builder builder = Event.builder("mp_component_attr_mult_level", bdpAppContext, null, null);
        builder.kv("component_name", str);
        builder.kv("attribute", str2);
        builder.flush();
    }

    public static void reportComponentError(BdpAppContext bdpAppContext, String str, String str2) {
        Event.Builder builder = Event.builder("mp_component_error", bdpAppContext, null, null);
        builder.kv("err_message", str);
        builder.kv("errorType", "F");
        builder.kv("component_name", str2);
        builder.flush();
    }

    public static void reportSurfaceComponentError(BdpAppContext bdpAppContext, String str, String str2) {
        Event.Builder builder = Event.builder("mp_surface_component_error", bdpAppContext, null, null);
        builder.kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        builder.kv("errorType", "F");
        builder.kv("component_name", str2);
        builder.flush();
    }

    public static JSONObject getCommonParams(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, JSONObject jSONObject) throws JSONException {
        Object obj;
        String strOptString;
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.EventHelper", "gcomp", "org/json/JSONException", ProfileManager.VERSION);
                JSONObject jSONObject2 = new JSONObject();
                BdpLogger.e("tma_EventHelper", e);
                return jSONObject2;
            }
        }
        jSONObject.put("lib_version", getLibVersion(bdpAppContext));
        UnisusBaseBundleBizPair[] bizLibVersion = getBizLibVersion(bdpAppContext);
        if (bizLibVersion != null) {
            for (UnisusBaseBundleBizPair unisusBaseBundleBizPair : bizLibVersion) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("na_");
                sb.append(unisusBaseBundleBizPair.type.toLowerCase());
                sb.append("_version");
                jSONObject.put(StringBuilderCache.release(sb), unisusBaseBundleBizPair.versionStr);
            }
        }
        jSONObject.put("miniapp_sdk_version", MiniAppVersionHelper.INSTANCE.getFullAppSdkVersion());
        jSONObject.put("report_timestamp", System.currentTimeMillis());
        jSONObject.put("tt_webview_version_code", C483300Iqb.b.getLoadSoVersionCode());
        jSONObject.put("plugin_ver", ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getPluginVersion());
        jSONObject.put("settings_time", MiniAppSettingsHelper.getSettingTime());
        jSONObject.put("unisus_version", UnisusIniter.getUnisusVersion());
        if (schemaInfo != null) {
            MiniAppSchemaParseHelper miniAppSchemaParseHelper = MiniAppSchemaParseHelper.INSTANCE;
            jSONObject.put("location", miniAppSchemaParseHelper.getLocation(schemaInfo));
            jSONObject.put("biz_location", miniAppSchemaParseHelper.getBizLocation(schemaInfo));
            jSONObject.put("start_page_url", schemaInfo.getStartPage());
            jSONObject.put("start_page_path", schemaInfo.getStartPagePath());
            miniAppSchemaParseHelper.getClass();
            JSONObject bdpLog = schemaInfo.getBdpLog();
            if (bdpLog == null) {
                strOptString = null;
            } else {
                strOptString = bdpLog.optString("transform_mp_name");
            }
            jSONObject.put("transform_mp_name", strOptString);
            jSONObject.put("schema_length", schemaInfo.toSchema().length());
        }
        if (bdpAppContext == null) {
            if (DebugUtil.debug()) {
                BdpLogger.i("tma_EventHelper", "appContext is null");
            }
            return jSONObject;
        }
        if (bdpAppContext instanceof MiniAppContext) {
            jSONObject.put("screen_split_rate", String.valueOf(((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().getContainerViewInitHeightRate()));
            jSONObject.put("start_mode", ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).getStartMode());
            jSONObject.put("start_page_render_type", 0);
        }
        jSONObject.put("unique_id", bdpAppContext.getUniqueId());
        jSONObject.put("session_id", null2Empty(bdpAppContext.getUniqueId()));
        DiversionTool diversionTool = (DiversionTool) bdpAppContext.getService(DiversionTool.class);
        jSONObject.put("group_id", diversionTool.getRealtimeGroupId());
        jSONObject.put("room_id", null2Empty(diversionTool.getRealtimeRoomId()));
        jSONObject.put("poi_id", diversionTool.getPOIId());
        jSONObject.put("ad_id", diversionTool.getAdId());
        jSONObject.put("cid", diversionTool.getCId());
        String spuId = diversionTool.getSpuId();
        if (TextUtils.isEmpty(spuId)) {
            spuId = diversionTool.getProductId();
        }
        jSONObject.put("entrance_spu_id", spuId);
        jSONObject.put("entrance_product_id", spuId);
        jSONObject.put("enter_source", diversionTool.getEnterSource());
        jSONObject.put("poi_enter_page", diversionTool.getPoiEnterPage());
        jSONObject.put("detail_enter_page", diversionTool.getDetailEnterMethod());
        jSONObject.put("detail_enter_method", diversionTool.getDetailEnterPage());
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_event_common_params_report");
        if (settingJson != null && settingJson.optBoolean("login_params_enable")) {
            String str = "0";
            if (!((HostInfoService) bdpAppContext.getService(HostInfoService.class)).getHostAppUserInfo().isLogin()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject.put("host_login_status", obj);
            if (!TextUtils.isEmpty(BdpAppKVUtil.getInstance().getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "TmaSession").getString(bdpAppContext.getAppInfo().getAppId(), ""))) {
                str = ProfileManager.VERSION;
            }
            jSONObject.put("mp_login_status", str);
            return jSONObject;
        }
        return jSONObject;
    }

    public static void reportInputPerformance(BdpAppContext bdpAppContext, int i, int i2, int i3, String str) {
        Event.Builder builder = Event.builder("mp_input_performance", bdpAppContext, null, null);
        builder.kv("focusTimes", Integer.valueOf(i));
        builder.kv("duration", Integer.valueOf(i3));
        builder.kv("inputType", str);
        builder.kv("valueChangeTimes", Integer.valueOf(i2));
        builder.flush();
    }

    public static void sendLogV1(String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        HostProcessBridge.sendLogV1(str, str2, str3, j, j2, jSONObject);
    }

    public static void mpLibResult(String str, final String str2, final String str3, final String str4, final String str5, final long j) {
        Event.Builder builder = Event.builder(str, null, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapphost.EventHelper.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("lib_version", str2);
                kv("latest_version", str3);
                kv("result_type", str4);
                kv("_param_for_special", "micro_app");
                long j2 = j;
                if (j2 >= 0) {
                    kv("duration", Long.valueOf(j2));
                }
                if (!TextUtils.isEmpty(str5)) {
                    kv("error_msg", str5);
                }
            }
        });
        builder.flush();
    }

    public static void mpFsTransferResult(final int i, final int i2, final int i3, final int i4, final long j, final int i5, final long j2) {
        Event.Builder builder = Event.builder("mp_fs_transfer_result");
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapphost.EventHelper.3
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("_param_for_special", "micro_app");
                kv("transfer_total_count", Integer.valueOf(i));
                kv("transfer_success_count", Integer.valueOf(i2));
                kv("transfer_fail_count", Integer.valueOf(i3));
                kv("transfer_abort_count", Integer.valueOf(i4));
                kv("transfer_dir_size", Long.valueOf(j));
                kv("transfer_retry_times", Integer.valueOf(i5));
                kv("transfer_duration", Long.valueOf(j2));
            }
        });
        builder.flush();
    }

    public static void mpInitResult(final SchemaInfo schemaInfo, final String str, final String str2, final String str3, final String str4, final long j, final String str5, final String str6) {
        Event.Builder builder = Event.builder("mp_init_result", null, schemaInfo, null);
        builder.lazyParamsProvider(new BdpAppEvent.ParamsProvider() { // from class: com.tt.miniapphost.EventHelper.2
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.ParamsProvider
            public JSONObject getParams() throws JSONException {
                JSONObject commonParams = EventHelper.getCommonParams(null, schemaInfo, null);
                try {
                    if (!TextUtils.isEmpty(str)) {
                        commonParams.put("mp_id", str);
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        commonParams.put("launch_from", str2);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        commonParams.put(Scene.SCENE_SERVICE, str3);
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        commonParams.put("sub_scene", str4);
                    }
                    commonParams.put("_param_for_special", "micro_app");
                    commonParams.put("duration", j);
                    commonParams.put("result_type", str5);
                    commonParams.put("error_msg", str6);
                    commonParams.put("base_bundle_duration", MiniAppBaseBundleManager.getInitDuration());
                    return commonParams;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.min1.EventHelper$2", "gp", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return commonParams;
                }
            }
        });
        builder.flush();
    }

    public static void sendSchemaCheckEvent(String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final BdpDistributeMobParam bdpDistributeMobParam) {
        Event.Builder builder = Event.builder(str);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapphost.EventHelper.4
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("aid", str2);
                kv(Constants.APP_ID, str3);
                kv("schema", str4);
                kv(Scene.SCENE_SERVICE, str5);
                kv("launch_from", str6);
                kv("location", str7);
                kv(MiPushCommandMessage.KEY_REASON, str8);
                kv("check_result", str9);
                kv("vc_stack", str10);
                BdpDistributeMobParam bdpDistributeMobParam2 = bdpDistributeMobParam;
                if (bdpDistributeMobParam2 != null) {
                    kv("distribute_debug", bdpDistributeMobParam2.getDistributeDebug());
                    kv("distribute_type", bdpDistributeMobParam.getDistributeType());
                    kv("distribute_auto_fix", bdpDistributeMobParam.getDistributeAutoFix());
                    kv("hybrid_url_path", bdpDistributeMobParam.getHybridUrlPath());
                    kv("hybrid_type", bdpDistributeMobParam.getHybridType());
                    kv("call_stack", bdpDistributeMobParam.getCallStack());
                    kv("check_scene_result", Long.valueOf(bdpDistributeMobParam.getCheckSceneResult()));
                }
            }
        });
        builder.flush();
    }
}
