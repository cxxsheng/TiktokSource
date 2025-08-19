package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class HotSearchInfo implements Serializable, Parcelable {

    @SerializedName("challenge_id")
    public String challengeId;

    @SerializedName("group_id")
    public String id;

    @SerializedName("label")
    public int label;

    @SerializedName("pattern_type")
    public int patternType;

    @SerializedName("rank")
    public int rank;

    @SerializedName("search_word")
    public String searchWord;

    @SerializedName("sentence")
    public String sentence;

    @SerializedName("value")
    public long value;

    @SerializedName("vb_rank")
    public int videoRank;

    @SerializedName("vb_rank_value")
    public long videoRankVV;
    public static final Parcelable.Creator<HotSearchInfo> CREATOR = new C445510HSg(HotSearchInfo.class);
    public static long serialVersionUID = 4;
    public static final ProtoAdapter<HotSearchInfo> ADAPTER = new ProtobufAwemeSearchStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.sentence);
        parcel.writeString(this.searchWord);
        parcel.writeString(this.challengeId);
        parcel.writeLong(this.value);
        parcel.writeInt(this.videoRank);
        parcel.writeLong(this.videoRankVV);
        parcel.writeInt(this.rank);
        parcel.writeString(this.id);
        parcel.writeInt(this.label);
        parcel.writeInt(this.patternType);
    }

    public HotSearchInfo() {
    }

    public String getChallengeId() {
        return this.challengeId;
    }

    public String getId() {
        return this.id;
    }

    public int getLabel() {
        return this.label;
    }

    public int getPatternType() {
        return this.patternType;
    }

    public int getRank() {
        return this.rank;
    }

    public String getSearchWord() {
        return this.searchWord;
    }

    public String getSentence() {
        return this.sentence;
    }

    public long getValue() {
        return this.value;
    }

    public int getVideoRank() {
        return this.videoRank;
    }

    public long getVideoRankVV() {
        return this.videoRankVV;
    }

    public boolean useSimplePattern() {
        if (this.patternType == 1) {
            return true;
        }
        return false;
    }

    public void setChallengeId(String str) {
        this.challengeId = str;
    }

    public void setSearchWord(String str) {
        this.searchWord = str;
    }

    public void setSentence(String str) {
        this.sentence = str;
    }

    public void setValue(long j) {
        this.value = j;
    }

    public void setVideoRank(int i) {
        this.videoRank = i;
    }

    public void setVideoRankVV(long j) {
        this.videoRankVV = j;
    }

    public HotSearchInfo(Parcel parcel) {
        this.sentence = parcel.readString();
        this.searchWord = parcel.readString();
        this.challengeId = parcel.readString();
        this.value = parcel.readLong();
        this.videoRank = parcel.readInt();
        this.videoRankVV = parcel.readLong();
        this.rank = parcel.readInt();
        this.id = parcel.readString();
        this.label = parcel.readInt();
        this.patternType = parcel.readInt();
    }
}
