package com.ss.android.ugc.aweme.shortvideo.editmodel;

import X.C2401531It2;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class MvMobModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<MvMobModel> CREATOR = new Parcelable.Creator<MvMobModel>() { // from class: X.0GpY
        @Override // android.os.Parcelable.Creator
        public final MvMobModel[] newArray(int i) {
            return new MvMobModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MvMobModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Integer numValueOf;
            Integer numValueOf2;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            Integer numValueOf3 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string7 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            return new MvMobModel(string, string2, arrayListCreateStringArrayList, string3, string4, string5, string6, boolValueOf, string7, numValueOf, numValueOf2, string8, string9, z2, numValueOf3, parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("aigc_generated_mode")
    public String aigcGeneratedMode;

    @SerializedName("aigc_loading_type")
    public Integer aigcLoadingType;

    @SerializedName("from_mv_id")
    public String fromMVId;

    @SerializedName("from_mv_scene")
    public String fromMvScene;

    @SerializedName("from_mv_source")
    public String fromMvSource;

    @SerializedName("from_soft_mv_id")
    public List<String> fromSoftMvIds;

    @SerializedName("from_soft_mv_source")
    public String fromSoftMvSource;

    @SerializedName("is_multi_with_video_filming")
    public boolean isMultiWithVideoFilming;

    @SerializedName("is_portrait")
    public Boolean isPortrait;

    @SerializedName("live_cnt_active")
    public Integer liveCntActive;

    @SerializedName("live_cnt_total")
    public Integer liveCntTotal;

    @SerializedName("mv_scene")
    public String mvScene;

    @SerializedName("mv_source")
    public String mvSource;

    @SerializedName("one_click_panel_state")
    public String one_click_panel_state;

    @SerializedName("plus_icon_type")
    public String plusIconType;

    @SerializedName("template_provider")
    public String provider;

    @SerializedName("mv_ability")
    public String templateSubType;

    public final MvMobModel copy(String str, String str2, List<String> list, String str3, String str4, String str5, String str6, Boolean bool, String str7, Integer num, Integer num2, String str8, String str9, boolean z, Integer num3, String str10, String str11) {
        return new MvMobModel(str, str2, list, str3, str4, str5, str6, bool, str7, num, num2, str8, str9, z, num3, str10, str11);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MvMobModel)) {
            return false;
        }
        MvMobModel mvMobModel = (MvMobModel) obj;
        return Intrinsics.areEqual(this.fromMvSource, mvMobModel.fromMvSource) && Intrinsics.areEqual(this.fromMVId, mvMobModel.fromMVId) && Intrinsics.areEqual(this.fromSoftMvIds, mvMobModel.fromSoftMvIds) && Intrinsics.areEqual(this.fromSoftMvSource, mvMobModel.fromSoftMvSource) && Intrinsics.areEqual(this.mvSource, mvMobModel.mvSource) && Intrinsics.areEqual(this.one_click_panel_state, mvMobModel.one_click_panel_state) && Intrinsics.areEqual(this.templateSubType, mvMobModel.templateSubType) && Intrinsics.areEqual(this.isPortrait, mvMobModel.isPortrait) && Intrinsics.areEqual(this.fromMvScene, mvMobModel.fromMvScene) && Intrinsics.areEqual(this.liveCntTotal, mvMobModel.liveCntTotal) && Intrinsics.areEqual(this.liveCntActive, mvMobModel.liveCntActive) && Intrinsics.areEqual(this.plusIconType, mvMobModel.plusIconType) && Intrinsics.areEqual(this.provider, mvMobModel.provider) && this.isMultiWithVideoFilming == mvMobModel.isMultiWithVideoFilming && Intrinsics.areEqual(this.aigcLoadingType, mvMobModel.aigcLoadingType) && Intrinsics.areEqual(this.aigcGeneratedMode, mvMobModel.aigcGeneratedMode) && Intrinsics.areEqual(this.mvScene, mvMobModel.mvScene);
    }

    public int hashCode() {
        String str = this.fromMvSource;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fromMVId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.fromSoftMvIds;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.fromSoftMvSource;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mvSource;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.one_click_panel_state;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.templateSubType;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.isPortrait;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str7 = this.fromMvScene;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.liveCntTotal;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.liveCntActive;
        int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str8 = this.plusIconType;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.provider;
        int iHashCode13 = (((iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31) + (this.isMultiWithVideoFilming ? 1231 : 1237)) * 31;
        Integer num3 = this.aigcLoadingType;
        int iHashCode14 = (iHashCode13 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str10 = this.aigcGeneratedMode;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.mvScene;
        return iHashCode15 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return "MvMobModel(fromMvSource=" + this.fromMvSource + ", fromMVId=" + this.fromMVId + ", fromSoftMvIds=" + this.fromSoftMvIds + ", fromSoftMvSource=" + this.fromSoftMvSource + ", mvSource=" + this.mvSource + ", one_click_panel_state=" + this.one_click_panel_state + ", templateSubType=" + this.templateSubType + ", isPortrait=" + this.isPortrait + ", fromMvScene=" + this.fromMvScene + ", liveCntTotal=" + this.liveCntTotal + ", liveCntActive=" + this.liveCntActive + ", plusIconType=" + this.plusIconType + ", provider=" + this.provider + ", isMultiWithVideoFilming=" + this.isMultiWithVideoFilming + ", aigcLoadingType=" + this.aigcLoadingType + ", aigcGeneratedMode=" + this.aigcGeneratedMode + ", mvScene=" + this.mvScene + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.fromMvSource);
        dest.writeString(this.fromMVId);
        dest.writeStringList(this.fromSoftMvIds);
        dest.writeString(this.fromSoftMvSource);
        dest.writeString(this.mvSource);
        dest.writeString(this.one_click_panel_state);
        dest.writeString(this.templateSubType);
        Boolean bool = this.isPortrait;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.fromMvScene);
        Integer num = this.liveCntTotal;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.liveCntActive;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.plusIconType);
        dest.writeString(this.provider);
        dest.writeInt(this.isMultiWithVideoFilming ? 1 : 0);
        Integer num3 = this.aigcLoadingType;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        dest.writeString(this.aigcGeneratedMode);
        dest.writeString(this.mvScene);
    }

    public final String getAigcGeneratedMode() {
        return this.aigcGeneratedMode;
    }

    public final Integer getAigcLoadingType() {
        return this.aigcLoadingType;
    }

    public final String getFromMVId() {
        return this.fromMVId;
    }

    public final String getFromMvScene() {
        return this.fromMvScene;
    }

    public final String getFromMvSource() {
        return this.fromMvSource;
    }

    public final List<String> getFromSoftMvIds() {
        return this.fromSoftMvIds;
    }

    public final String getFromSoftMvSource() {
        return this.fromSoftMvSource;
    }

    public final Integer getLiveCntActive() {
        return this.liveCntActive;
    }

    public final Integer getLiveCntTotal() {
        return this.liveCntTotal;
    }

    public final String getMvScene() {
        return this.mvScene;
    }

    public final String getMvSource() {
        return this.mvSource;
    }

    public final String getOne_click_panel_state() {
        return this.one_click_panel_state;
    }

    public final String getPlusIconType() {
        return this.plusIconType;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getTemplateSubType() {
        return this.templateSubType;
    }

    public final boolean isMultiWithVideoFilming() {
        return this.isMultiWithVideoFilming;
    }

    public final Boolean isPortrait() {
        return this.isPortrait;
    }

    public MvMobModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null);
    }

    public final void setAigcGeneratedMode(String str) {
        this.aigcGeneratedMode = str;
    }

    public final void setAigcLoadingType(Integer num) {
        this.aigcLoadingType = num;
    }

    public final void setFromMVId(String str) {
        this.fromMVId = str;
    }

    public final void setFromMvScene(String str) {
        this.fromMvScene = str;
    }

    public final void setFromMvSource(String str) {
        this.fromMvSource = str;
    }

    public final void setFromSoftMvIds(List<String> list) {
        this.fromSoftMvIds = list;
    }

    public final void setFromSoftMvSource(String str) {
        this.fromSoftMvSource = str;
    }

    public final void setLiveCntActive(Integer num) {
        this.liveCntActive = num;
    }

    public final void setLiveCntTotal(Integer num) {
        this.liveCntTotal = num;
    }

    public final void setMultiWithVideoFilming(boolean z) {
        this.isMultiWithVideoFilming = z;
    }

    public final void setMvScene(String str) {
        this.mvScene = str;
    }

    public final void setMvSource(String str) {
        this.mvSource = str;
    }

    public final void setOne_click_panel_state(String str) {
        this.one_click_panel_state = str;
    }

    public final void setPlusIconType(String str) {
        this.plusIconType = str;
    }

    public final void setPortrait(Boolean bool) {
        this.isPortrait = bool;
    }

    public final void setProvider(String str) {
        this.provider = str;
    }

    public final void setTemplateSubType(String str) {
        this.templateSubType = str;
    }

    public final boolean isDefaultSoftMV(String str) {
        List<String> list;
        if (str == null || str.length() == 0 || (list = this.fromSoftMvIds) == null) {
            return false;
        }
        return list.contains(str);
    }

    public final boolean isInsertMV(String str) {
        if (str != null && str.length() != 0 && StringExtKt.isNotNullOrEmpty(this.fromMVId) && Intrinsics.areEqual(this.fromMVId, str)) {
            return true;
        }
        return false;
    }

    public final boolean isDefaultMV(String str) {
        if (str != null && str.length() != 0 && StringExtKt.isNotNullOrEmpty(this.fromMVId) && Intrinsics.areEqual(this.fromMVId, str)) {
            C2401531It2 c2401531It2 = PixelPlasticEnterFrom.Companion;
            String str2 = this.fromMvSource;
            c2401531It2.getClass();
            if (str2 != null) {
                for (Object obj : C2401531It2.LIZ()) {
                    PixelPlasticEnterFrom pixelPlasticEnterFrom = (PixelPlasticEnterFrom) obj;
                    if (Intrinsics.areEqual(pixelPlasticEnterFrom.getName(), str2) && pixelPlasticEnterFrom.isFollow()) {
                        if (obj != null) {
                            return true;
                        }
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public MvMobModel(String str, String str2, List<String> list, String str3, String str4, String str5, String str6, Boolean bool, String str7, Integer num, Integer num2, String str8, String str9, boolean z, Integer num3, String str10, String str11) {
        this.fromMvSource = str;
        this.fromMVId = str2;
        this.fromSoftMvIds = list;
        this.fromSoftMvSource = str3;
        this.mvSource = str4;
        this.one_click_panel_state = str5;
        this.templateSubType = str6;
        this.isPortrait = bool;
        this.fromMvScene = str7;
        this.liveCntTotal = num;
        this.liveCntActive = num2;
        this.plusIconType = str8;
        this.provider = str9;
        this.isMultiWithVideoFilming = z;
        this.aigcLoadingType = num3;
        this.aigcGeneratedMode = str10;
        this.mvScene = str11;
    }
}
