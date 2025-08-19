package com.bytedance.timon_monitor_impl.settings;

import X.AnonymousClass0391;
import X.C01JK;
import X.C083J;
import X.C1246810iRQ;
import X.C1247730iSu;
import X.C1247820iT3;
import X.C1247850iT6;
import X.C1248410iU0;
import X.C1248430iU2;
import X.C1248440iU3;
import X.C1248450iU4;
import X.C1248460iU5;
import X.C1248470iU6;
import X.C1248490iU8;
import X.C1248520iUB;
import X.C787690UoO;
import com.bytedance.helios.api.config.AnchorInfoModel;
import com.bytedance.helios.api.config.ApiSampleRateConfig;
import com.bytedance.helios.api.config.ApiStatistics;
import com.bytedance.helios.api.config.DefaultSampleRateConfig;
import com.bytedance.helios.api.config.ResourceSampleRateConfig;
import com.bytedance.helios.api.config.RuleInfo;
import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes21.dex */
public final class HeliosSettingsModelV2 {

    @SerializedName("appops_ignore_known_api")
    public final boolean appOpsIgnoreKnownApi;

    @SerializedName("permission_check")
    public final boolean permissionCheck;

    @SerializedName("permission_check_report")
    public final boolean permissionCheckReport;

    @Expose(deserialize = false, serialize = false)
    public C1247730iSu tempSampleRateConfig;

    @SerializedName("version")
    public final String version = "default";

    @SerializedName("enabled")
    public final boolean enabled = true;

    @SerializedName("alog_enabled")
    public final boolean alogEnabled = true;

    @SerializedName("alog_level")
    public final int alogLevel = 4;

    @SerializedName("optimize_timon")
    public final boolean optimizeTimon = true;

    @SerializedName("alog_duration")
    public final long alogDuration = TimeUnit.HOURS.toMillis(2);

    @SerializedName("api_time_out_duration")
    public final long apiTimeOutDuration = TimeUnit.SECONDS.toMillis(6);

