package com.ss.android.ugc.aweme.simkit.impl.bitrateselector;

import X.C13NO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes36.dex */
public final class Filter {

    @SerializedName("allow_gears")
    public final List<String> allowGears;

    @SerializedName("allow_group")
    public final List<FilterGroup> allowGroup;

    @SerializedName("filter_name")
    public final String filterName;

    @SerializedName("forbidden_gears")
    public final List<String> forbiddenGears;

    @SerializedName("forbidden_group")
    public final List<FilterGroup> forbiddenGroup;

    public final Filter copy(List<String> list, String str, List<String> list2, List<FilterGroup> list3, List<FilterGroup> list4) {
        return new Filter(list, str, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Filter)) {
            return false;
        }
        Filter filter = (Filter) obj;
        return Intrinsics.areEqual(this.forbiddenGears, filter.forbiddenGears) && Intrinsics.areEqual(this.filterName, filter.filterName) && Intrinsics.areEqual(this.allowGears, filter.allowGears) && Intrinsics.areEqual(this.forbiddenGroup, filter.forbiddenGroup) && Intrinsics.areEqual(this.allowGroup, filter.allowGroup);
    }

    public int hashCode() {
        List<String> list = this.forbiddenGears;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.filterName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.allowGears;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<FilterGroup> list3 = this.forbiddenGroup;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<FilterGroup> list4 = this.allowGroup;
        return iHashCode4 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Filter(forbiddenGears=");
        sb.append(this.forbiddenGears);
        sb.append(", filterName=");
        sb.append(this.filterName);
        sb.append(", allowGears=");
        sb.append(this.allowGears);
        sb.append(", forbiddenGroup=");
        sb.append(this.forbiddenGroup);
        sb.append(", allowGroup=");
        sb.append(this.allowGroup);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getAllowGears() {
        return this.allowGears;
    }

    public final List<FilterGroup> getAllowGroup() {
        return this.allowGroup;
    }

    public final String getFilterName() {
        return this.filterName;
    }

    public final List<String> getForbiddenGears() {
        return this.forbiddenGears;
    }

    public final List<FilterGroup> getForbiddenGroup() {
        return this.forbiddenGroup;
    }

    public final <T extends C13NO> List<T> filter(List<? extends T> bitrateList) {
        Intrinsics.checkNotNullParameter(bitrateList, "bitrateList");
        if (!PlayerSettingCenter.isEnableOddOptpt2().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("filter name : ");
            sb.append(this.filterName);
            sb.append(", start : ");
            sb.append(bitrateList.size());
            sb.append(" ================================ ");
            StringBuilderCache.release(sb);
        }
        List<T> mutableList = SequencesKt___SequencesKt.toMutableList(FilterKt.LIZ(SequencesKt___SequencesKt.filter(FilterKt.LIZ(SequencesKt___SequencesKt.filter(FilterKt.LIZ(SequencesKt___SequencesKt.filter(FilterKt.LIZ(SequencesKt___SequencesKt.filterNot(FilterKt.LIZ(CollectionsKt___CollectionsKt.asSequence(bitrateList), AFLambdaS398S0000000_40.get$arr$(118)), new ALambdaS924S0100000_40(this, 215)), AFLambdaS398S0000000_40.get$arr$(119)), new ALambdaS924S0100000_40(this, 216)), AFLambdaS398S0000000_40.get$arr$(120)), new ALambdaS924S0100000_40(this, 217)), AFLambdaS398S0000000_40.get$arr$(BuildConfig.VERSION_CODE)), new ALambdaS924S0100000_40(this, 218)), AFLambdaS398S0000000_40.get$arr$(117)));
        if (!PlayerSettingCenter.isEnableOddOptpt2().booleanValue()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("filter name : ");
            sb2.append(this.filterName);
            sb2.append(", end: ");
            sb2.append(mutableList.size());
            sb2.append(" ================================ ");
            StringBuilderCache.release(sb2);
        }
        return mutableList;
    }

    public Filter(List<String> list, String str, List<String> list2, List<FilterGroup> list3, List<FilterGroup> list4) {
        this.forbiddenGears = list;
        this.filterName = str;
        this.allowGears = list2;
        this.forbiddenGroup = list3;
        this.allowGroup = list4;
    }
}
