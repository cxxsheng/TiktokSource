package com.ss.android.ugc.aweme.ml.impl.super_resolution;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes36.dex */
public final class SmartSuperResolutionConfig extends SmartSceneConfig {

    @SerializedName("adjust_by_duration")
    public int adjustByDuration;

    @SerializedName("adjust_by_env_bright")
    public int adjustByEnvBright;

    @SerializedName("adjust_by_har")
    public int adjustByHar;

    @SerializedName("adjust_by_video_tag")
    public int adjustByVideoTag;

    @SerializedName("adjust_by_vv_gap")
    public int adjustByVvGap;

    @SerializedName("adjust_threshold")
    public float adjustThreshold;

    @SerializedName("env_bright_threshold")
    public int envBrightThreshold;

    @SerializedName("fix_last_result")
    public boolean fixLastResult;

    @SerializedName("har_no_sr")
    public List<String> harNoSr;

    @SerializedName("is_native_rule")
    public boolean isNativeRule;

    @SerializedName("long_video_duration")
    public long longVideoDuration;

    @SerializedName("not_suitable_sr_tags")
    public List<Long> notSuitableSrTags;

    @SerializedName("same_predict_gap_time")
    public long samePredictGapTime;

    @SerializedName("sandwich_no_sr")
    public boolean sandwichNoSr;

    @SerializedName("sr_ad")
    public boolean srAd;

    @SerializedName("sr_ad_fix")
    public boolean srAdFix;

    @SerializedName("sr_ad_no_limit")
    public boolean srAdNoLimit;

    @SerializedName("sr_battery_pct")
    public int srBatteryPct;

    @SerializedName("sr_battery_pct_charging")
    public int srBatteryPctCharging;

    @SerializedName("sr_battery_temp")
    public int srBatteryTemp;

    @SerializedName("sr_battery_temp_charging")
    public int srBatteryTempCharging;

    @SerializedName("sr_by_top_tags")
    public boolean srByTopTags;

    @SerializedName("sr_cold_n")
    public int srColdN;

    @SerializedName("sr_cpu_proc_rate")
    public float srCpuProcRate;

    @SerializedName("sr_cpu_proc_rate_charging")
    public float srCpuProcRateCharging;

    @SerializedName("sr_default")
    public float srDefault;

    @SerializedName("sr_ecom")
    public boolean srEcom;

    @SerializedName("sr_ecom_v2")
    public boolean srEcomV2;

    @SerializedName("sr_ecom_v2_fix")
    public boolean srEcomV2Fix;

    @SerializedName("sr_follow")
    public boolean srFollow;

    @SerializedName("sr_front_n")
    public int srFrontN;

    @SerializedName("sr_life")
    public boolean srLife;

    @SerializedName("sr_life_v2")
    public boolean srLifeV2;

    @SerializedName("sr_life_v2_fix")
    public boolean srLifeV2Fix;

    @SerializedName("sr_not_sandwich")
    public boolean srNotSandwich;

    @SerializedName("sr_potential")
    public float srPotential;

    @SerializedName("sr_pythia_instant")
    public float srPythiaInstant;

    @SerializedName("sr_pythia_instant_charging")
    public float srPythiaInstantCharging;

    @SerializedName("sr_pythia_opt")
    public boolean srPythiaOpt;

    @SerializedName("sr_rec_thd")
    public float srRecThd;

    @SerializedName("sr_tags")
    public List<Long> srTags;

    @SerializedName("sr_vv_gap")
    public int srVvGap;

    @SerializedName("tags_need_sr")
    public List<Long> tagsNeedSr;

    public final int getAdjustByDuration() {
        return this.adjustByDuration;
    }

    public final int getAdjustByEnvBright() {
        return this.adjustByEnvBright;
    }

    public final int getAdjustByHar() {
        return this.adjustByHar;
    }

    public final int getAdjustByVideoTag() {
        return this.adjustByVideoTag;
    }

