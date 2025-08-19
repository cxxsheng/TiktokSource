package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class Step implements Serializable, Parcelable {
    public static final Parcelable.Creator<Step> CREATOR = new C445510HSg(Step.class);

    @SerializedName("action")
    public final String action;

    @SerializedName("time")
    public final String time;

    public final Step copy(String str, String str2) {
        return new Step(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Step)) {
            return false;
        }
        Step step = (Step) obj;
        return Intrinsics.areEqual(this.time, step.time) && Intrinsics.areEqual(this.action, step.action);
    }

    public int hashCode() {
        String str = this.time;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.action;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Step(time=");
        sb.append(this.time);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.time);
        parcel.writeString(this.action);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getTime() {
        return this.time;
    }

    public Step() {
        this(null, null);
    }

    public Step(Parcel parcel) {
        this(null, null);
        this.time = parcel.readString();
        this.action = parcel.readString();
    }

    public Step(String str, String str2) {
        this.time = str;
        this.action = str2;
    }
}
