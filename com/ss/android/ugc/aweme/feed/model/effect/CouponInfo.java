package com.ss.android.ugc.aweme.feed.model.effect;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CouponInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<CouponInfo> CREATOR = new C445510HSg(CouponInfo.class);

    @SerializedName("activity_id")
    public final String activityId;

    @SerializedName("award_id")
    public final String awardId;

    @SerializedName("scene_id")
    public final String sceneId;

    public final CouponInfo copy(String str, String str2, String str3) {
        return new CouponInfo(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponInfo)) {
            return false;
        }
        CouponInfo couponInfo = (CouponInfo) obj;
        return Intrinsics.areEqual(this.awardId, couponInfo.awardId) && Intrinsics.areEqual(this.activityId, couponInfo.activityId) && Intrinsics.areEqual(this.sceneId, couponInfo.sceneId);
    }

    public int hashCode() {
        String str = this.awardId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.activityId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sceneId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponInfo(awardId=");
        sb.append(this.awardId);
        sb.append(", activityId=");
        sb.append(this.activityId);
        sb.append(", sceneId=");
        sb.append(this.sceneId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.awardId);
        parcel.writeString(this.activityId);
        parcel.writeString(this.sceneId);
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getAwardId() {
        return this.awardId;
    }

    public final String getSceneId() {
        return this.sceneId;
    }

    public CouponInfo() {
        this(null, null, null);
    }

    public CouponInfo(Parcel parcel) {
        this(null, null, null);
        this.awardId = parcel.readString();
        this.activityId = parcel.readString();
        this.sceneId = parcel.readString();
    }

    public CouponInfo(String str, String str2, String str3) {
        this.awardId = str;
        this.activityId = str2;
        this.sceneId = str3;
    }
}