    public final int getAdjustByVvGap() {
        return this.adjustByVvGap;
    }

    public final float getAdjustThreshold() {
        return this.adjustThreshold;
    }

    public final int getEnvBrightThreshold() {
        return this.envBrightThreshold;
    }

    public final boolean getFixLastResult() {
        return this.fixLastResult;
    }

    public final List<String> getHarNoSr() {
        return this.harNoSr;
    }

    public final long getLongVideoDuration() {
        return this.longVideoDuration;
    }

    public final List<Long> getNotSuitableSrTags() {
        return this.notSuitableSrTags;
    }

    public final long getSamePredictGapTime() {
        return this.samePredictGapTime;
    }

    public final boolean getSandwichNoSr() {
        return this.sandwichNoSr;
    }

    public final boolean getSrAd() {
        return this.srAd;
    }

    public final boolean getSrAdFix() {
        return this.srAdFix;
    }

    public final boolean getSrAdNoLimit() {
        return this.srAdNoLimit;
    }

    public final int getSrBatteryPct() {
        return this.srBatteryPct;
    }

    public final int getSrBatteryPctCharging() {
        return this.srBatteryPctCharging;
    }

    public final int getSrBatteryTemp() {
        return this.srBatteryTemp;
    }

    public final int getSrBatteryTempCharging() {
        return this.srBatteryTempCharging;
    }

    public final boolean getSrByTopTags() {
        return this.srByTopTags;
    }

    public final int getSrColdN() {
        return this.srColdN;
    }

    public final float getSrCpuProcRate() {
        return this.srCpuProcRate;
    }

    public final float getSrCpuProcRateCharging() {
        return this.srCpuProcRateCharging;
    }

    public final float getSrDefault() {
        return this.srDefault;
    }

    public final boolean getSrEcom() {
        return this.srEcom;
    }

    public final boolean getSrEcomV2() {
        return this.srEcomV2;
    }

    public final boolean getSrEcomV2Fix() {
        return this.srEcomV2Fix;
    }

    public final boolean getSrFollow() {
        return this.srFollow;
    }

    public final int getSrFrontN() {
        return this.srFrontN;
    }

    public final boolean getSrLife() {
        return this.srLife;
    }

    public final boolean getSrLifeV2() {
        return this.srLifeV2;
    }

    public final boolean getSrLifeV2Fix() {
        return this.srLifeV2Fix;
    }

    public final boolean getSrNotSandwich() {
        return this.srNotSandwich;
    }

    public final float getSrPotential() {
        return this.srPotential;
    }

    public final float getSrPythiaInstant() {
        return this.srPythiaInstant;
    }

    public final float getSrPythiaInstantCharging() {
        return this.srPythiaInstantCharging;
    }

    public final boolean getSrPythiaOpt() {
        return this.srPythiaOpt;
    }

    public final float getSrRecThd() {
        return this.srRecThd;
    }

    public final List<Long> getSrTags() {
        return this.srTags;
    }

    public final int getSrVvGap() {
        return this.srVvGap;
    }

    public final List<Long> getTagsNeedSr() {
        return this.tagsNeedSr;
    }

