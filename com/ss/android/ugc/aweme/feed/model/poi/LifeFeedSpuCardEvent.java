package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LifeFeedSpuCardEvent implements Serializable, Parcelable {
    public static final Parcelable.Creator<LifeFeedSpuCardEvent> CREATOR = new C445510HSg(LifeFeedSpuCardEvent.class);

    @SerializedName("req_id")
    public String reqId;

    @SerializedName("sort_id")
    public String sortId;

    public final LifeFeedSpuCardEvent copy(String str, String str2) {
        return new LifeFeedSpuCardEvent(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeFeedSpuCardEvent)) {
            return false;
        }
        LifeFeedSpuCardEvent lifeFeedSpuCardEvent = (LifeFeedSpuCardEvent) obj;
        return Intrinsics.areEqual(this.sortId, lifeFeedSpuCardEvent.sortId) && Intrinsics.areEqual(this.reqId, lifeFeedSpuCardEvent.reqId);
    }

    public int hashCode() {
        String str = this.sortId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.reqId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeFeedSpuCardEvent(sortId=");
        sb.append(this.sortId);
        sb.append(", reqId=");
        sb.append(this.reqId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.sortId);
        parcel.writeString(this.reqId);
    }

    public final String getReqId() {
        return this.reqId;
    }

    public final String getSortId() {
        return this.sortId;
    }

    public LifeFeedSpuCardEvent() {
        this(null, null);
    }

    public final void setReqId(String str) {
        this.reqId = str;
    }

    public final void setSortId(String str) {
        this.sortId = str;
    }

    public LifeFeedSpuCardEvent(Parcel parcel) {
        this(null, null);
        this.sortId = parcel.readString();
        this.reqId = parcel.readString();
    }

    public LifeFeedSpuCardEvent(String str, String str2) {
        this.sortId = str;
        this.reqId = str2;
    }
}
