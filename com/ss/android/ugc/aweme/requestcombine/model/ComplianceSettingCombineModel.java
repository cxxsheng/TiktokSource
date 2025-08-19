package com.ss.android.ugc.aweme.requestcombine.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ComplianceSettingCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public ComplianceSetting complianceSetting;

    public final ComplianceSettingCombineModel copy(ComplianceSetting complianceSetting) {
        return new ComplianceSettingCombineModel(complianceSetting);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ComplianceSettingCombineModel) && Intrinsics.areEqual(this.complianceSetting, ((ComplianceSettingCombineModel) obj).complianceSetting);
    }

    public int hashCode() {
        ComplianceSetting complianceSetting = this.complianceSetting;
        if (complianceSetting == null) {
            return 0;
        }
        return complianceSetting.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComplianceSettingCombineModel(complianceSetting=");
        sb.append(this.complianceSetting);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ComplianceSetting getComplianceSetting() {
        return this.complianceSetting;
    }

    public ComplianceSettingCombineModel() {
        this(null);
    }

    public final void setComplianceSetting(ComplianceSetting complianceSetting) {
        this.complianceSetting = complianceSetting;
    }

    public ComplianceSettingCombineModel(ComplianceSetting complianceSetting) {
        this.complianceSetting = complianceSetting;
    }
}
