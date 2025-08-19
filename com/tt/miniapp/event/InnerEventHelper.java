package com.tt.miniapp.event;

import X.C0IXY;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpExceptionMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.origin.OriginHelper;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.trace.MemoryTraceFactory;
import com.tt.miniapp.util.PageUtil;
import com.tt.miniapphost.EventHelper;
import com.tt.miniapphost.util.SchemaUtil;
import com.tt.miniapphost.util.TimeMeter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class InnerEventHelper extends EventHelper {
    public static int sLaunchCount;

    public static void mpInteractivePause(BdpAppContext bdpAppContext) {
        Event.builder("mp_interactive_pause", bdpAppContext, null, null).flush();
    }

    public static void mpInteractiveResume(BdpAppContext bdpAppContext) {
        Event.builder("mp_interactive_resume", bdpAppContext, null, null).flush();
    }

    public static void mpInteractiveStart(BdpAppContext bdpAppContext) {
        Event.builder("mp_interactive_enter_start", bdpAppContext, null, null).flush();
    }

    public static void mpLiveStartTrigger(BdpAppContext bdpAppContext) {
        Event.builder("mp_live_start_trigger", bdpAppContext, null, null).flush();
    }

    public static void mpOnWebRewriteApiSuccess(BdpAppContext bdpAppContext) {
        Event.builder("mp_web_rewrite_api_success", bdpAppContext, null, null).flush();
    }

    public static void mpSharePageShow(BdpAppContext bdpAppContext) {
        Event.builder("mp_share_page_show", bdpAppContext, null, null).flush();
    }

    public static String getCurrentRenderTypeParam(BdpAppContext bdpAppContext) {
        BaseRenderView currentPageRenderer = ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getCurrentPageRenderer();
        if (currentPageRenderer == null) {
            return "";
        }
        return currentPageRenderer.getRenderType().getReportName();
    }

    public static int isVTree(BdpAppContext bdpAppContext) {
        AppConfig appConfigCache = ((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache == null) {
            return 0;
        }
        return ((Boolean) appConfigCache.LJJII.getValue()).booleanValue() ? 1 : 0;
    }

    public static void mpOpenModalWebviewResultSuccess(BdpAppContext bdpAppContext) {
        Event.Builder builder = Event.builder("mp_open_modal_webview_result", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.56
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("result_type", "success");
            }
        });
        builder.flush();
    }

    public static void mpPublishPopShow(BdpAppContext bdpAppContext) {
        Event.Builder builder = Event.builder("mp_publish_popup_show", bdpAppContext, null, null);
        builder.kv("content_type", "screen_record");
        builder.flush();
    }

    public static void mpSdkValidation(final String str) {
        Event.Builder builder = Event.builder("mp_sdk_validation", null, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.37
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("lib_version", str);
            }
        });
        builder.flush();
    }

    public static void mpStay1Min(BdpAppContext bdpAppContext) {
        Event.Builder builder = Event.builder("mp_stay_1min", bdpAppContext, null, null);
        builder.kv("event_source", getCurrentRenderTypeParam(bdpAppContext));
        builder.flush();
    }

    public static int getLoadFirstLaunch(BdpAppContext bdpAppContext) {
        Boolean orNull;
        if (bdpAppContext == null) {
            return -1;
        }
        MiniAppFileDao orNull2 = ((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).loadMiniAppFileDao().getOrNull();
        if (orNull2 != null && (orNull = orNull2.isFirstLaunch().getOrNull()) != null && !orNull.booleanValue()) {
            return 0;
        }
        return 1;
    }

    public static int getLocalPkg(BdpAppContext bdpAppContext) {
        LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
        int i = loadStateManager.startUpSubPkgCount;
        if (i == 1) {
            if (!loadStateManager.isLocalBasePkg) {
                return 0;
            }
            return 1;
        }
        if (i == 2) {
            if (loadStateManager.isLocalBasePkg) {
                if (loadStateManager.isLocalSubPkg) {
                    return 1;
                }
            } else if (!loadStateManager.isLocalSubPkg) {
                return 0;
            }
            return 2;
        }
        return -1;
    }

    public static Integer getPkgSourceInt(BdpAppContext bdpAppContext) {
        LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
        int i = loadStateManager.startUpSubPkgCount;
        if (i == 1) {
            RequestType requestType = loadStateManager.basePkgSource;
            if (requestType == null) {
                return -1;
            }
            return Integer.valueOf(requestType.getIntType());
        }
        if (i == 2) {
            RequestType requestType2 = loadStateManager.basePkgSource;
            RequestType requestType3 = loadStateManager.subPkgSource;
            if (requestType2 != null && requestType3 != null) {
                return Integer.valueOf(Math.max(requestType2.getIntType(), requestType3.getIntType()));
            }
        }
        return -1;
    }

    public static int startPageIsTab(BdpAppContext bdpAppContext) {
        String str;
        AppConfig appConfigCache = ((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache == null) {
            return 0;
        }
        C0IXY startPageVerifyResult = ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).getStartPageVerifyResult();
        if (startPageVerifyResult == null) {
            str = null;
        } else {
            str = startPageVerifyResult.LIZIZ;
        }
        return PageUtil.isTabPage(str, appConfigCache) ? 1 : 0;
    }

    public static String getLoadType(BdpAppContext bdpAppContext) {
        LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
        if (!loadStateManager.isLocalMeta) {
            return "";
        }
        int i = loadStateManager.startUpSubPkgCount;
        if (i == 1) {
            if (loadStateManager.isLocalBasePkg) {
                return "restart";
            }
            return "local_meta";
        }
        if (i == 2) {
            if (loadStateManager.isLocalBasePkg) {
                if (loadStateManager.isLocalSubPkg) {
                    return "restart";
                }
                return "part_cache";
            }
            if (!loadStateManager.isLocalSubPkg) {
                return "local_meta";
            }
            return "part_cache";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WTF: pkgCount = ");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static void mpEnter(BdpAppContext bdpAppContext) {
        JSONObject jSONObjectSafeToJsonObj = JsonUtils.safeToJsonObj(bdpAppContext.getAppInfo().getBdpLog());
        Event.Builder builder = Event.builder("mp_enter", bdpAppContext, null, null);
        builder.kv("launch_type", bdpAppContext.getAppInfo().getLaunchType());
        builder.kv("is_dynamic_url", jSONObjectSafeToJsonObj.optString("is_dynamic_url"));
        builder.kv("is_outer", SchemaUtil.getIsOuter(bdpAppContext.getAppInfo().getSchemeInfo()));
        builder.kv("event_source", getCurrentRenderTypeParam(bdpAppContext));
        builder.flush();
    }

    public static String getPkgSourceStr(BdpAppContext bdpAppContext) {
        String strRelease;
        LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
        int i = loadStateManager.startUpSubPkgCount;
        if (i == 1) {
            RequestType requestType = loadStateManager.basePkgSource;
            if (requestType == null) {
                return "unknown";
            }
            return requestType.name();
        }
        if (i == 2) {
            RequestType requestType2 = loadStateManager.basePkgSource;
            RequestType requestType3 = loadStateManager.subPkgSource;
            if (requestType2 == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append("unknown_");
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(requestType2.name());
                sb2.append("_");
                strRelease = StringBuilderCache.release(sb2);
            }
            if (requestType3 == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("unknown");
                return StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(requestType3.name());
            return StringBuilderCache.release(sb4);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("WTF: pkgCount = ");
        sb5.append(i);
        return StringBuilderCache.release(sb5);
    }

    public static void appendFirstPageParam(BdpAppEvent.ParamsBuilder paramsBuilder, boolean z) {
        paramsBuilder.kv("is_first_page", Integer.valueOf(z ? 1 : 0));
    }

    public static void mpAwemeFollowTrigger(BdpAppContext bdpAppContext, String str) {
        Event.Builder builder = Event.builder("mp_aweme_follow_trigger", bdpAppContext, null, null);
        builder.kv("aweme_uid", str);
        builder.flush();
    }

    public static void mpOnWebRewriteApiStart(BdpAppContext bdpAppContext, String str) {
        Event.Builder builder = Event.builder("mp_web_rewrite_api_start", bdpAppContext, null, null);
        builder.kv("from", str);
        builder.flush();
    }

    public static void mpAuthoritySetting(BdpAppContext bdpAppContext, final boolean z) {
        Event.Builder builder = Event.builder("mp_authority_setting", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.44
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("screen_record", Integer.valueOf(z ? 1 : 0));
            }
        });
        builder.flush();
    }

    public static void mpBaseBundleFileNotFound(BdpAppContext bdpAppContext, final String str) {
        Event.Builder builder = Event.builder("event_mp_basebundle_file_not_found", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.35
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("file_path", str);
            }
        });
        builder.flush();
    }

    public static void mpComponent(BdpAppContext bdpAppContext, String str) {
        Event.Builder builder = Event.builder("mp_component", bdpAppContext, null, null);
        builder.kv("event_source", getCurrentRenderTypeParam(bdpAppContext));
        builder.kv("component_name", str);
        builder.flush();
    }

    public static void mpInteractiveResult(BdpAppContext bdpAppContext, boolean z) {
        Event.Builder builder = Event.builder("mp_interactive_enter_result", bdpAppContext, null, null);
        builder.kv("interactive_result_type", Boolean.valueOf(z));
        builder.flush();
    }

    public static void mpInvitePageClick(BdpAppContext bdpAppContext, final String str) {
        Event.Builder builder = Event.builder("mp_invite_page_click", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.50
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("room_id", str);
            }
        });
        builder.flush();
    }

    public static void mpInvitePageShow(BdpAppContext bdpAppContext, final String str) {
        Event.Builder builder = Event.builder("mp_invite_page_show", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.49
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("room_id", str);
            }
        });
        builder.flush();
    }

    public static void mpMenuDialogShow(BdpAppContext bdpAppContext, Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        Event.Builder builder = Event.builder("mp_more_selected_page_show", bdpAppContext, null, null);
        builder.kv("is_friendlist_shown", Integer.valueOf(zBooleanValue ? 1 : 0));
        builder.flush();
    }

    public static void mpMoreGameItemClick(BdpAppContext bdpAppContext, final String str) {
        Event.Builder builder = Event.builder("mp_jump_icon_click", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.41
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("dest_mp_id", str);
            }
        });
        builder.flush();
    }

    public static void mpMoreGameItemShow(BdpAppContext bdpAppContext, final String str) {
        Event.Builder builder = Event.builder("mp_jump_icon_show", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.42
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("dest_mp_id", str);
            }
        });
        builder.flush();
    }

    public static void mpNotifyAuthAllow(BdpAppContext bdpAppContext, String str) {
        Boolean bool = Boolean.FALSE;
        mpNotifyAuthAllow(bdpAppContext, str, null, null, bool, null, bool, null, null, null, null, null);
    }

    public static void mpNotifyAuthReject(BdpAppContext bdpAppContext, String str) {
        Boolean bool = Boolean.FALSE;
        mpNotifyAuthReject(bdpAppContext, str, null, null, bool, null, bool, null, null, null, null, null);
    }

    public static void mpNotifyAuthShow(BdpAppContext bdpAppContext, final String str) {
        Event.Builder builder = Event.builder("mp_notify_auth_show", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.46
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("auth_type", str);
            }
        });
        builder.flush();
    }

    public static void mpOpen(BdpAppContext bdpAppContext, final boolean z) {
        Event.Builder builder = Event.builder("mp_open", bdpAppContext, null, null);
        builder.kv("event_source", getCurrentRenderTypeParam(bdpAppContext));
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.22
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                String str;
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                kv("is_cold_start", str);
            }
        });
        builder.flush();
    }

    public static void mpPublishPopClick(BdpAppContext bdpAppContext, String str) {
        Event.Builder builder = Event.builder("mp_publish_popup_click", bdpAppContext, null, null);
        builder.kv("content_type", "screen_record");
        builder.kv("click_result", str);
        builder.flush();
    }

    public static void mpSchemaAssess(final BdpAppContext bdpAppContext, final SchemaInfo schemaInfo) {
        Event.Builder builder = Event.builder("mp_schema_assess", bdpAppContext, schemaInfo, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.34
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                String schema;
                String customField;
                SchemaChecker schemaChecker = SchemaChecker.INSTANCE;
                kv("launch_from_check", schemaChecker.checkLaunchFrom(schemaInfo).getValue());
                kv("ttid_check", schemaChecker.checkTTid(schemaInfo).getValue());
                kv("scene_check", schemaChecker.checkScene(schemaInfo).getValue());
                SchemaInfo schemaInfo2 = schemaInfo;
                if (schemaInfo2 == null) {
                    schema = "";
                } else {
                    schema = schemaInfo2.toSchema();
                }
                kv("schema_string", schema);
                addKVJsonObject(((OriginHelper) bdpAppContext.getService(OriginHelper.class)).getOriginJson());
                PluginFileDao pluginFileDao = ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).fileDao;
                if (pluginFileDao != null) {
                    kv("plugin_id", pluginFileDao.metaInfo.LIZIZ());
                    kv("plugin_version", pluginFileDao.metaInfo.getVersion());
                }
                SchemaInfo schemaInfo3 = schemaInfo;
                if (schemaInfo3 != null && (customField = schemaInfo3.getCustomField("launch_config")) != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(customField);
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("xscreen_config");
                        if (jSONObjectOptJSONObject != null) {
                            kv("rate", jSONObjectOptJSONObject.optString("rate"));
                            kv("dimming", jSONObjectOptJSONObject.optString("dimming"));
                            kv("top_radius", jSONObjectOptJSONObject.optString("top_radius"));
                        } else if (jSONObject.has("normal_height_split_rate")) {
                            kv("rate", jSONObject.optString("normal_height_split_rate"));
                            kv("dimming", "");
                            kv("top_radius", "");
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.ev.InnerEventHelper$34", "lazyParams", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
        builder.flush();
    }

    public static void mpTechnologyMsg(BdpAppContext bdpAppContext, final String str) {
        Event.Builder builder = Event.builder("mp_technology_msg", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.33
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("device_model", Build.MODEL);
                kv("msg", str);
            }
        });
        builder.flush();
    }

    public static void mpVideoPublishClick(BdpAppContext bdpAppContext, final String str) {
        Event.Builder builder = Event.builder("mp_video_publish_click", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.54
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("publish_from", str);
            }
        });
        builder.flush();
    }

    public static String pageUrlToRenderEventParam(BdpAppContext bdpAppContext, String str) {
        MetaInfo metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
        if (!(metaInfo instanceof MiniAppMetaInfo)) {
            return "";
        }
        if (((MiniAppMetaInfo) metaInfo).LJIIL(str)) {
            return "annie";
        }
        return "web";
    }

    public static void pluginSubPageLoadStart(BdpAppContext bdpAppContext, final String str) {
        Event.Builder builder = Event.builder("mp_sec_dp_load_start", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.52
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("plugin_name", str);
            }
        });
        builder.flush();
    }

    public static void mpLoadStart(BdpAppContext bdpAppContext, SchemaInfo schemaInfo) {
        Event.Builder builder = Event.builder("mp_load_start", bdpAppContext, schemaInfo, null);
        builder.kv("launch_type", bdpAppContext.getAppInfo().getLaunchType());
        PluginFileDao pluginFileDao = ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).fileDao;
        if (pluginFileDao != null) {
            builder.kv("plugin_id", pluginFileDao.metaInfo.LIZIZ());
            builder.kv("plugin_version", pluginFileDao.metaInfo.getVersion());
        }
        builder.flush();
    }

    public static void mpOfficialAccountClick(BdpAppContext bdpAppContext, String str) {
        String appName = ((HostInfoService) bdpAppContext.getService(HostInfoService.class)).getRegularHostAppInfo().getAppName();
        String appId = ((HostInfoService) bdpAppContext.getService(HostInfoService.class)).getRegularHostAppInfo().getAppId();
        Event.Builder builder = Event.builder("mp_official_account_click", bdpAppContext, null, null);
        builder.kv("app_name", appName);
        builder.kv(Constants.APP_ID, appId);
        builder.kv("official_account_enter_from", str);
        builder.flush();
    }

    public static void mpOfficialAccountShow(BdpAppContext bdpAppContext, String str) {
        String appName = ((HostInfoService) bdpAppContext.getService(HostInfoService.class)).getRegularHostAppInfo().getAppName();
        String appId = ((HostInfoService) bdpAppContext.getService(HostInfoService.class)).getRegularHostAppInfo().getAppId();
        Event.Builder builder = Event.builder("mp_official_account_show", bdpAppContext, null, null);
        builder.kv("app_name", appName);
        builder.kv(Constants.APP_ID, appId);
        builder.kv("official_account_enter_from", str);
        builder.flush();
    }

    public static void mpVideoPublishResult(BdpAppContext bdpAppContext, String str, String str2) {
        mpVideoPublishResult(bdpAppContext, null, str, str2);
    }

    public static void mpAsyncApply(BdpAppContext bdpAppContext, final String str, final String str2) {
        Event.Builder builder = Event.builder("mp_apply", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.32
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("mp_latest_version", str);
                kv("mp_current_version", str2);
            }
        });
        builder.flush();
    }

    public static void mpAsyncNotify(BdpAppContext bdpAppContext, final String str, final String str2) {
        Event.Builder builder = Event.builder("mp_notify", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.31
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("mp_latest_version", str);
                kv("mp_current_version", str2);
            }
        });
        builder.flush();
    }

    public static void mpCookieStore(BdpAppContext bdpAppContext, boolean z, String str) {
        Event.Builder builder = Event.builder("mp_cookie_store", bdpAppContext, null, null);
        builder.kv("enable", Integer.valueOf(z ? 1 : 0));
        builder.kv("mp_id", str);
        builder.flush();
    }

    public static void mpFileDownloadResultEvent(BdpAppContext bdpAppContext, final String str, final String str2) {
        Event.Builder builder = Event.builder("mp_file_download_result", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.36
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("result_type", str);
                kv("msg", str2);
            }
        });
        builder.flush();
    }

    public static void mpHostprocessInit(SchemaInfo schemaInfo, long j, String str) {
        Event.Builder builder = Event.builder("mp_hostprocess_init", null, schemaInfo, null);
        builder.kv("start_to_init", Long.valueOf(j));
        builder.kv("trigger_from", str);
        builder.flush();
    }

    public static void mpInvitePageExit(BdpAppContext bdpAppContext, final String str, final long j) {
        Event.Builder builder = Event.builder("mp_invite_page_exit", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.51
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("room_id", str);
                kv("duration", Long.valueOf(j));
            }
        });
        builder.flush();
    }

    public static void mpLaunch(final BdpAppContext bdpAppContext, final long j, final long j2) {
        Event.Builder builder = Event.builder("mp_launch", bdpAppContext, null, null);
        builder.kv("event_source", getCurrentRenderTypeParam(bdpAppContext));
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.21
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() throws JSONException {
                kv("block_gid", ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getBlockGid());
                kv("duration", Long.valueOf(j));
                kv("lang", LocaleManager.getInst().getCurrentLang(BdpBaseApp.getApplication()));
                addKVJsonObject(((OriginHelper) bdpAppContext.getService(OriginHelper.class)).getOriginJson());
                PluginFileDao pluginFileDao = ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).fileDao;
                if (pluginFileDao != null) {
                    kv("plugin_id", pluginFileDao.metaInfo.LIZIZ());
                    kv("plugin_version", pluginFileDao.metaInfo.getVersion());
                }
                try {
                    JSONObject jSONObject = new JSONObject(bdpAppContext.getAppInfo().getBdpLog());
                    kv("author_id", jSONObject.optString("author_id"));
                    if (jSONObject.has("current_location_city")) {
                        kv("current_location_city", jSONObject.optString("current_location_city"));
                    }
                    if (jSONObject.has("current_location_distance")) {
                        kv("current_location_distance", jSONObject.optString("current_location_distance"));
                    }
                    if (jSONObject.has("is_out_of_delivery")) {
                        kv("is_out_of_delivery", jSONObject.optString("is_out_of_delivery"));
                    }
                    if (jSONObject.has("share_channel")) {
                        kv("schema_type", jSONObject.opt("share_channel"));
                    }
                    kv("is_dynamic_url", jSONObject.optString("is_dynamic_url", "0"));
                    kv("is_outer", jSONObject.optString("is_outer"));
                    kv("is_screenshot", jSONObject.optString("is_screenshot", "0"));
                    kv("is_screenshot", jSONObject.optString("is_screenshot", "0"));
                    kv("from_mp_id", jSONObject.optString("from_mp_id"));
                    kv("from_mp_name", jSONObject.optString("from_mp_name"));
                    kv("from_mp_path", jSONObject.optString("from_mp_path"));
                    int i = InnerEventHelper.sLaunchCount + 1;
                    InnerEventHelper.sLaunchCount = i;
                    kv("launch_count", Integer.valueOf(i));
                    kv("preload_process_boot_duration", Long.valueOf(j2));
                    SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
                    if (schemeInfo != null) {
                        kv("is_mp_more_selected_friendlist", schemeInfo.getCustomField("is_mp_more_selected_friendlist", "0"));
                        String customField = schemeInfo.getCustomField("share_task_ids");
                        if (!TextUtils.isEmpty(customField)) {
                            kv("share_task_ids", customField);
                        }
                        String customField2 = schemeInfo.getCustomField("is_from_ad_share", "0");
                        try {
                            if (ProfileManager.VERSION.equals(customField2)) {
                                jSONObject.put("is_from_ad_share", customField2);
                                kv("bdp_log", jSONObject);
                            }
                        } catch (JSONException e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.tt.m.ev.InnerEventHelper$21", "lazyParams", "org/json/JSONException", ProfileManager.VERSION);
                            BdpLogger.e("mpLaunch", e);
                        }
                    }
                } catch (JSONException e2) {
                    e = e2;
                }
            }
        });
        builder.flush();
    }

    public static void mpPageLoadStart(BdpAppContext bdpAppContext, final String str, final String str2) {
        Event.Builder builder = Event.builder("mp_page_load_start", bdpAppContext, null, null);
        builder.kv("event_source", pageUrlToRenderEventParam(bdpAppContext, str));
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.38
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("page_path", str);
                kv("render_type", str2);
            }
        });
        builder.flush();
    }

    public static void mpPluginConfigMergeStart(BdpAppContext bdpAppContext, String str, String str2) {
        Event.Builder builder = Event.builder("mp_plugin_config_load_start", bdpAppContext, null, null);
        builder.kv("plugin_id", str);
        builder.kv("plugin_load_time_type", str2);
        builder.flush();
    }

    public static void mpPreloadResult(BdpAppContext bdpAppContext, final String str, final long j) {
        Event.Builder builder = Event.builder("mp_preload_result", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.20
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("result_type", str);
                kv("duration", Long.valueOf(j));
            }
        });
        builder.flush();
    }

    public static void mpSettingsVersion(BdpAppContext bdpAppContext, long j, long j2) {
        Event.Builder builder = Event.builder("mp_settings_version", bdpAppContext, null, null);
        builder.kv("settings_time", Long.valueOf(j));
        builder.kv("settings_interval_time", Long.valueOf(j2));
        builder.flush();
    }

    public static void mpSkeletonShow(BdpAppContext bdpAppContext, boolean z, String str) {
        Event.Builder builder = Event.builder("mp_skeleton_show", bdpAppContext, null, null);
        builder.kv("is_first_page", Integer.valueOf(z ? 1 : 0));
        builder.kv("page_path", str);
        builder.flush();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    public static void mpCantGetCurrentRender(BdpAppContext bdpAppContext, AppbrandViewWindowBase appbrandViewWindowBase, String str) {
        ?? pageIsOnDOMReady;
        if (appbrandViewWindowBase != null) {
            pageIsOnDOMReady = appbrandViewWindowBase.getPageIsOnDOMReady();
        } else {
            pageIsOnDOMReady = -1;
        }
        Event.Builder builder = Event.builder("mp_cant_get_current_render", bdpAppContext, null, null);
        builder.kv("page_ondomready", Integer.valueOf((int) pageIsOnDOMReady));
        builder.kv("method", str);
        builder.flush();
    }

    public static void mpEasterEggUseInfo(BdpAppContext bdpAppContext, String str, String str2) {
        Event.Builder builder = Event.builder("mp_easter_egg_use_info", bdpAppContext, null, null);
        builder.kv("mp_id", bdpAppContext.getAppInfo().getAppId());
        builder.kv("easter_scene", str);
        builder.kv("type", str2);
        builder.kv("schema_type", bdpAppContext.getAppInfo().getSchemeInfo().getVersionType().name());
        builder.flush();
    }

    public static void mpInvokeWebViewComponentUnSafeApi(BdpAppContext bdpAppContext, String str, String str2) {
        Uri uri = Uri.parse(str2);
        Event.Builder builder = Event.builder("mp_invoke_webview_component_unsafe_api", bdpAppContext, null, null);
        builder.kv("api_name", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uri.getHost());
        sb.append(uri.getPath());
        builder.kv("webview_url", StringBuilderCache.release(sb));
        builder.flush();
    }

    public static void mpHostMemoryTrace(String str, JSONObject jSONObject, Map<String, Long> map) {
        Event.Builder builder = Event.builder("mp_host_memory_trace", null, null, null);
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("calculated memory: ");
            sb.append(entry.getKey());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(entry.getValue());
            BdpLogger.i("InnerEventHelper", StringBuilderCache.release(sb));
            builder.kv(entry.getKey(), entry.getValue());
        }
        builder.addKVJsonObject(jSONObject);
        MemoryTraceFactory.instance().clearTrace(str);
        builder.flush();
    }

    public static void mpAwemeFollowPopupShow(BdpAppContext bdpAppContext, String str, String str2, String str3) {
        Event.Builder builder = Event.builder("mp_aweme_follow_pop_show", bdpAppContext, null, null);
        builder.kv("aweme_uid", str);
        builder.kv("aweme_id", str2);
        builder.kv("nickname", str3);
        builder.flush();
    }

    public static void mpCpJsLoadResult(final BdpAppContext bdpAppContext, final String str, final long j, final String str2) {
        Event.Builder builder = Event.builder("mp_cpjs_load_result", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.19
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("duration", Long.valueOf(j));
                kv("result_type", str);
                kv("error_msg", str2);
                kv("subpackage", ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).getStartUpSubPkgType());
            }
        });
        builder.flush();
    }

    public static void mpHotReloadEscape(BdpAppContext bdpAppContext, String str, String str2, String str3) {
        Event.Builder builder = Event.builder("mp_hot_reload_escape", bdpAppContext, null, null);
        builder.kv("page_url", str);
        builder.kv("escape_type", str2);
        builder.kv("msg", str3);
        builder.flush();
    }

    public static void mpJsLoadResult(BdpAppContext bdpAppContext, final String str, final long j, final String str2) {
        Event.Builder builder = Event.builder("mp_js_load_result", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.18
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("result_type", str);
                kv("duration", Long.valueOf(j));
                kv("error_msg", str2);
            }
        });
        builder.flush();
    }

    public static void mpMoreGameBtnClick(BdpAppContext bdpAppContext, final boolean z, final String str, final boolean z2) {
        Event.Builder builder = Event.builder("mp_component_click", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.40
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                String str2;
                String str3;
                kv("component_name", "in_mp_jump");
                if (z2) {
                    str2 = "native";
                } else {
                    str2 = "api";
                }
                kv("component_style", str2);
                if (z) {
                    str3 = "success";
                } else {
                    str3 = "fail";
                }
                kv("result_type", str3);
                kv("msg", str);
            }
        });
        builder.flush();
    }

    public static void mpRenderResult(BdpAppContext bdpAppContext, final String str, final long j, final String str2) {
        Event.Builder builder = Event.builder("mp_render_result", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.17
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("result_type", str);
                kv("duration", Long.valueOf(j));
                kv("error_msg", str2);
            }
        });
        builder.flush();
    }

    public static void mpReportUploadLocation(BdpAppContext bdpAppContext, String str, Integer num, String str2) {
        Event.Builder builder = Event.builder("mp_mult_request_with_unsafe_param", bdpAppContext, null, null);
        builder.kv("request_url", str);
        builder.kv("unsafe_type", num);
        builder.kv("param_value", str2);
        builder.flush();
    }

    public static void mpTTWebViewLoading(SchemaInfo schemaInfo, String str, String str2, long j) {
        Event.Builder builder = Event.builder("mp_ttwebview_loading", null, schemaInfo, null);
        builder.kv("state", str);
        builder.kv("detail", str2);
        builder.kv("duration", Long.valueOf(j));
        builder.flush();
    }

    public static void mpVersionInfo(BdpAppContext bdpAppContext, final boolean z, final String str, final long j) {
        Event.Builder builder = Event.builder("mp_version_info", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.45
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("is_latest_version", Integer.valueOf(z ? 1 : 0));
                kv("current_version", str);
                kv("current_version_code", Long.valueOf(j));
            }
        });
        builder.flush();
    }

    public static void mpVideoPublishResult(BdpAppContext bdpAppContext, final String str, final String str2, final String str3) {
        Event.Builder builder = Event.builder("mp_video_publish_result", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.55
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("alias_id", str);
                kv("result_type", str2);
                kv("error_msg", str3);
            }
        });
        builder.flush();
    }

    public static void mpShareClickEvent(BdpAppContext bdpAppContext, final String str, final String str2, final String str3) {
        Event.Builder builder = Event.builder("mp_share_click", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.3
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("channel", str);
                kv("from", str2);
                kv("webview_url", str3);
            }
        });
        builder.flush();
    }

    public static void mpInvokeWebViewComponentUnSafeApi(BdpAppContext bdpAppContext, String str, String str2, String str3) {
        Uri uri = Uri.parse(str2);
        Event.Builder builder = Event.builder("mp_invoke_webview_component_unsafe_api", bdpAppContext, null, null);
        builder.kv("api_name", str);
        builder.kv("data", str3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uri.getHost());
        sb.append(uri.getPath());
        builder.kv("webview_url", StringBuilderCache.release(sb));
        builder.flush();
    }

    public static void mpAwemeFollowPopupClick(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4) {
        Event.Builder builder = Event.builder("mp_aweme_follow_pop_click", bdpAppContext, null, null);
        builder.kv("aweme_uid", str);
        builder.kv("aweme_id", str2);
        builder.kv("nickname", str3);
        builder.kv("btn_name", str4);
        builder.flush();
    }

    public static void mpAwemeFollowPopupClickResult(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4) {
        Event.Builder builder = Event.builder("mp_aweme_follow_pop_click_result", bdpAppContext, null, null);
        builder.kv("aweme_uid", str);
        builder.kv("aweme_id", str2);
        builder.kv("nickname", str3);
        builder.kv("result_type", str4);
        builder.flush();
    }

    public static void mpJumpEnsure(BdpAppContext bdpAppContext, final String str, final boolean z, final boolean z2, final boolean z3) {
        Event.Builder builder = Event.builder("mp_jump_ensure", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.43
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                String str2;
                String str3;
                int i;
                kv("dest_mp_id", str);
                if (z3) {
                    str2 = "white_list";
                } else {
                    str2 = "user_access";
                }
                kv("ensure_way", str2);
                if (z) {
                    str3 = "yes";
                } else {
                    str3 = "no";
                }
                kv("result_type", str3);
                if (z2) {
                    i = 1;
                } else {
                    i = 2;
                }
                kv("is_game_center", Integer.valueOf(i));
            }
        });
        builder.flush();
    }

    public static void mpOpenModalWebviewResultFail(BdpAppContext bdpAppContext, final boolean z, final boolean z2, final int i, final String str) {
        Event.Builder builder = Event.builder("mp_open_modal_webview_result", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.57
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("is_same_uri", Integer.valueOf(z ? 1 : 0));
                kv("file_exists", Integer.valueOf(z2 ? 1 : 0));
                kv("error_code", Integer.valueOf(i));
                kv("result_type", "fail");
                kv("error_msg", str);
            }
        });
        builder.flush();
    }

    public static void mpShareClickEvent(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final String str4) {
        Event.Builder builder = Event.builder("mp_share_click", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.4
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("channel", str);
                kv("from", str2);
                kv("webview_url", str3);
                kv("share_id", str4);
            }
        });
        builder.flush();
    }

    public static void mpShareClickRequest(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final JSONArray jSONArray) {
        Event.Builder builder = Event.builder("mp_share_click_request", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.5
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("channel", str);
                kv("from", str2);
                kv("function_from", str3);
                JSONArray jSONArray2 = jSONArray;
                if (jSONArray2 != null && jSONArray2.length() > 0) {
                    kv("share_task_ids", jSONArray.toString());
                } else {
                    kv("share_task_ids", "");
                }
            }
        });
        builder.flush();
    }

    public static void mpShareToPlatform(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final String str4) {
        Event.Builder builder = Event.builder("mp_share_to_platform", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.6
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("share_method", str);
                kv("position", str2);
                kv("content_type", str3);
                kv("platform", str4);
            }
        });
        builder.flush();
    }

    public static void mpAwemeFollowCheckResult(BdpAppContext bdpAppContext, String str, String str2, String str3, Boolean bool) {
        String str4;
        Event.Builder builder = Event.builder("mp_aweme_follow_check_result", bdpAppContext, null, null);
        builder.kv("aweme_uid", str);
        builder.kv("aweme_id", str2);
        builder.kv("nickname", str3);
        if (bool.booleanValue()) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        builder.kv("result", str4);
        builder.flush();
    }

    public static void mpPublishAudit(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4, String str5) {
        mpPublishAudit(bdpAppContext, str, str2, str3, str4, 0, str5);
    }

    public static void mpPublishClick(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4, String str5) {
        mpPublishClick(bdpAppContext, str, str2, str3, str4, 0, str5);
    }

    public static void mpFirstMeaningfulPaint(final BdpAppContext bdpAppContext, final long j, final boolean z, final boolean z2, final int i, final boolean z3) {
        SchemaInfo schemeInfo;
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        if (appInfo != null) {
            schemeInfo = appInfo.getSchemeInfo();
        } else {
            schemeInfo = null;
        }
        Event.Builder builder = Event.builder("mp_first_meaningful_paint", bdpAppContext, schemeInfo, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.30
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                int i2;
                String version;
                Object obj;
                ArrayMap<String, Long> durationForOpen = ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).getDurationForOpen();
                for (Map.Entry<String, Long> entry : durationForOpen.entrySet()) {
                    kv(entry.getKey(), entry.getValue());
                }
                LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
                PluginFileDao pluginFileDao = ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).fileDao;
                if (pluginFileDao != null) {
                    String version2 = pluginFileDao.metaInfo.getVersion();
                    PluginMetaInfo pluginMetaInfoLIZJ = PluginFileManager.LIZJ(pluginFileDao.metaInfo.LIZIZ());
                    if (pluginMetaInfoLIZJ != null) {
                        version = pluginMetaInfoLIZJ.getVersion();
                    } else {
                        version = null;
                    }
                    kv("plugin_id", pluginFileDao.metaInfo.LIZIZ());
                    kv("plugin_version", version2);
                    kv("plugin_load_type", "restart");
                    if (TextUtils.equals(version, version2)) {
                        obj = "inner";
                    } else {
                        obj = "remote";
                    }
                    kv("plugin_source", obj);
                }
                kv("use_preload_jsc", Integer.valueOf(loadStateManager.isPreloadJsSdk));
                Long l = durationForOpen.get("st_init");
                kv("duration", Long.valueOf(j));
                kv("ever_stopped", Boolean.valueOf(z));
                kv("activity_recreate", Boolean.valueOf(z2));
                kv("result_type", "success");
                kv("render_type", "webview");
                kv("error_msg", CharacterUtils.empty());
                kv("load_type", InnerEventHelper.getLoadType(bdpAppContext));
                kv("local_pkg", Integer.valueOf(InnerEventHelper.getLocalPkg(bdpAppContext)));
                kv("use_preload_webview", Integer.valueOf(loadStateManager.isPreloadHtml));
                if (l != null && l.longValue() < -1) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                kv("use_preload_process", Integer.valueOf(i2));
                kv("progress", Integer.valueOf(i));
                kv("download_ttwebview_cost", Long.valueOf(loadStateManager.downloadTTWebViewCost));
                kv("ttwebview_load_result", loadStateManager.ttwebViewLoadResult);
                kv("hot_reload_result", loadStateManager.hotReloadResult);
                kv("hot_reload_duration", loadStateManager.hotReloadDuration);
                kv("use_preload_frame", Integer.valueOf(loadStateManager.usePreloadFrame));
                kv("use_predefine_jsc", Integer.valueOf(loadStateManager.usePredefineJsc));
                kv("has_vtree", Integer.valueOf(InnerEventHelper.isVTree(bdpAppContext)));
                kv("start_page_is_tab", Integer.valueOf(InnerEventHelper.startPageIsTab(bdpAppContext)));
                InnerEventHelper.appendFirstPageParam(this, z3);
            }
        });
        builder.flush();
    }

    public static void mpLoadResultSuccess(BdpAppContext bdpAppContext, long j, long j2, long j3, boolean z, boolean z2) {
        buildMpLoadResult(bdpAppContext, j, "success", "0", "0", "", "", j2, j3, z, z2).flush();
    }

    public static void mpPreloadProcess(BdpAppContext bdpAppContext, final String str, final long j, final String str2, final String str3, final String str4) {
        Event.Builder builder = Event.builder("mp_preload_process", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.58
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("host_boot_duration", Long.valueOf(j));
                kv("trigger_from", str);
                kv("entrance_form", str2);
                kv("enter_position", str4);
                kv("enter_from_merge", str3);
            }
        });
        builder.flush();
    }

    public static void mpShareError(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final int i, final String str4) {
        Event.Builder builder = Event.builder("mp_share_err", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.10
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("channel", str);
                kv("from", str2);
                kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, str3);
                kv("errorCode", Integer.valueOf(i));
                kv("errorType", str4);
            }
        });
        builder.flush();
    }

    public static void mpStayPageEvent(BdpAppContext bdpAppContext, String str, final String str2, final long j, final String str3, final boolean z) {
        Event.Builder builder = Event.builder("mp_stay_page", bdpAppContext, null, null);
        builder.kv("event_source", pageUrlToRenderEventParam(bdpAppContext, str));
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.2
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                String str4 = str2;
                if (str4 == null) {
                    str4 = "";
                }
                kv("query", str4);
                kv("duration", Long.valueOf(j));
                kv("exit_type", str3);
                kv("has_webview", Integer.valueOf(z ? 1 : 0));
                kv("render_type", "webview");
            }
        });
        builder.flush();
    }

    public static void pluginSubPageLoadResult(BdpAppContext bdpAppContext, final String str, final int i, final String str2, final long j, final String str3) {
        Event.Builder builder = Event.builder("mp_sec_dp_load_result", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.53
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("plugin_name", str);
                kv("result_type", Integer.valueOf(i));
                kv("error_msg", str2);
                kv("duration", Long.valueOf(j));
                kv("render_type", str3);
                PluginFileDao pluginFileDao = PluginSources.getAllCachedPluginFileDao().get(str);
                if (pluginFileDao != null) {
                    kv("current_plugin_version", pluginFileDao.metaInfo.getVersion());
                }
            }
        });
        builder.flush();
    }

    public static void mpAppendHostCookie(BdpAppContext bdpAppContext, String str, String str2, boolean z, boolean z2, boolean z3) {
        Event.Builder builder = Event.builder("mp_append_host_cookie", bdpAppContext, null, null);
        builder.kv("url", str);
        builder.kv("method", str2);
        builder.kv("host_domain_cookie", Boolean.valueOf(z));
        builder.kv("host_login_cookie", Boolean.valueOf(z2));
        builder.kv("miniapp_domain_cookie", Boolean.valueOf(z3));
        builder.flush();
    }

    public static void mpEnterPageEvent(final BdpAppContext bdpAppContext, final String str, final int i, final String str2, final int i2, final boolean z) {
        Event.Builder builder = Event.builder("mp_enter_page", bdpAppContext, null, null);
        builder.kv("event_source", pageUrlToRenderEventParam(bdpAppContext, str2));
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                int i3;
                MetaInfo metaInfo;
                String str3 = str;
                if (str3 == null) {
                    str3 = "";
                }
                kv("query", str3);
                kv("has_webview", Integer.valueOf(i));
                if (!TextUtils.isEmpty(str2)) {
                    kv("last_page_path", str2);
                    kv("last_has_webview", Integer.valueOf(i2));
                    kv("render_type", "webview");
                }
                if (z && ((metaInfo = bdpAppContext.getAppInfo().getMetaInfo()) == null || !metaInfo.hasCustomNavigationBarPermission)) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                kv("not_authorized_use_custom", Integer.valueOf(i3));
            }
        });
        builder.flush();
    }

    public static void mpLoadResultInner(BdpAppContext bdpAppContext, ErrorCodeEvent errorCodeEvent, long j, String str, long j2, long j3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(errorCodeEvent.getCode());
        sb.append("");
        Event.Builder builderBuildMpLoadResult = buildMpLoadResult(bdpAppContext, j, str, StringBuilderCache.release(sb), errorCodeEvent.getSubCode(), errorCodeEvent.getMsg(), errorCodeEvent.getDetailMsg(), j2, j3, false, false);
        builderBuildMpLoadResult.kv("__inner_handled", Boolean.TRUE);
        builderBuildMpLoadResult.flush();
    }

    public static void mpSchemaReplacementResult(String str, String str2, int i, String str3, int i2, long j) {
        Event.Builder builder = Event.builder("mpspu_schema_replacement_result", null, null, null);
        builder.kv("origin_schema_string", str);
        builder.kv("result_schema_string", str2);
        builder.kv("type", Integer.valueOf(i));
        builder.kv("error_msg", str3);
        builder.kv("from_type", Integer.valueOf(i2));
        builder.kv("duration", Long.valueOf(j));
        builder.flush();
    }

    public static void mpShareUpload(BdpAppContext bdpAppContext, final String str, long j, final String str2, final String str3, final boolean z) {
        if (j == 0) {
            return;
        }
        final long jCurrentMillis = TimeMeter.currentMillis() - j;
        Event.Builder builder = Event.builder("mp_share_upload", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.7
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                String str4;
                kv("position", str);
                if (z) {
                    str4 = "token";
                } else {
                    str4 = "link";
                }
                kv("share_type", str4);
                kv("result_type", str2);
                kv("duration", Long.valueOf(jCurrentMillis));
                kv("error_msg", str3);
            }
        });
        builder.flush();
    }

    public static void mpFirstInputDelay(final BdpAppContext bdpAppContext, final long j, final ArrayMap<String, Long> arrayMap, final String str, final boolean z, final int i, final boolean z2) {
        Event.Builder builder = Event.builder("mp_first_input_delay", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.25
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                String launchType;
                int i2;
                for (Map.Entry entry : arrayMap.entrySet()) {
                    kv((String) entry.getKey(), entry.getValue());
                }
                IAppInfo appInfo = bdpAppContext.getAppInfo();
                LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
                PluginFileDao pluginFileDao = ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).fileDao;
                if (pluginFileDao != null) {
                    kv("plugin_id", pluginFileDao.metaInfo.LIZIZ());
                    kv("plugin_version", pluginFileDao.metaInfo.getVersion());
                }
                kv("use_preload_jsc", Integer.valueOf(loadStateManager.isPreloadJsSdk));
                Long l = (Long) arrayMap.get("st_init");
                kv("duration", Long.valueOf(j));
                kv("stop_reason", str);
                kv("ever_stopped", Boolean.valueOf(z));
                kv("last_error", bdpAppContext.getLog().getLastErrorLog());
                if (appInfo != null) {
                    launchType = appInfo.getLaunchType();
                } else {
                    launchType = null;
                }
                kv("launch_type", launchType);
                kv("load_type", InnerEventHelper.getLoadType(bdpAppContext));
                kv("load_state", loadStateManager.getLoadState());
                kv("progress", Integer.valueOf(i));
                kv("load_pkg_source", InnerEventHelper.getPkgSourceInt(bdpAppContext));
                kv("load_subpkg_source", InnerEventHelper.getPkgSourceStr(bdpAppContext));
                kv("load_first_launch", Integer.valueOf(InnerEventHelper.getLoadFirstLaunch(bdpAppContext)));
                kv("render_type", "webview");
                kv("use_preload_webview", Integer.valueOf(loadStateManager.isPreloadHtml));
                if (l != null && l.longValue() < -1) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                kv("use_preload_process", Integer.valueOf(i2));
                kv("download_ttwebview_cost", Long.valueOf(loadStateManager.downloadTTWebViewCost));
                kv("ttwebview_load_result", loadStateManager.ttwebViewLoadResult);
                kv("hot_reload_result", loadStateManager.hotReloadResult);
                kv("hot_reload_duration", loadStateManager.hotReloadDuration);
                kv("use_preload_frame", Integer.valueOf(loadStateManager.usePreloadFrame));
                kv("use_predefine_jsc", Integer.valueOf(loadStateManager.usePredefineJsc));
                kv("has_vtree", Integer.valueOf(InnerEventHelper.isVTree(bdpAppContext)));
                InnerEventHelper.appendFirstPageParam(this, z2);
            }
        });
        builder.flush();
    }

    public static void mpPublishAudit(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final String str4, final int i, final String str5) {
        Event.Builder builder = Event.builder("mp_publish_audit", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.12
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("position", str);
                kv("content_type", str2);
                kv("alias_id", str3);
                kv("filter_id", str4);
                kv("auto_music", Integer.valueOf(i));
                kv("anchor_type", str5);
            }
        });
        builder.flush();
    }

    public static void mpPublishClick(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final String str4, final int i, final String str5) {
        Event.Builder builder = Event.builder("mp_publish_click", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.11
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("position", str);
                kv("content_type", str2);
                kv("alias_id", str3);
                kv("filter_id", str4);
                kv("auto_music", Integer.valueOf(i));
                kv("anchor_type", str5);
            }
        });
        builder.flush();
    }

    public static void mpShareObserver(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final String str4, final String str5, final boolean z) {
        Event.Builder builder = Event.builder("mp_share_observer", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.15
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                String str6;
                if (TextUtils.isEmpty(str)) {
                    str6 = "";
                } else {
                    str6 = str;
                }
                kv("channel", str6);
                kv("from", str2);
                kv("stage", str3);
                kv("timeline", Long.valueOf(System.currentTimeMillis()));
                kv("alias_id", str4);
                kv("result_type", str5);
                kv("is_forward", Integer.valueOf(!z ? 1 : 0));
            }
        });
        builder.flush();
    }

    public static void mpTimeToInteractive(final BdpAppContext bdpAppContext, final long j, final ArrayMap<String, Long> arrayMap, final String str, final boolean z, final int i, final boolean z2) {
        Event.Builder builder = Event.builder("mp_time_to_interactive", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.26
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                String launchType;
                int i2;
                for (Map.Entry entry : arrayMap.entrySet()) {
                    kv((String) entry.getKey(), entry.getValue());
                }
                IAppInfo appInfo = bdpAppContext.getAppInfo();
                LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
                PluginFileDao pluginFileDao = ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).fileDao;
                if (pluginFileDao != null) {
                    kv("plugin_id", pluginFileDao.metaInfo.LIZIZ());
                    kv("plugin_version", pluginFileDao.metaInfo.getVersion());
                }
                kv("use_preload_jsc", Integer.valueOf(loadStateManager.isPreloadJsSdk));
                Long l = (Long) arrayMap.get("st_init");
                kv("open_duration", Long.valueOf(j));
                kv("stop_reason", str);
                kv("ever_stopped", Boolean.valueOf(z));
                kv("last_error", bdpAppContext.getLog().getLastErrorLog());
                if (appInfo != null) {
                    launchType = appInfo.getLaunchType();
                } else {
                    launchType = null;
                }
                kv("launch_type", launchType);
                kv("load_type", InnerEventHelper.getLoadType(bdpAppContext));
                kv("load_state", loadStateManager.getLoadState());
                kv("progress", Integer.valueOf(i));
                kv("load_pkg_source", InnerEventHelper.getPkgSourceInt(bdpAppContext));
                kv("load_subpkg_source", InnerEventHelper.getPkgSourceStr(bdpAppContext));
                kv("load_first_launch", Integer.valueOf(InnerEventHelper.getLoadFirstLaunch(bdpAppContext)));
                kv("render_type", "webview");
                kv("use_preload_webview", Integer.valueOf(loadStateManager.isPreloadHtml));
                if (l != null && l.longValue() < -1) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                kv("use_preload_process", Integer.valueOf(i2));
                kv("download_ttwebview_cost", Long.valueOf(loadStateManager.downloadTTWebViewCost));
                kv("ttwebview_load_result", loadStateManager.ttwebViewLoadResult);
                kv("hot_reload_result", loadStateManager.hotReloadResult);
                kv("hot_reload_duration", loadStateManager.hotReloadDuration);
                kv("use_preload_frame", Integer.valueOf(loadStateManager.usePreloadFrame));
                kv("use_predefine_jsc", Integer.valueOf(loadStateManager.usePredefineJsc));
                kv("has_vtree", Integer.valueOf(InnerEventHelper.isVTree(bdpAppContext)));
                InnerEventHelper.appendFirstPageParam(this, z2);
            }
        });
        builder.flush();
    }

    public static void mpTotalBlockTime(final BdpAppContext bdpAppContext, final long j, final ArrayMap<String, Long> arrayMap, final String str, final boolean z, final int i, final boolean z2) {
        Event.Builder builder = Event.builder("mp_total_block_time", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.27
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                String launchType;
                int i2;
                for (Map.Entry entry : arrayMap.entrySet()) {
                    kv((String) entry.getKey(), entry.getValue());
                }
                IAppInfo appInfo = bdpAppContext.getAppInfo();
                LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
                PluginFileDao pluginFileDao = ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).fileDao;
                if (pluginFileDao != null) {
                    kv("plugin_id", pluginFileDao.metaInfo.LIZIZ());
                    kv("plugin_version", pluginFileDao.metaInfo.getVersion());
                }
                kv("use_preload_jsc", Integer.valueOf(loadStateManager.isPreloadJsSdk));
                Long l = (Long) arrayMap.get("st_init");
                kv("duration", Long.valueOf(j));
                kv("stop_reason", str);
                kv("ever_stopped", Boolean.valueOf(z));
                kv("last_error", bdpAppContext.getLog().getLastErrorLog());
                if (appInfo != null) {
                    launchType = appInfo.getLaunchType();
                } else {
                    launchType = null;
                }
                kv("launch_type", launchType);
                kv("load_type", InnerEventHelper.getLoadType(bdpAppContext));
                kv("load_state", loadStateManager.getLoadState());
                kv("progress", Integer.valueOf(i));
                kv("load_pkg_source", InnerEventHelper.getPkgSourceInt(bdpAppContext));
                kv("load_subpkg_source", InnerEventHelper.getPkgSourceStr(bdpAppContext));
                kv("load_first_launch", Integer.valueOf(InnerEventHelper.getLoadFirstLaunch(bdpAppContext)));
                kv("render_type", "webview");
                kv("use_preload_webview", Integer.valueOf(loadStateManager.isPreloadHtml));
                if (l != null && l.longValue() < -1) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                kv("use_preload_process", Integer.valueOf(i2));
                kv("download_ttwebview_cost", Long.valueOf(loadStateManager.downloadTTWebViewCost));
                kv("ttwebview_load_result", loadStateManager.ttwebViewLoadResult);
                kv("hot_reload_result", loadStateManager.hotReloadResult);
                kv("hot_reload_duration", loadStateManager.hotReloadDuration);
                kv("use_preload_frame", Integer.valueOf(loadStateManager.usePreloadFrame));
                kv("use_predefine_jsc", Integer.valueOf(loadStateManager.usePredefineJsc));
                kv("has_vtree", Integer.valueOf(InnerEventHelper.isVTree(bdpAppContext)));
                InnerEventHelper.appendFirstPageParam(this, z2);
            }
        });
        builder.flush();
    }

    public static void mpFollowAwemeUserCardClick(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4, String str5, String str6) {
        Event.Builder builder = Event.builder("mp_aweme_user_follow_card_click", bdpAppContext, null, null);
        builder.kv("aweme_uid", str3);
        builder.kv("card_type", str4);
        builder.kv("nickname", str2);
        builder.kv("function_type", str5);
        builder.kv("aweme_id", str);
        builder.kv("click_type", str6);
        builder.flush();
    }

    public static void mpFollowAwemeUserCardShow(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4, String str5, String str6) {
        Event.Builder builder = Event.builder("mp_aweme_user_follow_card_show", bdpAppContext, null, null);
        builder.kv("aweme_uid", str3);
        builder.kv("card_type", str4);
        builder.kv("nickname", str2);
        builder.kv("function_type", str5);
        builder.kv("aweme_id", str);
        builder.kv("btn_type", str6);
        builder.flush();
    }

    public static void mpPluginConfigMergeResult(BdpAppContext bdpAppContext, String str, String str2, int i, String str3, long j, long j2) {
        String version;
        PluginFileDao pluginFileDao = PluginSources.getAllCachedPluginFileDao().get(str);
        if (pluginFileDao != null) {
            version = pluginFileDao.metaInfo.getVersion();
        } else {
            version = "";
        }
        Event.Builder builder = Event.builder("mp_plugin_config_load_result", bdpAppContext, null, null);
        builder.kv("plugin_id", str);
        builder.kv("plugin_load_time_type", str2);
        builder.kv("error_code", Integer.valueOf(i));
        builder.kv("error_msg", str3);
        builder.kv("load_duration", Long.valueOf(j));
        builder.kv("merge_duration", Long.valueOf(j2));
        builder.kv("current_plugin_version", version);
        builder.flush();
    }

    public static void mpRemoteDebugRetry(BdpAppContext bdpAppContext, String str, Long l, int i, String str2, int i2, String str3) {
        Event.Builder builder = Event.builder("mp_remote_debug_retry", bdpAppContext, null, null);
        builder.kv("type", str);
        builder.kv("total_duration", l);
        builder.kv("retry_count", Integer.valueOf(i));
        builder.kv("net_available", Integer.valueOf(NetUtil.isNetworkAvailable(bdpAppContext.getApplicationContext()) ? 1 : 0));
        builder.kv("debug_status", str2);
        builder.kv("status", Integer.valueOf(i2));
        builder.kv("url", str3);
        builder.flush();
    }

    public static void mpPublishProcess(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4, int i, String str5, String str6) {
        mpPublishProcess(bdpAppContext, str, str2, str3, str4, i, str5, str6, 0);
    }

    public static void mpFirstScreenPaint(final BdpAppContext bdpAppContext, final String str, final long j, final ArrayMap<String, Long> arrayMap, final String str2, final boolean z, final int i, final boolean z2) {
        Event.Builder builder = Event.builder("mp_first_screen_paint", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.29
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                String launchType;
                int i2;
                for (Map.Entry entry : arrayMap.entrySet()) {
                    kv((String) entry.getKey(), entry.getValue());
                }
                IAppInfo appInfo = bdpAppContext.getAppInfo();
                LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
                PluginFileDao pluginFileDao = ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).fileDao;
                if (pluginFileDao != null) {
                    kv("plugin_id", pluginFileDao.metaInfo.LIZIZ());
                    kv("plugin_version", pluginFileDao.metaInfo.getVersion());
                }
                kv("use_preload_jsc", Integer.valueOf(loadStateManager.isPreloadJsSdk));
                Long l = (Long) arrayMap.get("st_init");
                kv("result_type", str);
                kv("open_duration", Long.valueOf(j));
                kv("stop_reason", str2);
                kv("ever_stopped", Boolean.valueOf(z));
                kv("last_error", bdpAppContext.getLog().getLastErrorLog());
                if (appInfo != null) {
                    launchType = appInfo.getLaunchType();
                } else {
                    launchType = null;
                }
                kv("launch_type", launchType);
                kv("load_type", InnerEventHelper.getLoadType(bdpAppContext));
                kv("load_state", loadStateManager.getLoadState());
                kv("bullet_load_state", loadStateManager.getBulletLoadState());
                kv("progress", Integer.valueOf(i));
                kv("load_pkg_source", InnerEventHelper.getPkgSourceInt(bdpAppContext));
                kv("load_subpkg_source", InnerEventHelper.getPkgSourceStr(bdpAppContext));
                kv("load_first_launch", Integer.valueOf(InnerEventHelper.getLoadFirstLaunch(bdpAppContext)));
                kv("render_type", "webview");
                kv("use_preload_webview", Integer.valueOf(loadStateManager.isPreloadHtml));
                if (l != null && l.longValue() < -1) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                kv("use_preload_process", Integer.valueOf(i2));
                kv("download_ttwebview_cost", Long.valueOf(loadStateManager.downloadTTWebViewCost));
                kv("ttwebview_load_result", loadStateManager.ttwebViewLoadResult);
                kv("hot_reload_result", loadStateManager.hotReloadResult);
                kv("hot_reload_duration", loadStateManager.hotReloadDuration);
                kv("use_preload_frame", Integer.valueOf(loadStateManager.usePreloadFrame));
                kv("use_predefine_jsc", Integer.valueOf(loadStateManager.usePredefineJsc));
                InnerEventHelper.appendFirstPageParam(this, z2);
            }
        });
        builder.flush();
    }

    public static void mpAwemeFollowResult(BdpAppContext bdpAppContext, String str, String str2, String str3, Boolean bool, String str4, String str5, String str6) {
        String str7;
        Event.Builder builder = Event.builder("mp_aweme_follow_result", bdpAppContext, null, null);
        builder.kv("aweme_uid", str3);
        builder.kv("followed_type", str4);
        if (bool.booleanValue()) {
            str7 = ProfileManager.VERSION;
        } else {
            str7 = "0";
        }
        builder.kv("result", str7);
        builder.kv("unfollow_reason", str5);
        builder.kv("nickname", str2);
        builder.kv("aweme_id", str);
        builder.kv("function_type", str6);
        builder.flush();
    }

    public static void mpFollowAwemeUserCardClickResult(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Event.Builder builder = Event.builder("mp_aweme_user_follow_card_click_result", bdpAppContext, null, null);
        builder.kv("aweme_uid", str3);
        builder.kv("card_type", str4);
        builder.kv("nickname", str2);
        builder.kv("function_type", str5);
        builder.kv("aweme_id", str);
        builder.kv("click_type", str6);
        builder.kv("result_type", str7);
        builder.flush();
    }

    public static void mpLoadDomReady(final BdpAppContext bdpAppContext, SchemaInfo schemaInfo, final long j, final long j2, final long j3, final boolean z, final boolean z2, final long j4) {
        Event.Builder builder = Event.builder("mp_load_domready", bdpAppContext, schemaInfo, null);
        builder.kv("event_source", getCurrentRenderTypeParam(bdpAppContext));
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.23
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                int i;
                String version;
                Object obj;
                ArrayMap<String, Long> durationForOpen = ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).getDurationForOpen();
                for (Map.Entry<String, Long> entry : durationForOpen.entrySet()) {
                    kv(entry.getKey(), entry.getValue());
                }
                LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
                PluginFileDao pluginFileDao = ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).fileDao;
                if (pluginFileDao != null) {
                    String version2 = pluginFileDao.metaInfo.getVersion();
                    PluginMetaInfo pluginMetaInfoLIZJ = PluginFileManager.LIZJ(pluginFileDao.metaInfo.LIZIZ());
                    if (pluginMetaInfoLIZJ != null) {
                        version = pluginMetaInfoLIZJ.getVersion();
                    } else {
                        version = null;
                    }
                    kv("plugin_id", pluginFileDao.metaInfo.LIZIZ());
                    kv("plugin_version", version2);
                    kv("plugin_load_type", "restart");
                    if (TextUtils.equals(version, version2)) {
                        obj = "inner";
                    } else {
                        obj = "remote";
                    }
                    kv("plugin_source", obj);
                }
                kv("use_preload_jsc", Integer.valueOf(loadStateManager.isPreloadJsSdk));
                Long l = durationForOpen.get("st_init");
                kv("duration", Long.valueOf(j));
                kv("total_duration", Long.valueOf(j3));
                kv("open_duration", Long.valueOf(j2));
                kv("ever_stopped", Boolean.valueOf(z));
                kv("activity_recreate", Boolean.valueOf(z2));
                kv("result_type", "success");
                kv("render_type", "webview");
                kv("error_msg", CharacterUtils.empty());
                kv("load_type", InnerEventHelper.getLoadType(bdpAppContext));
                kv("local_pkg", Integer.valueOf(InnerEventHelper.getLocalPkg(bdpAppContext)));
                kv("use_preload_webview", Integer.valueOf(loadStateManager.isPreloadHtml));
                if (l != null && l.longValue() < -1) {
                    i = 1;
                } else {
                    i = 0;
                }
                kv("use_preload_process", Integer.valueOf(i));
                kv("st_open_duration", Long.valueOf(j4));
                kv("download_ttwebview_cost", Long.valueOf(loadStateManager.downloadTTWebViewCost));
                kv("ttwebview_load_result", loadStateManager.ttwebViewLoadResult);
                kv("hot_reload_result", loadStateManager.hotReloadResult);
                kv("hot_reload_duration", loadStateManager.hotReloadDuration);
                kv("use_preload_frame", Integer.valueOf(loadStateManager.usePreloadFrame));
                kv("use_predefine_jsc", Integer.valueOf(loadStateManager.usePredefineJsc));
                kv("has_vtree", Integer.valueOf(InnerEventHelper.isVTree(bdpAppContext)));
                kv("start_page_is_tab", Integer.valueOf(InnerEventHelper.startPageIsTab(bdpAppContext)));
                kv("is_loaded_skeleton", Integer.valueOf(loadStateManager.isLoadedSkeleton));
            }
        });
        builder.flush();
    }

    public static void mpLoadResult(BdpAppContext bdpAppContext, ErrorCodeEvent errorCodeEvent, long j, String str, long j2, long j3, boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(errorCodeEvent.getCode());
        sb.append("");
        buildMpLoadResult(bdpAppContext, j, str, StringBuilderCache.release(sb), errorCodeEvent.getSubCode(), errorCodeEvent.getMsg(), errorCodeEvent.getDetailMsg(), j2, j3, z, z2).flush();
    }

    public static void mpShareWindow(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final String str4, final String str5, long j, final String str6) {
        if (j == 0) {
            return;
        }
        final long jCurrentMillis = TimeMeter.currentMillis() - j;
        Event.Builder builder = Event.builder("mp_share_window", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.8
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("platform", str4);
                kv("position", str2);
                kv("share_method", str);
                kv("result_type", str5);
                kv("duration", Long.valueOf(jCurrentMillis));
                kv("content_type", str3);
                kv("error_msg", str6);
            }
        });
        builder.flush();
    }

    public static void mpFirstContentfulPaint(final BdpAppContext bdpAppContext, final String str, final long j, final ArrayMap<String, Long> arrayMap, final String str2, final boolean z, boolean z2, final int i, final boolean z3) {
        Event.Builder builder = Event.builder("mp_first_contentful_paint", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.24
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                String launchType;
                int i2;
                for (Map.Entry entry : arrayMap.entrySet()) {
                    kv((String) entry.getKey(), entry.getValue());
                }
                IAppInfo appInfo = bdpAppContext.getAppInfo();
                LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
                PluginFileDao pluginFileDao = ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).fileDao;
                if (pluginFileDao != null) {
                    kv("plugin_id", pluginFileDao.metaInfo.LIZIZ());
                    kv("plugin_version", pluginFileDao.metaInfo.getVersion());
                }
                kv("use_preload_jsc", Integer.valueOf(loadStateManager.isPreloadJsSdk));
                Long l = (Long) arrayMap.get("st_init");
                kv("result_type", str);
                kv("open_duration", Long.valueOf(j));
                kv("stop_reason", str2);
                kv("ever_stopped", Boolean.valueOf(z));
                kv("last_error", bdpAppContext.getLog().getLastErrorLog());
                if (appInfo != null) {
                    launchType = appInfo.getLaunchType();
                } else {
                    launchType = null;
                }
                kv("launch_type", launchType);
                kv("load_type", InnerEventHelper.getLoadType(bdpAppContext));
                kv("load_state", loadStateManager.getLoadState());
                kv("bullet_load_state", loadStateManager.getBulletLoadState());
                kv("progress", Integer.valueOf(i));
                kv("load_pkg_source", InnerEventHelper.getPkgSourceInt(bdpAppContext));
                kv("load_subpkg_source", InnerEventHelper.getPkgSourceStr(bdpAppContext));
                kv("load_first_launch", Integer.valueOf(InnerEventHelper.getLoadFirstLaunch(bdpAppContext)));
                kv("render_type", "webview");
                kv("use_preload_webview", Integer.valueOf(loadStateManager.isPreloadHtml));
                if (l != null && l.longValue() < -1) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                kv("use_preload_process", Integer.valueOf(i2));
                kv("download_ttwebview_cost", Long.valueOf(loadStateManager.downloadTTWebViewCost));
                kv("ttwebview_load_result", loadStateManager.ttwebViewLoadResult);
                kv("hot_reload_result", loadStateManager.hotReloadResult);
                kv("hot_reload_duration", loadStateManager.hotReloadDuration);
                kv("use_preload_frame", Integer.valueOf(loadStateManager.usePreloadFrame));
                kv("use_predefine_jsc", Integer.valueOf(loadStateManager.usePredefineJsc));
                kv("has_vtree", Integer.valueOf(InnerEventHelper.isVTree(bdpAppContext)));
                kv("start_page_is_tab", Integer.valueOf(InnerEventHelper.startPageIsTab(bdpAppContext)));
                InnerEventHelper.appendFirstPageParam(this, z3);
            }
        });
        builder.flush();
    }

    public static void mpPublishDone(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4, String str5, Integer num, String str6, String str7) {
        mpPublishDone(bdpAppContext, str, str2, str3, str4, str5, num, str6, 0, null, null, null, str7, null);
    }

    public static void mpPublishProcess(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final String str4, final int i, final String str5, final String str6, final int i2) {
        Event.Builder builder = Event.builder("mp_publish_process", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.13
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("position", str);
                kv("content_type", str2);
                kv("alias_id", str3);
                kv("filter_id", str4);
                kv("duration", Integer.valueOf(i));
                kv("result_type", str5);
                kv("fail_type", str6);
                kv("auto_music", Integer.valueOf(i2));
            }
        });
        builder.flush();
    }

    public static void mpGetLocationDetails(BdpAppContext bdpAppContext, String str, Long l, Long l2, Long l3, Boolean bool, String str2, Boolean bool2, String str3) {
        Event.Builder builder = Event.builder("mp_get_location_details", bdpAppContext, null, null);
        builder.kv("api_name", str);
        builder.kv("locate_time", l);
        builder.kv("total_time", l2);
        builder.kv("auth_time", l3);
        builder.kv("first_locate", Integer.valueOf(bool.booleanValue() ? 1 : 0));
        builder.kv("from", str2);
        builder.kv("high_accuracy", Integer.valueOf(bool2.booleanValue() ? 1 : 0));
        builder.kv("coordinate_type", str3);
        builder.flush();
    }

    public static void mpRemoteDebugResult(BdpAppContext bdpAppContext, String str, long j, long j2, int i, String str2, String str3, int i2, String str4) {
        Event.Builder builder = Event.builder("mp_remote_debug_result", bdpAppContext, null, null);
        builder.kv("result", str);
        builder.kv("total_duration", Long.valueOf(j));
        builder.kv("duration", Long.valueOf(j2));
        builder.kv("error_code", Integer.valueOf(i));
        builder.kv("error_msg", str2);
        builder.kv("net_available", Integer.valueOf(NetUtil.isNetworkAvailable(bdpAppContext.getApplicationContext()) ? 1 : 0));
        builder.kv("debug_status", str3);
        builder.kv("status", Integer.valueOf(i2));
        builder.kv("url", str4);
        builder.flush();
    }

    public static void mpRemoteDebugStart(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4, int i, boolean z, boolean z2, boolean z3) {
        Event.Builder builder = Event.builder("mp_remote_debug_start", bdpAppContext, null, null);
        builder.kv("ide_version", str);
        builder.kv("ide_os", str2);
        builder.kv("ide_device_id", str3);
        builder.kv("ide_user_id", str4);
        builder.kv("inspect_version", Integer.valueOf(i));
        builder.kv("use_local_network", Integer.valueOf(z ? 1 : 0));
        builder.kv("in_local_network", Integer.valueOf(z2 ? 1 : 0));
        builder.kv("in_ipv4", Integer.valueOf(z3 ? 1 : 0));
        builder.flush();
    }

    public static void mpLargestContentfulPaint(final BdpAppContext bdpAppContext, final String str, final long j, final ArrayMap<String, Long> arrayMap, final String str2, final boolean z, final int i, final boolean z2, final String str3, final JSONObject jSONObject) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("InnerEventHelper", "mpLargestContentfulPaint");
        }
        BdpPool.execute(BdpTask.TaskType.CPU, new Runnable() { // from class: com.tt.miniapp.event.InnerEventHelper.28
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Event.Builder builder = Event.builder("mp_largest_contentful_paint", bdpAppContext, null, null);
                builder.kv("event_source", InnerEventHelper.getCurrentRenderTypeParam(bdpAppContext));
                builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.28.1
                    @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                    public void lazyParams() {
                        String launchType;
                        int i2;
                        for (Map.Entry entry : arrayMap.entrySet()) {
                            kv((String) entry.getKey(), entry.getValue());
                        }
                        IAppInfo appInfo = bdpAppContext.getAppInfo();
                        LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
                        PluginFileDao pluginFileDao = ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).fileDao;
                        if (pluginFileDao != null) {
                            kv("plugin_id", pluginFileDao.metaInfo.LIZIZ());
                            kv("plugin_version", pluginFileDao.metaInfo.getVersion());
                        }
                        kv("use_preload_jsc", Integer.valueOf(loadStateManager.isPreloadJsSdk));
                        Long l = (Long) arrayMap.get("st_init");
                        kv("result_type", str);
                        kv("stop_reason", str2);
                        kv("ever_stopped", Boolean.valueOf(z));
                        kv("last_error", bdpAppContext.getLog().getLastErrorLog());
                        if (appInfo != null) {
                            launchType = appInfo.getLaunchType();
                        } else {
                            launchType = null;
                        }
                        kv("launch_type", launchType);
                        kv("load_type", InnerEventHelper.getLoadType(bdpAppContext));
                        kv("load_state", loadStateManager.getLoadState());
                        kv("bullet_load_state", loadStateManager.getBulletLoadState());
                        kv("progress", Integer.valueOf(i));
                        kv("load_pkg_source", InnerEventHelper.getPkgSourceInt(bdpAppContext));
                        kv("load_subpkg_source", InnerEventHelper.getPkgSourceStr(bdpAppContext));
                        kv("load_first_launch", Integer.valueOf(InnerEventHelper.getLoadFirstLaunch(bdpAppContext)));
                        kv("render_type", "webview");
                        kv("use_preload_webview", Integer.valueOf(loadStateManager.isPreloadHtml));
                        if (l != null && l.longValue() < -1) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        kv("use_preload_process", Integer.valueOf(i2));
                        kv("download_ttwebview_cost", Long.valueOf(loadStateManager.downloadTTWebViewCost));
                        kv("ttwebview_load_result", loadStateManager.ttwebViewLoadResult);
                        kv("hot_reload_result", loadStateManager.hotReloadResult);
                        kv("hot_reload_duration", loadStateManager.hotReloadDuration);
                        kv("use_preload_frame", Integer.valueOf(loadStateManager.usePreloadFrame));
                        kv("use_predefine_jsc", Integer.valueOf(loadStateManager.usePredefineJsc));
                        kv("is_loaded_skeleton", Integer.valueOf(loadStateManager.isLoadedSkeleton));
                        kv("trigger_scene", str3);
                        JSONObject jSONObject2 = jSONObject;
                        if (jSONObject2 != null) {
                            kv("extra_params", jSONObject2);
                        }
                        long j2 = j;
                        if (j2 > 0) {
                            kv("open_duration", Long.valueOf(j2));
                        }
                        kv("has_vtree", Integer.valueOf(InnerEventHelper.isVTree(bdpAppContext)));
                        kv("start_page_is_tab", Integer.valueOf(InnerEventHelper.startPageIsTab(bdpAppContext)));
                        InnerEventHelper.appendFirstPageParam(this, z2);
                    }
                });
                builder.flush();
            }
        });
    }

    public static void mpHotReloadStart(BdpAppContext bdpAppContext, boolean z, String str, int i, boolean z2, int i2, String str2, String str3, boolean z3, boolean z4) {
        Event.Builder builder = Event.builder("mp_hot_reload_start", bdpAppContext, null, null);
        builder.kv("is_first_screen", Boolean.valueOf(z));
        builder.kv("page_url", str);
        builder.kv("dependence", Integer.valueOf(i));
        builder.kv("components", str2);
        builder.kv("key_component", str3);
        builder.kv("is_first_time_in_lifecycle", Boolean.valueOf(z2));
        builder.kv("nth_try", Integer.valueOf(i2));
        builder.kv("is_sync", Boolean.valueOf(z3));
        builder.kv("is_preload", Boolean.valueOf(z4));
        builder.flush();
    }

    public static void mpPageLoadResult(BdpAppContext bdpAppContext, final String str, final int i, final int i2, final boolean z, final String str2, final String str3, final String str4, final long j, final String str5, final SchemaInfo.VersionType versionType) {
        Event.Builder builder = Event.builder("mp_page_load_result", bdpAppContext, null, null);
        builder.kv("event_source", pageUrlToRenderEventParam(bdpAppContext, str));
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.39
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                String strRelease;
                kv("page_path", str);
                if (TextUtils.isEmpty(str2)) {
                    strRelease = str;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("?");
                    sb.append(str2);
                    strRelease = StringBuilderCache.release(sb);
                }
                kv("page_path_query", strRelease);
                kv("result_type", str4);
                kv("duration", Long.valueOf(j));
                kv("render_type", str3);
                kv("error_msg", str5);
                kv("version_type", versionType.name());
                kv("is_fp_page", Integer.valueOf(i));
                kv("embed_type", Integer.valueOf(i2));
                kv("is_tt_webview", Boolean.valueOf(z));
            }
        });
        builder.flush();
    }

    public static Event.Builder buildMpLoadResult(final BdpAppContext bdpAppContext, final long j, final String str, final String str2, final String str3, final String str4, final String str5, final long j2, final long j3, final boolean z, final boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#buildMpLoadResult type=");
        sb.append(str);
        BdpLogger.i("InnerEventHelper", StringBuilderCache.release(sb));
        Event.Builder builder = Event.builder("mp_load_result", bdpAppContext, null, null);
        builder.kv("event_source", getCurrentRenderTypeParam(bdpAppContext));
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.16
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                ArrayMap<String, Long> arrayMap;
                Object launchType;
                int i;
                String version;
                Object obj;
                try {
                    LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
                    BdpAppContext bdpAppContext2 = bdpAppContext;
                    if (bdpAppContext2 instanceof MiniAppContext) {
                        arrayMap = ((LaunchScheduler) bdpAppContext2.getService(LaunchScheduler.class)).getDurationForOpen();
                        for (Map.Entry<String, Long> entry : arrayMap.entrySet()) {
                            kv(entry.getKey(), entry.getValue());
                        }
                    } else {
                        arrayMap = new ArrayMap<>();
                    }
                    IAppInfo appInfo = bdpAppContext.getAppInfo();
                    PluginFileDao pluginFileDao = loadStateManager.fileDao;
                    if (pluginFileDao != null) {
                        String version2 = pluginFileDao.metaInfo.getVersion();
                        PluginMetaInfo pluginMetaInfoLIZJ = PluginFileManager.LIZJ(pluginFileDao.metaInfo.LIZIZ());
                        if (pluginMetaInfoLIZJ != null) {
                            version = pluginMetaInfoLIZJ.getVersion();
                        } else {
                            version = null;
                        }
                        kv("plugin_id", pluginFileDao.metaInfo.LIZIZ());
                        kv("plugin_version", version2);
                        kv("plugin_load_type", "restart");
                        if (TextUtils.equals(version, version2)) {
                            obj = "inner";
                        } else {
                            obj = "remote";
                        }
                        kv("plugin_source", obj);
                    }
                    kv("use_preload_jsc", Integer.valueOf(loadStateManager.isPreloadJsSdk));
                    Long l = arrayMap.get("st_init");
                    kv("duration", Long.valueOf(j));
                    if (appInfo != null) {
                        launchType = appInfo.getLaunchType();
                    } else {
                        launchType = null;
                    }
                    kv("launch_type", launchType);
                    kv("result_type", str);
                    kv("ever_stopped", Boolean.valueOf(z));
                    kv("activity_recreate", Boolean.valueOf(z2));
                    kv("load_type", InnerEventHelper.getLoadType(bdpAppContext));
                    kv("error_code", str2);
                    kv("sub_error_code", str3);
                    kv("error_msg", str4);
                    kv("detail_msg", str5);
                    kv("total_duration", Long.valueOf(j3));
                    kv("open_duration", Long.valueOf(j2));
                    kv("load_state", loadStateManager.getLoadState());
                    kv("bullet_load_state", loadStateManager.getBulletLoadState());
                    kv("load_pkg_source", InnerEventHelper.getPkgSourceInt(bdpAppContext));
                    kv("load_subpkg_source", InnerEventHelper.getPkgSourceStr(bdpAppContext));
                    if (bdpAppContext instanceof MiniAppContext) {
                        kv("render_type", "webview");
                    }
                    kv("load_image", loadStateManager.getLoadingBgState());
                    kv("subpackage", loadStateManager.getStartUpSubPkgType());
                    kv("load_first_launch", Integer.valueOf(InnerEventHelper.getLoadFirstLaunch(bdpAppContext)));
                    kv("use_preload_webview", Integer.valueOf(loadStateManager.isPreloadHtml));
                    if (l != null && l.longValue() < -1) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    kv("use_preload_process", Integer.valueOf(i));
                    kv("download_ttwebview_cost", Long.valueOf(loadStateManager.downloadTTWebViewCost));
                    kv("ttwebview_load_result", loadStateManager.ttwebViewLoadResult);
                    kv("hot_reload_result", loadStateManager.hotReloadResult);
                    kv("hot_reload_duration", loadStateManager.hotReloadDuration);
                    kv("use_preload_frame", Integer.valueOf(loadStateManager.usePreloadFrame));
                    kv("use_predefine_jsc", Integer.valueOf(loadStateManager.usePredefineJsc));
                    kv("is_loaded_skeleton", Integer.valueOf(loadStateManager.isLoadedSkeleton));
                    kv("is_showed_loading", Integer.valueOf(loadStateManager.isShowedLoading));
                    if (appInfo.getAppId() != null) {
                        kv("app_cache_size", Long.valueOf(IOUtils.getFileSize(MiniAppFileManager.getAppDir(bdpAppContext.getApplicationContext(), appInfo.getAppId()))));
                    }
                    kv("pad_adapter_enable", Boolean.valueOf(WindowAdapterUtil.isLargeScreenAndABOpen()));
                    AppConfig orNull = ((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).loadAppConfig("").getOrNull();
                    if (orNull != null) {
                        kv("resizable", Boolean.valueOf(((Boolean) orNull.LJIJJ.getValue()).booleanValue()));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.ev.InnerEventHelper$16", "lazyParams", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("InnerEventHelper", "buildMpLoadResult params error", th);
                    kv("duration", Long.valueOf(j));
                    kv("result_type", str);
                    kv("ever_stopped", Boolean.valueOf(z));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ResultParamsError ");
                    sb2.append(th.getMessage());
                    sb2.append(" | ");
                    sb2.append(str4);
                    kv("error_msg", StringBuilderCache.release(sb2));
                    kv("total_duration", Long.valueOf(j3));
                    kv("open_duration", Long.valueOf(j2));
                    BdpExceptionMonitor.reportCustomException(null, "buildMpLoadResultParamsError", th, null, null, null);
                }
            }
        });
        return builder;
    }

    public static void mpNotifyAuthAllow(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final Boolean bool, final String str4, final Boolean bool2, final String str5, final String str6, final String str7, final String str8, final String str9) {
        Event.Builder builder = Event.builder("mp_notify_auth_allow", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.47
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("auth_type", str);
                kv("checkbox_location", str2);
                kv("default_check_content", str3);
                if (bool.booleanValue()) {
                    kv("if_show_feed_recommend_checkbox", ProfileManager.VERSION);
                    kv("feed_recommend_ui", str4);
                } else {
                    kv("if_show_feed_recommend_checkbox", "0");
                }
                if (bool2.booleanValue()) {
                    kv("if_accept_feed_recommend", ProfileManager.VERSION);
                } else {
                    kv("if_accept_feed_recommend", "0");
                }
                kv("final_check_content", str5);
                kv("start_notify_component", str6);
                kv("end_notify_component", str7);
                kv("default_check_id", str8);
                kv("final_check_id", str9);
            }
        });
        builder.flush();
    }

    public static void mpNotifyAuthReject(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final Boolean bool, final String str4, final Boolean bool2, final String str5, final String str6, final String str7, final String str8, final String str9) {
        Event.Builder builder = Event.builder("mp_notify_auth_reject", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.48
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("auth_type", str);
                kv("checkbox_location", str2);
                kv("default_check_content", str3);
                if (bool.booleanValue()) {
                    kv("if_show_feed_recommend_checkbox", ProfileManager.VERSION);
                    kv("feed_recommend_ui", str4);
                } else {
                    kv("if_show_feed_recommend_checkbox", "0");
                }
                if (bool2.booleanValue()) {
                    kv("if_accept_feed_recommend", ProfileManager.VERSION);
                } else {
                    kv("if_accept_feed_recommend", "0");
                }
                kv("final_check_content", str5);
                kv("start_notify_component", str6);
                kv("end_notify_component", str7);
                kv("default_check_id", str8);
                kv("final_check_id", str9);
            }
        });
        builder.flush();
    }

    public static void mpShareResult(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final int i, final String str8, final boolean z, final boolean z2) {
        Event.Builder builder = Event.builder("mp_share_result", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.9
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("channel", str);
                kv("from", str2);
                kv("result_type", str3);
                kv("platform", str6);
                kv("share_method", str4);
                kv("content_type", str5);
                kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, str7);
                kv("errorCode", Integer.valueOf(i));
                kv("errorType", str8);
                kv("needAnchor", Boolean.valueOf(z));
                kv("anchorAttach", Boolean.valueOf(z2));
            }
        });
        builder.flush();
    }

    public static void mpPublishDone(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final String str4, final String str5, final Integer num, final String str6, final int i, final String str7, final String str8, final String str9, final String str10, final String str11) {
        Event.Builder builder = Event.builder("mp_publish_done", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.InnerEventHelper.14
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("position", str);
                kv("content_type", str2);
                kv("alias_id", str3);
                kv("filter_id", str4);
                kv("result_type", str5);
                kv("is_silent", num);
                kv("filter_result", str6);
                kv("auto_music", Integer.valueOf(i));
                kv("music_id", str7);
                kv("publish_method", str9);
                kv("mark_config", str8);
                kv("anchor_type", str10);
                kv("group_id", str11);
            }
        });
        builder.flush();
    }

    public static void mpHotReloadResult(BdpAppContext bdpAppContext, String str, String str2, boolean z, String str3, int i, long j, boolean z2, int i2, boolean z3, int i3, int i4, String str4, boolean z4, boolean z5, String str5, Long l, Long l2) {
        Event.Builder builder = Event.builder("mp_hot_reload_result", bdpAppContext, null, null);
        builder.kv("result", str);
        builder.kv("msg", str2);
        builder.kv("is_first_screen", Boolean.valueOf(z));
        builder.kv("page_url", str3);
        builder.kv("dependence", Integer.valueOf(i));
        builder.kv("duration", Long.valueOf(j));
        builder.kv("is_first_time_in_lifecycle", Boolean.valueOf(z2));
        builder.kv("nth_try", Integer.valueOf(i2));
        builder.kv("ever_stopped", Boolean.valueOf(z3));
        builder.kv("download_percent", Integer.valueOf(i3));
        builder.kv("pull_settings_duration", Integer.valueOf(i4));
        builder.kv("key_components", str4);
        builder.kv("is_sync", Boolean.valueOf(z4));
        builder.kv("is_preload", Boolean.valueOf(z5));
        if (l != null) {
            builder.kv("predicted_duration", l);
        }
        if (l2 != null) {
            builder.kv("actual_duration_diff", l2);
        }
        if (str5 != null) {
            builder.kv("mp_id", str5);
        }
        builder.flush();
    }
}
