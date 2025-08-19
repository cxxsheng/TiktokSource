package com.tt.miniapp.exit;

import X.C0IXU;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.util.TimeMeter;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AppBrandExitManager extends ContextService<BdpAppContext> {
    public Runnable mExitRunnable;
    public Handler mHandler;
    public TimeMeter mTimeMeter;
    public Runnable mTimeOutRunnable;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public AppBrandExitManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mTimeOutRunnable = new Runnable() { // from class: com.tt.miniapp.exit.AppBrandExitManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("AppBrandExitManager", "exit callback timeout");
                }
                AppBrandMonitor.statusRate(AppBrandExitManager.this.getAppContext(), null, null, "mp_close_callback_timeout", 1, new JSONObject());
                Runnable runnable = AppBrandExitManager.this.mExitRunnable;
                if (runnable != null) {
                    runnable.run();
                    AppBrandExitManager.this.mExitRunnable = null;
                }
            }
        };
        BdpHandler bdpHandler = new BdpHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(bdpHandler, "AppBrandExitManager_<init>_mHandler");
        this.mHandler = bdpHandler;
    }

    public void onBeforeExitReturn(boolean z) throws JSONException {
        Runnable runnable;
        BdpLogger.i("AppBrandExitManager", "onBeforeExitReturn:", Boolean.valueOf(z));
        QmiHandler.removeCallbacks2(this.mHandler, this.mTimeOutRunnable);
        if (!z && (runnable = this.mExitRunnable) != null) {
            runnable.run();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", TimeMeter.stop(this.mTimeMeter));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.exi1.app81", "obeexiret1", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("AppBrandExitManager", "", e);
        }
        AppBrandMonitor.statusRate(getAppContext(), null, null, "mp_close_callback_timeout", 0, jSONObject);
        this.mExitRunnable = null;
    }

    private void sendOnBeforeExit(Boolean bool) {
        int i;
        String str;
        BaseRenderView currentPageRenderer = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getCurrentPageRenderer();
        if (currentPageRenderer != null && currentPageRenderer.getRenderType() == RenderType.ANNIE) {
            C0IXU c0ixu = new C0IXU();
            if (bool.booleanValue()) {
                i = 1002;
            } else {
                i = 1001;
            }
            c0ixu.LIZ.put("from", Integer.valueOf(i));
            if (bool.booleanValue()) {
                str = "backpress";
            } else {
                str = "tap";
            }
            c0ixu.LIZ.put("fromMsg", str);
            JSONObject json = new BdpCpApiInvokeParam(c0ixu.LIZ).toJson().toJson();
            BdpAnnieContainerService bdpAnnieContainerService = (BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class);
            if (bdpAnnieContainerService != null) {
                bdpAnnieContainerService.sendMsgToLynxTmaCore(getAppContext(), "onBeforeExitMiniProgram", json);
                return;
            }
            return;
        }
        ((JscCoreService) getAppContext().getService(JscCoreService.class)).sendOnBeforeExit(bool.booleanValue());
    }

    public void onBeforeExit(int i, Runnable runnable) {
        boolean z = false;
        if (this.mExitRunnable != null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("AppBrandExitManager", "currently deal with exit");
                return;
            }
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("AppBrandExitManager", "onBeforeExit");
        }
        this.mExitRunnable = runnable;
        if (i != 2) {
            z = true;
        }
        sendOnBeforeExit(Boolean.valueOf(z));
        this.mTimeMeter = TimeMeter.newAndStart();
        this.mHandler.postDelayed(this.mTimeOutRunnable, 500L);
    }
}
