package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiRankSimpleEntry implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiRankSimpleEntry> CREATOR = new C445510HSg(PoiRankSimpleEntry.class);

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("rank_title")
    public final String rankTitle;

    public final PoiRankSimpleEntry copy(String str, String str2) {
        return new PoiRankSimpleEntry(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiRankSimpleEntry)) {
            return false;
        }
        PoiRankSimpleEntry poiRankSimpleEntry = (PoiRankSimpleEntry) obj;
        return Intrinsics.areEqual(this.rankTitle, poiRankSimpleEntry.rankTitle) && Intrinsics.areEqual(this.extra, poiRankSimpleEntry.extra);
    }

    public int hashCode() {
        String str = this.rankTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.extra;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRankSimpleEntry(rankTitle=");
        sb.append(this.rankTitle);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.rankTitle);
        parcel.writeString(this.extra);
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getRankTitle() {
        return this.rankTitle;
    }

    public PoiRankSimpleEntry() {
        this("", "");
    }

    public PoiRankSimpleEntry(Parcel parcel) {
        this("", "");
        this.rankTitle = parcel.readString();
        this.extra = parcel.readString();
    }

    public PoiRankSimpleEntry(String str, String str2) {
        this.rankTitle = str;
        this.extra = str2;
    }
}
