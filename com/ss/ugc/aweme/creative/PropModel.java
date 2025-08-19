package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.ugc.aweme.creative.DraftCherEffectParam;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.creative.PropModel;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class PropModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<PropModel> CREATOR = new Parcelable.Creator<PropModel>() { // from class: X.0TMQ
        @Override // android.os.Parcelable.Creator
        public final PropModel[] newArray(int i) {
            return new PropModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PropModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            MultiSegmentPropExtra multiSegmentPropExtra = (MultiSegmentPropExtra) parcel.readParcelable(PropModel.class.getClassLoader());
            String string2 = parcel.readString();
            DraftCherEffectParam draftCherEffectParam = (DraftCherEffectParam) parcel.readParcelable(PropModel.class.getClassLoader());
            String string3 = parcel.readString();
            StickerInfo stickerInfo = (StickerInfo) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new PropModel(string, multiSegmentPropExtra, string2, draftCherEffectParam, string3, stickerInfo, numValueOf, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (EditInsertPropParam) parcel.readParcelable(PropModel.class.getClassLoader()), (RecordStickerModel) parcel.readParcelable(PropModel.class.getClassLoader()));
        }
    };

    @SerializedName("aigc_sync_prop_photo_path")
    public String aigcSyncPropPhotoPath;

    @SerializedName("cher_effect_param")
    public DraftCherEffectParam cherEffectParam;

    @SerializedName("edit_insert_prop_param")
    public EditInsertPropParam editInsertPropParam;

    @SerializedName("from_customized_id")
    public String fromCustomizedId;

    @SerializedName("from_prop_effect_parent_id")
    public String fromPropEffectParentId;

    @SerializedName("from_prop_id")
    public String fromPropId;

    @SerializedName("is_aigc_sync_prop_mode")
    public String isAigcSyncPropMode;

    @SerializedName("is_default_content")
    public String isDefaultContent;

    @SerializedName("is_default_prop")
    public String isDefaultProp;

    @SerializedName("is_from_diy_prop")
    public String isFromDiyProp;

    @SerializedName("multi_segment_prop_clips_info")
    public MultiSegmentPropExtra multiSegmentPropClipsInfo;

    @SerializedName("prop_card_position")
    public Integer propCardPosition;

    @SerializedName("prop_provider")
    public String propProvider;

    @SerializedName("prop_zip_size")
    public String propZipSize;

    @SerializedName("record_sticker_model")
    public RecordStickerModel recordStickerModel;

    @SerializedName("stickerInfo")
    public StickerInfo stickerinfo;

    @SerializedName("story_guide_plus_icon_type")
    public String storyGuidePlusIconType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.fromPropId);
        dest.writeParcelable(this.multiSegmentPropClipsInfo, i);
        dest.writeString(this.isDefaultProp);
        dest.writeParcelable(this.cherEffectParam, i);
        dest.writeString(this.fromPropEffectParentId);
        dest.writeSerializable(this.stickerinfo);
        Integer num = this.propCardPosition;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.fromCustomizedId);
        dest.writeString(this.isDefaultContent);
        dest.writeString(this.isFromDiyProp);
        dest.writeString(this.storyGuidePlusIconType);
        dest.writeString(this.isAigcSyncPropMode);
        dest.writeString(this.aigcSyncPropPhotoPath);
        dest.writeString(this.propProvider);
        dest.writeString(this.propZipSize);
        dest.writeParcelable(this.editInsertPropParam, i);
        dest.writeParcelable(this.recordStickerModel, i);
    }

    public final String getAigcSyncPropPhotoPath() {
        return this.aigcSyncPropPhotoPath;
    }

    public final DraftCherEffectParam getCherEffectParam() {
        return this.cherEffectParam;
    }

    public final EditInsertPropParam getEditInsertPropParam() {
        return this.editInsertPropParam;
    }

    public final String getFromCustomizedId() {
        return this.fromCustomizedId;
    }

    public final String getFromPropEffectParentId() {
        return this.fromPropEffectParentId;
    }

    public final String getFromPropId() {
        return this.fromPropId;
    }

    public final MultiSegmentPropExtra getMultiSegmentPropClipsInfo() {
        return this.multiSegmentPropClipsInfo;
    }

    public final Integer getPropCardPosition() {
        return this.propCardPosition;
    }

    public final String getPropProvider() {
        return this.propProvider;
    }

    public final String getPropZipSize() {
        return this.propZipSize;
    }

    public final RecordStickerModel getRecordStickerModel() {
        return this.recordStickerModel;
    }

    public final StickerInfo getStickerinfo() {
        return this.stickerinfo;
    }

    public final String getStoryGuidePlusIconType() {
        return this.storyGuidePlusIconType;
    }

    public final String isAigcSyncPropMode() {
        return this.isAigcSyncPropMode;
    }

    public final String isDefaultContent() {
        return this.isDefaultContent;
    }

    public final String isDefaultProp() {
        return this.isDefaultProp;
    }

    public final String isFromDiyProp() {
        return this.isFromDiyProp;
    }

    public PropModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAigcSyncPropMode(String str) {
        this.isAigcSyncPropMode = str;
    }

    public final void setAigcSyncPropPhotoPath(String str) {
        this.aigcSyncPropPhotoPath = str;
    }

    public final void setCherEffectParam(DraftCherEffectParam draftCherEffectParam) {
        this.cherEffectParam = draftCherEffectParam;
    }

    public final void setDefaultContent(String str) {
        this.isDefaultContent = str;
    }

    public final void setDefaultProp(String str) {
        this.isDefaultProp = str;
    }

    public final void setEditInsertPropParam(EditInsertPropParam editInsertPropParam) {
        this.editInsertPropParam = editInsertPropParam;
    }

    public final void setFromCustomizedId(String str) {
        this.fromCustomizedId = str;
    }

    public final void setFromDiyProp(String str) {
        this.isFromDiyProp = str;
    }

    public final void setFromPropEffectParentId(String str) {
        this.fromPropEffectParentId = str;
    }

    public final void setFromPropId(String str) {
        this.fromPropId = str;
    }

    public final void setMultiSegmentPropClipsInfo(MultiSegmentPropExtra multiSegmentPropExtra) {
        this.multiSegmentPropClipsInfo = multiSegmentPropExtra;
    }

    public final void setPropCardPosition(Integer num) {
        this.propCardPosition = num;
    }

    public final void setPropProvider(String str) {
        this.propProvider = str;
    }

    public final void setPropZipSize(String str) {
        this.propZipSize = str;
    }

    public final void setRecordStickerModel(RecordStickerModel recordStickerModel) {
        this.recordStickerModel = recordStickerModel;
    }

    public final void setStickerinfo(StickerInfo stickerInfo) {
        this.stickerinfo = stickerInfo;
    }

    public final void setStoryGuidePlusIconType(String str) {
        this.storyGuidePlusIconType = str;
    }

    public PropModel(String str, MultiSegmentPropExtra multiSegmentPropExtra, String str2, DraftCherEffectParam draftCherEffectParam, String str3, StickerInfo stickerInfo, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, EditInsertPropParam editInsertPropParam, RecordStickerModel recordStickerModel) {
        this.fromPropId = str;
        this.multiSegmentPropClipsInfo = multiSegmentPropExtra;
        this.isDefaultProp = str2;
        this.cherEffectParam = draftCherEffectParam;
        this.fromPropEffectParentId = str3;
        this.stickerinfo = stickerInfo;
        this.propCardPosition = num;
        this.fromCustomizedId = str4;
        this.isDefaultContent = str5;
        this.isFromDiyProp = str6;
        this.storyGuidePlusIconType = str7;
        this.isAigcSyncPropMode = str8;
        this.aigcSyncPropPhotoPath = str9;
        this.propProvider = str10;
        this.propZipSize = str11;
        this.editInsertPropParam = editInsertPropParam;
        this.recordStickerModel = recordStickerModel;
    }
}
