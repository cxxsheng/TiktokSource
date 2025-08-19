package com.ss.android.ugc.aweme.c2page.common.c2_image.store;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class C2LocalImgInfo {

    @SerializedName("cost")
    public Long cost;

    @SerializedName("from_net")
    public String error;

    @SerializedName("from_net")
    public Integer fromNet;

    @SerializedName("size")
    public Double size;

    @SerializedName("status")
    public Integer status;

    public final C2LocalImgInfo copy(Integer num, Long l, Double d, Integer num2, String str) {
        return new C2LocalImgInfo(num, l, d, num2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2LocalImgInfo)) {
            return false;
        }
        C2LocalImgInfo c2LocalImgInfo = (C2LocalImgInfo) obj;
        return Intrinsics.areEqual(this.status, c2LocalImgInfo.status) && Intrinsics.areEqual(this.cost, c2LocalImgInfo.cost) && Intrinsics.areEqual((Object) this.size, (Object) c2LocalImgInfo.size) && Intrinsics.areEqual(this.fromNet, c2LocalImgInfo.fromNet) && Intrinsics.areEqual(this.error, c2LocalImgInfo.error);
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.cost;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Double d = this.size;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num2 = this.fromNet;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.error;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final Long getCost() {
        return this.cost;
    }

    public final String getError() {
        return this.error;
    }

    public final Integer getFromNet() {
        return this.fromNet;
    }

    public final Double getSize() {
        return this.size;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public C2LocalImgInfo() {
        this(-1, 0L, Double.valueOf(0.0d), 0, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2LocalImgInfo(status=");
        sb.append(this.status);
        sb.append(", cost=");
        sb.append(this.cost);
        sb.append("ms, size=");
        sb.append(this.size);
        sb.append("KB, fromNet=");
        sb.append(this.fromNet);
        sb.append("), error=");
        sb.append(this.error);
        return StringBuilderCache.release(sb);
    }

    public final void setCost(Long l) {
        this.cost = l;
    }

    public final void setError(String str) {
        this.error = str;
    }

    public final void setFromNet(Integer num) {
        this.fromNet = num;
    }

    public final void setSize(Double d) {
        this.size = d;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public C2LocalImgInfo(Integer num, Long l, Double d, Integer num2, String str) {
        this.status = num;
        this.cost = l;
        this.size = d;
        this.fromNet = num2;
        this.error = str;
    }
}
