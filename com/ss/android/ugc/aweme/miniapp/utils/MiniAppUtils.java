package com.ss.android.ugc.aweme.miniapp.utils;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.EventMapBuilder;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapphost.BundleManager;
import com.tt.miniapphost.entity.DisableStateEntity;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class MiniAppUtils {
    public static void updateMicroRecord(final String str) {
        final String appId;
        IBaseLibDepend baseLibDepend;
        final IBaseLibDepend baseLibDepend2 = MiniAppService.inst().getBaseLibDepend();
        if (baseLibDepend2 != null) {
            final SchemaInfo schemaInfoBuild = SchemaInfo.parse(str);
            if (schemaInfoBuild == null && (schemaInfoBuild = new SchemaInfo.Builder(str).build()) == null) {
                appId = "";
            } else {
                appId = schemaInfoBuild.getAppId();
            }
            if (!baseLibDepend2.getLoginModel(appId).isLogin) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (StackTraceElement stackTraceElement : ThreadMethodProxy.currentThread().getStackTrace()) {
                String className = stackTraceElement.getClassName();
                String methodName = stackTraceElement.getMethodName();
                sb.append("className = ");
                sb.append(className);
                sb.append(", methodName = ");
                sb.append(methodName);
            }
            if (TextUtils.isEmpty(BdpApiUtils.getAppId(str)) && (baseLibDepend = MiniAppService.inst().getBaseLibDepend()) != null) {
                baseLibDepend.log(3, "MICRO_APP_ID", sb.toString());
            }
            baseLibDepend2.callInBackground(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.utils.MiniAppUtils.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    IRouterDepend routerDepend;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("appid", appId);
                        jSONObject.put("aid", "1128");
                        SchemaInfo schemaInfo = schemaInfoBuild;
                        if (schemaInfo != null && schemaInfo.getBdpLog() != null) {
                            JSONObject bdpLog = schemaInfoBuild.getBdpLog();
                            String strOptString = bdpLog.optString("entrance_form");
                            String strOptString2 = bdpLog.optString("enter_from_merge");
                            String strOptString3 = bdpLog.optString("enter_position");
                            String strOptString4 = bdpLog.optString("is_ad_channel");
                            if (TextUtils.isEmpty(strOptString4)) {
                                strOptString4 = "nature";
                            }
                            jSONObject.put("entrance_form", strOptString);
                            jSONObject.put("enter_from_merge", strOptString2);
                            jSONObject.put("enter_position", strOptString3);
                            jSONObject.put("is_ad_channel", strOptString4);
                        }
                        jSONObject.put("schema", str);
                        if (baseLibDepend2.updateMicroAppRecord(jSONObject).isFresh && (routerDepend = MiniAppService.inst().getRouterDepend()) != null) {
                            routerDepend.updateMicroRecord();
                            routerDepend.fetchAnchorList();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ut.MiniAppUtils$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        baseLibDepend2.catchException(e);
                    }
                }
            });
        }
    }

    public static boolean isMinAppAvailable(Context context, String str) {
        if (!BdpApiUtils.isAppBrandSchema(str)) {
            return false;
        }
        DisableStateEntity disableStateEntityCheckMiniAppDisableState = BundleManager.getInstance().checkMiniAppDisableState(0);
        if (disableStateEntityCheckMiniAppDisableState == null) {
            return true;
        }
        if (context == null || TextUtils.isEmpty(str) || !((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).handleAppDisablePage(null, context, str)) {
            ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToWebView(context, disableStateEntityCheckMiniAppDisableState.getHintUrl(), "", true);
        }
        return false;
    }

    public static void mobLoginStatus(String str, String str2, String str3) {
        String str4;
        IMonitorDepend monitorDepend = MiniAppService.inst().getMonitorDepend();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("mp_id", BdpApiUtils.getAppId(str));
        if (BdpApiUtils.isMicroAppSchema(str)) {
            str4 = "micro_app";
        } else {
            str4 = "micro_game";
        }
        eventMapBuilderNewBuilder.appendParam("_param_for_special", str4);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        monitorDepend.onEventV3(str3, eventMapBuilderNewBuilder.builder());
    }
}
