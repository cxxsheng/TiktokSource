package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearbyLocalRecommendCard implements Serializable, Parcelable {
    public static final Parcelable.Creator<NearbyLocalRecommendCard> CREATOR = new C445510HSg(NearbyLocalRecommendCard.class);

    @SerializedName("candidate_list")
    public final List<NearbyLocalCandidate> candidateList;

    @SerializedName("location_index")
    public final long locationIndex;

    @SerializedName("sub_title")
    public final String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final NearbyLocalRecommendCard copy(String str, String str2, long j, List<NearbyLocalCandidate> list) {
        return new NearbyLocalRecommendCard(str, str2, j, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyLocalRecommendCard)) {
            return false;
        }
        NearbyLocalRecommendCard nearbyLocalRecommendCard = (NearbyLocalRecommendCard) obj;
        return Intrinsics.areEqual(this.title, nearbyLocalRecommendCard.title) && Intrinsics.areEqual(this.subTitle, nearbyLocalRecommendCard.subTitle) && this.locationIndex == nearbyLocalRecommendCard.locationIndex && Intrinsics.areEqual(this.candidateList, nearbyLocalRecommendCard.candidateList);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.locationIndex;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<NearbyLocalCandidate> list = this.candidateList;
        return i + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyLocalRecommendCard(title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", locationIndex=");
        sb.append(this.locationIndex);
        sb.append(", candidateList=");
        sb.append(this.candidateList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeLong(this.locationIndex);
        parcel.writeTypedList(this.candidateList);
    }

    public final List<NearbyLocalCandidate> getCandidateList() {
        return this.candidateList;
    }

    public final long getLocationIndex() {
        return this.locationIndex;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public NearbyLocalRecommendCard() {
        this("", "", 0L, new ArrayList());
    }

    public NearbyLocalRecommendCard(Parcel parcel) {
        this("", "", 0L, new ArrayList());
        this.title = parcel.readString();
        this.subTitle = parcel.readString();
        this.locationIndex = parcel.readLong();
        this.candidateList = parcel.createTypedArrayList(NearbyLocalCandidate.CREATOR);
    }

    public NearbyLocalRecommendCard(String str, String str2, long j, List<NearbyLocalCandidate> list) {
        this.title = str;
        this.subTitle = str2;
        this.locationIndex = j;
        this.candidateList = list;
    }
}
