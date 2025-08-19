package com.bytedance.news.common.settings;

import X.C154X;
import X.C154Y;
import X.C205023154g;
import X.C205032154p;
import X.InterfaceC20464014vb;
import X.InterfaceC205021154e;
import X.InterfaceC205030154n;
import X.InterfaceC205031154o;
import android.app.Application;
import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.news.common.settings.SettingsConfig;
import com.bytedance.news.common.settings.SettingsConfigProvider;
import com.bytedance.news.common.settings.api.DebugTeller;
import com.bytedance.news.common.settings.api.RequestService;
import com.bytedance.news.common.settings.api.Storage;
import com.bytedance.news.common.settings.api.request.RequestV3Service;
import com.bytedance.news.common.settings.internal.GlobalConfig;
import com.bytedance.news.common.settings.internal.IEnsureWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* loaded from: classes37.dex */
public class SettingsConfig implements C154X {
    public Context context;
    public C205023154g extras;
    public RequestService requestService;

    public Context getContext() {
        return this.context;
    }

    public RequestService getRequestService() {
        return this.requestService;
    }

    public InterfaceC205030154n getAbReportService() {
        this.extras.getClass();
        return null;
    }

    public DebugTeller getDebugTeller() {
        return this.extras.LJIIJJI;
    }

    public Executor getExecutor() {
        return this.extras.LIZJ;
    }

    public String getId() {
        return this.extras.LIZ;
    }

    public int getMaxAppSettingSpCount() {
        return this.extras.LJIIIZ;
    }

    public C205032154p getRequestParamsModel() {
        this.extras.getClass();
        return null;
    }

    public RequestV3Service getRequestV3Service() {
        return this.extras.LJIIL;
    }

    public long getRetryInterval() {
        return this.extras.LJ;
    }

    public InterfaceC20464014vb getSettingsLogService() {
        this.extras.getClass();
        return null;
    }

    @Override // X.C154X
    public C154Y getSettingsReportingService() {
        this.extras.getClass();
        return null;
    }

    public InterfaceC205021154e getStorageFactory() {
        return this.extras.LIZIZ;
    }

    public long getUpdateInterval() {
        return this.extras.LIZLLL;
    }

    public String getUpdateVersionCode() {
        return this.extras.LJFF;
    }

    public boolean ifRecordLocalSettingsDataInOneCache() {
        return this.extras.LJIILIIL;
    }

    public boolean isMainProcess() {
        return this.extras.LJI;
    }

    public boolean isReportSettingDiff() {
        return this.extras.LJIILJJIL;
    }

    public boolean isReportSettingsStack() {
        return this.extras.LJIIJ;
    }

    public boolean useOneSpForAppSettings() {
        return this.extras.LJIIIIZZ;
    }

    public boolean useReflect() {
        return this.extras.LJII;
    }

    public static class Builder {
        public Context context;
        public DebugTeller debugTeller;
        public Executor executor;
        public boolean ifRecordLocalSettingsDataInOneCache;
        public boolean isReportSettingsStack;
        public int maxAppSettingSpCount;
        public InterfaceC205031154o preferencesService;
        public boolean reportSettingDiffEnable;
        public C205032154p requestParamsModel;
        public RequestService requestService;
        public RequestV3Service requestV3Service;
        public InterfaceC205030154n settingsAbReportService;
        public InterfaceC20464014vb settingsLogService;
        public C154Y settingsReportingService;
        public InterfaceC205021154e storageFactory;
        public String updateVersionCode;
        public boolean useOneSpForAppSettings;
        public long updateInterval = -1;
        public long retryInterval = -1;
        public boolean isMainProcess = true;
        public boolean useReflect = true;

        public Builder requestParamsModel(C205032154p c205032154p) {
            return this;
        }

        public Builder setAbReportService(InterfaceC205030154n interfaceC205030154n) {
            return this;
        }

        public Builder settingsLogService(InterfaceC20464014vb interfaceC20464014vb) {
            return this;
        }

        public Builder settingsReportingService(C154Y c154y) {
            return this;
        }

        public Builder sharePreferencesService(InterfaceC205031154o interfaceC205031154o) {
            return this;
        }

