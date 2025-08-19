package com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp;

import O.O;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp.ad.MiniAppAdOpenUtils;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapphost.process.HostProcessBridge;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class AdDisablePageHandler extends DefaultAppbrandDisablePageHandler {
    public String LIZIZ;
    public Uri LIZJ;

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.DefaultAppbrandDisablePageHandler, com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.IAppbrandDisablePageHandler
    public final boolean canHandle(String str) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        this.LIZJ = Uri.parse(str);
        try {
            str = URLDecoder.decode(str, "UTF-8");
            if (BdpApiUtils.isMicroAppSchema(str)) {
                this.LIZIZ = Uri.parse(O.C("start_page://", this.LIZJ.getQueryParameter("start_page"))).getQueryParameter("ad_params");
            } else if (BdpApiUtils.isMicroGameSchema(str)) {
                String queryParameter = this.LIZJ.getQueryParameter("query");
                if (!TextUtils.isEmpty(queryParameter)) {
                    String strOptString = new JSONObject(queryParameter).optString("ad_params");
                    this.LIZIZ = strOptString;
                    this.LIZIZ = URLDecoder.decode(strOptString, "UTF-8");
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.m.add7", "decadp", "java/lang/Exception", ProfileManager.VERSION);
            new StringBuilder();
            MiniAppService.inst().getBaseLibDepend().catchException(new Exception(O.C(e.getMessage(), "schema is", str)));
        }
        return !TextUtils.isEmpty(this.LIZIZ);
    }

    public final void LIZJ(final long j, String str, final JSONObject jSONObject) {
        if (TextUtils.equals(str, "open_url")) {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.AdDisablePageHandler.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((MainHostIpcProvider) HostProcessHelper.getProvider(MainHostIpcProvider.class)).onV1AdEvent("umeng", "embeded_ad", "open_url_microapp_h5", j, 0L, jSONObject);
                }
            });
        } else {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.AdDisablePageHandler.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((MainHostIpcProvider) HostProcessHelper.getProvider(MainHostIpcProvider.class)).onV1AdEvent("umeng", "embeded_ad", "micro_app_h5", j, 0L, jSONObject);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.DefaultAppbrandDisablePageHandler, com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.IAppbrandDisablePageHandler
    public final boolean LIZ(BdpAppContext bdpAppContext, Context context, String str) throws JSONException, NumberFormatException {
        long j;
        if (LIZIZ(bdpAppContext)) {
            return true;
        }
        try {
            JSONObject jSONObject = new JSONObject(this.LIZIZ);
            String strOptString = jSONObject.optString("web_url");
            String strOptString2 = jSONObject.optString("cid");
            String strOptString3 = jSONObject.optString("log_extra");
            String strOptString4 = jSONObject.optString("web_title");
            boolean zOptBoolean = jSONObject.optBoolean("is_half_page");
            String queryParameter = this.LIZJ.getQueryParameter("from");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("log_extra", strOptString3);
            jSONObject2.put("is_ad_event", 1);
            try {
                j = Long.parseLong(strOptString2);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.m.add7", "happ4dis4pag", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                j = 0;
            }
            if (zOptBoolean) {
                if (!TextUtils.isEmpty(strOptString)) {
                    LIZJ(j, queryParameter, jSONObject2);
                }
                ThreadUtil.runNotOnUIThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.AdDisablePageHandler.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).handleAppbrandDisablePage(AdDisablePageHandler.this.LIZIZ);
                    }
                });
                return true;
            }
            if (!TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString)) {
                LIZJ(j, queryParameter, jSONObject2);
                String str2 = strOptString + "&launch_mode=standard";
                String str3 = MiniAppAdOpenUtils.LIZ;
                if (context != null) {
                    MiniAppServiceProxy.inst().getService();
                    IRouterDepend routerDepend = MiniAppService.inst().getRouterDepend();
                    String strLIZ = MiniAppAdOpenUtils.LIZ(context, str2);
                    if (routerDepend != null) {
                        routerDepend.openAdWebUrl(context, strLIZ, strOptString4);
                    }
                }
            }
            return true;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.m.bd.se.m.add7", "happ4dis4pag", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(e2.getMessage());
            sb.append("schema is");
            sb.append(str);
            MiniAppService.inst().getBaseLibDepend().catchException(new Exception(StringBuilderCache.release(sb)));
            return false;
        }
    }
}
