package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class MvThemeCreationData implements Parcelable, Serializable {
    public static final Parcelable.Creator<MvThemeCreationData> CREATOR = new Parcelable.Creator<MvThemeCreationData>() { // from class: X.0TSt
        @Override // android.os.Parcelable.Creator
        public final MvThemeCreationData[] newArray(int i) {
            return new MvThemeCreationData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MvThemeCreationData createFromParcel(Parcel parcel) {
            MvMobData mvMobDataCreateFromParcel;
            boolean z;
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            CutSameEditData cutSameEditDataCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                mvMobDataCreateFromParcel = null;
            } else {
                mvMobDataCreateFromParcel = MvMobData.CREATOR.createFromParcel(parcel);
            }
            MvMobData mvMobData = mvMobDataCreateFromParcel;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(MvThemeCreationData.class.getClassLoader()));
                }
            }
            String string5 = parcel.readString();
            MvCreateVideoData mvCreateVideoData = (MvCreateVideoData) parcel.readSerializable();
            if (parcel.readInt() != 0) {
                cutSameEditDataCreateFromParcel = CutSameEditData.CREATOR.createFromParcel(parcel);
            }
            return new MvThemeCreationData(string, string2, mvMobData, z, string3, string4, arrayList, string5, mvCreateVideoData, cutSameEditDataCreateFromParcel, parcel.readInt(), parcel.readInt());
        }
    };
    public transient SmartVideoModel _smartVideoModel;

    @SerializedName("ai_upload_entrance")
    public String aiUploadEntrance;

    @SerializedName("extra_import_video_info_list")
    public ArrayList<ImportVideoInfo> importInfoList;

    @SerializedName("extra_mv_create_video_data")
    public MvCreateVideoData mvCreateVideoData;

    @SerializedName("extra_mv_cutsame_edit_data")
    public CutSameEditData mvCutSameData;

    @SerializedName("extra_mv_entrance")
    public String mvEntrance;

    @SerializedName("mv_mob_data")
    public MvMobData mvMobData;

    @SerializedName("extra_av_music_id_mv")
    public String mvMusicId;

    @SerializedName("extra_av_music_path_mv")
    public String mvMusicPath;

    @SerializedName("extra_mv_save_original_music")
    public boolean mvSaveOriginalMusic;
    public int mvTemplateHeight;
    public int mvTemplateWidth;

    @SerializedName("smart_video_model_string")
    public String smartVideoModel;

    public final MvThemeCreationData copy(String str, String str2, MvMobData mvMobData, boolean z, String str3, String str4, ArrayList<ImportVideoInfo> arrayList, String str5, MvCreateVideoData mvCreateVideoData, CutSameEditData cutSameEditData, int i, int i2) {
        return new MvThemeCreationData(str, str2, mvMobData, z, str3, str4, arrayList, str5, mvCreateVideoData, cutSameEditData, i, i2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MvThemeCreationData)) {
            return false;
        }
        MvThemeCreationData mvThemeCreationData = (MvThemeCreationData) obj;
        return Intrinsics.areEqual(this.mvEntrance, mvThemeCreationData.mvEntrance) && Intrinsics.areEqual(this.aiUploadEntrance, mvThemeCreationData.aiUploadEntrance) && Intrinsics.areEqual(this.mvMobData, mvThemeCreationData.mvMobData) && this.mvSaveOriginalMusic == mvThemeCreationData.mvSaveOriginalMusic && Intrinsics.areEqual(this.mvMusicPath, mvThemeCreationData.mvMusicPath) && Intrinsics.areEqual(this.mvMusicId, mvThemeCreationData.mvMusicId) && Intrinsics.areEqual(this.importInfoList, mvThemeCreationData.importInfoList) && Intrinsics.areEqual(this.smartVideoModel, mvThemeCreationData.smartVideoModel) && Intrinsics.areEqual(this.mvCreateVideoData, mvThemeCreationData.mvCreateVideoData) && Intrinsics.areEqual(this.mvCutSameData, mvThemeCreationData.mvCutSameData) && this.mvTemplateWidth == mvThemeCreationData.mvTemplateWidth && this.mvTemplateHeight == mvThemeCreationData.mvTemplateHeight;
    }

    public int hashCode() {
        String str = this.mvEntrance;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aiUploadEntrance;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        MvMobData mvMobData = this.mvMobData;
        int iHashCode3 = (((iHashCode2 + (mvMobData == null ? 0 : mvMobData.hashCode())) * 31) + (this.mvSaveOriginalMusic ? 1231 : 1237)) * 31;
        String str3 = this.mvMusicPath;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mvMusicId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ArrayList<ImportVideoInfo> arrayList = this.importInfoList;
        int iHashCode6 = (iHashCode5 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str5 = this.smartVideoModel;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        MvCreateVideoData mvCreateVideoData = this.mvCreateVideoData;
        int iHashCode8 = (iHashCode7 + (mvCreateVideoData == null ? 0 : mvCreateVideoData.hashCode())) * 31;
        CutSameEditData cutSameEditData = this.mvCutSameData;
        return ((((iHashCode8 + (cutSameEditData != null ? cutSameEditData.hashCode() : 0)) * 31) + this.mvTemplateWidth) * 31) + this.mvTemplateHeight;
    }

    public String toString() {
        return "MvThemeCreationData(mvEntrance=" + this.mvEntrance + ", aiUploadEntrance=" + this.aiUploadEntrance + ", mvMobData=" + this.mvMobData + ", mvSaveOriginalMusic=" + this.mvSaveOriginalMusic + ", mvMusicPath=" + this.mvMusicPath + ", mvMusicId=" + this.mvMusicId + ", importInfoList=" + this.importInfoList + ", smartVideoModel=" + this.smartVideoModel + ", mvCreateVideoData=" + this.mvCreateVideoData + ", mvCutSameData=" + this.mvCutSameData + ", mvTemplateWidth=" + this.mvTemplateWidth + ", mvTemplateHeight=" + this.mvTemplateHeight + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.mvEntrance);
        dest.writeString(this.aiUploadEntrance);
        MvMobData mvMobData = this.mvMobData;
        if (mvMobData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            mvMobData.writeToParcel(dest, i);
        }
        dest.writeInt(this.mvSaveOriginalMusic ? 1 : 0);
        dest.writeString(this.mvMusicPath);
        dest.writeString(this.mvMusicId);
        ArrayList<ImportVideoInfo> arrayList = this.importInfoList;
        if (arrayList == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList.size());
            Iterator<ImportVideoInfo> it = arrayList.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        dest.writeString(this.smartVideoModel);
        dest.writeSerializable(this.mvCreateVideoData);
        CutSameEditData cutSameEditData = this.mvCutSameData;
        if (cutSameEditData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cutSameEditData.writeToParcel(dest, i);
        }
        dest.writeInt(this.mvTemplateWidth);
        dest.writeInt(this.mvTemplateHeight);
    }

    public final String getAiUploadEntrance() {
        return this.aiUploadEntrance;
    }

    public final ArrayList<ImportVideoInfo> getImportInfoList() {
        return this.importInfoList;
    }

    public final MvCreateVideoData getMvCreateVideoData() {
        return this.mvCreateVideoData;
    }

    public final CutSameEditData getMvCutSameData() {
        return this.mvCutSameData;
    }

    public final String getMvEntrance() {
        return this.mvEntrance;
    }

    public final MvMobData getMvMobData() {
        return this.mvMobData;
    }

    public final String getMvMusicId() {
        return this.mvMusicId;
    }

    public final String getMvMusicPath() {
        return this.mvMusicPath;
    }

    public final boolean getMvSaveOriginalMusic() {
        return this.mvSaveOriginalMusic;
    }

    public final int getMvTemplateHeight() {
        return this.mvTemplateHeight;
    }

    public final int getMvTemplateWidth() {
        return this.mvTemplateWidth;
    }

    public final String getSmartVideoModel() {
        return this.smartVideoModel;
    }

    public MvThemeCreationData() {
        this(null, null, null, false, null, null, null, null, null, null, 1080, 1920);
    }

    public final void commit() {
        SmartVideoModel smartVideoModel = this._smartVideoModel;
        if (smartVideoModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_smartVideoModel");
            smartVideoModel = null;
        }
        this.smartVideoModel = GsonUtil.toJson(smartVideoModel);
    }

    public final SmartVideoModel smartVideoModel() {
        SmartVideoModel smartVideoModel = this._smartVideoModel;
        if (smartVideoModel == null) {
            try {
                SmartVideoModel smartVideoModel2 = (SmartVideoModel) GsonUtil.fromJson(this.smartVideoModel, SmartVideoModel.class);
                if (smartVideoModel2 == null) {
                    smartVideoModel2 = new SmartVideoModel(new ArrayList(), new LinkedHashMap(), null, null, new ArrayList(), null, -1, false);
                }
                this._smartVideoModel = smartVideoModel2;
            } catch (Error e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi4.mvt", "smavimod", "java/lang/Error", ProfileManager.VERSION);
                this._smartVideoModel = new SmartVideoModel(new ArrayList(), new LinkedHashMap(), null, null, new ArrayList(), null, -1, false);
            }
            smartVideoModel = this._smartVideoModel;
            if (smartVideoModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_smartVideoModel");
                return null;
            }
        }
        return smartVideoModel;
    }

    public final void setAiUploadEntrance(String str) {
        this.aiUploadEntrance = str;
    }

    public final void setImportInfoList(ArrayList<ImportVideoInfo> arrayList) {
        this.importInfoList = arrayList;
    }

    public final void setMvCreateVideoData(MvCreateVideoData mvCreateVideoData) {
        this.mvCreateVideoData = mvCreateVideoData;
    }

    public final void setMvCutSameData(CutSameEditData cutSameEditData) {
        this.mvCutSameData = cutSameEditData;
    }

    public final void setMvEntrance(String str) {
        this.mvEntrance = str;
    }

    public final void setMvMobData(MvMobData mvMobData) {
        this.mvMobData = mvMobData;
    }

    public final void setMvMusicId(String str) {
        this.mvMusicId = str;
    }

    public final void setMvMusicPath(String str) {
        this.mvMusicPath = str;
    }

    public final void setMvSaveOriginalMusic(boolean z) {
        this.mvSaveOriginalMusic = z;
    }

    public final void setMvTemplateHeight(int i) {
        this.mvTemplateHeight = i;
    }

    public final void setMvTemplateWidth(int i) {
        this.mvTemplateWidth = i;
    }

    public final void setSmartVideoModel(String str) {
        this.smartVideoModel = str;
    }

    public MvThemeCreationData(String str, String str2, MvMobData mvMobData, boolean z, String str3, String str4, ArrayList<ImportVideoInfo> arrayList, String str5, MvCreateVideoData mvCreateVideoData, CutSameEditData cutSameEditData, int i, int i2) {
        this.mvEntrance = str;
        this.aiUploadEntrance = str2;
        this.mvMobData = mvMobData;
        this.mvSaveOriginalMusic = z;
        this.mvMusicPath = str3;
        this.mvMusicId = str4;
        this.importInfoList = arrayList;
        this.smartVideoModel = str5;
        this.mvCreateVideoData = mvCreateVideoData;
        this.mvCutSameData = cutSameEditData;
        this.mvTemplateWidth = i;
        this.mvTemplateHeight = i2;
    }
}
