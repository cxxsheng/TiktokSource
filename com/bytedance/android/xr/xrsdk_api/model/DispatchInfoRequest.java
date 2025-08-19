package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DispatchInfoRequest implements Serializable {

    @SerializedName("business_id")
    public Integer businessId;

    @SerializedName("dispatch_data")
    public String dispatchData;

    @SerializedName("dispatch_type")
    public Integer dispatchType;

    @SerializedName("room_id")
    public Long roomId;

    @SerializedName("uid_list")
    public List<Long> uidList;

    public final DispatchInfoRequest copy(Long l, List<Long> list, Integer num, Integer num2, String str) {
        return new DispatchInfoRequest(l, list, num, num2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DispatchInfoRequest)) {
            return false;
        }
        DispatchInfoRequest dispatchInfoRequest = (DispatchInfoRequest) obj;
        return Intrinsics.areEqual(this.roomId, dispatchInfoRequest.roomId) && Intrinsics.areEqual(this.uidList, dispatchInfoRequest.uidList) && Intrinsics.areEqual(this.businessId, dispatchInfoRequest.businessId) && Intrinsics.areEqual(this.dispatchType, dispatchInfoRequest.dispatchType) && Intrinsics.areEqual(this.dispatchData, dispatchInfoRequest.dispatchData);
    }

    public int hashCode() {
        Long l = this.roomId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List<Long> list = this.uidList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.businessId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.dispatchType;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.dispatchData;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DispatchInfoRequest(roomId=");
        sb.append(this.roomId);
        sb.append(", uidList=");
        sb.append(this.uidList);
        sb.append(", businessId=");
        sb.append(this.businessId);
        sb.append(", dispatchType=");
        sb.append(this.dispatchType);
        sb.append(", dispatchData=");
        sb.append(this.dispatchData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBusinessId() {
        return this.businessId;
    }

    public final String getDispatchData() {
        return this.dispatchData;
    }

    public final Integer getDispatchType() {
        return this.dispatchType;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public final List<Long> getUidList() {
        return this.uidList;
    }

    public DispatchInfoRequest() {
        this(0L, new ArrayList(), 0, 0, "");
    }

    public final void setBusinessId(Integer num) {
        this.businessId = num;
    }

    public final void setDispatchData(String str) {
        this.dispatchData = str;
    }

    public final void setDispatchType(Integer num) {
        this.dispatchType = num;
    }

    public final void setRoomId(Long l) {
        this.roomId = l;
    }

    public final void setUidList(List<Long> list) {
        this.uidList = list;
    }

    public DispatchInfoRequest(Long l, List<Long> list, Integer num, Integer num2, String str) {
        this.roomId = l;
        this.uidList = list;
        this.businessId = num;
        this.dispatchType = num2;
        this.dispatchData = str;
    }
}
