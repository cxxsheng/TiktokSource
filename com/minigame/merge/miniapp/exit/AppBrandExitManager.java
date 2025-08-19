package com.minigame.merge.miniapp.exit;

import X.C0IY8;
import X.C486640Ivz;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AppBrandExitManager extends ContextService<BdpAppContext> {
    public TimeMeter a;
    public final BdpHandler b;
    public final C0IY8 c;
    public Runnable mExitRunnable;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0IY8] */
    public AppBrandExitManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.c = new Runnable() { // from class: X.0IY8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AppBrandLogger.d("AppBrandExitManager", "exit callback timeout");
                C486640Ivz.LIZJ(this.a.getAppContext(), null, null, "mp_close_callback_timeout", 1, new JSONObject());
                Runnable runnable = this.a.mExitRunnable;
                if (runnable != null) {
                    runnable.run();
                    this.a.mExitRunnable = null;
                }
            }
        };
        BdpHandler bdpHandler = new BdpHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(bdpHandler, "AppBrandExitManager_<init>_mHandler");
        this.b = bdpHandler;
    }

    public void onBeforeExitReturn(boolean z) throws JSONException {
        Runnable runnable;
        BdpLogger.i("AppBrandExitManager", "onBeforeExitReturn:", Boolean.valueOf(z));
        QmiHandler.removeCallbacks2(this.b, this.c);
        if (!z && (runnable = this.mExitRunnable) != null) {
            runnable.run();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", TimeMeter.stop(this.a));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.exi1.app81", "obeexiret1", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("AppBrandExitManager", "", e);
        }
        C486640Ivz.LIZJ(getAppContext(), null, null, "mp_close_callback_timeout", 0, jSONObject);
        this.mExitRunnable = null;
    }

    public void onBeforeExit(int i, Runnable runnable) {
        String str;
        boolean z = false;
        if (this.mExitRunnable != null) {
            BdpLogger.d("AppBrandExitManager", "currently deal with exit");
            return;
        }
        BdpLogger.d("AppBrandExitManager", "onBeforeExit");
        this.mExitRunnable = runnable;
        if (i != 2) {
            z = true;
        }
        JscCoreService jscCoreService = (JscCoreService) getAppContext().getService(JscCoreService.class);
        if (z) {
            str = "backpress";
        } else {
            str = "tap";
        }
        jscCoreService.sendOnBeforeExit(str);
        this.a = TimeMeter.newAndStart();
        this.b.postDelayed(this.c, 500L);
    }
}
