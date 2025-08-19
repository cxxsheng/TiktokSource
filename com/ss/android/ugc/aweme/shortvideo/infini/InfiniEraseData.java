package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIImageRecoveryData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniEraseData implements Serializable {

    @CCG(draftName = "sure_erase_panel", owner = "xiongcen")
    public boolean clickEraseSure;

    @CCG(draftName = "crop_origin_path", owner = "oujunli")
    public String cropOriginPath;

    @CCG(draftName = "erase_file_path", owner = "oujunli")
    public String eraseFilePath;

    @CCG(draftName = "is_ai_select_used", owner = "oujunli")
    public boolean isAiSelectUsed;

    @CCG(draftName = "is_erase_used", owner = "oujunli")
    public boolean isEraseUsed;

    @CCG(draftName = "is_manual_select_used", owner = "oujunli")
    public boolean isManualSelectUsed;

    @CCG(draftName = "is_mosaic_used", owner = "oujunli")
    public boolean isMosaicUsed;

    @CCG(draftName = "origin_file_path", owner = "oujunli")
    public String originFilePath;

    @CCG(draftName = "recovery_data", owner = "oujunli")
    public AIImageRecoveryData recoveryData;

    @Deprecated(message = "3240版本废弃，不删除是担心草稿恢复字段名复用但类型不一致出问题")
    public static /* synthetic */ void getClickEraseSure$annotations() {
    }

    public final InfiniEraseData copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, String str2, String str3, AIImageRecoveryData aIImageRecoveryData) {
        return new InfiniEraseData(z, z2, z3, z4, z5, str, str2, str3, aIImageRecoveryData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniEraseData)) {
            return false;
        }
        InfiniEraseData infiniEraseData = (InfiniEraseData) obj;
        return this.clickEraseSure == infiniEraseData.clickEraseSure && this.isEraseUsed == infiniEraseData.isEraseUsed && this.isManualSelectUsed == infiniEraseData.isManualSelectUsed && this.isAiSelectUsed == infiniEraseData.isAiSelectUsed && this.isMosaicUsed == infiniEraseData.isMosaicUsed && Intrinsics.areEqual(this.originFilePath, infiniEraseData.originFilePath) && Intrinsics.areEqual(this.eraseFilePath, infiniEraseData.eraseFilePath) && Intrinsics.areEqual(this.cropOriginPath, infiniEraseData.cropOriginPath) && Intrinsics.areEqual(this.recoveryData, infiniEraseData.recoveryData);
    }

    public int hashCode() {
        int i = (((((((((this.clickEraseSure ? 1231 : 1237) * 31) + (this.isEraseUsed ? 1231 : 1237)) * 31) + (this.isManualSelectUsed ? 1231 : 1237)) * 31) + (this.isAiSelectUsed ? 1231 : 1237)) * 31) + (this.isMosaicUsed ? 1231 : 1237)) * 31;
        String str = this.originFilePath;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eraseFilePath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cropOriginPath;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        AIImageRecoveryData aIImageRecoveryData = this.recoveryData;
        return iHashCode3 + (aIImageRecoveryData != null ? aIImageRecoveryData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniEraseData(clickEraseSure=");
        sb.append(this.clickEraseSure);
        sb.append(", isEraseUsed=");
        sb.append(this.isEraseUsed);
        sb.append(", isManualSelectUsed=");
        sb.append(this.isManualSelectUsed);
        sb.append(", isAiSelectUsed=");
        sb.append(this.isAiSelectUsed);
        sb.append(", isMosaicUsed=");
        sb.append(this.isMosaicUsed);
        sb.append(", originFilePath=");
        sb.append(this.originFilePath);
        sb.append(", eraseFilePath=");
        sb.append(this.eraseFilePath);
        sb.append(", cropOriginPath=");
        sb.append(this.cropOriginPath);
        sb.append(", recoveryData=");
        sb.append(this.recoveryData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getClickEraseSure() {
        return this.clickEraseSure;
    }

    public final String getCropOriginPath() {
        return this.cropOriginPath;
    }

    public final String getEraseFilePath() {
        return this.eraseFilePath;
    }

    public final String getOriginFilePath() {
        return this.originFilePath;
    }

    public final AIImageRecoveryData getRecoveryData() {
        return this.recoveryData;
    }

    public final boolean isAiSelectUsed() {
        return this.isAiSelectUsed;
    }

    public final boolean isEraseUsed() {
        return this.isEraseUsed;
    }

    public final boolean isManualSelectUsed() {
        return this.isManualSelectUsed;
    }

    public final boolean isMosaicUsed() {
        return this.isMosaicUsed;
    }

    public InfiniEraseData() {
        this(false, false, false, false, false, "", "", "", null);
    }

    public final void setAiSelectUsed(boolean z) {
        this.isAiSelectUsed = z;
    }

    public final void setClickEraseSure(boolean z) {
        this.clickEraseSure = z;
    }

    public final void setCropOriginPath(String str) {
        this.cropOriginPath = str;
    }

    public final void setEraseFilePath(String str) {
        this.eraseFilePath = str;
    }

    public final void setEraseUsed(boolean z) {
        this.isEraseUsed = z;
    }

    public final void setManualSelectUsed(boolean z) {
        this.isManualSelectUsed = z;
    }

    public final void setMosaicUsed(boolean z) {
        this.isMosaicUsed = z;
    }

    public final void setOriginFilePath(String str) {
        this.originFilePath = str;
    }

    public final void setRecoveryData(AIImageRecoveryData aIImageRecoveryData) {
        this.recoveryData = aIImageRecoveryData;
    }

    public final void updateUsedState(boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7 = false;
        if (!this.isManualSelectUsed && !z2) {
            z4 = false;
        } else {
            z4 = true;
        }
        this.isManualSelectUsed = z4;
        if (!this.isAiSelectUsed && !z) {
            z5 = false;
        } else {
            z5 = true;
        }
        this.isAiSelectUsed = z5;
        if (!this.isMosaicUsed && !z3) {
            z6 = false;
        } else {
            z6 = true;
        }
        this.isMosaicUsed = z6;
        if (this.isEraseUsed || z5 || z4 || z6) {
            z7 = true;
        }
        this.isEraseUsed = z7;
    }

    public InfiniEraseData(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, String str2, String str3, AIImageRecoveryData aIImageRecoveryData) {
        this.clickEraseSure = z;
        this.isEraseUsed = z2;
        this.isManualSelectUsed = z3;
        this.isAiSelectUsed = z4;
        this.isMosaicUsed = z5;
        this.originFilePath = str;
        this.eraseFilePath = str2;
        this.cropOriginPath = str3;
        this.recoveryData = aIImageRecoveryData;
    }
}
