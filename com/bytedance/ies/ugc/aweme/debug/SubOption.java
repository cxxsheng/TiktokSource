package com.bytedance.ies.ugc.aweme.debug;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SubOption {

    @SerializedName("name")
    public final String name;

    @SerializedName("sub_multi_select")
    public final boolean subMultiSelect;

    @SerializedName("sub_must_select")
    public final boolean subMustSelect;

    @SerializedName("sub_options")
    public final List<String> subOptions;

    @SerializedName("sub_title")
    public final String subTitle;

    public final SubOption copy(String str, String str2, List<String> list, boolean z, boolean z2) {
        return new SubOption(str, str2, list, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubOption)) {
            return false;
        }
        SubOption subOption = (SubOption) obj;
        return Intrinsics.areEqual(this.name, subOption.name) && Intrinsics.areEqual(this.subTitle, subOption.subTitle) && Intrinsics.areEqual(this.subOptions, subOption.subOptions) && this.subMustSelect == subOption.subMustSelect && this.subMultiSelect == subOption.subMultiSelect;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.subOptions;
        return ((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + (this.subMustSelect ? 1231 : 1237)) * 31) + (this.subMultiSelect ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubOption(name=");
        sb.append(this.name);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", subOptions=");
        sb.append(this.subOptions);
        sb.append(", subMustSelect=");
        sb.append(this.subMustSelect);
        sb.append(", subMultiSelect=");
        sb.append(this.subMultiSelect);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getSubMultiSelect() {
        return this.subMultiSelect;
    }

    public final boolean getSubMustSelect() {
        return this.subMustSelect;
    }

    public final List<String> getSubOptions() {
        return this.subOptions;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public SubOption() {
        this(null, null, CollectionsKt__CollectionsKt.emptyList(), false, false);
    }

    public SubOption(String str, String str2, List<String> list, boolean z, boolean z2) {
        this.name = str;
        this.subTitle = str2;
        this.subOptions = list;
        this.subMustSelect = z;
        this.subMultiSelect = z2;
    }
}
