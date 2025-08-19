package com.bytedance.sdk.openadsdk.api.plugin;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pangle.Zeus;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.AdConfig;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.TTInitializer;
import com.bytedance.sdk.openadsdk.api.plugin.aq;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import dalvik.system.BaseDexClassLoader;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class c implements TTInitializer {
    public volatile TTInitializer fo;
    public static final Map<String, Bundle> z = new ConcurrentHashMap();
    public static ScheduledExecutorService yv = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor(new fo());

    @Override // com.bytedance.sdk.openadsdk.TTInitializer
    public TTAdManager getAdManager() {
        return com.bytedance.sdk.openadsdk.api.plugin.yv.yv;
    }

    public static class yv implements TTAdSdk.InitCallback {
        public TTAdSdk.InitCallback yv;

        @Override // com.bytedance.sdk.openadsdk.TTAdSdk.InitCallback
        public void success() {
            TTAdSdk.InitCallback initCallback = this.yv;
            if (initCallback != null) {
                initCallback.success();
            }
            rh.yv();
        }

        public yv(TTAdSdk.InitCallback initCallback) {
            this.yv = initCallback;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdSdk.InitCallback
        public void fail(int i, String str) {
            TTAdSdk.InitCallback initCallback = this.yv;
            if (initCallback != null) {
                initCallback.fail(i, str);
                rh.fo(i, str, 0L);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTInitializer
    public boolean isInitSuccess() {
        if (this.fo != null) {
            return this.fo.isInitSuccess();
        }
        return false;
    }

    public static class fo implements ThreadFactory {
        public final AtomicInteger fo;
        public final ThreadGroup yv;
        public final String z;

        public fo() {
            this.fo = new AtomicInteger(1);
            this.yv = new ThreadGroup("csj_g_pl_init");
            this.z = "csj_pl_init";
        }

        public fo(String str) {
            this.fo = new AtomicInteger(1);
            this.yv = new ThreadGroup("csj_g_pl_init");
            this.z = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.yv;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.z);
            sb.append(this.fo.getAndIncrement());
            TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, StringBuilderCache.release(sb), 0L);
            if (transmitThread.isDaemon()) {
                transmitThread.setDaemon(false);
            }
            if (transmitThread.getPriority() != 10) {
                ThreadMethodProxy.setPriority(transmitThread, 10);
            }
            return transmitThread;
        }
    }

    public static final Bundle yv(Map<String, Bundle> map) {
        if (map != null && map.size() != 0) {
            Bundle bundle = new Bundle();
            for (Map.Entry<String, Bundle> entry : map.entrySet()) {
                String key = entry.getKey();
                Bundle value = entry.getValue();
                if (!TextUtils.isEmpty(key) && value != null) {
                    bundle.putBundle(key, value);
                }
            }
            return bundle;
        }
        return new Bundle();
    }

    public static void yv(String str, Bundle bundle) {
        if (!TextUtils.isEmpty(str) && bundle != null) {
            z.put(str, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TTInitializer yv(AdConfig adConfig, dz dzVar) {
        if (this.fo == null) {
            synchronized (this) {
                if (this.fo == null) {
                    rh.yv(adConfig);
                    com.bytedance.sdk.openadsdk.api.fo.fo("TTPluginManager", "Create initializer");
                    this.fo = fo(adConfig, dzVar);
                    dzVar.yv();
                    JSONObject jSONObject = new JSONObject();
                    dzVar.yv(jSONObject, 20L);
                    try {
                        jSONObject.put("zeus", aq.yv(TTAppContextHolder.getContext()).fo());
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.c", "yv", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    adConfig.setExtra("plugin", jSONObject);
                }
            }
        }
        return this.fo;
    }

    public static TTInitializer fo(AdConfig adConfig, dz dzVar) {
        try {
            dzVar.fo("call_create_initializer");
            BaseDexClassLoader baseDexClassLoaderYv = aq.yv(TTAppContextHolder.getContext()).yv(dzVar);
            if (baseDexClassLoaderYv == null) {
                rh.yv(6, "Load plugin failed", 0L);
                com.bytedance.sdk.openadsdk.api.fo.rh("TTPluginManager", "Load plugin failed");
                return null;
            }
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(baseDexClassLoaderYv, "com.bytedance.sdk.openadsdk.core.AdSdkInitializerHolder");
            dzVar.fo("get_init_class_cost");
            Bundle bundle = new Bundle();
            bundle.putSerializable("_pl_update_listener_", new aq.fo());
            bundle.putSerializable("_pl_update_event_listener_", new aq.z());
            bundle.putBundle("_pl_config_info_", yv(z));
            dzVar.fo("create_bundle_cost");
            Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getDeclaredMethod("getInstance", Bundle.class);
            dzVar.fo("get_init_method_cost");
            TTInitializer tTInitializer = (TTInitializer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{bundle});
            dzVar.fo("get_init_instance_cost");
            com.bytedance.sdk.openadsdk.api.fo.fo("TTPluginManager", "Create initializer success");
            return tTInitializer;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.api.plu.c", "fo", "java/lang/Throwable", ProfileManager.VERSION);
            if (th instanceof b) {
                b bVar = th;
                rh.yv(bVar.yv(), bVar.getMessage(), 0L);
            } else {
                rh.yv(6, th.getMessage(), 0L);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Create initializer failed: ");
            sb.append(th);
            com.bytedance.sdk.openadsdk.api.fo.rh("TTPluginManager", StringBuilderCache.release(sb));
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTInitializer
    public void init(Context context, AdConfig adConfig, TTAdSdk.InitCallback initCallback) {
        aq.yv(context).yv();
        if (this.fo != null) {
            this.fo.init(context, adConfig, new yv(initCallback));
        } else {
            yv(context, adConfig, new yv(initCallback), dz.yv("duration"));
        }
    }

    private void yv(final Context context, final AdConfig adConfig, final TTAdSdk.InitCallback initCallback, final dz dzVar) {
        yv.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.plugin.c.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                dzVar.fo("wait_asyn_cost");
                try {
                    TTInitializer tTInitializerYv = c.this.yv(adConfig, dzVar);
                    if (tTInitializerYv != null) {
                        com.bytedance.sdk.openadsdk.api.plugin.yv.yv.yv(tTInitializerYv.getAdManager());
                        tTInitializerYv.init(context, adConfig, initCallback);
                        tTInitializerYv.getAdManager().register(com.bytedance.sdk.openadsdk.yv.fo.yv());
                    } else {
                        initCallback.fail(4201, "No initializer");
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.api.plu.c$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    String strValueOf = String.valueOf(th.getMessage());
                    initCallback.fail(4203, strValueOf);
                    rh.fo(4203, strValueOf, 0L);
                }
                try {
                    Context context2 = context;
                    if (context2 != null) {
                        Zeus.hookHuaWeiVerifier((Application) context2.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.sd.openadsdk.api.plu.c$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }
}
