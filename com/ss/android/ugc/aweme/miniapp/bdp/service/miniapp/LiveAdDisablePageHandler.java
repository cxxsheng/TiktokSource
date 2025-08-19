package com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp;

import O.O;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapphost.process.HostProcessBridge;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class LiveAdDisablePageHandler extends DefaultAppbrandDisablePageHandler {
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
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.m.liv158", "canh", "java/lang/Exception", ProfileManager.VERSION);
            new StringBuilder();
            MiniAppService.inst().getBaseLibDepend().catchException(new Exception(O.C(e.getMessage(), "schema is", str)));
        }
        if (!this.LIZJ.getBooleanQueryParameter("from_live", false)) {
            return false;
        }
        if (BdpApiUtils.isAppBrandSchema(str)) {
            this.LIZIZ = this.LIZJ.getQueryParameter("ad_params");
        }
        return !TextUtils.isEmpty(this.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.DefaultAppbrandDisablePageHandler, com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.IAppbrandDisablePageHandler
    public final boolean LIZ(BdpAppContext bdpAppContext, Context context, String str) throws JSONException, NumberFormatException {
        if (LIZIZ(bdpAppContext)) {
            return true;
        }
        try {
            JSONObject jSONObject = new JSONObject(this.LIZIZ);
            String strOptString = jSONObject.optString("web_url");
            String strOptString2 = jSONObject.optString("cid");
            String strOptString3 = jSONObject.optString("log_extra");
            boolean zOptBoolean = jSONObject.optBoolean("is_half_page");
            String queryParameter = this.LIZJ.getQueryParameter("from");
            final JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("log_extra", strOptString3);
            jSONObject2.put("is_ad_event", 1);
            final long j = Long.parseLong(strOptString2);
            if (!zOptBoolean) {
                return true;
            }
            if (!TextUtils.isEmpty(strOptString)) {
                if (TextUtils.equals(queryParameter, "open_url")) {
                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.LiveAdDisablePageHandler.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((MainHostIpcProvider) HostProcessHelper.getProvider(MainHostIpcProvider.class)).onV1AdEvent("umeng", "embeded_ad", "open_url_microapp_h5", j, 0L, jSONObject2);
                        }
                    });
                } else {
                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.LiveAdDisablePageHandler.3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((MainHostIpcProvider) HostProcessHelper.getProvider(MainHostIpcProvider.class)).onV1AdEvent("umeng", "embeded_ad", "micro_app_h5", j, 0L, jSONObject2);
                        }
                    });
                }
            }
            ThreadUtil.runNotOnUIThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.LiveAdDisablePageHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).handleAppbrandDisablePage(LiveAdDisablePageHandler.this.LIZIZ);
                }
            });
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.m.liv158", "happ4dis4pag", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(e.getMessage());
            sb.append("schema is");
            sb.append(str);
            MiniAppService.inst().getBaseLibDepend().catchException(new Exception(StringBuilderCache.release(sb)));
            return false;
        }
    }
}
