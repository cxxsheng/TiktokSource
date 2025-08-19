package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LifeCommerceStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<LifeCommerceStruct> CREATOR = new C445510HSg(LifeCommerceStruct.class);

    @SerializedName("disable_life_follow_spu_card")
    public final Integer lifeFollowSpuCardState;

    public LifeCommerceStruct(Parcel parcel) {
        this.lifeFollowSpuCardState = parcel.readByte() == 0 ? null : Integer.valueOf(parcel.readInt());
    }

    public final LifeCommerceStruct copy(Integer num) {
        return new LifeCommerceStruct(num);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LifeCommerceStruct) && Intrinsics.areEqual(this.lifeFollowSpuCardState, ((LifeCommerceStruct) obj).lifeFollowSpuCardState);
    }

    public int hashCode() {
        Integer num = this.lifeFollowSpuCardState;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeCommerceStruct(lifeFollowSpuCardState=");
        sb.append(this.lifeFollowSpuCardState);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.lifeFollowSpuCardState == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.lifeFollowSpuCardState.intValue());
        }
    }

    public final Integer getLifeFollowSpuCardState() {
        return this.lifeFollowSpuCardState;
    }

    public LifeCommerceStruct(Integer num) {
        this.lifeFollowSpuCardState = num;
    }
}
