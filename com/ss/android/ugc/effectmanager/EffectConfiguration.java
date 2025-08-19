package com.ss.android.ugc.effectmanager;

import X.C2316291Feq;
import X.C2316561FfH;
import X.C2318031Fhe;
import X.C708990Rkk;
import X.InterfaceC2211151BZe;
import X.InterfaceC2314641FcB;
import X.InterfaceC2314811FcS;
import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker;
import com.ss.android.ugc.effectmanager.common.listener.IJsonConverter;
import com.ss.android.ugc.effectmanager.common.listener.IMonitorService;
import com.ss.android.ugc.effectmanager.common.logger.EPLog;
import com.ss.android.ugc.effectmanager.effect.bridge.EffectFetcher;
import com.ss.android.ugc.effectmanager.knadapt.KNExecutorService;
import com.ss.android.ugc.effectmanager.knadapt.KNJsonConverter;
import com.ss.android.ugc.effectmanager.knadapt.KNMonitorService;
import com.ss.android.ugc.effectmanager.knadapt.KNNetworkClient;
import com.ss.android.ugc.effectmanager.link.model.host.Host;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class EffectConfiguration {
    public final Builder mBuilder;
    public final EffectConfig mEffectConfig;

    public EffectConfig getEffectConfig() {
        return this.mEffectConfig;
    }

    public static final class Builder {
        public String accessKey;
        public String appID;
        public String appLanguage;
        public String appVersion;
        public String channel;
        public Context context;
        public String deviceId;
        public String deviceType;
        public ArrayList<String> draftList;
        public File effectDir;
        public EffectFetcher effectFetcher;
        public IEffectNetWorker effectNetWorker;
        public int filterType;
        public String gpuVersion;
        public List<Host> hosts;
        public boolean isAbInsertHead;
        public IJsonConverter jsonConverter;
        public ExecutorService mExecutor;
        public int mThreadCoreSize;
        public IMonitorService monitorService;
        public String platform;
        public String region;
        public int requestStrategy;
        public String sdkVersion;
        public String testStatus;
        public int retryCount = 3;
        public HashMap<String, String> iopInfo = new HashMap<>();
        public boolean verifySignature = false;
        public EffectConfig.Builder mKNEffectConfigBuilder = new EffectConfig.Builder();

        public Builder sysLanguage(String str) {
            return this;
        }

        public EffectConfiguration build() {
            return new EffectConfiguration(this);
        }

        public EffectConfig buildKNEffectConfig() {
            return this.mKNEffectConfigBuilder.build();
        }

        public Builder abInsertHead(boolean z) {
            this.isAbInsertHead = z;
            this.mKNEffectConfigBuilder.LJJIJLIJ = z;
            return this;
        }

        public Builder appID(String str) {
            this.appID = str;
            this.mKNEffectConfigBuilder.appID(str);
            return this;
        }

        public Builder appVersion(String str) {
            this.appVersion = str;
            this.mKNEffectConfigBuilder.appVersion(str);
            return this;
        }

        public Builder channel(String str) {
            this.channel = str;
            this.mKNEffectConfigBuilder.channel(str);
            return this;
        }

        public Builder deviceId(String str) {
            this.deviceId = str;
            this.mKNEffectConfigBuilder.deviceId(str);
            return this;
        }

        public Builder deviceType(String str) {
            this.deviceType = str;
            this.mKNEffectConfigBuilder.deviceType(str);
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

        public Builder gpuInfo(String str) {
            this.gpuVersion = str;
            this.mKNEffectConfigBuilder.LJIJJLI = str;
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

        public Builder jsonOptimizeType(int i) {
            this.mKNEffectConfigBuilder.LJJJJLI = i;
            return this;
        }

        public Builder knEffectFetcher(InterfaceC2314811FcS interfaceC2314811FcS) {
            this.mKNEffectConfigBuilder.LJIJ = interfaceC2314811FcS;
            return this;
        }

        public Builder mobControl(boolean z) {
            this.mKNEffectConfigBuilder.LJJJIL = z;
            return this;
        }

        public Builder modelMapping(boolean z) {
            this.mKNEffectConfigBuilder.LJJJJ = z;
            return this;
        }

        public Builder platform(String str) {
            this.platform = str;
            this.mKNEffectConfigBuilder.platform(str);
            return this;
        }

        public Builder preloadReadEnable(boolean z) {
            this.mKNEffectConfigBuilder.LJJIZ = z;
            return this;
        }

        public Builder region(String str) {
            this.region = str;
            this.mKNEffectConfigBuilder.region(str);
            return this;
        }

        public Builder requestStrategy(int i) {
            this.requestStrategy = i;
            this.mKNEffectConfigBuilder.LJJ = i;
            return this;
        }

        public Builder retryCount(int i) {
            this.retryCount = i;
            this.mKNEffectConfigBuilder.retryCount(i);
            return this;
        }

        public Builder sdkVersion(String str) {
            this.sdkVersion = str;
            this.mKNEffectConfigBuilder.sdkVersion(str);
            return this;
        }

        public Builder setUnzipNewSolution(boolean z) {
            this.mKNEffectConfigBuilder.LJJIFFI = z;
            return this;
        }

        public Builder testStatus(String str) {
            this.testStatus = str;
            this.mKNEffectConfigBuilder.LJIJJ = str;
            return this;
        }

        public Builder threadCoreSize(int i) {
            this.mThreadCoreSize = i;
            this.mKNEffectConfigBuilder.LJJIJL = i;
            return this;
        }

        public Builder verifySignature(boolean z) {
            this.mKNEffectConfigBuilder.LJJIJIIJI = z;
            return this;
        }

        public Builder abInsertHeadPanels(String[] testPanels) {
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            Intrinsics.checkNotNullParameter(testPanels, "testPanels");
            builder.LJJIL = testPanels;
            return this;
        }

        public Builder accessKey(String accessKey) {
            this.accessKey = accessKey;
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            Intrinsics.checkNotNullParameter(accessKey, "accessKey");
            builder.LIZ = accessKey;
            return this;
        }

        public Builder appLanguage(String appLanguage) {
            this.appLanguage = appLanguage;
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            Intrinsics.checkNotNullParameter(appLanguage, "appLanguage");
            builder.LJIILLIIL = appLanguage;
            return this;
        }

        public Builder context(Context context) {
            Context applicationContext = context.getApplicationContext();
            this.context = applicationContext;
            this.mKNEffectConfigBuilder.appContext(applicationContext);
            return this;
        }

        public Builder draftList(ArrayList<String> draftList) {
            this.draftList = draftList;
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            Intrinsics.checkNotNullParameter(draftList, "draftList");
            builder.LJJII = draftList;
            return this;
        }

        public Builder effectFetcher(EffectFetcher effectFetcher) {
            this.effectFetcher = effectFetcher;
            this.mKNEffectConfigBuilder.LJIJ = AlgorithmResourceManager.getInstance().LIZJ();
            return this;
        }

        public Builder effectMaxCacheSize(long j) {
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            if (j <= 0) {
                builder.getClass();
                return this;
            }
            builder.LJJIJ = j;
            return this;
        }

        public Builder effectNetWorker(IEffectNetWorker iEffectNetWorker) {
            this.effectNetWorker = iEffectNetWorker;
            this.mKNEffectConfigBuilder.effectNetWorker(new KNNetworkClient(iEffectNetWorker));
            return this;
        }

        public Builder extraParams(InterfaceC2211151BZe extraParams) {
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            builder.LJJJ = extraParams;
            return this;
        }

        public Builder filterType(int i) {
            this.filterType = i;
            this.mKNEffectConfigBuilder.LJJIIZI = Integer.valueOf(i);
            return this;
        }

        public Builder monitorService(IMonitorService iMonitorService) {
            this.monitorService = iMonitorService;
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            KNMonitorService kNMonitorService = new KNMonitorService(iMonitorService);
            builder.getClass();
            builder.LJIJI = kNMonitorService;
            return this;
        }

        public Builder networkType(InterfaceC2314641FcB params) {
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            Intrinsics.checkNotNullParameter(params, "params");
            builder.LJJJI = params;
            return this;
        }

        public Builder objIdConversionConfig(C2316291Feq objIdConversionConfig) {
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            Intrinsics.checkNotNullParameter(objIdConversionConfig, "objIdConversionConfig");
            builder.LJJIJIIJIL = objIdConversionConfig;
            return this;
        }

        public Builder osVersion(String osVersion) {
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            Intrinsics.checkNotNullParameter(osVersion, "osVersion");
            builder.LJIIJJI = osVersion;
            return this;
        }

        public Builder taskManagerConfig(C708990Rkk taskManagerConfig) {
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            Intrinsics.checkNotNullParameter(taskManagerConfig, "taskManagerConfig");
            builder.LJJJLIIL = taskManagerConfig;
            return this;
        }

        public Builder JsonConverter(IJsonConverter iJsonConverter) {
            this.jsonConverter = iJsonConverter;
            this.mKNEffectConfigBuilder.jsonConverter(new com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter(new KNJsonConverter(iJsonConverter)));
            return this;
        }

        public Builder effectDir(File file) {
            this.effectDir = file;
            if (file == null) {
                return this;
            }
            if (!file.exists()) {
                file.mkdirs();
            }
            this.mKNEffectConfigBuilder.effectDir(file.getAbsolutePath());
            return this;
        }

        public Builder executor(ExecutorService executorService) {
            this.mExecutor = executorService;
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            KNExecutorService kNExecutorService = new KNExecutorService(executorService);
            builder.getClass();
            if (builder.LJIIZILJ == null) {
                builder.LJIIZILJ = kNExecutorService;
            }
            return this;
        }

        public Builder hosts(List<Host> list) {
            this.hosts = list;
            if (!list.isEmpty()) {
                this.mKNEffectConfigBuilder.hosts(list.get(0).getItemName());
            }
            return this;
        }

        public Builder iop(String str, String str2, String str3) {
            if (!TextUtils.isEmpty(str)) {
                this.iopInfo.put("lx", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                this.iopInfo.put("ly", str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                this.iopInfo.put("cy_code", str3);
            }
            EffectConfig.Builder builder = this.mKNEffectConfigBuilder;
            builder.getClass();
            if (str != null && (!Intrinsics.areEqual(str, ""))) {
                builder.LJIL.put("lx", str);
            }
            if (str2 != null && (!Intrinsics.areEqual(str2, ""))) {
                builder.LJIL.put("ly", str2);
            }
            if (str3 != null && (!Intrinsics.areEqual(str3, ""))) {
                builder.LJIL.put("cy_code", str3);
            }
            return this;
        }
    }

    public String getAccessKey() {
        return this.mEffectConfig.LIZIZ;
    }

    public String getApiAdress() {
        return this.mEffectConfig.LIZ;
    }

    public String getAppID() {
        return this.mEffectConfig.LJIILJJIL;
    }

    public String getAppLanguage() {
        return this.mEffectConfig.LJIILL;
    }

    public String getAppVersion() {
        return this.mEffectConfig.LIZLLL;
    }

    public String getChannel() {
        return this.mEffectConfig.LJFF;
    }

    public Context getContext() {
        return (Context) this.mEffectConfig.LJJIJIIJI;
    }

    public String getDeviceId() {
        return this.mEffectConfig.LJ;
    }

    public String getDeviceType() {
        return this.mEffectConfig.LJII;
    }

    public EffectFetcher getEffectFetcher() {
        return this.mBuilder.effectFetcher;
    }

    public String getGpuVersion() {
        return this.mEffectConfig.LJJIIJ;
    }

    public HashMap<String, String> getIopInfo() {
        return this.mEffectConfig.LJIILLIIL;
    }

    public String getPlatform() {
        return this.mEffectConfig.LJI;
    }

    public String getRegion() {
        return this.mEffectConfig.LJIILIIL;
    }

    public int getRequestStrategy() {
        return this.mEffectConfig.LJIJJ;
    }

    public int getRetryCount() {
        return this.mEffectConfig.LJIJ;
    }

    public String getSdkVersion() {
        return this.mEffectConfig.LIZJ;
    }

    public C2316561FfH getTaskManager() {
        return this.mEffectConfig.LJJIIZ;
    }

    public String getTestStatus() {
        return this.mEffectConfig.LJJIIJZLJL;
    }

    public ArrayList<String> getDraftList() {
        List<String> list = this.mEffectConfig.LJJIJ;
        if (list == null) {
            return null;
        }
        return (ArrayList) list;
    }

    public File getEffectDir() {
        return new File(this.mEffectConfig.LJIIIZ);
    }

    public int getFilterType() {
        Integer num = this.mEffectConfig.LJJJI;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public void setDeviceId(String str) {
        this.mEffectConfig.LJ = str;
    }

    public void setDraftList(ArrayList<String> arrayList) {
        EffectConfig effectConfig = this.mEffectConfig;
        if (effectConfig != null) {
            effectConfig.LJJIJ = arrayList;
        }
    }

    public EffectConfiguration(Builder builder) {
        this.mBuilder = builder;
        EffectConfig effectConfigBuildKNEffectConfig = builder.buildKNEffectConfig();
        this.mEffectConfig = effectConfigBuildKNEffectConfig;
        EPLog customLogger = EPLog.INSTANCE;
        effectConfigBuildKNEffectConfig.getClass();
        Intrinsics.checkNotNullParameter(customLogger, "customLogger");
        C2318031Fhe.LIZ.getClass();
        C2318031Fhe.LIZIZ = customLogger;
    }
}
