package com.ss.android.ugc.aweme.draft.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CutSameEditData implements Parcelable, Serializable {
    public static final Parcelable.Creator<CutSameEditData> CREATOR = new Parcelable.Creator<CutSameEditData>() { // from class: X.0FlA
        @Override // android.os.Parcelable.Creator
        public final CutSameEditData[] newArray(int i) {
            return new CutSameEditData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CutSameEditData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            boolean z;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(CutSameEditData.class.getClassLoader()));
                }
            }
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String string7 = parcel.readString();
            long j = parcel.readLong();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            long j2 = parcel.readLong();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            return new CutSameEditData(string, string2, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, string3, string4, arrayList, z, string5, string6, z2, string7, j, i3, i4, j2, z3, parcel.readString());
        }
    };

    @SerializedName("conactFilePath")
    @DraftTransMark(absolute2Relative = false)
    public String conactFilePath;

    @SerializedName("conactWorksapceId")
    public final String conactWorksapceId;

    @SerializedName("cutsame_loki_id")
    public final String cutSameLokiId;

    @SerializedName("cutsame_id")
    public final String cutSameMvId;

    @SerializedName("is_dynamic_slot")
    public boolean isDynamicSlot;

    @SerializedName("is_h5")
    public final boolean isH5From;

    @SerializedName("is_music_beat_template")
    public boolean isMusicBeatTemplate;

    @SerializedName("lastTextList")
    public final List<String> lastTextList;

    @SerializedName("music_beat_template_duration_use")
    public long musicBeatTemplateDurationUse;

    @SerializedName("music_beat_template_material_cnt")
    public int musicBeatTemplateMaterialCnt;

    @SerializedName("music_beat_template_material_use")
    public int musicBeatTemplateMaterialUse;

    @SerializedName("music_beat_template_sync_duration")
    public long musicBeatTemplateSyncDuration;

    @SerializedName("music_beat_template_sync_type")
    public String musicBeatTemplateSyncType;

    @SerializedName("music_id")
    public final String musicId;

    @SerializedName("open_client_key")
    public final String openClientKey;

    @SerializedName("open_sdk_share_id")
    public final String openSdkShareId;

    @SerializedName("originTextList")
    public final List<String> originTextList;

    @SerializedName("src_video_data_list")
    @DraftTransMark
    public final List<EditVideoSegment> videoSegmentDataList;

    public final CutSameEditData copy(String str, String str2, List<String> list, List<String> list2, String str3, String str4, List<EditVideoSegment> list3, boolean z, String str5, String str6, boolean z2, String str7, long j, int i, int i2, long j2, boolean z3, String str8) {
        return new CutSameEditData(str, str2, list, list2, str3, str4, list3, z, str5, str6, z2, str7, j, i, i2, j2, z3, str8);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutSameEditData)) {
            return false;
        }
        CutSameEditData cutSameEditData = (CutSameEditData) obj;
        return Intrinsics.areEqual(this.conactFilePath, cutSameEditData.conactFilePath) && Intrinsics.areEqual(this.conactWorksapceId, cutSameEditData.conactWorksapceId) && Intrinsics.areEqual(this.originTextList, cutSameEditData.originTextList) && Intrinsics.areEqual(this.lastTextList, cutSameEditData.lastTextList) && Intrinsics.areEqual(this.cutSameMvId, cutSameEditData.cutSameMvId) && Intrinsics.areEqual(this.musicId, cutSameEditData.musicId) && Intrinsics.areEqual(this.videoSegmentDataList, cutSameEditData.videoSegmentDataList) && this.isH5From == cutSameEditData.isH5From && Intrinsics.areEqual(this.openSdkShareId, cutSameEditData.openSdkShareId) && Intrinsics.areEqual(this.openClientKey, cutSameEditData.openClientKey) && this.isMusicBeatTemplate == cutSameEditData.isMusicBeatTemplate && Intrinsics.areEqual(this.musicBeatTemplateSyncType, cutSameEditData.musicBeatTemplateSyncType) && this.musicBeatTemplateSyncDuration == cutSameEditData.musicBeatTemplateSyncDuration && this.musicBeatTemplateMaterialCnt == cutSameEditData.musicBeatTemplateMaterialCnt && this.musicBeatTemplateMaterialUse == cutSameEditData.musicBeatTemplateMaterialUse && this.musicBeatTemplateDurationUse == cutSameEditData.musicBeatTemplateDurationUse && this.isDynamicSlot == cutSameEditData.isDynamicSlot && Intrinsics.areEqual(this.cutSameLokiId, cutSameEditData.cutSameLokiId);
    }

    public int hashCode() {
        String str = this.conactFilePath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.conactWorksapceId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.originTextList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.lastTextList;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.cutSameMvId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.musicId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<EditVideoSegment> list3 = this.videoSegmentDataList;
        int iHashCode7 = (((iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31) + (this.isH5From ? 1231 : 1237)) * 31;
        String str5 = this.openSdkShareId;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.openClientKey;
        int iHashCode9 = (((iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31) + (this.isMusicBeatTemplate ? 1231 : 1237)) * 31;
        String str7 = this.musicBeatTemplateSyncType;
        int iHashCode10 = str7 == null ? 0 : str7.hashCode();
        long j = this.musicBeatTemplateSyncDuration;
        int i = (((((((iHashCode9 + iHashCode10) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.musicBeatTemplateMaterialCnt) * 31) + this.musicBeatTemplateMaterialUse) * 31;
        long j2 = this.musicBeatTemplateDurationUse;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.isDynamicSlot ? 1231 : 1237)) * 31;
        String str8 = this.cutSameLokiId;
        return i2 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "CutSameEditData(conactFilePath=" + this.conactFilePath + ", conactWorksapceId=" + this.conactWorksapceId + ", originTextList=" + this.originTextList + ", lastTextList=" + this.lastTextList + ", cutSameMvId=" + this.cutSameMvId + ", musicId=" + this.musicId + ", videoSegmentDataList=" + this.videoSegmentDataList + ", isH5From=" + this.isH5From + ", openSdkShareId=" + this.openSdkShareId + ", openClientKey=" + this.openClientKey + ", isMusicBeatTemplate=" + this.isMusicBeatTemplate + ", musicBeatTemplateSyncType=" + this.musicBeatTemplateSyncType + ", musicBeatTemplateSyncDuration=" + this.musicBeatTemplateSyncDuration + ", musicBeatTemplateMaterialCnt=" + this.musicBeatTemplateMaterialCnt + ", musicBeatTemplateMaterialUse=" + this.musicBeatTemplateMaterialUse + ", musicBeatTemplateDurationUse=" + this.musicBeatTemplateDurationUse + ", isDynamicSlot=" + this.isDynamicSlot + ", cutSameLokiId=" + this.cutSameLokiId + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.conactFilePath);
        dest.writeString(this.conactWorksapceId);
        dest.writeStringList(this.originTextList);
        dest.writeStringList(this.lastTextList);
        dest.writeString(this.cutSameMvId);
        dest.writeString(this.musicId);
        List<EditVideoSegment> list = this.videoSegmentDataList;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<EditVideoSegment> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        dest.writeInt(this.isH5From ? 1 : 0);
        dest.writeString(this.openSdkShareId);
        dest.writeString(this.openClientKey);
        dest.writeInt(this.isMusicBeatTemplate ? 1 : 0);
        dest.writeString(this.musicBeatTemplateSyncType);
        dest.writeLong(this.musicBeatTemplateSyncDuration);
        dest.writeInt(this.musicBeatTemplateMaterialCnt);
        dest.writeInt(this.musicBeatTemplateMaterialUse);
        dest.writeLong(this.musicBeatTemplateDurationUse);
        dest.writeInt(this.isDynamicSlot ? 1 : 0);
        dest.writeString(this.cutSameLokiId);
    }

    public final String getConactFilePath() {
        return this.conactFilePath;
    }

    public final String getConactWorksapceId() {
        return this.conactWorksapceId;
    }

    public final String getCutSameLokiId() {
        return this.cutSameLokiId;
    }

    public final String getCutSameMvId() {
        return this.cutSameMvId;
    }

    public final List<String> getLastTextList() {
        return this.lastTextList;
    }

    public final long getMusicBeatTemplateDurationUse() {
        return this.musicBeatTemplateDurationUse;
    }

    public final int getMusicBeatTemplateMaterialCnt() {
        return this.musicBeatTemplateMaterialCnt;
    }

    public final int getMusicBeatTemplateMaterialUse() {
        return this.musicBeatTemplateMaterialUse;
    }

    public final long getMusicBeatTemplateSyncDuration() {
        return this.musicBeatTemplateSyncDuration;
    }

    public final String getMusicBeatTemplateSyncType() {
        return this.musicBeatTemplateSyncType;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getOpenClientKey() {
        return this.openClientKey;
    }

    public final String getOpenSdkShareId() {
        return this.openSdkShareId;
    }

    public final List<String> getOriginTextList() {
        return this.originTextList;
    }

    public final List<EditVideoSegment> getVideoSegmentDataList() {
        return this.videoSegmentDataList;
    }

    public final boolean isDynamicSlot() {
        return this.isDynamicSlot;
    }

    public final boolean isH5From() {
        return this.isH5From;
    }

    public final boolean isMusicBeatTemplate() {
        return this.isMusicBeatTemplate;
    }

    public CutSameEditData() {
        this(null, null, null, null, null, null, null, false, null, null, false, null, 0L, 0, 0, 0L, false, null);
    }

    public final List<String> getNeedCheckTextList() {
        List<String> list = this.lastTextList;
        if (list != null && !list.isEmpty()) {
            List<String> list2 = this.originTextList;
            if (list2 != null && !list2.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.lastTextList) {
                    if (!this.originTextList.contains(str) && !TextUtils.isEmpty(str)) {
                        arrayList.add(str);
                    }
                }
                return arrayList;
            }
            return this.lastTextList;
        }
        return null;
    }

    public final void setConactFilePath(String str) {
        this.conactFilePath = str;
    }

    public final void setDynamicSlot(boolean z) {
        this.isDynamicSlot = z;
    }

    public final void setMusicBeatTemplate(boolean z) {
        this.isMusicBeatTemplate = z;
    }

    public final void setMusicBeatTemplateDurationUse(long j) {
        this.musicBeatTemplateDurationUse = j;
    }

    public final void setMusicBeatTemplateMaterialCnt(int i) {
        this.musicBeatTemplateMaterialCnt = i;
    }

    public final void setMusicBeatTemplateMaterialUse(int i) {
        this.musicBeatTemplateMaterialUse = i;
    }

    public final void setMusicBeatTemplateSyncDuration(long j) {
        this.musicBeatTemplateSyncDuration = j;
    }

    public final void setMusicBeatTemplateSyncType(String str) {
        this.musicBeatTemplateSyncType = str;
    }

    public CutSameEditData(String str, String str2, List<String> list, List<String> list2, String str3, String str4, List<EditVideoSegment> list3, boolean z, String str5, String str6, boolean z2, String str7, long j, int i, int i2, long j2, boolean z3, String str8) {
        this.conactFilePath = str;
        this.conactWorksapceId = str2;
        this.originTextList = list;
        this.lastTextList = list2;
        this.cutSameMvId = str3;
        this.musicId = str4;
        this.videoSegmentDataList = list3;
        this.isH5From = z;
        this.openSdkShareId = str5;
        this.openClientKey = str6;
        this.isMusicBeatTemplate = z2;
        this.musicBeatTemplateSyncType = str7;
        this.musicBeatTemplateSyncDuration = j;
        this.musicBeatTemplateMaterialCnt = i;
        this.musicBeatTemplateMaterialUse = i2;
        this.musicBeatTemplateDurationUse = j2;
        this.isDynamicSlot = z3;
        this.cutSameLokiId = str8;
    }
}
