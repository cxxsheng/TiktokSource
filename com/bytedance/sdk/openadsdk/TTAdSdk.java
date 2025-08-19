package com.bytedance.sdk.openadsdk;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.TTCodeGroupRit;
import com.bytedance.sdk.openadsdk.api.fo;
import com.bytedance.sdk.openadsdk.api.plugin.c;
import com.bytedance.sdk.openadsdk.live.yv;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;

/* loaded from: classes3.dex */
public final class TTAdSdk {
    public static final TTInitializer yv = new c();

    public interface InitCallback {
        void fail(int i, String str);

        void success();
    }

    public static TTAdManager getAdManager() {
        TTInitializer tTInitializer = yv;
        if (tTInitializer != null) {
            return tTInitializer.getAdManager();
        }
        return null;
    }

    public static boolean isInitSuccess() {
        TTInitializer tTInitializer = yv;
        if (tTInitializer != null) {
            return tTInitializer.isInitSuccess();
        }
        return false;
    }

    public static void updateConfigAuth(TTAdConfig tTAdConfig) {
        yv yvVarYv;
        if (tTAdConfig != null && (yvVarYv = yv.yv()) != null) {
            yvVarYv.yv(tTAdConfig.getInjectionAuth());
        }
    }

    public static boolean isOnePointFiveAdType(TTNativeExpressAd tTNativeExpressAd) {
        if (tTNativeExpressAd != null) {
            try {
                Map<String, Object> mediaExtraInfo = tTNativeExpressAd.getMediaExtraInfo();
                if (mediaExtraInfo != null && mediaExtraInfo.containsKey("_tt_ad_type_onepointfive")) {
                    return ((Boolean) mediaExtraInfo.get("_tt_ad_type_onepointfive")).booleanValue();
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.TTAdSdk", "isOnePointFiveAdType", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return false;
            }
        }
        return false;
    }

    public static void updatePaid(boolean z) {
        TTAdManager adManager = yv.getAdManager();
        if (adManager == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_paid", z);
        if (!bundle.keySet().isEmpty()) {
            adManager.getExtra(AdConfig.class, bundle);
        }
    }

    public static void updateAdConfig(TTAdConfig tTAdConfig) {
        TTAdManager adManager;
        if (tTAdConfig == null || (adManager = yv.getAdManager()) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(tTAdConfig.getData())) {
            bundle.putString("extra_data", tTAdConfig.getData());
        }
        if (!TextUtils.isEmpty(tTAdConfig.getKeywords())) {
            bundle.putString("keywords", tTAdConfig.getKeywords());
        }
        if (!bundle.keySet().isEmpty()) {
            adManager.getExtra(AdConfig.class, bundle);
        }
    }

    public static void yv(Object obj, String str) {
        if (obj != null) {
        } else {
            throw new IllegalArgumentException(str);
        }
    }

    public static void getCodeGroupRit(final long j, final TTCodeGroupRit.TTCodeGroupRitListener tTCodeGroupRitListener) {
        TTInitializer tTInitializer = yv;
        if (tTInitializer != null) {
            tTInitializer.getAdManager().register(new CodeGroupRitObject() { // from class: com.bytedance.sdk.openadsdk.TTAdSdk.1
                @Override // com.bytedance.sdk.openadsdk.CodeGroupRitObject
                public long getCodeGroupId() {
                    return j;
                }

                @Override // com.bytedance.sdk.openadsdk.CodeGroupRitObject
                public TTCodeGroupRit.TTCodeGroupRitListener getListener() {
                    return tTCodeGroupRitListener;
                }
            });
        } else {
            if (tTCodeGroupRitListener == null) {
                return;
            }
            tTCodeGroupRitListener.onFail(MessageConstant.MessageType.MESSAGE_ALARM, "please init sdk first!");
        }
    }

    public static void yv(Context context, TTAdConfig tTAdConfig) {
        if (tTAdConfig != null && tTAdConfig.isDebug()) {
            fo.yv();
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
            fo.yv("Wrong Thread ! Please exec TTAdSdk.init in main thread.");
        }
        yv(context, "Context is null, please check.");
        yv(tTAdConfig, "TTAdConfig is null, please check.");
        TTAppContextHolder.setContext(context);
        updateConfigAuth(tTAdConfig);
        tTAdConfig.setExtra("_pangle_init_start_time", Long.valueOf(SystemClock.elapsedRealtime()));
        tTAdConfig.setExtra("_s_c", "internal");
        tTAdConfig.setExtra("_l_s", Boolean.FALSE);
        tTAdConfig.setExtra("_ext_api_code", 999);
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        tTAdConfig.setExtra("_t_n", threadCurrentThread.getName());
        tTAdConfig.setExtra("_t_p", Integer.valueOf(threadCurrentThread.getPriority()));
    }

    public static void init(Context context, TTAdConfig tTAdConfig, InitCallback initCallback) {
        Context applicationContext = context.getApplicationContext();
        yv(context, tTAdConfig);
        TTInitializer tTInitializer = yv;
        if (tTInitializer == null) {
            initCallback.fail(MessageConstant.MessageType.MESSAGE_ALARM, "Load initializer failed");
        } else {
            tTInitializer.init(applicationContext, tTAdConfig, initCallback);
        }
    }
}
