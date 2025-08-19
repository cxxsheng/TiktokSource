package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VisitHistoryInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<VisitHistoryInfo> CREATOR = new C445510HSg(VisitHistoryInfo.class);

    @SerializedName("never_poi_anchor")
    public final Boolean neverPoiAnchor;

    public final VisitHistoryInfo copy(Boolean bool) {
        return new VisitHistoryInfo(bool);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VisitHistoryInfo) && Intrinsics.areEqual(this.neverPoiAnchor, ((VisitHistoryInfo) obj).neverPoiAnchor);
    }

    public int hashCode() {
        Boolean bool = this.neverPoiAnchor;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisitHistoryInfo(neverPoiAnchor=");
        sb.append(this.neverPoiAnchor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        if (this.neverPoiAnchor == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.neverPoiAnchor.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
    }

    public final Boolean getNeverPoiAnchor() {
        return this.neverPoiAnchor;
    }

    public VisitHistoryInfo() {
        this((Boolean) null);
    }

    public VisitHistoryInfo(Boolean bool) {
        this.neverPoiAnchor = bool;
    }

    public VisitHistoryInfo(Parcel parcel) {
        this((Boolean) null);
        if (parcel.readByte() == 0) {
            this.neverPoiAnchor = null;
        } else {
            this.neverPoiAnchor = Boolean.valueOf(parcel.readByte() != 0);
        }
    }
}
