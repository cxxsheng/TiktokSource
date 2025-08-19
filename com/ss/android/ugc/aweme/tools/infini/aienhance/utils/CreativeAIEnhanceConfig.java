package com.ss.android.ugc.aweme.tools.infini.aienhance.utils;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CreativeAIEnhanceConfig {

    @SerializedName("aip_download_binary")
    public final boolean aipDownloadBinary;

    @SerializedName("aip_upload_binary")
    public final boolean aipUploadBinary;

    @SerializedName("script_cdn_schema")
    public final String cdnSchema;

    @SerializedName("debug_info")
    public final boolean debugInfo;

    @SerializedName("edit_config")
    public final EnhanceBasicCommonConfig editConfig;

    @SerializedName("enhance_func_name")
    public final String enhanceFuncName;

    @SerializedName("feature_min_side")
    public final int featureMinSide;

    @SerializedName("force_backup_script")
    public final boolean forceBackupScript;

    @SerializedName("force_upload_tos_threshold")
    public final int forceUploadTosThreshold;

    @SerializedName("limit_aip_max_side")
    public final int limitAipMaxSide;

    @SerializedName("lut_fallback_tag")
    public final String lutFallbackTag;

    @SerializedName("note_edit_config")
    public final EnhanceBasicCommonConfig noteConfig;

    @SerializedName("req_timeout_in_s")
    public final int reqTimeoutInS;

    @SerializedName("total_switch")
    public final boolean totalEnabled;

    @SerializedName("use_c1500_alg")
    public final boolean useC1500Alg;

    public final CreativeAIEnhanceConfig copy(boolean z, EnhanceBasicCommonConfig editConfig, EnhanceBasicCommonConfig noteConfig, int i, int i2, String cdnSchema, int i3, boolean z2, boolean z3, boolean z4, boolean z5, int i4, String lutFallbackTag, String str, boolean z6) {
        Intrinsics.checkNotNullParameter(editConfig, "editConfig");
        Intrinsics.checkNotNullParameter(noteConfig, "noteConfig");
        Intrinsics.checkNotNullParameter(cdnSchema, "cdnSchema");
        Intrinsics.checkNotNullParameter(lutFallbackTag, "lutFallbackTag");
        return new CreativeAIEnhanceConfig(z, editConfig, noteConfig, i, i2, cdnSchema, i3, z2, z3, z4, z5, i4, lutFallbackTag, str, z6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreativeAIEnhanceConfig)) {
            return false;
        }
        CreativeAIEnhanceConfig creativeAIEnhanceConfig = (CreativeAIEnhanceConfig) obj;
        return this.totalEnabled == creativeAIEnhanceConfig.totalEnabled && Intrinsics.areEqual(this.editConfig, creativeAIEnhanceConfig.editConfig) && Intrinsics.areEqual(this.noteConfig, creativeAIEnhanceConfig.noteConfig) && this.featureMinSide == creativeAIEnhanceConfig.featureMinSide && this.limitAipMaxSide == creativeAIEnhanceConfig.limitAipMaxSide && Intrinsics.areEqual(this.cdnSchema, creativeAIEnhanceConfig.cdnSchema) && this.reqTimeoutInS == creativeAIEnhanceConfig.reqTimeoutInS && this.debugInfo == creativeAIEnhanceConfig.debugInfo && this.forceBackupScript == creativeAIEnhanceConfig.forceBackupScript && this.aipUploadBinary == creativeAIEnhanceConfig.aipUploadBinary && this.aipDownloadBinary == creativeAIEnhanceConfig.aipDownloadBinary && this.forceUploadTosThreshold == creativeAIEnhanceConfig.forceUploadTosThreshold && Intrinsics.areEqual(this.lutFallbackTag, creativeAIEnhanceConfig.lutFallbackTag) && Intrinsics.areEqual(this.enhanceFuncName, creativeAIEnhanceConfig.enhanceFuncName) && this.useC1500Alg == creativeAIEnhanceConfig.useC1500Alg;
    }

    public int hashCode() {
        int iHashCode = (((((((((((((((((((((((((this.totalEnabled ? 1231 : 1237) * 31) + this.editConfig.hashCode()) * 31) + this.noteConfig.hashCode()) * 31) + this.featureMinSide) * 31) + this.limitAipMaxSide) * 31) + this.cdnSchema.hashCode()) * 31) + this.reqTimeoutInS) * 31) + (this.debugInfo ? 1231 : 1237)) * 31) + (this.forceBackupScript ? 1231 : 1237)) * 31) + (this.aipUploadBinary ? 1231 : 1237)) * 31) + (this.aipDownloadBinary ? 1231 : 1237)) * 31) + this.forceUploadTosThreshold) * 31) + this.lutFallbackTag.hashCode()) * 31;
        String str = this.enhanceFuncName;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.useC1500Alg ? 1231 : 1237);
    }

    public String toString() {
        return "CreativeAIEnhanceConfig(totalEnabled=" + this.totalEnabled + ", editConfig=" + this.editConfig + ", noteConfig=" + this.noteConfig + ", featureMinSide=" + this.featureMinSide + ", limitAipMaxSide=" + this.limitAipMaxSide + ", cdnSchema=" + this.cdnSchema + ", reqTimeoutInS=" + this.reqTimeoutInS + ", debugInfo=" + this.debugInfo + ", forceBackupScript=" + this.forceBackupScript + ", aipUploadBinary=" + this.aipUploadBinary + ", aipDownloadBinary=" + this.aipDownloadBinary + ", forceUploadTosThreshold=" + this.forceUploadTosThreshold + ", lutFallbackTag=" + this.lutFallbackTag + ", enhanceFuncName=" + this.enhanceFuncName + ", useC1500Alg=" + this.useC1500Alg + ')';
    }

    public final boolean getAipDownloadBinary() {
        return this.aipDownloadBinary;
    }

    public final boolean getAipUploadBinary() {
        return this.aipUploadBinary;
    }

    public final String getCdnSchema() {
        return this.cdnSchema;
    }

    public final boolean getDebugInfo() {
        return this.debugInfo;
    }

    public final EnhanceBasicCommonConfig getEditConfig() {
        return this.editConfig;
    }

    public final String getEnhanceFuncName() {
        return this.enhanceFuncName;
    }

    public final int getFeatureMinSide() {
        return this.featureMinSide;
    }

    public final boolean getForceBackupScript() {
        return this.forceBackupScript;
    }

    public final int getForceUploadTosThreshold() {
        return this.forceUploadTosThreshold;
    }

    public final int getLimitAipMaxSide() {
        return this.limitAipMaxSide;
    }

    public final String getLutFallbackTag() {
        return this.lutFallbackTag;
    }

    public final EnhanceBasicCommonConfig getNoteConfig() {
        return this.noteConfig;
    }

    public final int getReqTimeoutInS() {
        return this.reqTimeoutInS;
    }

    public final boolean getTotalEnabled() {
        return this.totalEnabled;
    }

    public final boolean getUseC1500Alg() {
        return this.useC1500Alg;
    }

    public CreativeAIEnhanceConfig() {
        this(true, new EnhanceBasicCommonConfig(false, "quick_switch", 50), new EnhanceBasicCommonConfig(false, "quick_switch", 50), 360, 4096, "", 30, false, false, false, false, 2097152, "无合法标签", "画质提升", false);
    }

    public CreativeAIEnhanceConfig(boolean z, EnhanceBasicCommonConfig editConfig, EnhanceBasicCommonConfig noteConfig, int i, int i2, String cdnSchema, int i3, boolean z2, boolean z3, boolean z4, boolean z5, int i4, String lutFallbackTag, String str, boolean z6) {
        Intrinsics.checkNotNullParameter(editConfig, "editConfig");
        Intrinsics.checkNotNullParameter(noteConfig, "noteConfig");
        Intrinsics.checkNotNullParameter(cdnSchema, "cdnSchema");
        Intrinsics.checkNotNullParameter(lutFallbackTag, "lutFallbackTag");
        this.totalEnabled = z;
        this.editConfig = editConfig;
        this.noteConfig = noteConfig;
        this.featureMinSide = i;
        this.limitAipMaxSide = i2;
        this.cdnSchema = cdnSchema;
        this.reqTimeoutInS = i3;
        this.debugInfo = z2;
        this.forceBackupScript = z3;
        this.aipUploadBinary = z4;
        this.aipDownloadBinary = z5;
        this.forceUploadTosThreshold = i4;
        this.lutFallbackTag = lutFallbackTag;
        this.enhanceFuncName = str;
        this.useC1500Alg = z6;
    }
}
