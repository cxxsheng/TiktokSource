package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class SearchAdDynamicPatchData implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchAdDynamicPatchData> CREATOR = new C445510HSg(SearchAdDynamicPatchData.class);

    @SerializedName("ad_id")
    public Long adId;

    @SerializedName("creative_id")
    public Long creativeId;

    @SerializedName("group_id")
    public Long groupId;

    @SerializedName("log_extra")
    public String logExtra;

    public final SearchAdDynamicPatchData copy(Long l, Long l2, String str, Long l3) {
        return new SearchAdDynamicPatchData(l, l2, str, l3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchAdDynamicPatchData)) {
            return false;
        }
        SearchAdDynamicPatchData searchAdDynamicPatchData = (SearchAdDynamicPatchData) obj;
        return Intrinsics.areEqual(this.creativeId, searchAdDynamicPatchData.creativeId) && Intrinsics.areEqual(this.adId, searchAdDynamicPatchData.adId) && Intrinsics.areEqual(this.logExtra, searchAdDynamicPatchData.logExtra) && Intrinsics.areEqual(this.groupId, searchAdDynamicPatchData.groupId);
    }

    public int hashCode() {
        Long l = this.creativeId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.adId;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.logExtra;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l3 = this.groupId;
        return iHashCode3 + (l3 != null ? l3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAdDynamicPatchData(creativeId=");
        sb.append(this.creativeId);
        sb.append(", adId=");
        sb.append(this.adId);
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(", groupId=");
        sb.append(this.groupId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.creativeId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.creativeId.longValue());
        }
        if (this.adId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.adId.longValue());
        }
        parcel.writeString(this.logExtra);
        if (this.groupId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.groupId.longValue());
        }
    }

    public final Long getAdId() {
        return this.adId;
    }

    public final Long getCreativeId() {
        return this.creativeId;
    }

    public final Long getGroupId() {
        return this.groupId;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public SearchAdDynamicPatchData() {
        this(null, null, null, null);
    }

    public final void setAdId(Long l) {
        this.adId = l;
    }

    public final void setCreativeId(Long l) {
        this.creativeId = l;
    }

    public final void setGroupId(Long l) {
        this.groupId = l;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public SearchAdDynamicPatchData(Parcel parcel) {
        this(null, null, null, null);
        if (parcel.readByte() == 0) {
            this.creativeId = null;
        } else {
            this.creativeId = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.adId = null;
        } else {
            this.adId = Long.valueOf(parcel.readLong());
        }
        this.logExtra = parcel.readString();
        if (parcel.readByte() == 0) {
            this.groupId = null;
        } else {
            this.groupId = Long.valueOf(parcel.readLong());
        }
    }

    public SearchAdDynamicPatchData(Long l, Long l2, String str, Long l3) {
        this.creativeId = l;
        this.adId = l2;
        this.logExtra = str;
        this.groupId = l3;
    }
}
