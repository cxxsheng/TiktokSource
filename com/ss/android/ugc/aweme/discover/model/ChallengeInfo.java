package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ChallengeInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<ChallengeInfo> CREATOR = new C445510HSg(ChallengeInfo.class);

    @SerializedName("anchor_id")
    public String anchorId;

    @SerializedName("challenge_item_details")
    public final List<ItemDetail> challengeItems;

    @SerializedName("is_ai_effect")
    public boolean isAiEffect;

    @SerializedName("is_image_text_template")
    public boolean isImageTemplate;

    @SerializedName("trends_music_id")
    public Map<String, String> musicIds;

    @SerializedName("participant_number")
    public long participantNumber;

    @SerializedName("trends_sticker_id")
    public String stickerId;

    @SerializedName("trends_id")
    public long trendsId;

    public final ChallengeInfo copy(long j, long j2, Map<String, String> map, String str, List<ItemDetail> list, boolean z, String str2, boolean z2) {
        return new ChallengeInfo(j, j2, map, str, list, z, str2, z2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChallengeInfo)) {
            return false;
        }
        ChallengeInfo challengeInfo = (ChallengeInfo) obj;
        return this.trendsId == challengeInfo.trendsId && this.participantNumber == challengeInfo.participantNumber && Intrinsics.areEqual(this.musicIds, challengeInfo.musicIds) && Intrinsics.areEqual(this.stickerId, challengeInfo.stickerId) && Intrinsics.areEqual(this.challengeItems, challengeInfo.challengeItems) && this.isAiEffect == challengeInfo.isAiEffect && Intrinsics.areEqual(this.anchorId, challengeInfo.anchorId) && this.isImageTemplate == challengeInfo.isImageTemplate;
    }

    public int hashCode() {
        long j = this.trendsId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.participantNumber;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        Map<String, String> map = this.musicIds;
        int iHashCode = (i2 + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.stickerId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<ItemDetail> list = this.challengeItems;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + (this.isAiEffect ? 1231 : 1237)) * 31;
        String str2 = this.anchorId;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.isImageTemplate ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChallengeInfo(trendsId=");
        sb.append(this.trendsId);
        sb.append(", participantNumber=");
        sb.append(this.participantNumber);
        sb.append(", musicIds=");
        sb.append(this.musicIds);
        sb.append(", stickerId=");
        sb.append(this.stickerId);
        sb.append(", challengeItems=");
        sb.append(this.challengeItems);
        sb.append(", isAiEffect=");
        sb.append(this.isAiEffect);
        sb.append(", anchorId=");
        sb.append(this.anchorId);
        sb.append(", isImageTemplate=");
        sb.append(this.isImageTemplate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.trendsId);
        parcel.writeLong(this.participantNumber);
        parcel.writeMap(this.musicIds);
        parcel.writeString(this.stickerId);
        parcel.writeTypedList(this.challengeItems);
        parcel.writeByte(this.isAiEffect ? (byte) 1 : (byte) 0);
        parcel.writeString(this.anchorId);
        parcel.writeByte(this.isImageTemplate ? (byte) 1 : (byte) 0);
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final List<ItemDetail> getChallengeItems() {
        return this.challengeItems;
    }

    public final Map<String, String> getMusicIds() {
        return this.musicIds;
    }

    public final long getParticipantNumber() {
        return this.participantNumber;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final long getTrendsId() {
        return this.trendsId;
    }

    public final boolean isAiEffect() {
        return this.isAiEffect;
    }

    public final boolean isImageTemplate() {
        return this.isImageTemplate;
    }

    public ChallengeInfo() {
        this(0L, 0L, null, null, null, false, null, false);
    }

    public final void setAiEffect(boolean z) {
        this.isAiEffect = z;
    }

    public final void setAnchorId(String str) {
        this.anchorId = str;
    }

    public final void setImageTemplate(boolean z) {
        this.isImageTemplate = z;
    }

    public final void setMusicIds(Map<String, String> map) {
        this.musicIds = map;
    }

    public final void setParticipantNumber(long j) {
        this.participantNumber = j;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public final void setTrendsId(long j) {
        this.trendsId = j;
    }

    public ChallengeInfo(Parcel parcel) {
        boolean z;
        this(0L, 0L, null, null, null, false, null, false);
        this.trendsId = parcel.readLong();
        this.participantNumber = parcel.readLong();
        this.musicIds = parcel.readHashMap(ChallengeInfo.class.getClassLoader());
        this.stickerId = parcel.readString();
        this.challengeItems = parcel.createTypedArrayList(ItemDetail.CREATOR);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isAiEffect = z;
        this.anchorId = parcel.readString();
        this.isImageTemplate = parcel.readByte() != 0;
    }

    public ChallengeInfo(long j, long j2, Map<String, String> map, String str, List<ItemDetail> list, boolean z, String str2, boolean z2) {
        this.trendsId = j;
        this.participantNumber = j2;
        this.musicIds = map;
        this.stickerId = str;
        this.challengeItems = list;
        this.isAiEffect = z;
        this.anchorId = str2;
        this.isImageTemplate = z2;
    }
}
