package com.bytedance.apm6.hub.config.internal;

import O.O;
import X.AbstractRunnableC1267520iyp;
import X.C1267130iyC;
import X.C1267400iyd;
import X.C1267510iyo;
import X.C1284320jPv;
import X.C1284350jPy;
import X.InterfaceC1267160iyF;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.slardar.config.IConfigManager;
import com.ss.android.ugc.aweme.lancet.ApmOptLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValue;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.helper.ReflectHelper;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ConfigManager {
    public static volatile ConfigManager sInstance;
    public AbstractRunnableC1267520iyp asyncTask;
    public IConfigManager configManager;
    public volatile boolean inited;
    public AbstractRunnableC1267520iyp interceptorAsyncTask;
    public volatile JSONObject mConfigData;
    public boolean mConfigFromLocal;
    public List<InterfaceC1267160iyF> mConfigListeners;
    public volatile boolean mReady;

    public void initConfig() {
        com_bytedance_apm6_hub_config_internal_ConfigManager_com_ss_android_ugc_aweme_lancet_ApmOptLancet_initConfig(this);
    }

    public static ConfigManager getInstance() {
        if (sInstance == null) {
            synchronized (ConfigManager.class) {
                if (sInstance == null) {
                    sInstance = new ConfigManager();
                }
            }
        }
        return sInstance;
    }

    public synchronized void init() {
        if (this.inited) {
            return;
        }
        this.inited = true;
        if (ApmContext.LJIIIIZZ()) {
            this.asyncTask = new AbstractRunnableC1267520iyp() { // from class: X.0iyE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (TextUtils.isEmpty(ApmContext.getDeviceId())) {
                        C1284320jPv.LIZ("APM-Config", "DeviceId not ready. try again later.");
                        return;
                    }
                    if (this.a.mConfigData == null) {
                        if (C1284350jPy.LIZ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("DeviceId ready. initConfig with device_id=");
                            sb.append(ApmContext.getDeviceId());
                            C1284320jPv.LIZ("APM-Config", StringBuilderCache.release(sb));
                        }
                        this.a.initConfig();
                    } else if (C1284350jPy.LIZ()) {
                        C1284320jPv.LIZ("APM-Config", "config is ready");
                    }
                    C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT).LIZJ(this.a.asyncTask);
                }

                {
                    super(500L, 1000L);
                }
            };
            C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT).LJ(this.asyncTask);
        }
        IConfigManager iConfigManager = (IConfigManager) ServiceManager.getService(IConfigManager.class);
        this.configManager = iConfigManager;
        iConfigManager.registerConfigListener(new C1267130iyC(this));
    }

    public void com_bytedance_apm6_hub_config_internal_ConfigManager__initConfig$___twin___() {
        if (this.configManager == null) {
            this.configManager = (IConfigManager) ServiceManager.getService(IConfigManager.class);
        }
        IConfigManager iConfigManager = this.configManager;
        if (iConfigManager == null) {
            return;
        }
        String strQueryConfig = iConfigManager.queryConfig();
        if (C1284350jPy.LIZ()) {
            C1284320jPv.LIZ("APM-Config", O.C("initConfig:", strQueryConfig));
        }
        try {
            if (!TextUtils.isEmpty(strQueryConfig)) {
                updateCurrentConfig(new JSONObject(strQueryConfig), true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.hub.con1.in.ConfigManager", "com_bytedance_apm6_hub_config_internal_ConfigManager__initConfig$___twin___", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void removeConfigListener(InterfaceC1267160iyF interfaceC1267160iyF) {
        List<InterfaceC1267160iyF> list;
        if (interfaceC1267160iyF != null && (list = this.mConfigListeners) != null) {
            list.remove(interfaceC1267160iyF);
        }
    }

    public void registerConfigListener(InterfaceC1267160iyF interfaceC1267160iyF) {
        if (interfaceC1267160iyF == null) {
            return;
        }
        if (this.mConfigListeners == null) {
            this.mConfigListeners = new CopyOnWriteArrayList();
        }
        if (!this.mConfigListeners.contains(interfaceC1267160iyF)) {
            this.mConfigListeners.add(interfaceC1267160iyF);
        }
        if (this.mReady) {
            interfaceC1267160iyF.LIZ(this.mConfigData);
        }
    }

    public static void com_bytedance_apm6_hub_config_internal_ConfigManager_com_ss_android_ugc_aweme_lancet_ApmOptLancet_initConfig(ConfigManager configManager) {
        if (LandingPageClientExperimentValue.INSTANCE.getApmOpt()) {
            if (!ApmOptLancet.initConfigReflect) {
                synchronized (ApmOptLancet.class) {
                    if (!ApmOptLancet.initConfigReflect) {
                        try {
                            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.apm6.hub.config.internal.ConfigManager");
                            ApmOptLancet.initConfigMethod = ReflectHelper.method(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "initConfig");
                            ApmOptLancet.instanceConfigManager = ReflectHelper.methodInvoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getInstance", null, new Object[0]);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.apm6.hub.con1.in.ConfigManager", "com_bytedance_apm6_hub_config_internal_ConfigManager_com_ss_android_ugc_aweme_lancet_ApmOptLancet_initConfig", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        ApmOptLancet.initConfigReflect = true;
                    }
                }
            }
            if (ApmOptLancet.hasInit.compareAndSet(false, true)) {
                if (ApmOptLancet.initConfigMethod != null && ApmOptLancet.instanceConfigManager != null) {
                    ApmOptLancet.ApmInitConfig apmInitConfig = new ApmOptLancet.ApmInitConfig();
                    if (apmInitConfig.getScheduleType() == ScheduleType.IMMEDIATELY) {
                        configManager.com_bytedance_apm6_hub_config_internal_ConfigManager__initConfig$___twin___();
                        return;
                    } else {
                        Lego.INSTANCE.commit(apmInitConfig);
                        return;
                    }
                }
                configManager.com_bytedance_apm6_hub_config_internal_ConfigManager__initConfig$___twin___();
                return;
            }
            configManager.com_bytedance_apm6_hub_config_internal_ConfigManager__initConfig$___twin___();
            return;
        }
        configManager.com_bytedance_apm6_hub_config_internal_ConfigManager__initConfig$___twin___();
    }

    public void updateCurrentConfig(JSONObject jSONObject, boolean z) {
        if (C1267400iyd.LIZJ(jSONObject)) {
            return;
        }
        this.mConfigData = jSONObject;
        this.mConfigFromLocal = z;
        notifyListenerRefresh(jSONObject, z);
    }

    private void notifyListenerRefresh(JSONObject jSONObject, boolean z) {
        this.mReady = true;
        List<InterfaceC1267160iyF> list = this.mConfigListeners;
        if (list != null) {
            Iterator<InterfaceC1267160iyF> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().LIZ(jSONObject);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.apm6.hub.con1.in.ConfigManager", "notifyListenerRefresh", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }
}
