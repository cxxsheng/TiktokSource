package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EventRateEntry implements Parcelable {
    public static final Parcelable.Creator<EventRateEntry> CREATOR = new C445510HSg(EventRateEntry.class);

    @SerializedName("key")
    public final String a;

    @SerializedName("value")
    public final float b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventRateEntry)) {
            return false;
        }
        EventRateEntry eventRateEntry = (EventRateEntry) obj;
        return Intrinsics.areEqual(this.a, eventRateEntry.a) && Float.compare(this.b, eventRateEntry.b) == 0;
    }

    public final int hashCode() {
        String str = this.a;
        return ((str == null ? 0 : str.hashCode()) * 31) + Float.floatToIntBits(this.b);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventRateEntry(key=");
        sb.append(this.a);
        sb.append(", value=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeFloat(this.b);
    }

    public final float LIZ() {
        return this.b;
    }

    public final String getKey() {
        return this.a;
    }

    public EventRateEntry() {
        this("", 0.0f);
    }

    public EventRateEntry(Parcel parcel) {
        this("", 0.0f);
        this.a = parcel.readString();
        this.b = parcel.readFloat();
    }

    public EventRateEntry(String str, float f) {
        this.a = str;
        this.b = f;
    }
}
