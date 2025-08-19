package com.ss.android.ugc.effectmanager;

import X.C708990Rkk;
import X.InterfaceC2211151BZe;
import X.InterfaceC2314641FcB;
import android.content.Context;
import android.content.res.AssetManager;
import bytekn.foundation.concurrent.executor.ThreadPool;
import com.GlobalProxyLancet;
import com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker;
import com.ss.android.ugc.effectmanager.common.listener.IJsonConverter;
import com.ss.android.ugc.effectmanager.common.listener.IMonitorService;
import com.ss.android.ugc.effectmanager.knadapt.KNExecutor;
import com.ss.android.ugc.effectmanager.knadapt.KNJsonConverter;
import com.ss.android.ugc.effectmanager.knadapt.KNMonitorService;
import com.ss.android.ugc.effectmanager.knadapt.KNNetworkClient;
import com.ss.android.ugc.effectmanager.knadapt.ModelConverterExtKt;
import com.ss.android.ugc.effectmanager.knadapt.ModelListenerAdaptKt;
import com.ss.android.ugc.effectmanager.link.model.host.Host;
import com.ss.ugc.effectplatform.EffectConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DownloadableModelConfig {
    public final String mAccessKey;
    public final String mAppId;
    public final AssetManager mAssetManager;
    public final Context mContext;
    public final String mDeviceType;
    public final EffectConfiguration mEffectConfiguration;
    public final IEffectNetWorker mEffectNetWorker;
    public final ModelEventListener mEventListener;
    public final Pattern mExclusionPattern;
    public final Executor mExecutor;
    public final FetchModelType mFetchModelType;
    public final List<Host> mHosts;
    public final IJsonConverter mJsonConverter;
    public EffectConfig mKNEffectConfig;
    public final ModelFileEnv mModelFileEnv;
    public final IMonitorService mMonitorService;
    public final String mSdkVersion;
    public final int mThreadCoreSize;
    public final String mWorkspace;

    /* loaded from: classes43.dex */
    public enum ModelFileEnv {
        TEST,
        ONLINE
    }

    public String getAccessKey() {
        return this.mAccessKey;
    }

    public String getAppId() {
        return this.mAppId;
    }

    public AssetManager getAssetManager() {
        return this.mAssetManager;
    }

    public Context getContext() {
        return this.mContext;
    }

    public String getDeviceType() {
        return this.mDeviceType;
    }

    public EffectConfiguration getEffectConfiguration() {
        return this.mEffectConfiguration;
    }

    public IEffectNetWorker getEffectNetWorker() {
        return this.mEffectNetWorker;
    }

    public ModelEventListener getEventListener() {
        return this.mEventListener;
    }

    public Pattern getExclusionPattern() {
        return this.mExclusionPattern;
    }

    public Executor getExecutor() {
        return this.mExecutor;
    }

    public List<Host> getHosts() {
        return this.mHosts;
    }

    public IJsonConverter getJsonConverter() {
        return this.mJsonConverter;
    }

    public EffectConfig getKNEffectConfig() {
        return this.mKNEffectConfig;
    }

    public ModelFileEnv getModelFileEnv() {
        return this.mModelFileEnv;
    }

    public FetchModelType getModelType() {
        return this.mFetchModelType;
    }

    public IMonitorService getMonitorService() {
        return this.mMonitorService;
    }

    public String getSdkVersion() {
        return this.mSdkVersion;
    }

    public int getThreadCoreSize() {
        return this.mThreadCoreSize;
    }

    public String getWorkspace() {
        return this.mWorkspace;
    }

    public static final class Builder {
        public String mAccessKey;
        public String mAppId;
        public AssetManager mAssetManager;
        public String mBid;
        public Context mContext;
        public String mDeviceType;
        public EffectConfiguration mEffectConfiguration;
        public IEffectNetWorker mEffectNetWorker;
        public ModelEventListener mEventListener;
        public Pattern mExclusionPattern;
        public Executor mExecutor;
        public FetchModelType mFetchModelType;
        public IJsonConverter mJsonConverter;
        public ModelFileEnv mModelFileEnv;
        public IMonitorService mMonitorService;
        public String mSdkVersion;
        public int mThreadCoreSize;
        public String mWorkspace;
        public List<Host> mHosts = new ArrayList();
        public EffectConfig.Builder mKNEffectConfigBuilder = new EffectConfig.Builder();

        public DownloadableModelConfig build() {
            return new DownloadableModelConfig(this);
        }

        public EffectConfig buildKNConfig() {
            return this.mKNEffectConfigBuilder.build();
        }

        public Builder setAssetManager(AssetManager assetManager) {
            this.mAssetManager = assetManager;
            return this;
        }

        public Builder setBid(String str) {
            this.mBid = str;
            return this;
        }

        public Builder businessBoard(boolean z) {
            this.mKNEffectConfigBuilder.LJJJJI = z;
            return this;
        }

        public Builder enableAsyncMarkUse(boolean z) {
            this.mKNEffectConfigBuilder.LJJJJIZL = z;
            return this;
        }

        public Builder enableCKCache(boolean z) {
            this.mKNEffectConfigBuilder.LJJJJLL = z;
            return this;
        }

        public Builder enableEpReadDavCache(boolean z) {
            this.mKNEffectConfigBuilder.LJJJJZ = z;
            return this;
        }

        public Builder enablePredictCacheClear(boolean z) {
            this.mKNEffectConfigBuilder.LJJJJJL = z;
            return this;
        }

        public Builder ignoreBuiltInModel(boolean z) {
            this.mKNEffectConfigBuilder.LJJJJZI = z;
            return this;
        }

        public Builder ignoreCacheModifiedTime(boolean z) {
            this.mKNEffectConfigBuilder.LJJJJJ = z;
            return this;
        }

        public Builder ignoreModelLruVersion(boolean z) {
            this.mKNEffectConfigBuilder.LJJJJL = z;
            return this;
        }

        public Builder modelMapping(boolean z) {
            this.mKNEffectConfigBuilder.LJJJJ = z;
            return this;
        }

        public Builder preloadReadEnable(boolean z) {
            this.mKNEffectConfigBuilder.LJJIZ = z;
            return this;
        }

        public Builder setAppId(String str) {
            this.mAppId = str;
            this.mKNEffectConfigBuilder.appID(str);
            return this;
        }

        public Builder setDeviceType(String str) {
            this.mDeviceType = str;
            this.mKNEffectConfigBuilder.deviceType(str);
            return this;
        }

        public Builder setModelApiMaxTryCount(int i) {
            this.mKNEffectConfigBuilder.LJIILL = i;
            return this;
        }

        public Builder setSdkVersion(String str) {
            this.mSdkVersion = str;
            this.mKNEffectConfigBuilder.sdkVersion(str);
            return this;
        }

        public Builder setWorkspace(String str) {
            this.mWorkspace = str;
            this.mKNEffectConfigBuilder.LJIILIIL = str;
            return this;
        }

        public Builder extraParams(InterfaceC2211151BZe extraParams) {
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            builder.LJJJ = extraParams;
            return this;
        }

        public Builder lruCacheVersion(String lruCacheVersion) {
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            Intrinsics.checkNotNullParameter(lruCacheVersion, "lruCacheVersion");
            builder.LJJIJIL = lruCacheVersion;
            return this;
        }

        public Builder networkType(InterfaceC2314641FcB params) {
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            Intrinsics.checkNotNullParameter(params, "params");
            builder.LJJJI = params;
            return this;
        }

        public Builder setAccessKey(String accessKey) {
            this.mAccessKey = accessKey;
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            Intrinsics.checkNotNullParameter(accessKey, "accessKey");
            builder.LIZ = accessKey;
            return this;
        }

        public Builder setContext(Context context) {
            Context applicationContext = context.getApplicationContext();
            this.mContext = applicationContext;
            this.mKNEffectConfigBuilder.appContext(applicationContext);
            return this;
        }

        public Builder setEffectNetWorker(IEffectNetWorker iEffectNetWorker) {
            this.mEffectNetWorker = iEffectNetWorker;
            this.mKNEffectConfigBuilder.effectNetWorker(new KNNetworkClient(iEffectNetWorker));
            return this;
        }

        public Builder setEventListener(ModelEventListener modelEventListener) {
            this.mEventListener = modelEventListener;
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            ModelListenerAdaptKt.toKNListener(modelEventListener);
            builder.getClass();
            return this;
        }

        public Builder setModelFileEnv(ModelFileEnv modelFileEnv) {
            this.mModelFileEnv = modelFileEnv;
            this.mKNEffectConfigBuilder.modelFileEnv(ModelConverterExtKt.toKNModel(modelFileEnv));
            return this;
        }

        public Builder setMonitorService(IMonitorService iMonitorService) {
            this.mMonitorService = iMonitorService;
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            KNMonitorService kNMonitorService = new KNMonitorService(iMonitorService);
            builder.getClass();
            builder.LJIJI = kNMonitorService;
            return this;
        }

        public Builder taskManagerConfig(C708990Rkk taskManagerConfig) {
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            Intrinsics.checkNotNullParameter(taskManagerConfig, "taskManagerConfig");
            builder.LJJJLIIL = taskManagerConfig;
            return this;
        }

        public Builder setExclusionPattern(String str) {
            if (str == null) {
                this.mExclusionPattern = null;
                return this;
            }
            this.mExclusionPattern = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str);
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            builder.LJJIIJZLJL = str;
            return this;
        }

        public Builder setExecutor(Executor executor) {
            if (this.mExecutor == null) {
                this.mExecutor = executor;
                EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
                KNExecutor kNExecutor = new KNExecutor(executor);
                builder.getClass();
                if (builder.LJIIZILJ == null) {
                    builder.LJIIZILJ = kNExecutor;
                }
            }
            return this;
        }

        public Builder setHosts(List<Host> list) {
            this.mHosts.addAll(list);
            if (!list.isEmpty()) {
                this.mKNEffectConfigBuilder.hosts(list.get(0).getItemName());
            }
            return this;
        }

        public Builder setJsonConverter(IJsonConverter iJsonConverter) {
            this.mJsonConverter = iJsonConverter;
            this.mKNEffectConfigBuilder.jsonConverter(new com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter(new KNJsonConverter(iJsonConverter)));
            return this;
        }

        public Builder setModelType(FetchModelType fetchModelType) {
            this.mFetchModelType = fetchModelType;
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            com.ss.ugc.effectplatform.model.algorithm.FetchModelType modelType = ModelConverterExtKt.toKNFetchModelType(fetchModelType);
            builder.getClass();
            Intrinsics.checkNotNullParameter(modelType, "modelType");
            builder.LJJIIJ = modelType;
            return this;
        }

        public Builder setThreadCoreSize(int i) {
            this.mExecutor = ThreadPool.LIZ.createFixedExecutor(i, 30000L);
            this.mThreadCoreSize = i;
            this.mKNEffectConfigBuilder.LJJIJL = i;
            return this;
        }

        public Builder setEffectConfiguration(EffectConfiguration effectConfiguration) {
            this.mEffectConfiguration = effectConfiguration;
            if (effectConfiguration.getContext() != null && this.mContext == null) {
                setContext(effectConfiguration.getContext());
            }
            if (effectConfiguration.getAppVersion() != null) {
                this.mKNEffectConfigBuilder.appVersion(effectConfiguration.getAppVersion());
            }
            if (effectConfiguration.getChannel() != null) {
                this.mKNEffectConfigBuilder.channel(effectConfiguration.getChannel());
            }
            if (effectConfiguration.getDeviceId() != null) {
                this.mKNEffectConfigBuilder.deviceId(effectConfiguration.getDeviceId());
            }
            if (effectConfiguration.getPlatform() != null) {
                this.mKNEffectConfigBuilder.platform(effectConfiguration.getPlatform());
            }
            if (effectConfiguration.getRegion() != null) {
                this.mKNEffectConfigBuilder.region(effectConfiguration.getRegion());
            }
            if (effectConfiguration.getAppLanguage() != null) {
                EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
                String appLanguage = effectConfiguration.getAppLanguage();
                builder.getClass();
                Intrinsics.checkNotNullParameter(appLanguage, "appLanguage");
                builder.LJIILLIIL = appLanguage;
            }
            if (effectConfiguration.getGpuVersion() != null) {
                this.mKNEffectConfigBuilder.LJIJJLI = effectConfiguration.getGpuVersion();
            }
            if (effectConfiguration.getTestStatus() != null) {
                this.mKNEffectConfigBuilder.LJIJJ = effectConfiguration.getTestStatus();
            }
            this.mKNEffectConfigBuilder.LJJIIZI = Integer.valueOf(effectConfiguration.getFilterType());
            return this;
        }
    }

    private <T> T checkNotNull(T t2) {
        if (t2 != null) {
            return t2;
        }
        throw null;
    }

    public DownloadableModelConfig(Builder builder) {
        AssetManager assetManager = builder.mAssetManager;
        checkNotNull(assetManager);
        this.mAssetManager = assetManager;
        String str = builder.mWorkspace;
        checkNotNull(str);
        this.mWorkspace = str;
        IEffectNetWorker iEffectNetWorker = builder.mEffectNetWorker;
        checkNotNull(iEffectNetWorker);
        this.mEffectNetWorker = iEffectNetWorker;
        this.mHosts = Collections.unmodifiableList(builder.mHosts);
        IJsonConverter iJsonConverter = builder.mJsonConverter;
        checkNotNull(iJsonConverter);
        this.mJsonConverter = iJsonConverter;
        Executor executor = builder.mExecutor;
        checkNotNull(executor);
        this.mExecutor = executor;
        Integer numValueOf = Integer.valueOf(builder.mThreadCoreSize);
        checkNotNull(numValueOf);
        this.mThreadCoreSize = numValueOf.intValue();
        String str2 = builder.mDeviceType;
        checkNotNull(str2);
        this.mDeviceType = str2;
        String str3 = builder.mSdkVersion;
        checkNotNull(str3);
        this.mSdkVersion = str3;
        String str4 = builder.mAppId;
        checkNotNull(str4);
        this.mAppId = str4;
        String str5 = builder.mAccessKey;
        checkNotNull(str5);
        this.mAccessKey = str5;
        this.mMonitorService = builder.mMonitorService;
        this.mExclusionPattern = builder.mExclusionPattern;
        this.mEventListener = builder.mEventListener;
        ModelFileEnv modelFileEnv = builder.mModelFileEnv;
        this.mModelFileEnv = modelFileEnv == null ? ModelFileEnv.ONLINE : modelFileEnv;
        FetchModelType fetchModelType = builder.mFetchModelType;
        this.mFetchModelType = fetchModelType == null ? FetchModelType.ORIGIN : fetchModelType;
        this.mEffectConfiguration = builder.mEffectConfiguration;
        this.mContext = builder.mContext;
        this.mKNEffectConfig = builder.buildKNConfig();
    }
}
