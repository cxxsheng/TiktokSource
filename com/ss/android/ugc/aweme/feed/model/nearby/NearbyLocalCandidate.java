package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearbyLocalCandidate implements Serializable, Parcelable {
    public static final Parcelable.Creator<NearbyLocalCandidate> CREATOR = new C445510HSg(NearbyLocalCandidate.class);

    @SerializedName("avatar_url")
    public final UrlModel avatarUrl;

    @SerializedName("name")
    public final String name;

    @SerializedName("recommend_reason")
    public final String recommendReason;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("uid")
    public final String uid;

    public final NearbyLocalCandidate copy(String str, UrlModel urlModel, String str2, String str3, String str4) {
        return new NearbyLocalCandidate(str, urlModel, str2, str3, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyLocalCandidate)) {
            return false;
        }
        NearbyLocalCandidate nearbyLocalCandidate = (NearbyLocalCandidate) obj;
        return Intrinsics.areEqual(this.name, nearbyLocalCandidate.name) && Intrinsics.areEqual(this.avatarUrl, nearbyLocalCandidate.avatarUrl) && Intrinsics.areEqual(this.recommendReason, nearbyLocalCandidate.recommendReason) && Intrinsics.areEqual(this.schema, nearbyLocalCandidate.schema) && Intrinsics.areEqual(this.uid, nearbyLocalCandidate.uid);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.avatarUrl;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.recommendReason;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schema;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.uid;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyLocalCandidate(name=");
        sb.append(this.name);
        sb.append(", avatarUrl=");
        sb.append(this.avatarUrl);
        sb.append(", recommendReason=");
        sb.append(this.recommendReason);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeParcelable(this.avatarUrl, i);
        parcel.writeString(this.recommendReason);
        parcel.writeString(this.schema);
        parcel.writeString(this.uid);
    }

    public final UrlModel getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getRecommendReason() {
        return this.recommendReason;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getUid() {
        return this.uid;
    }

    public NearbyLocalCandidate() {
        this("", null, "", "", "");
    }

    public NearbyLocalCandidate(Parcel parcel) {
        this("", null, "", "", "");
        this.name = parcel.readString();
        this.avatarUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.recommendReason = parcel.readString();
        this.schema = parcel.readString();
        this.uid = parcel.readString();
    }

    public NearbyLocalCandidate(String str, UrlModel urlModel, String str2, String str3, String str4) {
        this.name = str;
        this.avatarUrl = urlModel;
        this.recommendReason = str2;
        this.schema = str3;
        this.uid = str4;
    }
}