    public final boolean isNativeRule() {
        return this.isNativeRule;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartSuperResolutionConfig() {
        setScene("smart_super_resolution_predict");
        this.outType = "regression";
        this.nextRealCnt = 1;
        this.samePredictGapTime = 500L;
        this.srDefault = 1.0f;
        this.srRecThd = -1.0f;
        this.srBatteryTemp = 100;
        this.srCpuProcRate = 1.0f;
        this.srBatteryTempCharging = 100;
        this.srCpuProcRateCharging = 1.0f;
        this.longVideoDuration = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.harNoSr = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{ProfileManager.VERSION, "2"});
        this.tagsNeedSr = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{2028001L, 2028003L, 2029004L});
        this.srVvGap = 1;
        this.adjustThreshold = 0.1f;
    }

    public final void setAdjustByDuration(int i) {
        this.adjustByDuration = i;
    }

    public final void setAdjustByEnvBright(int i) {
        this.adjustByEnvBright = i;
    }

    public final void setAdjustByHar(int i) {
        this.adjustByHar = i;
    }

    public final void setAdjustByVideoTag(int i) {
        this.adjustByVideoTag = i;
    }

    public final void setAdjustByVvGap(int i) {
        this.adjustByVvGap = i;
    }

    public final void setAdjustThreshold(float f) {
        this.adjustThreshold = f;
    }

    public final void setEnvBrightThreshold(int i) {
        this.envBrightThreshold = i;
    }

    public final void setFixLastResult(boolean z) {
        this.fixLastResult = z;
    }

    public final void setHarNoSr(List<String> list) {
        this.harNoSr = list;
    }

    public final void setLongVideoDuration(long j) {
        this.longVideoDuration = j;
    }

    public final void setNativeRule(boolean z) {
        this.isNativeRule = z;
    }

    public final void setNotSuitableSrTags(List<Long> list) {
        this.notSuitableSrTags = list;
    }

    public final void setSamePredictGapTime(long j) {
        this.samePredictGapTime = j;
    }

    public final void setSandwichNoSr(boolean z) {
        this.sandwichNoSr = z;
    }

    public final void setSrAd(boolean z) {
        this.srAd = z;
    }

    public final void setSrAdFix(boolean z) {
        this.srAdFix = z;
    }

    public final void setSrAdNoLimit(boolean z) {
        this.srAdNoLimit = z;
    }

    public final void setSrBatteryPct(int i) {
        this.srBatteryPct = i;
    }

    public final void setSrBatteryPctCharging(int i) {
        this.srBatteryPctCharging = i;
    }

    public final void setSrBatteryTemp(int i) {
        this.srBatteryTemp = i;
    }

    public final void setSrBatteryTempCharging(int i) {
        this.srBatteryTempCharging = i;
    }

    public final void setSrByTopTags(boolean z) {
        this.srByTopTags = z;
    }

    public final void setSrColdN(int i) {
        this.srColdN = i;
    }

    public final void setSrCpuProcRate(float f) {
        this.srCpuProcRate = f;
    }

    public final void setSrCpuProcRateCharging(float f) {
        this.srCpuProcRateCharging = f;
    }

    public final void setSrDefault(float f) {
        this.srDefault = f;
    }

    public final void setSrEcom(boolean z) {
        this.srEcom = z;
    }

    public final void setSrEcomV2(boolean z) {
        this.srEcomV2 = z;
    }

    public final void setSrEcomV2Fix(boolean z) {
        this.srEcomV2Fix = z;
    }

    public final void setSrFollow(boolean z) {
        this.srFollow = z;
    }

    public final void setSrFrontN(int i) {
        this.srFrontN = i;
    }

    public final void setSrLife(boolean z) {
        this.srLife = z;
    }

    public final void setSrLifeV2(boolean z) {
        this.srLifeV2 = z;
    }

    public final void setSrLifeV2Fix(boolean z) {
        this.srLifeV2Fix = z;
    }

    public final void setSrNotSandwich(boolean z) {
        this.srNotSandwich = z;
    }

    public final void setSrPotential(float f) {
        this.srPotential = f;
    }

    public final void setSrPythiaInstant(float f) {
        this.srPythiaInstant = f;
    }

    public final void setSrPythiaInstantCharging(float f) {
        this.srPythiaInstantCharging = f;
    }

    public final void setSrPythiaOpt(boolean z) {
        this.srPythiaOpt = z;
    }

    public final void setSrRecThd(float f) {
        this.srRecThd = f;
    }

    public final void setSrTags(List<Long> list) {
        this.srTags = list;
    }

    public final void setSrVvGap(int i) {
        this.srVvGap = i;
    }

    public final void setTagsNeedSr(List<Long> list) {
        this.tagsNeedSr = list;
    }
}