    @SerializedName("anchor_configs")
    public final List<AnchorInfoModel> anchorConfigs = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("test_env_channels")
    public final List<String> testEnvChannels = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"snpqa_permission_test", "tools_autotest", "local_test", "autotest", "monkey", "qtp"});

    @SerializedName("rule_info_list")
    public final List<RuleInfo> ruleInfoList = new ArrayList();

    @SerializedName("frequency_configs")
    public final List<C1246810iRQ> frequencyConfigs = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("interested_appops")
    public final List<String> interestedAppOps = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("sample_rate_config")
    public final SampleRateConfigV2 sampleRateConfigV2 = new SampleRateConfigV2(true, 1.0E-5d, 1.0E-4d, 0.1d, 0.1d, 0.001d, new DefaultSampleRateConfig(0.0d, 0.01d, 1.0d, 1.0d, 0.0d), new CustomSampleRateConfig(new JsonObject(), new JsonObject(), new JsonObject(), new JsonObject()), new CustomSampleRateConfig(new JsonObject(), new JsonObject(), new JsonObject(), new JsonObject()));

    @SerializedName("background_freeze_duration")
    public final long backgroundFreezeDuration = 1000;

    @SerializedName("api_config")
    public final C1247850iT6 apiConfig = new C1247850iT6(new C1247820iT3(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null, null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), new CopyOnWriteArrayList());

    @SerializedName("crp_config")
    public final C1248470iU6 crpConfig = new C1248470iU6(100, 50);

    @SerializedName("binder_config")
    public final C1248490iU8 binderConfig = new C1248490iU8(false, new C1248520iUB(0.0d, 0.0d, 0.0d, "legacy", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), new AnonymousClass0391(false, new ArrayList()), new C083J(false, MapsKt__MapsKt.emptyMap()), true);

    @SerializedName("api_statistics")
    public final ApiStatistics apiStatistics = new ApiStatistics("api", false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), 60000, false);

    @SerializedName("use_biz_user_region_switch")
    public final boolean useBizUserRegionSwitch = true;

    @SerializedName("CustomAnchor")
    public final C787690UoO customAnchor = new C787690UoO(true, 2000, new String[0]);

    @SerializedName("engine_type")
    public final String engineType = "rule_engine";

    @SerializedName("error_warning_types")
    public final Set<String> errorWarningTypes = SetsKt__SetsKt.mutableSetOf("pair_not_close", "pair_delay_close", "CustomAnchor", "no_permission");

    @SerializedName("cache_config")
    public final C01JK cacheConfig = new C01JK(CollectionsKt__CollectionsKt.emptyList());

    @SerializedName("network_config")
    public final C1248430iU2 networkConfig = new C1248430iU2(false, 0, 0, CollectionsKt__CollectionsJVMKt.listOf(new C1248440iU3(SetsKt__SetsKt.setOf((Object[]) new Integer[]{400401, 400402, 400500, 400501}), "before")), CollectionsKt__CollectionsJVMKt.listOf(new C1248450iU4(SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.setOf((Object[]) new String[]{"/api/checkLogSensitiveWords/", "/service/2/app_log_test/", "/service/2/app_log/", "/monitor/collect/batch/", "/monitor/collect/c/logcollect", "/monitor/collect/c/exception", "/monitor/collect/c/code_coverage", "/tfe/api/request_combine/v1/", "/tiktok/v1/kids/settings/"}), "around")), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsJVMKt.listOf(new C1248460iU5(SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.setOf((Object[]) new String[]{"pns_network", "api_all", "sky_eye_apm_log"}), "around")), CollectionsKt__CollectionsKt.emptyList(), 1000, 1.0E-4d, CollectionsKt__CollectionsJVMKt.listOf("Cookie"));

    @SerializedName("enable_parameter_checker")
    public final boolean enableParameterChecker = true;

    public final long getAlogDuration() {
        return this.alogDuration;
    }

    public final boolean getAlogEnabled() {
        return this.alogEnabled;
    }

    public final int getAlogLevel() {
        return this.alogLevel;
    }

    public final List<AnchorInfoModel> getAnchorConfigs() {
        return this.anchorConfigs;
    }

    public final C1247850iT6 getApiConfig() {
        return this.apiConfig;
    }

    public final ApiStatistics getApiStatistics() {
        return this.apiStatistics;
    }

    public final long getApiTimeOutDuration() {
        return this.apiTimeOutDuration;
    }

    public final boolean getAppOpsIgnoreKnownApi() {
        return this.appOpsIgnoreKnownApi;
    }

    public final long getBackgroundFreezeDuration() {
        return this.backgroundFreezeDuration;
    }

    public final C1248490iU8 getBinderConfig() {
        return this.binderConfig;
    }

    public final C01JK getCacheConfig() {
        return this.cacheConfig;
    }

    public final C1248470iU6 getCrpConfig() {
        return this.crpConfig;
    }

    public final C787690UoO getCustomAnchor() {
        return this.customAnchor;
    }

    public final boolean getEnableParameterChecker() {
        return this.enableParameterChecker;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getEngineType() {
        return this.engineType;
    }

    public final Set<String> getErrorWarningTypes() {
        return this.errorWarningTypes;
    }

    public final List<C1246810iRQ> getFrequencyConfigs() {
        return this.frequencyConfigs;
    }

    public final List<String> getInterestedAppOps() {
        return this.interestedAppOps;
    }

    public final C1248430iU2 getNetworkConfig() {
        return this.networkConfig;
    }

    public final boolean getOptimizeTimon() {
        return this.optimizeTimon;
    }

    public final boolean getPermissionCheck() {
        return this.permissionCheck;
    }

    public final boolean getPermissionCheckReport() {
        return this.permissionCheckReport;
    }

    public final List<RuleInfo> getRuleInfoList() {
        return this.ruleInfoList;
    }

    public final SampleRateConfigV2 getSampleRateConfigV2() {
        return this.sampleRateConfigV2;
    }

    public final List<String> getTestEnvChannels() {
        return this.testEnvChannels;
    }

    public final boolean getUseBizUserRegionSwitch() {
        return this.useBizUserRegionSwitch;
    }

    public final String getVersion() {
        return this.version;
    }

    private final List<ApiSampleRateConfig> makeApiSampleRateConfig() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, double[]> entry : this.sampleRateConfigV2.getApiHighPriorityConfigs().toLineFormat().entrySet()) {
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(entry.getKey());
            if (intOrNull != null) {
                arrayList.add(new ApiSampleRateConfig(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(intOrNull.intValue())), entry.getValue()[0], entry.getValue()[1], entry.getValue()[2], 1.0d, entry.getValue()[3]));
            }
        }
        return arrayList;
    }

    private final List<ResourceSampleRateConfig> makeResourceSampleRateConfig() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, double[]> entry : this.sampleRateConfigV2.getResourceMediumPriorityConfigs().toLineFormat().entrySet()) {
            if (entry.getKey().length() != 0) {
                arrayList.add(new ResourceSampleRateConfig(entry.getKey(), entry.getValue()[0], entry.getValue()[1], entry.getValue()[2], 1.0d, entry.getValue()[3]));
            }
        }
        return arrayList;
    }

    private final C1247730iSu makeSampleRate() {
        if (this.tempSampleRateConfig == null) {
            this.tempSampleRateConfig = new C1247730iSu(this.sampleRateConfigV2.getEnableMonitor(), this.sampleRateConfigV2.getAppOpsConfig(), this.sampleRateConfigV2.getAutoStartConfig(), 1.0E-4d, this.sampleRateConfigV2.getExceptionConfig(), this.sampleRateConfigV2.getExceptionAlogConfig(), 0.1d, this.sampleRateConfigV2.getLocalAPMConfig(), this.sampleRateConfigV2.getDefaultLowPriorityConfig(), makeResourceSampleRateConfig(), makeApiSampleRateConfig());
        }
        C1247730iSu c1247730iSu = this.tempSampleRateConfig;
        if (c1247730iSu == null) {
            Intrinsics.throwNpe();
        }
        return c1247730iSu;
    }

    public final C1248410iU0 toModelV1() {
        long j = this.alogDuration;
        boolean z = this.alogEnabled;
        int i = this.alogLevel;
        boolean z2 = this.optimizeTimon;
        List<AnchorInfoModel> list = this.anchorConfigs;
        C1247850iT6 c1247850iT6 = this.apiConfig;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.apiStatistics);
        long j2 = this.apiTimeOutDuration;
        boolean z3 = this.appOpsIgnoreKnownApi;
        long j3 = this.backgroundFreezeDuration;
        C1248490iU8 c1248490iU8 = this.binderConfig;
        C1248470iU6 c1248470iU6 = this.crpConfig;
        C787690UoO c787690UoO = this.customAnchor;
        boolean z4 = this.enabled;
        String str = this.engineType;
        Set<String> set = this.errorWarningTypes;
        List<C1246810iRQ> list2 = this.frequencyConfigs;
        List<String> list3 = this.interestedAppOps;
        List<RuleInfo> list4 = this.ruleInfoList;
        C1247730iSu c1247730iSuMakeSampleRate = makeSampleRate();
        List<String> list5 = this.testEnvChannels;
        boolean z5 = this.useBizUserRegionSwitch;
        String str2 = this.version;
        boolean z6 = this.permissionCheck;
        C01JK c01jk = this.cacheConfig;
        C1248430iU2 c1248430iU2 = this.networkConfig;
        return new C1248410iU0(str2, z4, z, z6, this.permissionCheckReport, j, i, z2, j2, list, list5, list4, list2, list3, c1247730iSuMakeSampleRate, j3, c1247850iT6, c1248490iU8, listListOf, CollectionsKt__CollectionsKt.emptyList(), c1248470iU6, z3, c787690UoO, z5, str, set, c01jk, this.enableParameterChecker, new LinkedHashSet(), c1248430iU2);
    }
}
