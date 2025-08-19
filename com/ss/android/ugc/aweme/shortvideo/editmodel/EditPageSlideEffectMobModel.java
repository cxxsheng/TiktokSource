package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcRecordParams;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EditPageSlideEffectMobModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditPageSlideEffectMobModel> CREATOR = new Parcelable.Creator<EditPageSlideEffectMobModel>() { // from class: X.0GJO
        @Override // android.os.Parcelable.Creator
        public final EditPageSlideEffectMobModel[] newArray(int i) {
            return new EditPageSlideEffectMobModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditPageSlideEffectMobModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            AICreationEditModel aICreationEditModelCreateFromParcel;
            boolean z4;
            AIGCMobData aIGCMobDataCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            Effect effect = (Effect) parcel.readParcelable(EditPageSlideEffectMobModel.class.getClassLoader());
            String string7 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string8 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String string15 = parcel.readString();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            AigcRecordParams aigcRecordParamsCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                aICreationEditModelCreateFromParcel = null;
            } else {
                aICreationEditModelCreateFromParcel = AICreationEditModel.CREATOR.createFromParcel(parcel);
            }
            AICreationEditModel aICreationEditModel = aICreationEditModelCreateFromParcel;
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() == 0) {
                aIGCMobDataCreateFromParcel = null;
            } else {
                aIGCMobDataCreateFromParcel = AIGCMobData.CREATOR.createFromParcel(parcel);
            }
            AIGCMobData aIGCMobData = aIGCMobDataCreateFromParcel;
            if (parcel.readInt() != 0) {
                aigcRecordParamsCreateFromParcel = AigcRecordParams.CREATOR.createFromParcel(parcel);
            }
            return new EditPageSlideEffectMobModel(string, string2, string3, string4, string5, string6, effect, string7, z, string8, arrayListCreateStringArrayList, string9, string10, string11, string12, string13, string14, z2, string15, z3, aICreationEditModel, z4, aIGCMobData, aigcRecordParamsCreateFromParcel);
        }
    };

    @SerializedName("ai_creation_edit_model")
    public AICreationEditModel aiCreationEditModel;

    @SerializedName("ai_creation_selected_img_path")
    public String aiCreationSelectedImgPath;

    @SerializedName("ai_entrance")
    public String aiEntrance;

    @SerializedName("aigc_create_way")
    public String aigcCreateWay;

    @SerializedName("aigc_mob_data")
    public final AIGCMobData aigcMobData;

    @SerializedName("aigc_record_params")
    public AigcRecordParams aigcRecordParams;

    @SerializedName("customized_keywords")
    public List<String> customizedKeywords;

    @SerializedName("customized_keywords_pass_check")
    public boolean customizedKeywordsPassCheck;

    @SerializedName("customized_prop_cover_path")
    public String customizedPropCoverPath;

    @SerializedName("customized_prop_icon_path")
    public String customizedPropIconPath;

    @SerializedName("customized_prop_id")
    public String customizedPropId;

    @SerializedName("customized_prop_path")
    public String customizedPropPath;

    @SerializedName("effect")
    public Effect effect;

    @SerializedName("effect_list_string")
    public String effectListString;

    @SerializedName("effect_uuid_in_nle")
    public String effectUUidInNle;

    @SerializedName("from_prop_id")
    public String fromPropId;

    @SerializedName("is_ai_creation_for_save")
    public boolean isAICreationForSave;

    @SerializedName("is_aigc_prop")
    public boolean isAICreationProp;

    @SerializedName("is_edit_change_default_prop")
    public boolean isEditChangeDefaultProp;

    @SerializedName("prop_impr_position")
    public String propImprPosition;

    @SerializedName("prop_select_from")
    public String propSelectedFrom;

    @SerializedName("effect_provider")
    public String provider;

    @SerializedName("prop_tab_type")
    public String tabType;

    @SerializedName("template_id")
    public String templateId;

    public final EditPageSlideEffectMobModel copy(String str, String str2, String str3, String str4, String str5, String str6, Effect effect, String str7, boolean z, String str8, List<String> list, String str9, String str10, String str11, String str12, String str13, String str14, boolean z2, String str15, boolean z3, AICreationEditModel aICreationEditModel, boolean z4, AIGCMobData aIGCMobData, AigcRecordParams aigcRecordParams) {
        return new EditPageSlideEffectMobModel(str, str2, str3, str4, str5, str6, effect, str7, z, str8, list, str9, str10, str11, str12, str13, str14, z2, str15, z3, aICreationEditModel, z4, aIGCMobData, aigcRecordParams);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditPageSlideEffectMobModel)) {
            return false;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) obj;
        return Intrinsics.areEqual(this.propSelectedFrom, editPageSlideEffectMobModel.propSelectedFrom) && Intrinsics.areEqual(this.propImprPosition, editPageSlideEffectMobModel.propImprPosition) && Intrinsics.areEqual(this.effectListString, editPageSlideEffectMobModel.effectListString) && Intrinsics.areEqual(this.effectUUidInNle, editPageSlideEffectMobModel.effectUUidInNle) && Intrinsics.areEqual(this.tabType, editPageSlideEffectMobModel.tabType) && Intrinsics.areEqual(this.provider, editPageSlideEffectMobModel.provider) && Intrinsics.areEqual(this.effect, editPageSlideEffectMobModel.effect) && Intrinsics.areEqual(this.aiEntrance, editPageSlideEffectMobModel.aiEntrance) && this.isAICreationProp == editPageSlideEffectMobModel.isAICreationProp && Intrinsics.areEqual(this.templateId, editPageSlideEffectMobModel.templateId) && Intrinsics.areEqual(this.customizedKeywords, editPageSlideEffectMobModel.customizedKeywords) && Intrinsics.areEqual(this.customizedPropId, editPageSlideEffectMobModel.customizedPropId) && Intrinsics.areEqual(this.customizedPropIconPath, editPageSlideEffectMobModel.customizedPropIconPath) && Intrinsics.areEqual(this.customizedPropPath, editPageSlideEffectMobModel.customizedPropPath) && Intrinsics.areEqual(this.customizedPropCoverPath, editPageSlideEffectMobModel.customizedPropCoverPath) && Intrinsics.areEqual(this.aigcCreateWay, editPageSlideEffectMobModel.aigcCreateWay) && Intrinsics.areEqual(this.fromPropId, editPageSlideEffectMobModel.fromPropId) && this.customizedKeywordsPassCheck == editPageSlideEffectMobModel.customizedKeywordsPassCheck && Intrinsics.areEqual(this.aiCreationSelectedImgPath, editPageSlideEffectMobModel.aiCreationSelectedImgPath) && this.isAICreationForSave == editPageSlideEffectMobModel.isAICreationForSave && Intrinsics.areEqual(this.aiCreationEditModel, editPageSlideEffectMobModel.aiCreationEditModel) && this.isEditChangeDefaultProp == editPageSlideEffectMobModel.isEditChangeDefaultProp && Intrinsics.areEqual(this.aigcMobData, editPageSlideEffectMobModel.aigcMobData) && Intrinsics.areEqual(this.aigcRecordParams, editPageSlideEffectMobModel.aigcRecordParams);
    }

    public int hashCode() {
        String str = this.propSelectedFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.propImprPosition;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.effectListString;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.effectUUidInNle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tabType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.provider;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Effect effect = this.effect;
        int iHashCode7 = (iHashCode6 + (effect == null ? 0 : effect.hashCode())) * 31;
        String str7 = this.aiEntrance;
        int iHashCode8 = (((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.isAICreationProp ? 1231 : 1237)) * 31;
        String str8 = this.templateId;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<String> list = this.customizedKeywords;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        String str9 = this.customizedPropId;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.customizedPropIconPath;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.customizedPropPath;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.customizedPropCoverPath;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.aigcCreateWay;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.fromPropId;
        int iHashCode16 = (((iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31) + (this.customizedKeywordsPassCheck ? 1231 : 1237)) * 31;
        String str15 = this.aiCreationSelectedImgPath;
        int iHashCode17 = (((iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31) + (this.isAICreationForSave ? 1231 : 1237)) * 31;
        AICreationEditModel aICreationEditModel = this.aiCreationEditModel;
        int iHashCode18 = (((iHashCode17 + (aICreationEditModel == null ? 0 : aICreationEditModel.hashCode())) * 31) + (this.isEditChangeDefaultProp ? 1231 : 1237)) * 31;
        AIGCMobData aIGCMobData = this.aigcMobData;
        int iHashCode19 = (iHashCode18 + (aIGCMobData == null ? 0 : aIGCMobData.hashCode())) * 31;
        AigcRecordParams aigcRecordParams = this.aigcRecordParams;
        return iHashCode19 + (aigcRecordParams != null ? aigcRecordParams.hashCode() : 0);
    }

    public String toString() {
        return "EditPageSlideEffectMobModel(propSelectedFrom=" + this.propSelectedFrom + ", propImprPosition=" + this.propImprPosition + ", effectListString=" + this.effectListString + ", effectUUidInNle=" + this.effectUUidInNle + ", tabType=" + this.tabType + ", provider=" + this.provider + ", effect=" + this.effect + ", aiEntrance=" + this.aiEntrance + ", isAICreationProp=" + this.isAICreationProp + ", templateId=" + this.templateId + ", customizedKeywords=" + this.customizedKeywords + ", customizedPropId=" + this.customizedPropId + ", customizedPropIconPath=" + this.customizedPropIconPath + ", customizedPropPath=" + this.customizedPropPath + ", customizedPropCoverPath=" + this.customizedPropCoverPath + ", aigcCreateWay=" + this.aigcCreateWay + ", fromPropId=" + this.fromPropId + ", customizedKeywordsPassCheck=" + this.customizedKeywordsPassCheck + ", aiCreationSelectedImgPath=" + this.aiCreationSelectedImgPath + ", isAICreationForSave=" + this.isAICreationForSave + ", aiCreationEditModel=" + this.aiCreationEditModel + ", isEditChangeDefaultProp=" + this.isEditChangeDefaultProp + ", aigcMobData=" + this.aigcMobData + ", aigcRecordParams=" + this.aigcRecordParams + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.propSelectedFrom);
        dest.writeString(this.propImprPosition);
        dest.writeString(this.effectListString);
        dest.writeString(this.effectUUidInNle);
        dest.writeString(this.tabType);
        dest.writeString(this.provider);
        dest.writeParcelable(this.effect, i);
        dest.writeString(this.aiEntrance);
        dest.writeInt(this.isAICreationProp ? 1 : 0);
        dest.writeString(this.templateId);
        dest.writeStringList(this.customizedKeywords);
        dest.writeString(this.customizedPropId);
        dest.writeString(this.customizedPropIconPath);
        dest.writeString(this.customizedPropPath);
        dest.writeString(this.customizedPropCoverPath);
        dest.writeString(this.aigcCreateWay);
        dest.writeString(this.fromPropId);
        dest.writeInt(this.customizedKeywordsPassCheck ? 1 : 0);
        dest.writeString(this.aiCreationSelectedImgPath);
        dest.writeInt(this.isAICreationForSave ? 1 : 0);
        AICreationEditModel aICreationEditModel = this.aiCreationEditModel;
        if (aICreationEditModel == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aICreationEditModel.writeToParcel(dest, i);
        }
        dest.writeInt(this.isEditChangeDefaultProp ? 1 : 0);
        AIGCMobData aIGCMobData = this.aigcMobData;
        if (aIGCMobData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aIGCMobData.writeToParcel(dest, i);
        }
        AigcRecordParams aigcRecordParams = this.aigcRecordParams;
        if (aigcRecordParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcRecordParams.writeToParcel(dest, i);
        }
    }

    public final AICreationEditModel getAiCreationEditModel() {
        return this.aiCreationEditModel;
    }

    public final String getAiCreationSelectedImgPath() {
        return this.aiCreationSelectedImgPath;
    }

    public final String getAiEntrance() {
        return this.aiEntrance;
    }

    public final String getAigcCreateWay() {
        return this.aigcCreateWay;
    }

    public final AIGCMobData getAigcMobData() {
        return this.aigcMobData;
    }

    public final AigcRecordParams getAigcRecordParams() {
        return this.aigcRecordParams;
    }

    public final List<String> getCustomizedKeywords() {
        return this.customizedKeywords;
    }

    public final boolean getCustomizedKeywordsPassCheck() {
        return this.customizedKeywordsPassCheck;
    }

    public final String getCustomizedPropCoverPath() {
        return this.customizedPropCoverPath;
    }

    public final String getCustomizedPropIconPath() {
        return this.customizedPropIconPath;
    }

    public final String getCustomizedPropId() {
        return this.customizedPropId;
    }

    public final String getCustomizedPropPath() {
        return this.customizedPropPath;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final String getEffectListString() {
        return this.effectListString;
    }

    public final String getEffectUUidInNle() {
        return this.effectUUidInNle;
    }

    public final String getFromPropId() {
        return this.fromPropId;
    }

    public final String getPropImprPosition() {
        return this.propImprPosition;
    }

    public final String getPropSelectedFrom() {
        return this.propSelectedFrom;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getTabType() {
        return this.tabType;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final boolean isAICreationForSave() {
        return this.isAICreationForSave;
    }

    public final boolean isAICreationProp() {
        return this.isAICreationProp;
    }

    public final boolean isEditChangeDefaultProp() {
        return this.isEditChangeDefaultProp;
    }

    public EditPageSlideEffectMobModel() {
        this("", "", "", "", "", "", null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null);
    }

    public final void setAICreationForSave(boolean z) {
        this.isAICreationForSave = z;
    }

    public final void setAICreationProp(boolean z) {
        this.isAICreationProp = z;
    }

    public final void setAiCreationEditModel(AICreationEditModel aICreationEditModel) {
        this.aiCreationEditModel = aICreationEditModel;
    }

    public final void setAiCreationSelectedImgPath(String str) {
        this.aiCreationSelectedImgPath = str;
    }

    public final void setAiEntrance(String str) {
        this.aiEntrance = str;
    }

    public final void setAigcCreateWay(String str) {
        this.aigcCreateWay = str;
    }

    public final void setAigcRecordParams(AigcRecordParams aigcRecordParams) {
        this.aigcRecordParams = aigcRecordParams;
    }

    public final void setCustomizedKeywords(List<String> list) {
        this.customizedKeywords = list;
    }

    public final void setCustomizedKeywordsPassCheck(boolean z) {
        this.customizedKeywordsPassCheck = z;
    }

    public final void setCustomizedPropCoverPath(String str) {
        this.customizedPropCoverPath = str;
    }

    public final void setCustomizedPropIconPath(String str) {
        this.customizedPropIconPath = str;
    }

    public final void setCustomizedPropId(String str) {
        this.customizedPropId = str;
    }

    public final void setCustomizedPropPath(String str) {
        this.customizedPropPath = str;
    }

    public final void setEditChangeDefaultProp(boolean z) {
        this.isEditChangeDefaultProp = z;
    }

    public final void setEffect(Effect effect) {
        this.effect = effect;
    }

    public final void setEffectListString(String str) {
        this.effectListString = str;
    }

    public final void setEffectUUidInNle(String str) {
        this.effectUUidInNle = str;
    }

    public final void setFromPropId(String str) {
        this.fromPropId = str;
    }

    public final void setPropImprPosition(String str) {
        this.propImprPosition = str;
    }

    public final void setPropSelectedFrom(String str) {
        this.propSelectedFrom = str;
    }

    public final void setProvider(String str) {
        this.provider = str;
    }

    public final void setTabType(String str) {
        this.tabType = str;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public EditPageSlideEffectMobModel(String str, String str2, String str3, String str4, String str5, String str6, Effect effect, String str7, boolean z, String str8, List<String> list, String str9, String str10, String str11, String str12, String str13, String str14, boolean z2, String str15, boolean z3, AICreationEditModel aICreationEditModel, boolean z4, AIGCMobData aIGCMobData, AigcRecordParams aigcRecordParams) {
        this.propSelectedFrom = str;
        this.propImprPosition = str2;
        this.effectListString = str3;
        this.effectUUidInNle = str4;
        this.tabType = str5;
        this.provider = str6;
        this.effect = effect;
        this.aiEntrance = str7;
        this.isAICreationProp = z;
        this.templateId = str8;
        this.customizedKeywords = list;
        this.customizedPropId = str9;
        this.customizedPropIconPath = str10;
        this.customizedPropPath = str11;
        this.customizedPropCoverPath = str12;
        this.aigcCreateWay = str13;
        this.fromPropId = str14;
        this.customizedKeywordsPassCheck = z2;
        this.aiCreationSelectedImgPath = str15;
        this.isAICreationForSave = z3;
        this.aiCreationEditModel = aICreationEditModel;
        this.isEditChangeDefaultProp = z4;
        this.aigcMobData = aIGCMobData;
        this.aigcRecordParams = aigcRecordParams;
    }
}
