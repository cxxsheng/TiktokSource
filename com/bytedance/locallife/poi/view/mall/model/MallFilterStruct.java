package com.bytedance.locallife.poi.view.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MallFilterStruct implements Serializable {

    @SerializedName("child_options")
    public final List<MallFilterStruct> childOptions;
    public boolean isSelected;

    @SerializedName("option_text")
    public final String optionText;

    @SerializedName("option_type")
    public final String optionType;

    @SerializedName("option_value")
    public final String optionValue;

    public final MallFilterStruct copy(String str, String str2, String str3, List<MallFilterStruct> list, boolean z) {
        return new MallFilterStruct(str, str2, str3, list, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallFilterStruct)) {
            return false;
        }
        MallFilterStruct mallFilterStruct = (MallFilterStruct) obj;
        return Intrinsics.areEqual(this.optionText, mallFilterStruct.optionText) && Intrinsics.areEqual(this.optionType, mallFilterStruct.optionType) && Intrinsics.areEqual(this.optionValue, mallFilterStruct.optionValue) && Intrinsics.areEqual(this.childOptions, mallFilterStruct.childOptions) && this.isSelected == mallFilterStruct.isSelected;
    }

    public int hashCode() {
        String str = this.optionText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.optionType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.optionValue;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<MallFilterStruct> list = this.childOptions;
        return ((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + (this.isSelected ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallFilterStruct(optionText=");
        sb.append(this.optionText);
        sb.append(", optionType=");
        sb.append(this.optionType);
        sb.append(", optionValue=");
        sb.append(this.optionValue);
        sb.append(", childOptions=");
        sb.append(this.childOptions);
        sb.append(", isSelected=");
        sb.append(this.isSelected);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<MallFilterStruct> getChildOptions() {
        return this.childOptions;
    }

    public final String getOptionText() {
        return this.optionText;
    }

    public final String getOptionType() {
        return this.optionType;
    }

    public final String getOptionValue() {
        return this.optionValue;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public MallFilterStruct() {
        this(null, null, null, null, false);
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public MallFilterStruct(String str, String str2, String str3, List<MallFilterStruct> list, boolean z) {
        this.optionText = str;
        this.optionType = str2;
        this.optionValue = str3;
        this.childOptions = list;
        this.isSelected = z;
    }
}
