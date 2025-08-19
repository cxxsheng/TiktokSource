package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateInfoGCC;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AlbumAutoFilmCCGModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostThemeCCGModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideEffectMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.TemplateMusicInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniEditEffectData implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniEditEffectData> CREATOR = new Parcelable.Creator<InfiniEditEffectData>() { // from class: X.0Gm4
        @Override // android.os.Parcelable.Creator
        public final InfiniEditEffectData[] newArray(int i) {
            return new InfiniEditEffectData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniEditEffectData createFromParcel(Parcel parcel) {
            Float fValueOf;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) parcel.readParcelable(InfiniEditEffectData.class.getClassLoader());
            String string = parcel.readString();
            String string2 = parcel.readString();
            StickerInfo stickerInfo = (StickerInfo) parcel.readSerializable();
            SlideImageTemplateModel slideImageTemplateModel = (SlideImageTemplateModel) parcel.readParcelable(InfiniEditEffectData.class.getClassLoader());
            SlideGenericTemplateModel slideGenericTemplateModel = (SlideGenericTemplateModel) parcel.readParcelable(InfiniEditEffectData.class.getClassLoader());
            SlideEffectMusicModel slideEffectMusicModel = (SlideEffectMusicModel) parcel.readParcelable(InfiniEditEffectData.class.getClassLoader());
            EditImageTemplateModel editImageTemplateModel = (EditImageTemplateModel) parcel.readParcelable(InfiniEditEffectData.class.getClassLoader());
            AlbumAutoFilmCCGModel albumAutoFilmCCGModel = (AlbumAutoFilmCCGModel) parcel.readParcelable(InfiniEditEffectData.class.getClassLoader());
            GeneralPostThemeCCGModel generalPostThemeCCGModel = (GeneralPostThemeCCGModel) parcel.readParcelable(InfiniEditEffectData.class.getClassLoader());
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            AigcInfoModel aigcInfoModel = (AigcInfoModel) parcel.readParcelable(InfiniEditEffectData.class.getClassLoader());
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new InfiniEditEffectData(editPageSlideEffectMobModel, string, string2, stickerInfo, slideImageTemplateModel, slideGenericTemplateModel, slideEffectMusicModel, editImageTemplateModel, albumAutoFilmCCGModel, generalPostThemeCCGModel, string3, string4, fValueOf, aigcInfoModel, z, DynamicTemplateInfo.CREATOR.createFromParcel(parcel));
        }
    };

    @CCG(draftName = "aigc_info_model", owner = "chenqian.io")
    public AigcInfoModel aigcInfoModel;

    @CCG(draftName = "album_auto_film_model", owner = "chenqian.io")
    public AlbumAutoFilmCCGModel albumAutoFilmModel;

    @CCG(draftName = "cover_timestamp", owner = "zhaiwenhao.24")
    public Float coverTimestamp;

    @SuppressSaveToDraft
    public String downloadingImageTemplate;

    @CCG(draftName = "dynamic_template_info", owner = "fanxiafei")
    public DynamicTemplateInfo dynamicTemplateInfo;

    @CCG(draftName = "edit_page_slide_effect_mob_data", owner = "hongchen.swl")
    public EditPageSlideEffectMobModel editPageSlideEffectMobModel;

    @CCG(draftName = "general_post_template_model", owner = "sunyingzhao")
    public GeneralPostThemeCCGModel generalPostTemplateModel;

    @CCG(draftName = "image_template_model", owner = "zhangjianfeng.0525")
    public EditImageTemplateModel imageTemplateModel;

    @CCG(draftName = "is_music_beat", owner = "wangzheng.hz")
    public boolean isMusicBeat;

    @CCG(draftName = "sitcker_ids", owner = "hongchen.swl")
    public String mStickerID;

    @CCG(draftName = "sitcker_tab_type", owner = "hongchen.swl")
    public String mStickerTabTypes;

    @SuppressSaveToDraft
    public String preprocessingImageTemplate;

    @CCG(draftName = "slide_effect_music_model", owner = "sunyongsheng.aengus")
    public SlideEffectMusicModel slideEffectMusicModel;

    @CCG(draftName = "slide_generic_template_model", owner = "oujunli")
    public SlideGenericTemplateModel slideGenericTemplateModel;

    @CCG(draftName = "slide_image_template_model", owner = "zhangjianfeng.0525")
    public SlideImageTemplateModel slideImageTemplateModel;

    @CCG(draftName = "sticker_info", owner = "hongchen.swl")
    public StickerInfo stickerInfo;

    public final InfiniEditEffectData copy(EditPageSlideEffectMobModel editPageSlideEffectMobModel, String mStickerID, String mStickerTabTypes, StickerInfo stickerInfo, SlideImageTemplateModel slideImageTemplateModel, SlideGenericTemplateModel slideGenericTemplateModel, SlideEffectMusicModel slideEffectMusicModel, EditImageTemplateModel imageTemplateModel, AlbumAutoFilmCCGModel albumAutoFilmModel, GeneralPostThemeCCGModel generalPostTemplateModel, String str, String str2, Float f, AigcInfoModel aigcInfoModel, boolean z, DynamicTemplateInfo dynamicTemplateInfo) {
        Intrinsics.checkNotNullParameter(mStickerID, "mStickerID");
        Intrinsics.checkNotNullParameter(mStickerTabTypes, "mStickerTabTypes");
        Intrinsics.checkNotNullParameter(slideImageTemplateModel, "slideImageTemplateModel");
        Intrinsics.checkNotNullParameter(slideGenericTemplateModel, "slideGenericTemplateModel");
        Intrinsics.checkNotNullParameter(slideEffectMusicModel, "slideEffectMusicModel");
        Intrinsics.checkNotNullParameter(imageTemplateModel, "imageTemplateModel");
        Intrinsics.checkNotNullParameter(albumAutoFilmModel, "albumAutoFilmModel");
        Intrinsics.checkNotNullParameter(generalPostTemplateModel, "generalPostTemplateModel");
        Intrinsics.checkNotNullParameter(dynamicTemplateInfo, "dynamicTemplateInfo");
        return new InfiniEditEffectData(editPageSlideEffectMobModel, mStickerID, mStickerTabTypes, stickerInfo, slideImageTemplateModel, slideGenericTemplateModel, slideEffectMusicModel, imageTemplateModel, albumAutoFilmModel, generalPostTemplateModel, str, str2, f, aigcInfoModel, z, dynamicTemplateInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniEditEffectData)) {
            return false;
        }
        InfiniEditEffectData infiniEditEffectData = (InfiniEditEffectData) obj;
        return Intrinsics.areEqual(this.editPageSlideEffectMobModel, infiniEditEffectData.editPageSlideEffectMobModel) && Intrinsics.areEqual(this.mStickerID, infiniEditEffectData.mStickerID) && Intrinsics.areEqual(this.mStickerTabTypes, infiniEditEffectData.mStickerTabTypes) && Intrinsics.areEqual(this.stickerInfo, infiniEditEffectData.stickerInfo) && Intrinsics.areEqual(this.slideImageTemplateModel, infiniEditEffectData.slideImageTemplateModel) && Intrinsics.areEqual(this.slideGenericTemplateModel, infiniEditEffectData.slideGenericTemplateModel) && Intrinsics.areEqual(this.slideEffectMusicModel, infiniEditEffectData.slideEffectMusicModel) && Intrinsics.areEqual(this.imageTemplateModel, infiniEditEffectData.imageTemplateModel) && Intrinsics.areEqual(this.albumAutoFilmModel, infiniEditEffectData.albumAutoFilmModel) && Intrinsics.areEqual(this.generalPostTemplateModel, infiniEditEffectData.generalPostTemplateModel) && Intrinsics.areEqual(this.preprocessingImageTemplate, infiniEditEffectData.preprocessingImageTemplate) && Intrinsics.areEqual(this.downloadingImageTemplate, infiniEditEffectData.downloadingImageTemplate) && Intrinsics.areEqual((Object) this.coverTimestamp, (Object) infiniEditEffectData.coverTimestamp) && Intrinsics.areEqual(this.aigcInfoModel, infiniEditEffectData.aigcInfoModel) && this.isMusicBeat == infiniEditEffectData.isMusicBeat && Intrinsics.areEqual(this.dynamicTemplateInfo, infiniEditEffectData.dynamicTemplateInfo);
    }

    public int hashCode() {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = this.editPageSlideEffectMobModel;
        int iHashCode = (((((editPageSlideEffectMobModel == null ? 0 : editPageSlideEffectMobModel.hashCode()) * 31) + this.mStickerID.hashCode()) * 31) + this.mStickerTabTypes.hashCode()) * 31;
        StickerInfo stickerInfo = this.stickerInfo;
        int iHashCode2 = (((((((((((((iHashCode + (stickerInfo == null ? 0 : stickerInfo.hashCode())) * 31) + this.slideImageTemplateModel.hashCode()) * 31) + this.slideGenericTemplateModel.hashCode()) * 31) + this.slideEffectMusicModel.hashCode()) * 31) + this.imageTemplateModel.hashCode()) * 31) + this.albumAutoFilmModel.hashCode()) * 31) + this.generalPostTemplateModel.hashCode()) * 31;
        String str = this.preprocessingImageTemplate;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.downloadingImageTemplate;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.coverTimestamp;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        AigcInfoModel aigcInfoModel = this.aigcInfoModel;
        return ((((iHashCode5 + (aigcInfoModel != null ? aigcInfoModel.hashCode() : 0)) * 31) + (this.isMusicBeat ? 1231 : 1237)) * 31) + this.dynamicTemplateInfo.hashCode();
    }

    public String toString() {
        return "InfiniEditEffectData(editPageSlideEffectMobModel=" + this.editPageSlideEffectMobModel + ", mStickerID=" + this.mStickerID + ", mStickerTabTypes=" + this.mStickerTabTypes + ", stickerInfo=" + this.stickerInfo + ", slideImageTemplateModel=" + this.slideImageTemplateModel + ", slideGenericTemplateModel=" + this.slideGenericTemplateModel + ", slideEffectMusicModel=" + this.slideEffectMusicModel + ", imageTemplateModel=" + this.imageTemplateModel + ", albumAutoFilmModel=" + this.albumAutoFilmModel + ", generalPostTemplateModel=" + this.generalPostTemplateModel + ", preprocessingImageTemplate=" + this.preprocessingImageTemplate + ", downloadingImageTemplate=" + this.downloadingImageTemplate + ", coverTimestamp=" + this.coverTimestamp + ", aigcInfoModel=" + this.aigcInfoModel + ", isMusicBeat=" + this.isMusicBeat + ", dynamicTemplateInfo=" + this.dynamicTemplateInfo + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.editPageSlideEffectMobModel, i);
        dest.writeString(this.mStickerID);
        dest.writeString(this.mStickerTabTypes);
        dest.writeSerializable(this.stickerInfo);
        dest.writeParcelable(this.slideImageTemplateModel, i);
        dest.writeParcelable(this.slideGenericTemplateModel, i);
        dest.writeParcelable(this.slideEffectMusicModel, i);
        dest.writeParcelable(this.imageTemplateModel, i);
        dest.writeParcelable(this.albumAutoFilmModel, i);
        dest.writeParcelable(this.generalPostTemplateModel, i);
        dest.writeString(this.preprocessingImageTemplate);
        dest.writeString(this.downloadingImageTemplate);
        Float f = this.coverTimestamp;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        dest.writeParcelable(this.aigcInfoModel, i);
        dest.writeInt(this.isMusicBeat ? 1 : 0);
        this.dynamicTemplateInfo.writeToParcel(dest, i);
    }

    public final AigcInfoModel getAigcInfoModel() {
        return this.aigcInfoModel;
    }

    public final AlbumAutoFilmCCGModel getAlbumAutoFilmModel() {
        return this.albumAutoFilmModel;
    }

    public final Float getCoverTimestamp() {
        return this.coverTimestamp;
    }

    public final String getDownloadingImageTemplate() {
        return this.downloadingImageTemplate;
    }

    public final DynamicTemplateInfo getDynamicTemplateInfo() {
        return this.dynamicTemplateInfo;
    }

    public final EditPageSlideEffectMobModel getEditPageSlideEffectMobModel() {
        return this.editPageSlideEffectMobModel;
    }

    public final GeneralPostThemeCCGModel getGeneralPostTemplateModel() {
        return this.generalPostTemplateModel;
    }

    public final EditImageTemplateModel getImageTemplateModel() {
        return this.imageTemplateModel;
    }

    public final String getMStickerID() {
        return this.mStickerID;
    }

    public final String getMStickerTabTypes() {
        return this.mStickerTabTypes;
    }

    public final String getPreprocessingImageTemplate() {
        return this.preprocessingImageTemplate;
    }

    public final SlideEffectMusicModel getSlideEffectMusicModel() {
        return this.slideEffectMusicModel;
    }

    public final SlideGenericTemplateModel getSlideGenericTemplateModel() {
        return this.slideGenericTemplateModel;
    }

    public final SlideImageTemplateModel getSlideImageTemplateModel() {
        return this.slideImageTemplateModel;
    }

    public final StickerInfo getStickerInfo() {
        return this.stickerInfo;
    }

    public final boolean isMusicBeat() {
        return this.isMusicBeat;
    }

    public InfiniEditEffectData() {
        this(new EditPageSlideEffectMobModel("", "", "", "", "", "", null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null), "", "", new StickerInfo(), new SlideImageTemplateModel(null, null, null, false, null, null, null, null, null), new SlideGenericTemplateModel(null, null, null, false, false, false, null, null, null, null, null, false, -1, null, null, null, null, null, null, null, null, new MvMobModel(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null), null, null, null, GenericTemplateSubType.Normal, false, null, new TemplateMusicInfo(null, 0.0f), false, null, null, new AigcTemplateInfoGCC(null, null)), new SlideEffectMusicModel(false, false, null, false, 1.0f, null), new EditImageTemplateModel("", null, false, null, null), new AlbumAutoFilmCCGModel(false, "", null, null, false), new GeneralPostThemeCCGModel(false, "general_post", null, null, null), null, null, null, null, false, new DynamicTemplateInfo(null, 0L, -1L, null, false));
    }

    public final void setAigcInfoModel(AigcInfoModel aigcInfoModel) {
        this.aigcInfoModel = aigcInfoModel;
    }

    public final void setCoverTimestamp(Float f) {
        this.coverTimestamp = f;
    }

    public final void setDownloadingImageTemplate(String str) {
        this.downloadingImageTemplate = str;
    }

    public final void setEditPageSlideEffectMobModel(EditPageSlideEffectMobModel editPageSlideEffectMobModel) {
        this.editPageSlideEffectMobModel = editPageSlideEffectMobModel;
    }

    public final void setMusicBeat(boolean z) {
        this.isMusicBeat = z;
    }

    public final void setPreprocessingImageTemplate(String str) {
        this.preprocessingImageTemplate = str;
    }

    public final void setStickerInfo(StickerInfo stickerInfo) {
        this.stickerInfo = stickerInfo;
    }

    public final void setAlbumAutoFilmModel(AlbumAutoFilmCCGModel albumAutoFilmCCGModel) {
        Intrinsics.checkNotNullParameter(albumAutoFilmCCGModel, "<set-?>");
        this.albumAutoFilmModel = albumAutoFilmCCGModel;
    }

    public final void setDynamicTemplateInfo(DynamicTemplateInfo dynamicTemplateInfo) {
        Intrinsics.checkNotNullParameter(dynamicTemplateInfo, "<set-?>");
        this.dynamicTemplateInfo = dynamicTemplateInfo;
    }

    public final void setGeneralPostTemplateModel(GeneralPostThemeCCGModel generalPostThemeCCGModel) {
        Intrinsics.checkNotNullParameter(generalPostThemeCCGModel, "<set-?>");
        this.generalPostTemplateModel = generalPostThemeCCGModel;
    }

    public final void setImageTemplateModel(EditImageTemplateModel editImageTemplateModel) {
        Intrinsics.checkNotNullParameter(editImageTemplateModel, "<set-?>");
        this.imageTemplateModel = editImageTemplateModel;
    }

    public final void setMStickerID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mStickerID = str;
    }

    public final void setMStickerTabTypes(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mStickerTabTypes = str;
    }

    public final void setSlideEffectMusicModel(SlideEffectMusicModel slideEffectMusicModel) {
        Intrinsics.checkNotNullParameter(slideEffectMusicModel, "<set-?>");
        this.slideEffectMusicModel = slideEffectMusicModel;
    }

    public final void setSlideGenericTemplateModel(SlideGenericTemplateModel slideGenericTemplateModel) {
        Intrinsics.checkNotNullParameter(slideGenericTemplateModel, "<set-?>");
        this.slideGenericTemplateModel = slideGenericTemplateModel;
    }

    public final void setSlideImageTemplateModel(SlideImageTemplateModel slideImageTemplateModel) {
        Intrinsics.checkNotNullParameter(slideImageTemplateModel, "<set-?>");
        this.slideImageTemplateModel = slideImageTemplateModel;
    }

    public InfiniEditEffectData(EditPageSlideEffectMobModel editPageSlideEffectMobModel, String mStickerID, String mStickerTabTypes, StickerInfo stickerInfo, SlideImageTemplateModel slideImageTemplateModel, SlideGenericTemplateModel slideGenericTemplateModel, SlideEffectMusicModel slideEffectMusicModel, EditImageTemplateModel imageTemplateModel, AlbumAutoFilmCCGModel albumAutoFilmModel, GeneralPostThemeCCGModel generalPostTemplateModel, String str, String str2, Float f, AigcInfoModel aigcInfoModel, boolean z, DynamicTemplateInfo dynamicTemplateInfo) {
        Intrinsics.checkNotNullParameter(mStickerID, "mStickerID");
        Intrinsics.checkNotNullParameter(mStickerTabTypes, "mStickerTabTypes");
        Intrinsics.checkNotNullParameter(slideImageTemplateModel, "slideImageTemplateModel");
        Intrinsics.checkNotNullParameter(slideGenericTemplateModel, "slideGenericTemplateModel");
        Intrinsics.checkNotNullParameter(slideEffectMusicModel, "slideEffectMusicModel");
        Intrinsics.checkNotNullParameter(imageTemplateModel, "imageTemplateModel");
        Intrinsics.checkNotNullParameter(albumAutoFilmModel, "albumAutoFilmModel");
        Intrinsics.checkNotNullParameter(generalPostTemplateModel, "generalPostTemplateModel");
        Intrinsics.checkNotNullParameter(dynamicTemplateInfo, "dynamicTemplateInfo");
        this.editPageSlideEffectMobModel = editPageSlideEffectMobModel;
        this.mStickerID = mStickerID;
        this.mStickerTabTypes = mStickerTabTypes;
        this.stickerInfo = stickerInfo;
        this.slideImageTemplateModel = slideImageTemplateModel;
        this.slideGenericTemplateModel = slideGenericTemplateModel;
        this.slideEffectMusicModel = slideEffectMusicModel;
        this.imageTemplateModel = imageTemplateModel;
        this.albumAutoFilmModel = albumAutoFilmModel;
        this.generalPostTemplateModel = generalPostTemplateModel;
        this.preprocessingImageTemplate = str;
        this.downloadingImageTemplate = str2;
        this.coverTimestamp = f;
        this.aigcInfoModel = aigcInfoModel;
        this.isMusicBeat = z;
        this.dynamicTemplateInfo = dynamicTemplateInfo;
    }
}
