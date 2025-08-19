package com.ss.android.ugc.aweme.video.hashtag;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.HotSpotInfo;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallenge;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SearchSugChallenge implements Parcelable, Serializable {
    public static final Parcelable.Creator<SearchSugChallenge> CREATOR = new Parcelable.Creator<SearchSugChallenge>() { // from class: X.0kgK
        @Override // android.os.Parcelable.Creator
        public final SearchSugChallenge[] newArray(int i) {
            return new SearchSugChallenge[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SearchSugChallenge createFromParcel(Parcel parcel) {
            HotSpotInfo hotSpotInfoCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            long j = parcel.readLong();
            String string3 = parcel.readString();
            int i = parcel.readInt();
            if (parcel.readInt() == 0) {
                hotSpotInfoCreateFromParcel = null;
            } else {
                hotSpotInfoCreateFromParcel = HotSpotInfo.CREATOR.createFromParcel(parcel);
            }
            return new SearchSugChallenge(string, string2, j, string3, i, hotSpotInfoCreateFromParcel);
        }
    };

    @SerializedName("cha_name")
    public String challengeName;

    @SerializedName("cid")
    public String cid;

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("hotspot_info")
    public HotSpotInfo hotSpotInfo;

    @SerializedName("tag")
    public int tag;

    @SerializedName("view_count")
    public long viewCount;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.cid);
        dest.writeString(this.challengeName);
        dest.writeLong(this.viewCount);
        dest.writeString(this.groupId);
        dest.writeInt(this.tag);
        HotSpotInfo hotSpotInfo = this.hotSpotInfo;
        if (hotSpotInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            hotSpotInfo.writeToParcel(dest, i);
        }
    }

    public final String getChallengeName() {
        return this.challengeName;
    }

    public final String getCid() {
        return this.cid;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final HotSpotInfo getHotSpotInfo() {
        return this.hotSpotInfo;
    }

    public final int getTag() {
        return this.tag;
    }

    public final long getViewCount() {
        return this.viewCount;
    }

    public SearchSugChallenge() {
        this(null, null, -1L, null, 0, null);
    }

    public final void setChallengeName(String str) {
        this.challengeName = str;
    }

    public final void setCid(String str) {
        this.cid = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setHotSpotInfo(HotSpotInfo hotSpotInfo) {
        this.hotSpotInfo = hotSpotInfo;
    }

    public final void setTag(int i) {
        this.tag = i;
    }

    public final void setViewCount(long j) {
        this.viewCount = j;
    }

    public SearchSugChallenge(String str, String str2, long j, String str3, int i, HotSpotInfo hotSpotInfo) {
        this.cid = str;
        this.challengeName = str2;
        this.viewCount = j;
        this.groupId = str3;
        this.tag = i;
        this.hotSpotInfo = hotSpotInfo;
    }
}
