package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CutSameModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class CutSameModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<CutSameModel> CREATOR = new Parcelable.Creator<CutSameModel>() { // from class: X.03hF
        @Override // android.os.Parcelable.Creator
        public final CutSameModel[] newArray(int i) {
            return new CutSameModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CutSameModel createFromParcel(Parcel parcel) {
            boolean z;
            Integer numValueOf;
            Boolean boolValueOf;
            Long lValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            int i = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            boolean z2 = false;
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(parcel.readParcelable(CutSameModel.class.getClassLoader()));
            }
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            int i4 = parcel.readInt();
            Long lValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                }
                boolValueOf = Boolean.valueOf(z2);
            }
            String string7 = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                lValueOf2 = Long.valueOf(parcel.readLong());
            }
            return new CutSameModel(arrayListCreateStringArrayList, i, string, string2, arrayList, string3, z, string4, string5, string6, arrayListCreateStringArrayList2, i4, numValueOf, boolValueOf, string7, lValueOf, numValueOf2, numValueOf3, lValueOf2, parcel.readString());
        }
    };

    @SerializedName("conact_workspace_id")
    public String conactWorkspaceId;

    @SerializedName("concat_file_path")
    public String concatFilePath;

    @SerializedName("cut_same_id")
    public String cutSameId;

    @SerializedName("cut_same_loki_id")
    public String cutSameLokiId;

    @SerializedName("cutsame_resolution_flag")
    public int cutsameResolutionFlag;

    @SerializedName("edit_texts")
    public List<String> editTexts;

    @SerializedName("is_h5")
    public boolean isH5;

    @SerializedName("is_music_beat_template")
    public Boolean isMusicBeatTemplate;

    @SerializedName("music_beat_template_duration_use")
    public Long musicBeatTemplateDurationUse;

    @SerializedName("music_beat_template_material_cnt")
    public Integer musicBeatTemplateMaterialCnt;

    @SerializedName("music_beat_template_material_use")
    public Integer musicBeatTemplateMaterialUse;

    @SerializedName("music_beat_template_sync_duration")
    public Long musicBeatTemplateSyncDuration;

    @SerializedName("music_beat_template_sync_type")
    public String musicBeatTemplateSyncType;

    @SerializedName("music_id")
    public String musicId;

    @SerializedName("open_platform_key")
    public String openPlatformKey;

    @SerializedName("open_platform_share_id")
    public String openPlatformShareId;

    @SerializedName("origin_textList")
    public List<String> originTextlist;

    @SerializedName("src_video_data_list")
    public List<EditVideoSegmentData> srcVideoDataList;

    @SerializedName("template_source")
    public Integer templateSource;

    @SerializedName("template_type")
    public int templateType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.editTexts);
        dest.writeInt(this.templateType);
        dest.writeString(this.musicId);
        dest.writeString(this.cutSameId);
        List<EditVideoSegmentData> list = this.srcVideoDataList;
        dest.writeInt(list.size());
        Iterator<EditVideoSegmentData> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeString(this.concatFilePath);
        dest.writeInt(this.isH5 ? 1 : 0);
        dest.writeString(this.openPlatformKey);
        dest.writeString(this.openPlatformShareId);
        dest.writeString(this.conactWorkspaceId);
        dest.writeStringList(this.originTextlist);
        dest.writeInt(this.cutsameResolutionFlag);
        Integer num = this.templateSource;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool = this.isMusicBeatTemplate;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.musicBeatTemplateSyncType);
        Long l = this.musicBeatTemplateSyncDuration;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Integer num2 = this.musicBeatTemplateMaterialCnt;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.musicBeatTemplateMaterialUse;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Long l2 = this.musicBeatTemplateDurationUse;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        dest.writeString(this.cutSameLokiId);
    }

    public final String getConactWorkspaceId() {
        return this.conactWorkspaceId;
    }

    public final String getConcatFilePath() {
        return this.concatFilePath;
    }

    public final String getCutSameId() {
        return this.cutSameId;
    }

    public final String getCutSameLokiId() {
        return this.cutSameLokiId;
    }

    public final int getCutsameResolutionFlag() {
        return this.cutsameResolutionFlag;
    }

    public final List<String> getEditTexts() {
        return this.editTexts;
    }

    public final Long getMusicBeatTemplateDurationUse() {
        return this.musicBeatTemplateDurationUse;
    }

    public final Integer getMusicBeatTemplateMaterialCnt() {
        return this.musicBeatTemplateMaterialCnt;
    }

    public final Integer getMusicBeatTemplateMaterialUse() {
        return this.musicBeatTemplateMaterialUse;
    }

    public final Long getMusicBeatTemplateSyncDuration() {
        return this.musicBeatTemplateSyncDuration;
    }

    public final String getMusicBeatTemplateSyncType() {
        return this.musicBeatTemplateSyncType;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getOpenPlatformKey() {
        return this.openPlatformKey;
    }

    public final String getOpenPlatformShareId() {
        return this.openPlatformShareId;
    }

    public final List<String> getOriginTextlist() {
        return this.originTextlist;
    }

    public final List<EditVideoSegmentData> getSrcVideoDataList() {
        return this.srcVideoDataList;
    }

    public final Integer getTemplateSource() {
        return this.templateSource;
    }

    public final int getTemplateType() {
        return this.templateType;
    }

    public final boolean isH5() {
        return this.isH5;
    }

    public final Boolean isMusicBeatTemplate() {
        return this.isMusicBeatTemplate;
    }

    public CutSameModel() {
        this(new ArrayList(), 0, null, null, new ArrayList(), null, false, null, null, null, new ArrayList(), 0, null, null, null, null, null, null, null, null);
    }

    public final void setConactWorkspaceId(String str) {
        this.conactWorkspaceId = str;
    }

    public final void setConcatFilePath(String str) {
        this.concatFilePath = str;
    }

    public final void setCutSameId(String str) {
        this.cutSameId = str;
    }

    public final void setCutSameLokiId(String str) {
        this.cutSameLokiId = str;
    }

    public final void setCutsameResolutionFlag(int i) {
        this.cutsameResolutionFlag = i;
    }

    public final void setH5(boolean z) {
        this.isH5 = z;
    }

    public final void setMusicBeatTemplate(Boolean bool) {
        this.isMusicBeatTemplate = bool;
    }

    public final void setMusicBeatTemplateDurationUse(Long l) {
        this.musicBeatTemplateDurationUse = l;
    }

    public final void setMusicBeatTemplateMaterialCnt(Integer num) {
        this.musicBeatTemplateMaterialCnt = num;
    }

    public final void setMusicBeatTemplateMaterialUse(Integer num) {
        this.musicBeatTemplateMaterialUse = num;
    }

    public final void setMusicBeatTemplateSyncDuration(Long l) {
        this.musicBeatTemplateSyncDuration = l;
    }

    public final void setMusicBeatTemplateSyncType(String str) {
        this.musicBeatTemplateSyncType = str;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setOpenPlatformKey(String str) {
        this.openPlatformKey = str;
    }

    public final void setOpenPlatformShareId(String str) {
        this.openPlatformShareId = str;
    }

    public final void setTemplateSource(Integer num) {
        this.templateSource = num;
    }

    public final void setTemplateType(int i) {
        this.templateType = i;
    }

    public final void setEditTexts(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.editTexts = list;
    }

    public final void setOriginTextlist(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.originTextlist = list;
    }

    public final void setSrcVideoDataList(List<EditVideoSegmentData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.srcVideoDataList = list;
    }

    public CutSameModel(List<String> editTexts, int i, String str, String str2, List<EditVideoSegmentData> srcVideoDataList, String str3, boolean z, String str4, String str5, String str6, List<String> originTextlist, int i2, Integer num, Boolean bool, String str7, Long l, Integer num2, Integer num3, Long l2, String str8) {
        Intrinsics.checkNotNullParameter(editTexts, "editTexts");
        Intrinsics.checkNotNullParameter(srcVideoDataList, "srcVideoDataList");
        Intrinsics.checkNotNullParameter(originTextlist, "originTextlist");
        this.editTexts = editTexts;
        this.templateType = i;
        this.musicId = str;
        this.cutSameId = str2;
        this.srcVideoDataList = srcVideoDataList;
        this.concatFilePath = str3;
        this.isH5 = z;
        this.openPlatformKey = str4;
        this.openPlatformShareId = str5;
        this.conactWorkspaceId = str6;
        this.originTextlist = originTextlist;
        this.cutsameResolutionFlag = i2;
        this.templateSource = num;
        this.isMusicBeatTemplate = bool;
        this.musicBeatTemplateSyncType = str7;
        this.musicBeatTemplateSyncDuration = l;
        this.musicBeatTemplateMaterialCnt = num2;
        this.musicBeatTemplateMaterialUse = num3;
        this.musicBeatTemplateDurationUse = l2;
        this.cutSameLokiId = str8;
    }
}
