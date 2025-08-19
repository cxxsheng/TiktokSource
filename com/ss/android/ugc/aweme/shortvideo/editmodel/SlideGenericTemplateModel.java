package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateInfoGCC;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlotInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.TemplateMusicInfo;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.pixelplastic.PixelMaterialGCC;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SlideGenericTemplateModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<SlideGenericTemplateModel> CREATOR = new Parcelable.Creator<SlideGenericTemplateModel>() { // from class: X.0Gk8
        @Override // android.os.Parcelable.Creator
        public final SlideGenericTemplateModel[] newArray(int i) {
            return new SlideGenericTemplateModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SlideGenericTemplateModel createFromParcel(Parcel parcel) {
            Long lValueOf;
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            ArrayList arrayList;
            Integer numValueOf;
            MvMobModel mvMobModelCreateFromParcel;
            boolean z5;
            boolean z6;
            Boolean boolValueOf;
            boolean z7;
            ArrayList arrayList2;
            boolean z8;
            Boolean boolValueOf2;
            AigcTemplateInfoGCC aigcTemplateInfoGCCCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i = parcel.readInt();
            String string8 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(parcel.readParcelable(SlideGenericTemplateModel.class.getClassLoader()));
                }
            }
            String string9 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            if (parcel.readInt() == 0) {
                mvMobModelCreateFromParcel = null;
            } else {
                mvMobModelCreateFromParcel = MvMobModel.CREATOR.createFromParcel(parcel);
            }
            MvMobModel mvMobModel = mvMobModelCreateFromParcel;
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            String string16 = parcel.readString();
            GenericTemplateSubType genericTemplateSubTypeValueOf = GenericTemplateSubType.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolValueOf = Boolean.valueOf(z6);
            }
            TemplateMusicInfo templateMusicInfoCreateFromParcel = TemplateMusicInfo.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i4 = parcel.readInt();
                arrayList2 = new ArrayList(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    arrayList2.add(SlotInfo.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolValueOf2 = Boolean.valueOf(z8);
            }
            if (parcel.readInt() == 0) {
                aigcTemplateInfoGCCCreateFromParcel = null;
            } else {
                aigcTemplateInfoGCCCreateFromParcel = AigcTemplateInfoGCC.CREATOR.createFromParcel(parcel);
            }
            return new SlideGenericTemplateModel(string, string2, lValueOf, z, z2, z3, string3, string4, string5, string6, string7, z4, i, string8, arrayList, string9, numValueOf, string10, string11, string12, string13, mvMobModel, string14, string15, string16, genericTemplateSubTypeValueOf, z5, boolValueOf, templateMusicInfoCreateFromParcel, z7, arrayList2, boolValueOf2, aigcTemplateInfoGCCCreateFromParcel);
        }
    };

    @SerializedName("aigc_template_info")
    public AigcTemplateInfoGCC aigcTemplateInfo;

    @SerializedName("category_id")
    public String categoryId;

    @SerializedName("category_name")
    public String categoryName;

    @SerializedName("convert_to_clips")
    public boolean convertToClips;
    public transient Effect effect;

    @SerializedName("from_mv_id")
    public String fromMVId;

    @SerializedName("generic_template_str")
    public String genericTemplateStr;

    @SerializedName("impr_position")
    public String imprPosition;

    @SerializedName("is_applied")
    public boolean isApplied;

    @SerializedName("is_business")
    public boolean isBusiness;

    @SerializedName("is_fusion_a2b")
    public Boolean isFusionA2B;

    @SerializedName("is_music_beat")
    public boolean isMusicBeat;

    @SerializedName("last_select_category_id")
    public String lastSelectCategoryId;

    @SerializedName("last_select_category_name")
    public String lastSelectCategoryName;

    @SerializedName("last_select_template_id")
    public String lastSelectTemplateId;

    @SerializedName("multi_template")
    public Boolean multi_template;

    @SerializedName("music_id")
    public String musicId;

    @SerializedName("mv_mob_model")
    public MvMobModel mvMobModel;

    @SerializedName("mv_slot_cnt")
    public Integer mvSlotCnt;

    @SerializedName("mv_source")
    public String mvSource;

    @SerializedName("pixel_material")
    public List<PixelMaterialGCC> pixelMaterialGCC;
    public transient String preCategoryId;
    public transient Effect preEffect;

    @SerializedName("pre_use_generic_template")
    public boolean preUseGenericTemplate;

    @SerializedName("prop_selected_from")
    public String propSelectedFrom;

    @SerializedName("request_id")
    public String requestId;

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    @SerializedName("search_method")
    public String searchMethod;

    @SerializedName("slot_info")
    public List<SlotInfo> slotInfo;

    @SerializedName("template_id")
    public String templateId;

    @SerializedName("template_loki_id")
    public String templateLokiId;

    @SerializedName("template_music_info")
    public TemplateMusicInfo templateMusicInfo;

    @SerializedName("template_name")
    public String templateName;

    @SerializedName("template_sub_type")
    public GenericTemplateSubType templateSubType;

    @SerializedName("type")
    public Long type;

    @SerializedName("use_generic_template")
    public boolean useGenericTemplate;

    public final SlideGenericTemplateModel copy(String str, String str2, Long l, boolean z, boolean z2, boolean z3, String str3, String str4, String str5, String str6, String str7, boolean z4, int i, String str8, List<PixelMaterialGCC> list, String str9, Integer num, String str10, String str11, String str12, String str13, MvMobModel mvMobModel, String str14, String str15, String str16, GenericTemplateSubType templateSubType, boolean z5, Boolean bool, TemplateMusicInfo templateMusicInfo, boolean z6, List<SlotInfo> list2, Boolean bool2, AigcTemplateInfoGCC aigcTemplateInfoGCC) {
        Intrinsics.checkNotNullParameter(templateSubType, "templateSubType");
        Intrinsics.checkNotNullParameter(templateMusicInfo, "templateMusicInfo");
        return new SlideGenericTemplateModel(str, str2, l, z, z2, z3, str3, str4, str5, str6, str7, z4, i, str8, list, str9, num, str10, str11, str12, str13, mvMobModel, str14, str15, str16, templateSubType, z5, bool, templateMusicInfo, z6, list2, bool2, aigcTemplateInfoGCC);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SlideGenericTemplateModel)) {
            return false;
        }
        SlideGenericTemplateModel slideGenericTemplateModel = (SlideGenericTemplateModel) obj;
        return Intrinsics.areEqual(this.templateId, slideGenericTemplateModel.templateId) && Intrinsics.areEqual(this.templateName, slideGenericTemplateModel.templateName) && Intrinsics.areEqual(this.type, slideGenericTemplateModel.type) && this.useGenericTemplate == slideGenericTemplateModel.useGenericTemplate && this.preUseGenericTemplate == slideGenericTemplateModel.preUseGenericTemplate && this.isBusiness == slideGenericTemplateModel.isBusiness && Intrinsics.areEqual(this.genericTemplateStr, slideGenericTemplateModel.genericTemplateStr) && Intrinsics.areEqual(this.musicId, slideGenericTemplateModel.musicId) && Intrinsics.areEqual(this.requestId, slideGenericTemplateModel.requestId) && Intrinsics.areEqual(this.imprPosition, slideGenericTemplateModel.imprPosition) && Intrinsics.areEqual(this.propSelectedFrom, slideGenericTemplateModel.propSelectedFrom) && this.convertToClips == slideGenericTemplateModel.convertToClips && this.scene == slideGenericTemplateModel.scene && Intrinsics.areEqual(this.templateLokiId, slideGenericTemplateModel.templateLokiId) && Intrinsics.areEqual(this.pixelMaterialGCC, slideGenericTemplateModel.pixelMaterialGCC) && Intrinsics.areEqual(this.fromMVId, slideGenericTemplateModel.fromMVId) && Intrinsics.areEqual(this.mvSlotCnt, slideGenericTemplateModel.mvSlotCnt) && Intrinsics.areEqual(this.categoryId, slideGenericTemplateModel.categoryId) && Intrinsics.areEqual(this.categoryName, slideGenericTemplateModel.categoryName) && Intrinsics.areEqual(this.searchMethod, slideGenericTemplateModel.searchMethod) && Intrinsics.areEqual(this.mvSource, slideGenericTemplateModel.mvSource) && Intrinsics.areEqual(this.mvMobModel, slideGenericTemplateModel.mvMobModel) && Intrinsics.areEqual(this.lastSelectCategoryId, slideGenericTemplateModel.lastSelectCategoryId) && Intrinsics.areEqual(this.lastSelectCategoryName, slideGenericTemplateModel.lastSelectCategoryName) && Intrinsics.areEqual(this.lastSelectTemplateId, slideGenericTemplateModel.lastSelectTemplateId) && this.templateSubType == slideGenericTemplateModel.templateSubType && this.isApplied == slideGenericTemplateModel.isApplied && Intrinsics.areEqual(this.multi_template, slideGenericTemplateModel.multi_template) && Intrinsics.areEqual(this.templateMusicInfo, slideGenericTemplateModel.templateMusicInfo) && this.isMusicBeat == slideGenericTemplateModel.isMusicBeat && Intrinsics.areEqual(this.slotInfo, slideGenericTemplateModel.slotInfo) && Intrinsics.areEqual(this.isFusionA2B, slideGenericTemplateModel.isFusionA2B) && Intrinsics.areEqual(this.aigcTemplateInfo, slideGenericTemplateModel.aigcTemplateInfo);
    }

    public int hashCode() {
        String str = this.templateId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.templateName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.type;
        int iHashCode3 = (((((((iHashCode2 + (l == null ? 0 : l.hashCode())) * 31) + (this.useGenericTemplate ? 1231 : 1237)) * 31) + (this.preUseGenericTemplate ? 1231 : 1237)) * 31) + (this.isBusiness ? 1231 : 1237)) * 31;
        String str3 = this.genericTemplateStr;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.musicId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.requestId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.imprPosition;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.propSelectedFrom;
        int iHashCode8 = (((((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.convertToClips ? 1231 : 1237)) * 31) + this.scene) * 31;
        String str8 = this.templateLokiId;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<PixelMaterialGCC> list = this.pixelMaterialGCC;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        String str9 = this.fromMVId;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num = this.mvSlotCnt;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        String str10 = this.categoryId;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.categoryName;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.searchMethod;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.mvSource;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        MvMobModel mvMobModel = this.mvMobModel;
        int iHashCode17 = (iHashCode16 + (mvMobModel == null ? 0 : mvMobModel.hashCode())) * 31;
        String str14 = this.lastSelectCategoryId;
        int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.lastSelectCategoryName;
        int iHashCode19 = (iHashCode18 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.lastSelectTemplateId;
        int iHashCode20 = (((((iHashCode19 + (str16 == null ? 0 : str16.hashCode())) * 31) + this.templateSubType.hashCode()) * 31) + (this.isApplied ? 1231 : 1237)) * 31;
        Boolean bool = this.multi_template;
        int iHashCode21 = (((((iHashCode20 + (bool == null ? 0 : bool.hashCode())) * 31) + this.templateMusicInfo.hashCode()) * 31) + (this.isMusicBeat ? 1231 : 1237)) * 31;
        List<SlotInfo> list2 = this.slotInfo;
        int iHashCode22 = (iHashCode21 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool2 = this.isFusionA2B;
        int iHashCode23 = (iHashCode22 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        AigcTemplateInfoGCC aigcTemplateInfoGCC = this.aigcTemplateInfo;
        return iHashCode23 + (aigcTemplateInfoGCC != null ? aigcTemplateInfoGCC.hashCode() : 0);
    }

    public String toString() {
        return "SlideGenericTemplateModel(templateId=" + this.templateId + ", templateName=" + this.templateName + ", type=" + this.type + ", useGenericTemplate=" + this.useGenericTemplate + ", preUseGenericTemplate=" + this.preUseGenericTemplate + ", isBusiness=" + this.isBusiness + ", genericTemplateStr=" + this.genericTemplateStr + ", musicId=" + this.musicId + ", requestId=" + this.requestId + ", imprPosition=" + this.imprPosition + ", propSelectedFrom=" + this.propSelectedFrom + ", convertToClips=" + this.convertToClips + ", scene=" + this.scene + ", templateLokiId=" + this.templateLokiId + ", pixelMaterialGCC=" + this.pixelMaterialGCC + ", fromMVId=" + this.fromMVId + ", mvSlotCnt=" + this.mvSlotCnt + ", categoryId=" + this.categoryId + ", categoryName=" + this.categoryName + ", searchMethod=" + this.searchMethod + ", mvSource=" + this.mvSource + ", mvMobModel=" + this.mvMobModel + ", lastSelectCategoryId=" + this.lastSelectCategoryId + ", lastSelectCategoryName=" + this.lastSelectCategoryName + ", lastSelectTemplateId=" + this.lastSelectTemplateId + ", templateSubType=" + this.templateSubType + ", isApplied=" + this.isApplied + ", multi_template=" + this.multi_template + ", templateMusicInfo=" + this.templateMusicInfo + ", isMusicBeat=" + this.isMusicBeat + ", slotInfo=" + this.slotInfo + ", isFusionA2B=" + this.isFusionA2B + ", aigcTemplateInfo=" + this.aigcTemplateInfo + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.templateId);
        dest.writeString(this.templateName);
        Long l = this.type;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeInt(this.useGenericTemplate ? 1 : 0);
        dest.writeInt(this.preUseGenericTemplate ? 1 : 0);
        dest.writeInt(this.isBusiness ? 1 : 0);
        dest.writeString(this.genericTemplateStr);
        dest.writeString(this.musicId);
        dest.writeString(this.requestId);
        dest.writeString(this.imprPosition);
        dest.writeString(this.propSelectedFrom);
        dest.writeInt(this.convertToClips ? 1 : 0);
        dest.writeInt(this.scene);
        dest.writeString(this.templateLokiId);
        List<PixelMaterialGCC> list = this.pixelMaterialGCC;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<PixelMaterialGCC> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        dest.writeString(this.fromMVId);
        Integer num = this.mvSlotCnt;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.categoryId);
        dest.writeString(this.categoryName);
        dest.writeString(this.searchMethod);
        dest.writeString(this.mvSource);
        MvMobModel mvMobModel = this.mvMobModel;
        if (mvMobModel == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            mvMobModel.writeToParcel(dest, i);
        }
        dest.writeString(this.lastSelectCategoryId);
        dest.writeString(this.lastSelectCategoryName);
        dest.writeString(this.lastSelectTemplateId);
        dest.writeString(this.templateSubType.name());
        dest.writeInt(this.isApplied ? 1 : 0);
        Boolean bool = this.multi_template;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        this.templateMusicInfo.writeToParcel(dest, i);
        dest.writeInt(this.isMusicBeat ? 1 : 0);
        List<SlotInfo> list2 = this.slotInfo;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<SlotInfo> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, i);
            }
        }
        Boolean bool2 = this.isFusionA2B;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        AigcTemplateInfoGCC aigcTemplateInfoGCC = this.aigcTemplateInfo;
        if (aigcTemplateInfoGCC == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcTemplateInfoGCC.writeToParcel(dest, i);
        }
    }

    public final AigcTemplateInfoGCC getAigcTemplateInfo() {
        return this.aigcTemplateInfo;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final boolean getConvertToClips() {
        return this.convertToClips;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final String getFromMVId() {
        return this.fromMVId;
    }

    public final String getGenericTemplateStr() {
        return this.genericTemplateStr;
    }

    public final String getImprPosition() {
        return this.imprPosition;
    }

    public final String getLastSelectCategoryId() {
        return this.lastSelectCategoryId;
    }

    public final String getLastSelectCategoryName() {
        return this.lastSelectCategoryName;
    }

    public final String getLastSelectTemplateId() {
        return this.lastSelectTemplateId;
    }

    public final Boolean getMulti_template() {
        return this.multi_template;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final MvMobModel getMvMobModel() {
        return this.mvMobModel;
    }

    public final Integer getMvSlotCnt() {
        return this.mvSlotCnt;
    }

    public final String getMvSource() {
        return this.mvSource;
    }

    public final List<PixelMaterialGCC> getPixelMaterialGCC() {
        return this.pixelMaterialGCC;
    }

    public final String getPreCategoryId() {
        return this.preCategoryId;
    }

    public final Effect getPreEffect() {
        return this.preEffect;
    }

    public final boolean getPreUseGenericTemplate() {
        return this.preUseGenericTemplate;
    }

    public final String getPropSelectedFrom() {
        return this.propSelectedFrom;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getScene() {
        return this.scene;
    }

    public final String getSearchMethod() {
        return this.searchMethod;
    }

    public final List<SlotInfo> getSlotInfo() {
        return this.slotInfo;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final String getTemplateLokiId() {
        return this.templateLokiId;
    }

    public final TemplateMusicInfo getTemplateMusicInfo() {
        return this.templateMusicInfo;
    }

    public final String getTemplateName() {
        return this.templateName;
    }

    public final GenericTemplateSubType getTemplateSubType() {
        return this.templateSubType;
    }

    public final Long getType() {
        return this.type;
    }

    public final boolean getUseGenericTemplate() {
        return this.useGenericTemplate;
    }

    public final boolean isApplied() {
        return this.isApplied;
    }

    public final boolean isBusiness() {
        return this.isBusiness;
    }

    public final Boolean isFusionA2B() {
        return this.isFusionA2B;
    }

    public final boolean isMusicBeat() {
        return this.isMusicBeat;
    }

    public final boolean isDefaultMV() {
        MvMobModel mvMobModel;
        if (!this.useGenericTemplate || (mvMobModel = this.mvMobModel) == null || !mvMobModel.isDefaultMV(this.templateId)) {
            return false;
        }
        return true;
    }

    public final boolean isInsertMV() {
        MvMobModel mvMobModel;
        if (!this.useGenericTemplate || (mvMobModel = this.mvMobModel) == null || !mvMobModel.isInsertMV(this.templateId)) {
            return false;
        }
        return true;
    }

    public final void clear() {
        this.templateId = null;
        this.templateName = null;
        this.type = null;
        this.useGenericTemplate = false;
        this.isBusiness = false;
        this.genericTemplateStr = null;
        this.musicId = null;
        this.requestId = null;
        this.imprPosition = null;
        this.propSelectedFrom = null;
        this.convertToClips = false;
        this.scene = -1;
        this.templateLokiId = null;
        this.categoryId = null;
        this.categoryName = null;
        this.searchMethod = null;
        this.mvSource = null;
        MvMobModel mvMobModel = this.mvMobModel;
        if (mvMobModel != null) {
            mvMobModel.setMvSource(null);
        }
        MvMobModel mvMobModel2 = this.mvMobModel;
        if (mvMobModel2 != null) {
            mvMobModel2.setTemplateSubType(null);
        }
        MvMobModel mvMobModel3 = this.mvMobModel;
        if (mvMobModel3 != null) {
            mvMobModel3.setOne_click_panel_state(null);
        }
        MvMobModel mvMobModel4 = this.mvMobModel;
        if (mvMobModel4 != null) {
            mvMobModel4.setAigcGeneratedMode(null);
        }
        MvMobModel mvMobModel5 = this.mvMobModel;
        if (mvMobModel5 != null) {
            mvMobModel5.setAigcLoadingType(null);
        }
        this.multi_template = null;
        this.isFusionA2B = null;
    }

    public SlideGenericTemplateModel() {
        this(null, null, null, false, false, false, null, null, null, null, null, false, -1, null, null, null, null, null, null, null, null, new MvMobModel(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null), null, null, null, GenericTemplateSubType.Normal, false, null, new TemplateMusicInfo(null, 0.0f), false, null, null, new AigcTemplateInfoGCC(null, null));
    }

    public final void setAigcTemplateInfo(AigcTemplateInfoGCC aigcTemplateInfoGCC) {
        this.aigcTemplateInfo = aigcTemplateInfoGCC;
    }

    public final void setApplied(boolean z) {
        this.isApplied = z;
    }

    public final void setBusiness(boolean z) {
        this.isBusiness = z;
    }

    public final void setCategoryId(String str) {
        this.categoryId = str;
    }

    public final void setCategoryName(String str) {
        this.categoryName = str;
    }

    public final void setConvertToClips(boolean z) {
        this.convertToClips = z;
    }

    public final void setEffect(Effect effect) {
        this.effect = effect;
    }

    public final void setFromMVId(String str) {
        this.fromMVId = str;
    }

    public final void setFusionA2B(Boolean bool) {
        this.isFusionA2B = bool;
    }

    public final void setGenericTemplateStr(String str) {
        this.genericTemplateStr = str;
    }

    public final void setImprPosition(String str) {
        this.imprPosition = str;
    }

    public final void setLastSelectCategoryId(String str) {
        this.lastSelectCategoryId = str;
    }

    public final void setLastSelectCategoryName(String str) {
        this.lastSelectCategoryName = str;
    }

    public final void setLastSelectTemplateId(String str) {
        this.lastSelectTemplateId = str;
    }

    public final void setMulti_template(Boolean bool) {
        this.multi_template = bool;
    }

    public final void setMusicBeat(boolean z) {
        this.isMusicBeat = z;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setMvMobModel(MvMobModel mvMobModel) {
        this.mvMobModel = mvMobModel;
    }

    public final void setMvSlotCnt(Integer num) {
        this.mvSlotCnt = num;
    }

    public final void setMvSource(String str) {
        this.mvSource = str;
    }

    public final void setPixelMaterialGCC(List<PixelMaterialGCC> list) {
        this.pixelMaterialGCC = list;
    }

    public final void setPreCategoryId(String str) {
        this.preCategoryId = str;
    }

    public final void setPreEffect(Effect effect) {
        this.preEffect = effect;
    }

    public final void setPreUseGenericTemplate(boolean z) {
        this.preUseGenericTemplate = z;
    }

    public final void setPropSelectedFrom(String str) {
        this.propSelectedFrom = str;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setScene(int i) {
        this.scene = i;
    }

    public final void setSearchMethod(String str) {
        this.searchMethod = str;
    }

    public final void setSlotInfo(List<SlotInfo> list) {
        this.slotInfo = list;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setTemplateLokiId(String str) {
        this.templateLokiId = str;
    }

    public final void setTemplateName(String str) {
        this.templateName = str;
    }

    public final void setType(Long l) {
        this.type = l;
    }

    public final void setUseGenericTemplate(boolean z) {
        this.useGenericTemplate = z;
    }

    public final void setTemplateMusicInfo(TemplateMusicInfo templateMusicInfo) {
        Intrinsics.checkNotNullParameter(templateMusicInfo, "<set-?>");
        this.templateMusicInfo = templateMusicInfo;
    }

    public final void setTemplateSubType(GenericTemplateSubType genericTemplateSubType) {
        Intrinsics.checkNotNullParameter(genericTemplateSubType, "<set-?>");
        this.templateSubType = genericTemplateSubType;
    }

    public SlideGenericTemplateModel(String str, String str2, Long l, boolean z, boolean z2, boolean z3, String str3, String str4, String str5, String str6, String str7, boolean z4, int i, String str8, List<PixelMaterialGCC> list, String str9, Integer num, String str10, String str11, String str12, String str13, MvMobModel mvMobModel, String str14, String str15, String str16, GenericTemplateSubType templateSubType, boolean z5, Boolean bool, TemplateMusicInfo templateMusicInfo, boolean z6, List<SlotInfo> list2, Boolean bool2, AigcTemplateInfoGCC aigcTemplateInfoGCC) {
        Intrinsics.checkNotNullParameter(templateSubType, "templateSubType");
        Intrinsics.checkNotNullParameter(templateMusicInfo, "templateMusicInfo");
        this.templateId = str;
        this.templateName = str2;
        this.type = l;
        this.useGenericTemplate = z;
        this.preUseGenericTemplate = z2;
        this.isBusiness = z3;
        this.genericTemplateStr = str3;
        this.musicId = str4;
        this.requestId = str5;
        this.imprPosition = str6;
        this.propSelectedFrom = str7;
        this.convertToClips = z4;
        this.scene = i;
        this.templateLokiId = str8;
        this.pixelMaterialGCC = list;
        this.fromMVId = str9;
        this.mvSlotCnt = num;
        this.categoryId = str10;
        this.categoryName = str11;
        this.searchMethod = str12;
        this.mvSource = str13;
        this.mvMobModel = mvMobModel;
        this.lastSelectCategoryId = str14;
        this.lastSelectCategoryName = str15;
        this.lastSelectTemplateId = str16;
        this.templateSubType = templateSubType;
        this.isApplied = z5;
        this.multi_template = bool;
        this.templateMusicInfo = templateMusicInfo;
        this.isMusicBeat = z6;
        this.slotInfo = list2;
        this.isFusionA2B = bool2;
        this.aigcTemplateInfo = aigcTemplateInfoGCC;
    }
}
