package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class EnterpriseLimiter implements Serializable, Parcelable {
    public static final Parcelable.Creator<EnterpriseLimiter> CREATOR = new C445510HSg(EnterpriseLimiter.class);

    @SerializedName("biz")
    public final int biz;

    @SerializedName("conditions")
    public final EnterpriseLimiterCondition[] conditions;

    @SerializedName("limiter_id")
    public final int limiterId;

    @SerializedName("rely_id")
    public final List<Integer> relyId;

    public final EnterpriseLimiter copy(int i, int i2, List<Integer> list, EnterpriseLimiterCondition[] enterpriseLimiterConditionArr) {
        return new EnterpriseLimiter(i, i2, list, enterpriseLimiterConditionArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterpriseLimiter)) {
            return false;
        }
        EnterpriseLimiter enterpriseLimiter = (EnterpriseLimiter) obj;
        return this.limiterId == enterpriseLimiter.limiterId && this.biz == enterpriseLimiter.biz && Intrinsics.areEqual(this.relyId, enterpriseLimiter.relyId) && Intrinsics.areEqual(this.conditions, enterpriseLimiter.conditions);
    }

    public int hashCode() {
        int i = ((this.limiterId * 31) + this.biz) * 31;
        List<Integer> list = this.relyId;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        EnterpriseLimiterCondition[] enterpriseLimiterConditionArr = this.conditions;
        return iHashCode + (enterpriseLimiterConditionArr != null ? Arrays.hashCode(enterpriseLimiterConditionArr) : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseLimiter(limiterId=");
        sb.append(this.limiterId);
        sb.append(", biz=");
        sb.append(this.biz);
        sb.append(", relyId=");
        sb.append(this.relyId);
        sb.append(", conditions=");
        sb.append(Arrays.toString(this.conditions));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.limiterId);
        parcel.writeInt(this.biz);
        parcel.writeList(this.relyId);
        parcel.writeTypedArray(this.conditions, i);
    }

    public final int getBiz() {
        return this.biz;
    }

    public final EnterpriseLimiterCondition[] getConditions() {
        return this.conditions;
    }

    public final int getLimiterId() {
        return this.limiterId;
    }

    public final List<Integer> getRelyId() {
        return this.relyId;
    }

    public EnterpriseLimiter() {
        this(0, 0, null, null);
    }

    public EnterpriseLimiter(Parcel parcel) {
        this(0, 0, null, null);
        this.limiterId = parcel.readInt();
        this.biz = parcel.readInt();
        this.relyId = parcel.readArrayList(EnterpriseLimiter.class.getClassLoader());
        this.conditions = (EnterpriseLimiterCondition[]) parcel.createTypedArray(EnterpriseLimiterCondition.CREATOR);
    }

    public EnterpriseLimiter(int i, int i2, List<Integer> list, EnterpriseLimiterCondition[] enterpriseLimiterConditionArr) {
        this.limiterId = i;
        this.biz = i2;
        this.relyId = list;
        this.conditions = enterpriseLimiterConditionArr;
    }
}
