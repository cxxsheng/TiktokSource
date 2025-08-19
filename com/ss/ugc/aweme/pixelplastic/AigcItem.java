package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.coremedia.iso.boxes.UserBox;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcItem implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcItem> CREATOR = new Parcelable.Creator<AigcItem>() { // from class: X.0Flj
        @Override // android.os.Parcelable.Creator
        public final AigcItem[] newArray(int i) {
            return new AigcItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcItem createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            int i = parcel.readInt();
            String string10 = parcel.readString();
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
            return new AigcItem(string, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, string2, string3, string4, string5, string6, string7, string8, string9, i, string10, boolValueOf);
        }
    };

    @SerializedName("ai_portrait_list")
    public final List<String> aiPortraitList;

    @SerializedName("ai_type")
    public final int aiType;

    @SerializedName("aigc_create_role_type")
    public final String aigcCreateRoleType;

    @SerializedName("params")
    public final String aigcParams;

    @SerializedName("cache_rule_ignore_origin_path")
    public Boolean cacheRuleIgnoreOriginPath;

    @SerializedName("image_path_list")
    public List<String> imagePathList;

    @SerializedName("aigc_cover_img")
    public String preAigcCoverResult;

    @SerializedName("pre_aigc_id")
    public final String preAigcID;

    @SerializedName("pre_aigc_json")
    public String preAigcJson;

    @SerializedName("pre_aigc_path")
    public final String preAigcPath;

    @SerializedName("aigc_file_result")
    public String preAigcResult;

    @SerializedName("pre_aigc_text_result")
    public String preAigcTextResult;

    @SerializedName("presetKeyId")
    public String presetKeyId;

    @SerializedName(UserBox.TYPE)
    public final String uuid;

    public final AigcItem copy(String str, List<String> list, List<String> list2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, String str10, Boolean bool) {
        return new AigcItem(str, list, list2, str2, str3, str4, str5, str6, str7, str8, str9, i, str10, bool);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcItem)) {
            return false;
        }
        AigcItem aigcItem = (AigcItem) obj;
        return Intrinsics.areEqual(this.uuid, aigcItem.uuid) && Intrinsics.areEqual(this.imagePathList, aigcItem.imagePathList) && Intrinsics.areEqual(this.aiPortraitList, aigcItem.aiPortraitList) && Intrinsics.areEqual(this.preAigcID, aigcItem.preAigcID) && Intrinsics.areEqual(this.preAigcPath, aigcItem.preAigcPath) && Intrinsics.areEqual(this.preAigcJson, aigcItem.preAigcJson) && Intrinsics.areEqual(this.preAigcResult, aigcItem.preAigcResult) && Intrinsics.areEqual(this.preAigcCoverResult, aigcItem.preAigcCoverResult) && Intrinsics.areEqual(this.aigcParams, aigcItem.aigcParams) && Intrinsics.areEqual(this.preAigcTextResult, aigcItem.preAigcTextResult) && Intrinsics.areEqual(this.presetKeyId, aigcItem.presetKeyId) && this.aiType == aigcItem.aiType && Intrinsics.areEqual(this.aigcCreateRoleType, aigcItem.aigcCreateRoleType) && Intrinsics.areEqual(this.cacheRuleIgnoreOriginPath, aigcItem.cacheRuleIgnoreOriginPath);
    }

    public int hashCode() {
        String str = this.uuid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.imagePathList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.aiPortraitList;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.preAigcID;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.preAigcPath;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.preAigcJson;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.preAigcResult;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.preAigcCoverResult;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.aigcParams;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.preAigcTextResult;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.presetKeyId;
        int iHashCode11 = (((iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.aiType) * 31;
        String str10 = this.aigcCreateRoleType;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Boolean bool = this.cacheRuleIgnoreOriginPath;
        return iHashCode12 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "AigcItem(uuid=" + this.uuid + ", imagePathList=" + this.imagePathList + ", aiPortraitList=" + this.aiPortraitList + ", preAigcID=" + this.preAigcID + ", preAigcPath=" + this.preAigcPath + ", preAigcJson=" + this.preAigcJson + ", preAigcResult=" + this.preAigcResult + ", preAigcCoverResult=" + this.preAigcCoverResult + ", aigcParams=" + this.aigcParams + ", preAigcTextResult=" + this.preAigcTextResult + ", presetKeyId=" + this.presetKeyId + ", aiType=" + this.aiType + ", aigcCreateRoleType=" + this.aigcCreateRoleType + ", cacheRuleIgnoreOriginPath=" + this.cacheRuleIgnoreOriginPath + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.uuid);
        dest.writeStringList(this.imagePathList);
        dest.writeStringList(this.aiPortraitList);
        dest.writeString(this.preAigcID);
        dest.writeString(this.preAigcPath);
        dest.writeString(this.preAigcJson);
        dest.writeString(this.preAigcResult);
        dest.writeString(this.preAigcCoverResult);
        dest.writeString(this.aigcParams);
        dest.writeString(this.preAigcTextResult);
        dest.writeString(this.presetKeyId);
        dest.writeInt(this.aiType);
        dest.writeString(this.aigcCreateRoleType);
        Boolean bool = this.cacheRuleIgnoreOriginPath;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final List<String> getAiPortraitList() {
        return this.aiPortraitList;
    }

    public final int getAiType() {
        return this.aiType;
    }

    public final String getAigcCreateRoleType() {
        return this.aigcCreateRoleType;
    }

    public final String getAigcParams() {
        return this.aigcParams;
    }

    public final Boolean getCacheRuleIgnoreOriginPath() {
        return this.cacheRuleIgnoreOriginPath;
    }

    public final List<String> getImagePathList() {
        return this.imagePathList;
    }

    public final String getPreAigcCoverResult() {
        return this.preAigcCoverResult;
    }

    public final String getPreAigcID() {
        return this.preAigcID;
    }

    public final String getPreAigcJson() {
        return this.preAigcJson;
    }

    public final String getPreAigcPath() {
        return this.preAigcPath;
    }

    public final String getPreAigcResult() {
        return this.preAigcResult;
    }

    public final String getPreAigcTextResult() {
        return this.preAigcTextResult;
    }

    public final String getPresetKeyId() {
        return this.presetKeyId;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final boolean aigcPortrait() {
        return Intrinsics.areEqual(this.aigcCreateRoleType, "aigc_role");
    }

    public AigcItem() {
        this("", null, null, null, null, null, null, null, null, null, "", -1, null, Boolean.FALSE);
    }

    public final void setCacheRuleIgnoreOriginPath(Boolean bool) {
        this.cacheRuleIgnoreOriginPath = bool;
    }

    public final void setImagePathList(List<String> list) {
        this.imagePathList = list;
    }

    public final void setPreAigcCoverResult(String str) {
        this.preAigcCoverResult = str;
    }

    public final void setPreAigcJson(String str) {
        this.preAigcJson = str;
    }

    public final void setPreAigcResult(String str) {
        this.preAigcResult = str;
    }

    public final void setPreAigcTextResult(String str) {
        this.preAigcTextResult = str;
    }

    public final void setPresetKeyId(String str) {
        this.presetKeyId = str;
    }

    public AigcItem(String str, List<String> list, List<String> list2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, String str10, Boolean bool) {
        this.uuid = str;
        this.imagePathList = list;
        this.aiPortraitList = list2;
        this.preAigcID = str2;
        this.preAigcPath = str3;
        this.preAigcJson = str4;
        this.preAigcResult = str5;
        this.preAigcCoverResult = str6;
        this.aigcParams = str7;
        this.preAigcTextResult = str8;
        this.presetKeyId = str9;
        this.aiType = i;
        this.aigcCreateRoleType = str10;
        this.cacheRuleIgnoreOriginPath = bool;
    }
}
