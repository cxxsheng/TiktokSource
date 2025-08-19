package com.tt.miniapp.rtc;

import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.loader.BdpLoaderService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.thread.ThreadUtil;

/* loaded from: classes4.dex */
public class RtcHelper {
    public static boolean hasPreload() {
        return getSharedPreference().getBoolean("so_preload", false);
    }

    public static SharedPreferences getSharedPreference() {
        return KVUtil.getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "rtc_config");
    }

    public static void setPreload() {
        getSharedPreference().edit().putBoolean("so_preload", true).apply();
    }

    public static void tryPreloadRtcSo() {
        if (!hasPreload()) {
            ThreadUtil.runOnWorkThread(new Runnable() { // from class: com.tt.miniapp.rtc.RtcHelper.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ((BdpLoaderService) BdpManager.getInst().getService(BdpLoaderService.class)).loadSoInHost("libbytertc.so", new BdpLoaderService.LoadCallback() { // from class: com.tt.miniapp.rtc.RtcHelper.1.1
                            @Override // com.bytedance.bdp.serviceapi.hostimpl.loader.BdpLoaderService.LoadCallback
                            public void complete(boolean z, String str) {
                                BdpLogger.i("RtcHelper", "preload libbytertc.so, result:", Boolean.valueOf(z), "msg:", str);
                            }
                        });
                        RtcHelper.setPreload();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.tt.m.rt.RtcHelper$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        BdpLogger.e("RtcHelper", "", th);
                    }
                }
            }, ThreadPools.longIO());
        }
    }
}
