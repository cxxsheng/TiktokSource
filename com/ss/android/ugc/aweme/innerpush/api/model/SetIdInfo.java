package com.ss.android.ugc.aweme.innerpush.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SetIdInfo implements Serializable {

    @SerializedName("group_list")
    public List<String> groupList;

    @SerializedName("set_id")
    public String name;

    @SerializedName("strategy_type")
    public Integer strategyType;

    @SerializedName("template_id_list")
    public List<String> templateIdList;

    @SerializedName("type_list")
    public List<String> typeList;

    public final SetIdInfo copy(String str, List<String> list, List<String> list2, List<String> list3, Integer num) {
        return new SetIdInfo(str, list, list2, list3, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SetIdInfo)) {
            return false;
        }
        SetIdInfo setIdInfo = (SetIdInfo) obj;
        return Intrinsics.areEqual(this.name, setIdInfo.name) && Intrinsics.areEqual(this.groupList, setIdInfo.groupList) && Intrinsics.areEqual(this.typeList, setIdInfo.typeList) && Intrinsics.areEqual(this.templateIdList, setIdInfo.templateIdList) && Intrinsics.areEqual(this.strategyType, setIdInfo.strategyType);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.groupList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.typeList;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.templateIdList;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num = this.strategyType;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SetIdInfo(name=");
        sb.append(this.name);
        sb.append(", groupList=");
        sb.append(this.groupList);
        sb.append(", typeList=");
        sb.append(this.typeList);
        sb.append(", templateIdList=");
        sb.append(this.templateIdList);
        sb.append(", strategyType=");
        sb.append(this.strategyType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getGroupList() {
        return this.groupList;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getStrategyType() {
        return this.strategyType;
    }

    public final List<String> getTemplateIdList() {
        return this.templateIdList;
    }

    public final List<String> getTypeList() {
        return this.typeList;
    }

    public SetIdInfo() {
        this(null, null, null, null, 0);
    }

    public final void setGroupList(List<String> list) {
        this.groupList = list;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setStrategyType(Integer num) {
        this.strategyType = num;
    }

    public final void setTemplateIdList(List<String> list) {
        this.templateIdList = list;
    }

    public final void setTypeList(List<String> list) {
        this.typeList = list;
    }

    public SetIdInfo(String str, List<String> list, List<String> list2, List<String> list3, Integer num) {
        this.name = str;
        this.groupList = list;
        this.typeList = list2;
        this.templateIdList = list3;
        this.strategyType = num;
    }
}
