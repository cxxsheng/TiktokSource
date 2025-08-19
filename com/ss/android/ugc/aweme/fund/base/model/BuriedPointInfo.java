package com.ss.android.ugc.aweme.fund.base.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuriedPointInfo implements Serializable {

    @SerializedName("business_team")
    public String business_team;

    @SerializedName("deliver_scene")
    public String deliver_scene;

    @SerializedName("material_no")
    public String material_no;

    @SerializedName("place_no")
    public String place_no;

    @SerializedName("plan_no")
    public String plan_no;

    @SerializedName("resource_no")
    public String resource_no;

    @SerializedName("task_id")
    public String task_id;

    public final BuriedPointInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new BuriedPointInfo(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BuriedPointInfo)) {
            return false;
        }
        BuriedPointInfo buriedPointInfo = (BuriedPointInfo) obj;
        return Intrinsics.areEqual(this.business_team, buriedPointInfo.business_team) && Intrinsics.areEqual(this.deliver_scene, buriedPointInfo.deliver_scene) && Intrinsics.areEqual(this.material_no, buriedPointInfo.material_no) && Intrinsics.areEqual(this.place_no, buriedPointInfo.place_no) && Intrinsics.areEqual(this.plan_no, buriedPointInfo.plan_no) && Intrinsics.areEqual(this.resource_no, buriedPointInfo.resource_no) && Intrinsics.areEqual(this.task_id, buriedPointInfo.task_id);
    }

    public int hashCode() {
        String str = this.business_team;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deliver_scene;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.material_no;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.place_no;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.plan_no;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.resource_no;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.task_id;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String getBusiness_team() {
        return this.business_team;
    }

    public final String getDeliver_scene() {
        return this.deliver_scene;
    }

    public final String getMaterial_no() {
        return this.material_no;
    }

    public final String getPlace_no() {
        return this.place_no;
    }

    public final String getPlan_no() {
        return this.plan_no;
    }

    public final String getResource_no() {
        return this.resource_no;
    }

    public final String getTask_id() {
        return this.task_id;
    }

    public BuriedPointInfo() {
        this(null, null, null, null, null, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuriedPointInfo(business_team=");
        sb.append(this.business_team);
        sb.append(", deliver_scene=");
        sb.append(this.deliver_scene);
        sb.append(", material_no=");
        sb.append(this.material_no);
        sb.append(", place_no=");
        sb.append(this.place_no);
        sb.append(", plan_no=");
        sb.append(this.plan_no);
        sb.append(", resource_no=");
        sb.append(this.resource_no);
        sb.append(", task_id=");
        sb.append(this.task_id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setBusiness_team(String str) {
        this.business_team = str;
    }

    public final void setDeliver_scene(String str) {
        this.deliver_scene = str;
    }

    public final void setMaterial_no(String str) {
        this.material_no = str;
    }

    public final void setPlace_no(String str) {
        this.place_no = str;
    }

    public final void setPlan_no(String str) {
        this.plan_no = str;
    }

    public final void setResource_no(String str) {
        this.resource_no = str;
    }

    public final void setTask_id(String str) {
        this.task_id = str;
    }

    public BuriedPointInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.business_team = str;
        this.deliver_scene = str2;
        this.material_no = str3;
        this.place_no = str4;
        this.plan_no = str5;
        this.resource_no = str6;
        this.task_id = str7;
    }
}
