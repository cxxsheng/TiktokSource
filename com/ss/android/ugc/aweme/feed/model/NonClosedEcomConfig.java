package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NonClosedEcomConfig implements Serializable {

    @SerializedName("customer_ids")
    public List<Long> customerIdList;

    @SerializedName("external_actions")
    public List<Integer> externalActionList;

    @SerializedName("open_url_identifications")
    public List<String> openUrlIdentificationList;

    /* renamed from: switch, reason: not valid java name */
    @SerializedName("switch")
    public Integer f37switch;

    public final NonClosedEcomConfig copy(List<Long> list, List<Integer> list2, List<String> list3, Integer num) {
        return new NonClosedEcomConfig(list, list2, list3, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NonClosedEcomConfig)) {
            return false;
        }
        NonClosedEcomConfig nonClosedEcomConfig = (NonClosedEcomConfig) obj;
        return Intrinsics.areEqual(this.customerIdList, nonClosedEcomConfig.customerIdList) && Intrinsics.areEqual(this.externalActionList, nonClosedEcomConfig.externalActionList) && Intrinsics.areEqual(this.openUrlIdentificationList, nonClosedEcomConfig.openUrlIdentificationList) && Intrinsics.areEqual(this.f37switch, nonClosedEcomConfig.f37switch);
    }

    public int hashCode() {
        List<Long> list = this.customerIdList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Integer> list2 = this.externalActionList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.openUrlIdentificationList;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num = this.f37switch;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NonClosedEcomConfig(customerIdList=");
        sb.append(this.customerIdList);
        sb.append(", externalActionList=");
        sb.append(this.externalActionList);
        sb.append(", openUrlIdentificationList=");
        sb.append(this.openUrlIdentificationList);
        sb.append(", switch=");
        sb.append(this.f37switch);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Long> getCustomerIdList() {
        return this.customerIdList;
    }

    public final List<Integer> getExternalActionList() {
        return this.externalActionList;
    }

    public final List<String> getOpenUrlIdentificationList() {
        return this.openUrlIdentificationList;
    }

    public final Integer getSwitch() {
        return this.f37switch;
    }

    public NonClosedEcomConfig() {
        this(null, null, null, 1);
    }

    public final void setCustomerIdList(List<Long> list) {
        this.customerIdList = list;
    }

    public final void setExternalActionList(List<Integer> list) {
        this.externalActionList = list;
    }

    public final void setOpenUrlIdentificationList(List<String> list) {
        this.openUrlIdentificationList = list;
    }

    public final void setSwitch(Integer num) {
        this.f37switch = num;
    }

    public NonClosedEcomConfig(List<Long> list, List<Integer> list2, List<String> list3, Integer num) {
        this.customerIdList = list;
        this.externalActionList = list2;
        this.openUrlIdentificationList = list3;
        this.f37switch = num;
    }
}
