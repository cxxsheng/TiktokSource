package com.ss.android.ugc.aweme.feed.model.reward;

import X.C445510HSg;
import X.InterfaceC891803Tt;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DrawData implements Serializable, InterfaceC891803Tt, Parcelable {
    public static final Parcelable.Creator<DrawData> CREATOR = new C445510HSg(DrawData.class);

    @SerializedName("effective_time")
    public final EffectiveTime effectiveTime;

    public final DrawData copy(EffectiveTime effectiveTime) {
        return new DrawData(effectiveTime);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawData) && Intrinsics.areEqual(this.effectiveTime, ((DrawData) obj).effectiveTime);
    }

    public int hashCode() {
        EffectiveTime effectiveTime = this.effectiveTime;
        if (effectiveTime == null) {
            return 0;
        }
        return effectiveTime.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawData(effectiveTime=");
        sb.append(this.effectiveTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.effectiveTime, i);
    }

    public final EffectiveTime getEffectiveTime() {
        return this.effectiveTime;
    }

    public DrawData() {
        this((EffectiveTime) null);
    }

    public DrawData(EffectiveTime effectiveTime) {
        this.effectiveTime = effectiveTime;
    }

    public DrawData(Parcel parcel) {
        this((EffectiveTime) null);
        this.effectiveTime = (EffectiveTime) parcel.readParcelable(EffectiveTime.class.getClassLoader());
    }
}
