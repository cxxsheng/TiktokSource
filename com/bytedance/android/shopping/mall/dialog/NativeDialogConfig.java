package com.bytedance.android.shopping.mall.dialog;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class NativeDialogConfig {

    @SerializedName("append_schema_params")
    public final String appendSchemaParams;

    @SerializedName("default_popup_config")
    public final String defaultPopupConfig;

    @SerializedName("default_task_config")
    public final String defaultTaskConfig;

    @SerializedName("disable_component")
    public final List<String> disableComponent;

    @SerializedName("disable_plan_id")
    public final List<Integer> disablePlanId;

    @SerializedName("enable_page_name")
    public final List<String> enablePageName;

    @SerializedName("need_adaptive_parent_type")
    public final Boolean needAdaptiveParentType;

    public final NativeDialogConfig copy(List<String> list, List<String> list2, List<Integer> list3, Boolean bool, String str, String str2, String str3) {
        return new NativeDialogConfig(list, list2, list3, bool, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NativeDialogConfig)) {
            return false;
        }
        NativeDialogConfig nativeDialogConfig = (NativeDialogConfig) obj;
        return Intrinsics.areEqual(this.enablePageName, nativeDialogConfig.enablePageName) && Intrinsics.areEqual(this.disableComponent, nativeDialogConfig.disableComponent) && Intrinsics.areEqual(this.disablePlanId, nativeDialogConfig.disablePlanId) && Intrinsics.areEqual(this.needAdaptiveParentType, nativeDialogConfig.needAdaptiveParentType) && Intrinsics.areEqual(this.defaultTaskConfig, nativeDialogConfig.defaultTaskConfig) && Intrinsics.areEqual(this.defaultPopupConfig, nativeDialogConfig.defaultPopupConfig) && Intrinsics.areEqual(this.appendSchemaParams, nativeDialogConfig.appendSchemaParams);
    }

    public int hashCode() {
        List<String> list = this.enablePageName;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.disableComponent;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.disablePlanId;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool = this.needAdaptiveParentType;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.defaultTaskConfig;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.defaultPopupConfig;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.appendSchemaParams;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeDialogConfig(enablePageName=");
        sb.append(this.enablePageName);
        sb.append(", disableComponent=");
        sb.append(this.disableComponent);
        sb.append(", disablePlanId=");
        sb.append(this.disablePlanId);
        sb.append(", needAdaptiveParentType=");
        sb.append(this.needAdaptiveParentType);
        sb.append(", defaultTaskConfig=");
        sb.append(this.defaultTaskConfig);
        sb.append(", defaultPopupConfig=");
        sb.append(this.defaultPopupConfig);
        sb.append(", appendSchemaParams=");
        sb.append(this.appendSchemaParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAppendSchemaParams() {
        return this.appendSchemaParams;
    }

    public final String getDefaultPopupConfig() {
        return this.defaultPopupConfig;
    }

    public final String getDefaultTaskConfig() {
        return this.defaultTaskConfig;
    }

    public final List<String> getDisableComponent() {
        return this.disableComponent;
    }

    public final List<Integer> getDisablePlanId() {
        return this.disablePlanId;
    }

    public final List<String> getEnablePageName() {
        return this.enablePageName;
    }

    public final Boolean getNeedAdaptiveParentType() {
        return this.needAdaptiveParentType;
    }

    public NativeDialogConfig() {
        this(null, null, null, null, null, null, null);
    }

    public NativeDialogConfig(List<String> list, List<String> list2, List<Integer> list3, Boolean bool, String str, String str2, String str3) {
        this.enablePageName = list;
        this.disableComponent = list2;
        this.disablePlanId = list3;
        this.needAdaptiveParentType = bool;
        this.defaultTaskConfig = str;
        this.defaultPopupConfig = str2;
        this.appendSchemaParams = str3;
    }
}
