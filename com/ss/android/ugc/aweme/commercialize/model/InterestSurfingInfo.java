package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class InterestSurfingInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<InterestSurfingInfo> CREATOR = new C445510HSg(InterestSurfingInfo.class);

    @SerializedName("tag_recall_dsl_cid")
    public final String cid;

    @SerializedName("dual_tag_match_reason")
    public final String dualMatchReason;

    @SerializedName("tag_recall_dsl_keyphrase")
    public final String keyphrase;

    public final InterestSurfingInfo copy(String str, String str2, String str3) {
        return new InterestSurfingInfo(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterestSurfingInfo)) {
            return false;
        }
        InterestSurfingInfo interestSurfingInfo = (InterestSurfingInfo) obj;
        return Intrinsics.areEqual(this.keyphrase, interestSurfingInfo.keyphrase) && Intrinsics.areEqual(this.cid, interestSurfingInfo.cid) && Intrinsics.areEqual(this.dualMatchReason, interestSurfingInfo.dualMatchReason);
    }

    public int hashCode() {
        String str = this.keyphrase;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dualMatchReason;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterestSurfingInfo(keyphrase=");
        sb.append(this.keyphrase);
        sb.append(", cid=");
        sb.append(this.cid);
        sb.append(", dualMatchReason=");
        sb.append(this.dualMatchReason);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.keyphrase);
        parcel.writeString(this.cid);
        parcel.writeString(this.dualMatchReason);
    }

    public final String getCid() {
        return this.cid;
    }

    public final String getDualMatchReason() {
        return this.dualMatchReason;
    }

    public final String getKeyphrase() {
        return this.keyphrase;
    }

    public InterestSurfingInfo() {
        this(null, null, null);
    }

    public InterestSurfingInfo(Parcel parcel) {
        this(null, null, null);
        this.keyphrase = parcel.readString();
        this.cid = parcel.readString();
        this.dualMatchReason = parcel.readString();
    }

    public InterestSurfingInfo(String str, String str2, String str3) {
        this.keyphrase = str;
        this.cid = str2;
        this.dualMatchReason = str3;
    }
}
