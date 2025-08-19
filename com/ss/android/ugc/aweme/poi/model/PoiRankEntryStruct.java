package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiRankEntryStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiRankEntryStruct> CREATOR = new C445510HSg(PoiRankEntryStruct.class);

    @SerializedName("rank_desc")
    public final String rankDesc;

    public final PoiRankEntryStruct copy(String str) {
        return new PoiRankEntryStruct(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiRankEntryStruct) && Intrinsics.areEqual(this.rankDesc, ((PoiRankEntryStruct) obj).rankDesc);
    }

    public int hashCode() {
        String str = this.rankDesc;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRankEntryStruct(rankDesc=");
        sb.append(this.rankDesc);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.rankDesc);
    }

    public final String getRankDesc() {
        return this.rankDesc;
    }

    public PoiRankEntryStruct() {
        this((String) null);
    }

    public PoiRankEntryStruct(String str) {
        this.rankDesc = str;
    }

    public PoiRankEntryStruct(Parcel parcel) {
        this((String) null);
        this.rankDesc = parcel.readString();
    }
}
