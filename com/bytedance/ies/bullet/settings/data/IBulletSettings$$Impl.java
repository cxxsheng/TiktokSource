package com.bytedance.ies.bullet.settings.data;

import X.C1523160pd9;
import X.C1526430piQ;
import X.C1528620plx;
import X.C1529200pmt;
import X.C1538180q1N;
import X.C19854212fR;
import X.C2305251F5c;
import X.C547800LTr;
import X.C822870W9q;
import X.C822880W9r;
import X.C822890W9s;
import X.C822910W9u;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.settings.ForestSettingsConfig;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig;
import com.bytedance.ies.bullet.service.base.settings.ResourceLoaderSettingsConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.settings.api.SettingsData;
import com.bytedance.news.common.settings.api.Storage;
import com.bytedance.news.common.settings.api.exposed.ExposedManager;
import com.bytedance.news.common.settings.internal.GlobalConfig;
import com.bytedance.news.common.settings.internal.IEnsureWrapper;
import com.bytedance.news.common.settings.internal.InstanceCache;
import com.bytedance.news.common.settings.internal.InstanceCreator;
import com.bytedance.news.common.settings.internal.LocalCache;
import com.bytedance.news.common.settings.internal.MetaInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IEnsure;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class IBulletSettings$$Impl implements IBulletSettings {
    public static final Gson GSON = new Gson();
    public static final int VERSION = 1516787273;
    public Storage mStorage;
    public final ConcurrentHashMap<String, Object> mStickySettings = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> mTransientSettings = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> mCachedSettings = new ConcurrentHashMap<>();
    public final InstanceCreator mInstanceCreator = new InstanceCreator() { // from class: X.0W9t
        @Override // com.bytedance.news.common.settings.internal.InstanceCreator
        public final <T> T create(Class<T> cls) {
            if (cls == C822890W9s.class) {
                return (T) new C822890W9s();
            }
            if (cls == C822870W9q.class) {
                return (T) new C822870W9q();
            }
            if (cls == C822910W9u.class) {
                return (T) new C822910W9u();
            }
            return null;
        }
    };
    public ExposedManager mExposedManager = ExposedManager.getInstance(GlobalConfig.getContext());
    public IEnsure iEnsure = IEnsureWrapper.getInstance();

    @Override // com.bytedance.ies.bullet.settings.data.IBulletSettings
    public C1529200pmt getAnnieXPredefineConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("predefine_config") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = predefine_config time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("predefine_config")) {
            return (C1529200pmt) this.mCachedSettings.get("predefine_config");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("predefine_config")) {
            String string = this.mStorage.getString("predefine_config");
            InstanceCache.obtain(C822890W9s.class, this.mInstanceCreator).getClass();
            C1529200pmt c1529200pmtLIZ = C822890W9s.LIZ(string);
            if (c1529200pmtLIZ == null) {
                return c1529200pmtLIZ;
            }
            this.mCachedSettings.put("predefine_config", c1529200pmtLIZ);
            return c1529200pmtLIZ;
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.settings.data.IBulletSettings
    public C822880W9r getAnnieXPredefineWasmConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("predefine_wasm_disable_config") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = predefine_wasm_disable_config time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("predefine_wasm_disable_config")) {
            return (C822880W9r) this.mCachedSettings.get("predefine_wasm_disable_config");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("predefine_wasm_disable_config")) {
            String string = this.mStorage.getString("predefine_wasm_disable_config");
            InstanceCache.obtain(C822870W9q.class, this.mInstanceCreator).getClass();
            C822880W9r c822880W9rLIZ = C822870W9q.LIZ(string);
            if (c822880W9rLIZ == null) {
                return c822880W9rLIZ;
            }
            this.mCachedSettings.put("predefine_wasm_disable_config", c822880W9rLIZ);
            return c822880W9rLIZ;
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.settings.data.IBulletSettings
    public C2305251F5c getAnnieXRedirectConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("redirect") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = redirect time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("redirect")) {
            return (C2305251F5c) this.mCachedSettings.get("redirect");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("redirect")) {
            try {
                C2305251F5c c2305251F5c = (C2305251F5c) GSON.fromJson(this.mStorage.getString("redirect"), new TypeToken<C2305251F5c>() { // from class: X.154y
                }.getType());
                if (c2305251F5c == null) {
                    return c2305251F5c;
                }
                this.mCachedSettings.put("redirect", c2305251F5c);
                return c2305251F5c;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.set1.dat.ib", "gannxred1con", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.settings.data.IBulletSettings
    public C822910W9u getArgusSecuritySettingConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("argus_security") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = argus_security time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("argus_security")) {
            return (C822910W9u) this.mCachedSettings.get("argus_security");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("argus_security")) {
            String string = this.mStorage.getString("argus_security");
            InstanceCache.obtain(C822910W9u.class, this.mInstanceCreator).getClass();
            C822910W9u c822910W9u = new C822910W9u();
            c822910W9u.LIZ = string;
            this.mCachedSettings.put("argus_security", c822910W9u);
            return c822910W9u;
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.settings.data.IBulletSettings
    public C547800LTr getClientAiConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("annie_client_ai") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = annie_client_ai time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("annie_client_ai")) {
            return (C547800LTr) this.mCachedSettings.get("annie_client_ai");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("annie_client_ai")) {
            try {
                C547800LTr c547800LTr = (C547800LTr) GSON.fromJson(this.mStorage.getString("annie_client_ai"), new TypeToken<C547800LTr>() { // from class: X.154z
                }.getType());
                if (c547800LTr == null) {
                    return c547800LTr;
                }
                this.mCachedSettings.put("annie_client_ai", c547800LTr);
                return c547800LTr;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.set1.dat.ib", "getClientAiConfig", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.settings.data.IBulletSettings
    public CommonConfig getCommonConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("common") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = common time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("common")) {
            return (CommonConfig) this.mCachedSettings.get("common");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("common")) {
            try {
                CommonConfig commonConfig = (CommonConfig) GSON.fromJson(this.mStorage.getString("common"), new TypeToken<CommonConfig>() { // from class: X.1551
                }.getType());
                if (commonConfig == null) {
                    return commonConfig;
                }
                this.mCachedSettings.put("common", commonConfig);
                return commonConfig;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.set1.dat.ib", "gcomcon", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.settings.data.IBulletSettings
    public ForestSettingsConfig getForestSettingConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("forest") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = forest time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("forest")) {
            return (ForestSettingsConfig) this.mCachedSettings.get("forest");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("forest")) {
            try {
                ForestSettingsConfig forestSettingsConfig = (ForestSettingsConfig) GSON.fromJson(this.mStorage.getString("forest"), new TypeToken<ForestSettingsConfig>() { // from class: X.154w
                }.getType());
                if (forestSettingsConfig == null) {
                    return forestSettingsConfig;
                }
                this.mCachedSettings.put("forest", forestSettingsConfig);
                return forestSettingsConfig;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.set1.dat.ib", "gfor5setcon", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.settings.data.IBulletSettings
    public C1538180q1N getMixConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("mix") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = mix time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("mix")) {
            return (C1538180q1N) this.mCachedSettings.get("mix");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("mix")) {
            try {
                C1538180q1N c1538180q1N = (C1538180q1N) GSON.fromJson(this.mStorage.getString("mix"), new TypeToken<C1538180q1N>() { // from class: X.1555
                }.getType());
                if (c1538180q1N == null) {
                    return c1538180q1N;
                }
                this.mCachedSettings.put("mix", c1538180q1N);
                return c1538180q1N;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.set1.dat.ib", "gmixcon", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.settings.data.IBulletSettings
    public MonitorSettingsConfig getMonitorConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("monitor") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = monitor time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("monitor")) {
            return (MonitorSettingsConfig) this.mCachedSettings.get("monitor");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("monitor")) {
            try {
                MonitorSettingsConfig monitorSettingsConfig = (MonitorSettingsConfig) GSON.fromJson(this.mStorage.getString("monitor"), new TypeToken<MonitorSettingsConfig>() { // from class: X.1553
                }.getType());
                if (monitorSettingsConfig == null) {
                    return monitorSettingsConfig;
                }
                this.mCachedSettings.put("monitor", monitorSettingsConfig);
                return monitorSettingsConfig;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.set1.dat.ib", "gmocon", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.settings.data.IBulletSettings
    public C19854212fR getPIAConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("piasdk") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = piasdk time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("piasdk")) {
            return (C19854212fR) this.mCachedSettings.get("piasdk");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("piasdk")) {
            try {
                C19854212fR c19854212fR = (C19854212fR) GSON.fromJson(this.mStorage.getString("piasdk"), new TypeToken<C19854212fR>() { // from class: X.154x
                }.getType());
                if (c19854212fR == null) {
                    return c19854212fR;
                }
                this.mCachedSettings.put("piasdk", c19854212fR);
                return c19854212fR;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.set1.dat.ib", "getPIAConfig", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.settings.data.IBulletSettings
    public C1528620plx getPineappleConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("pineapple") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = pineapple time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("pineapple")) {
            return (C1528620plx) this.mCachedSettings.get("pineapple");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("pineapple")) {
            try {
                C1528620plx c1528620plx = (C1528620plx) GSON.fromJson(this.mStorage.getString("pineapple"), new TypeToken<C1528620plx>() { // from class: X.1554
                }.getType());
                if (c1528620plx == null) {
                    return c1528620plx;
                }
                this.mCachedSettings.put("pineapple", c1528620plx);
                return c1528620plx;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.set1.dat.ib", "gpin2con", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.settings.data.IBulletSettings
    public ResourceLoaderSettingsConfig getResourceLoaderConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("resourceloader") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = resourceloader time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("resourceloader")) {
            return (ResourceLoaderSettingsConfig) this.mCachedSettings.get("resourceloader");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("resourceloader")) {
            try {
                ResourceLoaderSettingsConfig resourceLoaderSettingsConfig = (ResourceLoaderSettingsConfig) GSON.fromJson(this.mStorage.getString("resourceloader"), new TypeToken<ResourceLoaderSettingsConfig>() { // from class: X.1550
                }.getType());
                if (resourceLoaderSettingsConfig == null) {
                    return resourceLoaderSettingsConfig;
                }
                this.mCachedSettings.put("resourceloader", resourceLoaderSettingsConfig);
                return resourceLoaderSettingsConfig;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.set1.dat.ib", "gres2loa1con", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.settings.data.IBulletSettings
    public SccConfig getSccSettingsConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("scc_config") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = scc_config time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("scc_config")) {
            return (SccConfig) this.mCachedSettings.get("scc_config");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("scc_config")) {
            try {
                SccConfig sccConfig = (SccConfig) GSON.fromJson(this.mStorage.getString("scc_config"), new TypeToken<SccConfig>() { // from class: X.1556
                }.getType());
                if (sccConfig == null) {
                    return sccConfig;
                }
                this.mCachedSettings.put("scc_config", sccConfig);
                return sccConfig;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.set1.dat.ib", "gscc1set1con", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.settings.data.IBulletSettings
    public C1523160pd9 getSecuritySettingConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("SecuritySetting") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = SecuritySetting time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("SecuritySetting")) {
            return (C1523160pd9) this.mCachedSettings.get("SecuritySetting");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("SecuritySetting")) {
            try {
                C1523160pd9 c1523160pd9 = (C1523160pd9) GSON.fromJson(this.mStorage.getString("SecuritySetting"), new TypeToken<C1523160pd9>() { // from class: X.1557
                }.getType());
                if (c1523160pd9 == null) {
                    return c1523160pd9;
                }
                this.mCachedSettings.put("SecuritySetting", c1523160pd9);
                return c1523160pd9;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.set1.dat.ib", "gsec1setcon", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.settings.data.IBulletSettings
    public C1526430piQ getWebConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("web_config") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = web_config time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("web_config")) {
            return (C1526430piQ) this.mCachedSettings.get("web_config");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("web_config")) {
            try {
                C1526430piQ c1526430piQ = (C1526430piQ) GSON.fromJson(this.mStorage.getString("web_config"), new TypeToken<C1526430piQ>() { // from class: X.1552
                }.getType());
                if (c1526430piQ == null) {
                    return c1526430piQ;
                }
                this.mCachedSettings.put("web_config", c1526430piQ);
                return c1526430piQ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.set1.dat.ib", "getWebConfig", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public IBulletSettings$$Impl(Storage storage) {
        this.mStorage = storage;
    }

    @Override // com.bytedance.news.common.settings.api.annotation.ISettings
    public void updateSettings(SettingsData settingsData) {
        MetaInfo metaInfo = MetaInfo.getInstance(GlobalConfig.getContext());
        if (settingsData == null) {
            if (1516787273 != metaInfo.getSettingsVersion("bullet_com.bytedance.ies.bullet.settings.data.IBulletSettings")) {
                settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("Bullet");
                try {
                    if (ExposedManager.isUseOneSpForAppSettingsStatic()) {
                        if (settingsData != null) {
                            metaInfo.setSettingsVersion("bullet_com.bytedance.ies.bullet.settings.data.IBulletSettings", VERSION);
                        } else {
                            return;
                        }
                    } else {
                        metaInfo.setSettingsVersion("bullet_com.bytedance.ies.bullet.settings.data.IBulletSettings", VERSION);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.set1.dat.ib", "uset1", "java/lang/Throwable", ProfileManager.VERSION);
                    if (settingsData != null) {
                        metaInfo.setSettingsVersion("bullet_com.bytedance.ies.bullet.settings.data.IBulletSettings", VERSION);
                    }
                    IEnsure iEnsure = this.iEnsure;
                    if (iEnsure != null) {
                        iEnsure.ensureNotReachHere(th, "isUseOneSpForAppSettingsStatic error");
                    }
                }
            } else if (metaInfo.needUpdate("bullet_com.bytedance.ies.bullet.settings.data.IBulletSettings", "Bullet")) {
                settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("Bullet");
            } else {
                try {
                    if (ExposedManager.isUseOneSpForAppSettingsStatic() && !metaInfo.isOneSpMigrateDone("bullet_com.bytedance.ies.bullet.settings.data.IBulletSettings")) {
                        settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("Bullet");
                        metaInfo.setOneSpMigrateDone("bullet_com.bytedance.ies.bullet.settings.data.IBulletSettings");
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.bul.set1.dat.ib", "uset1", "java/lang/Throwable", ProfileManager.VERSION);
                    IEnsure iEnsure2 = this.iEnsure;
                    if (iEnsure2 != null) {
                        iEnsure2.ensureNotReachHere(th2, "isUseOneSpForAppSettingsStatic error");
                    }
                }
            }
            if (settingsData == null) {
                return;
            }
        }
        if (this.mStorage != null) {
            JSONObject appSettings = settingsData.getAppSettings();
            if (appSettings != null) {
                if (appSettings.has("resourceloader")) {
                    this.mStorage.putString("resourceloader", appSettings.optString("resourceloader"));
                    this.mCachedSettings.remove("resourceloader");
                }
                if (appSettings.has("common")) {
                    this.mStorage.putString("common", appSettings.optString("common"));
                    this.mCachedSettings.remove("common");
                }
                if (appSettings.has("web_config")) {
                    this.mStorage.putString("web_config", appSettings.optString("web_config"));
                    this.mCachedSettings.remove("web_config");
                }
                if (appSettings.has("monitor")) {
                    this.mStorage.putString("monitor", appSettings.optString("monitor"));
                    this.mCachedSettings.remove("monitor");
                }
                if (appSettings.has("pineapple")) {
                    this.mStorage.putString("pineapple", appSettings.optString("pineapple"));
                    this.mCachedSettings.remove("pineapple");
                }
                if (appSettings.has("mix")) {
                    this.mStorage.putString("mix", appSettings.optString("mix"));
                    this.mCachedSettings.remove("mix");
                }
                if (appSettings.has("scc_config")) {
                    this.mStorage.putString("scc_config", appSettings.optString("scc_config"));
                    this.mCachedSettings.remove("scc_config");
                }
                if (appSettings.has("SecuritySetting")) {
                    this.mStorage.putString("SecuritySetting", appSettings.optString("SecuritySetting"));
                    this.mCachedSettings.remove("SecuritySetting");
                }
                if (appSettings.has("forest")) {
                    this.mStorage.putString("forest", appSettings.optString("forest"));
                    this.mCachedSettings.remove("forest");
                }
                if (appSettings.has("piasdk")) {
                    this.mStorage.putString("piasdk", appSettings.optString("piasdk"));
                    this.mCachedSettings.remove("piasdk");
                }
                if (appSettings.has("redirect")) {
                    this.mStorage.putString("redirect", appSettings.optString("redirect"));
                    this.mCachedSettings.remove("redirect");
                }
                if (appSettings.has("predefine_config")) {
                    this.mStorage.putString("predefine_config", appSettings.optString("predefine_config"));
                    this.mCachedSettings.remove("predefine_config");
                }
                if (appSettings.has("predefine_wasm_disable_config")) {
                    this.mStorage.putString("predefine_wasm_disable_config", appSettings.optString("predefine_wasm_disable_config"));
                    this.mCachedSettings.remove("predefine_wasm_disable_config");
                }
                if (appSettings.has("argus_security")) {
                    this.mStorage.putString("argus_security", appSettings.optString("argus_security"));
                    this.mCachedSettings.remove("argus_security");
                }
                if (appSettings.has("annie_client_ai")) {
                    this.mStorage.putString("annie_client_ai", appSettings.optString("annie_client_ai"));
                    this.mCachedSettings.remove("annie_client_ai");
                }
            }
            this.mStorage.apply();
            metaInfo.setStorageKeyUpdateToken("bullet_com.bytedance.ies.bullet.settings.data.IBulletSettings", settingsData.getToken());
        }
    }
}