        public SettingsConfig build() {
            if (this.context != null) {
                if (this.requestService != null) {
                    if (this.storageFactory == null) {
                        this.storageFactory = new InterfaceC205021154e() { // from class: X.154d
                            public static final ConcurrentHashMap<String, C20463914va> LIZ = new ConcurrentHashMap<>();

                            @Override // X.InterfaceC205021154e
                            public final Storage create(String str) {
                                return LIZ(str, false);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.InterfaceC205021154e
                            public final Storage LIZ(String str, boolean z) {
                                ConcurrentHashMap<String, C20463914va> concurrentHashMap = LIZ;
                                C20463914va c20463914va = (C20463914va) concurrentHashMap.get(str);
                                if (c20463914va != null) {
                                    return c20463914va;
                                }
                                Storage storage = new Storage(GlobalConfig.getContext(), str, z) { // from class: X.14va
                                    public final SharedPreferences LIZ;
                                    public final SharedPreferences.Editor LIZIZ;
                                    public IEnsureWrapper LIZJ;

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final void apply() {
                                        this.LIZIZ.apply();
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final void clear() {
                                        this.LIZIZ.clear();
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final boolean contains(String str2) {
                                        return this.LIZ.contains(str2);
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final boolean getBoolean(String str2) {
                                        return getBoolean(str2, false);
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final float getFloat(String str2) {
                                        return getFloat(str2, 0.0f);
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final int getInt(String str2) {
                                        return getInt(str2, 0);
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final long getLong(String str2) {
                                        return getLong(str2, 0L);
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final String getString(String str2) {
                                        return getString(str2, "");
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final void remove(String str2) {
                                        this.LIZIZ.remove(str2);
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final Set<String> getStringSet(String str2) {
                                        return getStringSet(str2, new HashSet());
                                    }

                                    public final void LIZ(Exception exc) {
                                        if (this.LIZJ == null) {
                                            this.LIZJ = IEnsureWrapper.getInstance();
                                        }
                                        IEnsureWrapper iEnsureWrapper = this.LIZJ;
                                        if (iEnsureWrapper != null) {
                                            iEnsureWrapper.reportLogException(exc);
                                        }
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final void putBoolean(String str2, boolean z2) {
                                        this.LIZIZ.putBoolean(str2, z2);
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final void putFloat(String str2, float f) {
                                        this.LIZIZ.putFloat(str2, f);
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final void putInt(String str2, int i) {
                                        this.LIZIZ.putInt(str2, i);
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final void putLong(String str2, long j) {
                                        this.LIZIZ.putLong(str2, j);
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final void putString(String str2, String str3) {
                                        this.LIZIZ.putString(str2, str3);
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final void putStringSet(String str2, Set<String> set) {
                                        this.LIZIZ.putStringSet(str2, set);
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final boolean getBoolean(String str2, boolean z2) {
                                        try {
                                            return this.LIZ.getBoolean(str2, z2);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.sto1.SharedPreferenceStorage", "gboo", "java/lang/Exception", ProfileManager.VERSION);
                                            LIZ(e);
                                            return z2;
                                        }
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final float getFloat(String str2, float f) {
                                        try {
                                            return this.LIZ.getFloat(str2, f);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.sto1.SharedPreferenceStorage", "gfl", "java/lang/Exception", ProfileManager.VERSION);
                                            LIZ(e);
                                            return f;
                                        }
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final int getInt(String str2, int i) {
                                        try {
                                            return this.LIZ.getInt(str2, i);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.sto1.SharedPreferenceStorage", "gint3", "java/lang/Exception", ProfileManager.VERSION);
                                            LIZ(e);
                                            return i;
                                        }
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final long getLong(String str2, long j) {
                                        try {
                                            return this.LIZ.getLong(str2, j);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.sto1.SharedPreferenceStorage", "glon", "java/lang/Exception", ProfileManager.VERSION);
                                            LIZ(e);
                                            return j;
                                        }
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final String getString(String str2, String str3) {
                                        try {
                                            return this.LIZ.getString(str2, str3);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.sto1.SharedPreferenceStorage", "gstr", "java/lang/Exception", ProfileManager.VERSION);
                                            LIZ(e);
                                            return str3;
                                        }
                                    }

                                    @Override // com.bytedance.news.common.settings.api.Storage
                                    public final Set<String> getStringSet(String str2, Set<String> set) {
                                        try {
                                            return this.LIZ.getStringSet(str2, set);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.sto1.SharedPreferenceStorage", "getStringSet", "java/lang/Exception", ProfileManager.VERSION);
                                            LIZ(e);
                                            return set;
                                        }
                                    }

                                    {
                                        DevicePolicyManager devicePolicyManager;
                                        SettingsConfigProvider settingsConfigProvider = (SettingsConfigProvider) ServiceManager.getService(SettingsConfigProvider.class);
                                        if (settingsConfigProvider != null && settingsConfigProvider.getConfig() != null) {
                                            SettingsConfig config = settingsConfigProvider.getConfig();
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(str);
                                            sb.append(".sp");
                                            this.LIZ = config.getSharedPreferences(context, StringBuilderCache.release(sb), 0, z);
                                        }
                                        try {
                                            if (this.LIZ == null) {
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append(str);
                                                sb2.append(".sp");
                                                this.LIZ = KevaSpAopHook.getSharedPreferences(context, StringBuilderCache.release(sb2), 0);
                                            }
                                        } catch (IllegalStateException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.sto1.SharedPreferenceStorage", "<i", "java/lang/IllegalStateException", ProfileManager.VERSION);
                                            if (Build.VERSION.SDK_INT >= 26 && (devicePolicyManager = (DevicePolicyManager) context.getSystemService("device_policy")) != null) {
                                                try {
                                                    int storageEncryptionStatus = devicePolicyManager.getStorageEncryptionStatus();
                                                    if (storageEncryptionStatus == 5 || storageEncryptionStatus == 3) {
                                                        if (Build.VERSION.SDK_INT >= 24) {
                                                            Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
                                                            StringBuilder sb3 = StringBuilderCache.get();
                                                            sb3.append(str);
                                                            sb3.append(".sp");
                                                            if (!contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, StringBuilderCache.release(sb3)) && settingsConfigProvider != null && settingsConfigProvider.getConfig() != null) {
                                                                settingsConfigProvider.getConfig().getSettingsLogService();
                                                            }
                                                            if (this.LIZ == null) {
                                                                StringBuilder sb4 = StringBuilderCache.get();
                                                                sb4.append(str);
                                                                sb4.append(".sp");
                                                                this.LIZ = KevaSpAopHook.getSharedPreferences(contextCreateDeviceProtectedStorageContext, StringBuilderCache.release(sb4), 0);
                                                            }
                                                        }
                                                    }
                                                } catch (IllegalStateException e2) {
                                                    CatcherTrace.reportThrowable(e2, "c.b.news.com.set1.sto1.SharedPreferenceStorage", "isDirectBootMode", "java/lang/IllegalStateException", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                                }
                                            }
                                            throw e;
                                        }
                                        this.LIZIZ = this.LIZ.edit();
                                    }
                                };
                                concurrentHashMap.put(str, storage);
                                return storage;
                            }
                        };
                    }
                    if (this.executor == null) {
                        this.executor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
                    }
                    if (this.updateInterval < 0) {
                        this.updateInterval = 3600000L;
                    }
                    if (this.retryInterval < 0) {
                        this.retryInterval = 120000L;
                    }
                    C205023154g c205023154g = new C205023154g();
                    c205023154g.LIZIZ = this.storageFactory;
                    c205023154g.LIZJ = this.executor;
                    c205023154g.LIZLLL = this.updateInterval;
                    c205023154g.LJ = this.retryInterval;
                    c205023154g.LJFF = this.updateVersionCode;
                    c205023154g.LJI = this.isMainProcess;
                    c205023154g.LJII = this.useReflect;
                    c205023154g.LJIIIIZZ = this.useOneSpForAppSettings;
                    c205023154g.LJIIIZ = this.maxAppSettingSpCount;
                    c205023154g.LJIIJ = this.isReportSettingsStack;
                    c205023154g.LJIIJJI = this.debugTeller;
                    c205023154g.LJIIL = this.requestV3Service;
                    c205023154g.LJIILIIL = this.ifRecordLocalSettingsDataInOneCache;
                    c205023154g.LJIILJJIL = this.reportSettingDiffEnable;
                    Context context = this.context;
                    if (context instanceof Application) {
                        return new SettingsConfig(context, this.requestService, c205023154g);
                    }
                    return new SettingsConfig(context.getApplicationContext(), this.requestService, c205023154g);
                }
                throw new IllegalArgumentException("requestService不能为空");
            }
            throw new IllegalArgumentException("context不能为空");
        }

        public Builder context(Context context) {
            this.context = context;
            return this;
        }

        public Builder debugTeller(DebugTeller debugTeller) {
            this.debugTeller = debugTeller;
            return this;
        }

        public Builder executor(Executor executor) {
            this.executor = executor;
            return this;
        }

        public Builder ifRecordLocalSettingsDataInOneCache(boolean z) {
            this.ifRecordLocalSettingsDataInOneCache = z;
            return this;
        }

        public Builder isMainProcess(boolean z) {
            this.isMainProcess = z;
            return this;
        }

        public Builder isReportSettingsStack(boolean z) {
            this.isReportSettingsStack = z;
            return this;
        }

        public Builder maxAppSettingSpCount(int i) {
            this.maxAppSettingSpCount = i;
            return this;
        }

        public Builder reportSettingDiffEnable(boolean z) {
            this.reportSettingDiffEnable = z;
            return this;
        }

        public Builder requestService(RequestService requestService) {
            this.requestService = requestService;
            return this;
        }

        public Builder requestV3Service(RequestV3Service requestV3Service) {
            this.requestV3Service = requestV3Service;
            return this;
        }

        public Builder retryInterval(long j) {
            this.retryInterval = j;
            return this;
        }

        public Builder storageFactory(InterfaceC205021154e interfaceC205021154e) {
            this.storageFactory = interfaceC205021154e;
            return this;
        }

        public Builder updateInterval(long j) {
            this.updateInterval = j;
            return this;
        }

        public Builder updateVersionCode(String str) {
            this.updateVersionCode = str;
            return this;
        }

        public Builder useOneSpForAppSettings(boolean z) {
            this.useOneSpForAppSettings = z;
            return this;
        }

        public Builder useReflect(boolean z) {
            this.useReflect = z;
            return this;
        }
    }

    public void setId(String str) {
        this.extras.LIZ = str;
    }

    public void setOneSpForAppSettings(boolean z) {
        this.extras.LJIIIIZZ = z;
    }

    public void setReportSettingsStack(boolean z) {
        this.extras.LJIIJ = z;
    }

    public SettingsConfig(Context context, RequestService requestService, C205023154g c205023154g) {
        this.context = context;
        this.requestService = requestService;
        this.extras = c205023154g;
    }

    public SharedPreferences getSharedPreferences(Context context, String str, int i, boolean z) {
        this.extras.getClass();
        return null;
    }
}
