package com.ss.ugc.aweme;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.DownloadInfo;
import com.ss.ugc.aweme.EditComposerBasicInfo;
import com.ss.ugc.aweme.EditComposerModel;
import com.ss.ugc.aweme.canvas.Canvas;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.base.InteractArea;
import com.ss.ugc.aweme.creation.base.Text;
import com.ss.ugc.aweme.editflowcontrol.EditFlowControl;
import com.ss.ugc.aweme.filter.FilterConfig;
import com.ss.ugc.aweme.images.ImageAlbum;
import com.ss.ugc.aweme.importmodel.Import;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.mv.PhotoMv;
import com.ss.ugc.aweme.richtext.RichText;
import com.ss.ugc.aweme.sticker.StickersConfig;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "使用 EditorComposer", replaceWith = @ReplaceWith(expression = "EditorComposer", imports = {}))
/* loaded from: classes5.dex */
public class EditComposerModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditComposerModel> CREATOR = new Parcelable.Creator<EditComposerModel>() { // from class: X.0L88
        @Override // android.os.Parcelable.Creator
        public final EditComposerModel[] newArray(int i) {
            return new EditComposerModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditComposerModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Canvas canvas = (Canvas) parcel.readParcelable(EditComposerModel.class.getClassLoader());
            ImageAlbum imageAlbum = (ImageAlbum) parcel.readParcelable(EditComposerModel.class.getClassLoader());
            Music music = (Music) parcel.readParcelable(EditComposerModel.class.getClassLoader());
            StickersConfig stickersConfig = (StickersConfig) parcel.readParcelable(EditComposerModel.class.getClassLoader());
            BizData bizData = (BizData) parcel.readParcelable(EditComposerModel.class.getClassLoader());
            Import r9 = (Import) parcel.readParcelable(EditComposerModel.class.getClassLoader());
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
            return new EditComposerModel(canvas, imageAlbum, music, stickersConfig, bizData, r9, boolValueOf, (FilterConfig) parcel.readParcelable(EditComposerModel.class.getClassLoader()), (PhotoMv) parcel.readParcelable(EditComposerModel.class.getClassLoader()), (Text) parcel.readParcelable(EditComposerModel.class.getClassLoader()), (EditFlowControl) parcel.readParcelable(EditComposerModel.class.getClassLoader()), (RichText) parcel.readParcelable(EditComposerModel.class.getClassLoader()), (EditComposerBasicInfo) parcel.readParcelable(EditComposerModel.class.getClassLoader()), (InteractArea) parcel.readParcelable(EditComposerModel.class.getClassLoader()), (DownloadInfo) parcel.readParcelable(EditComposerModel.class.getClassLoader()), (DownloadInfo) parcel.readParcelable(EditComposerModel.class.getClassLoader()));
        }
    };

    @SerializedName("basic_info")
    public EditComposerBasicInfo basicInfo;

    @SerializedName("biz_data")
    public BizData bizData;

    @SerializedName("canvas")
    public Canvas canvas;

    @SerializedName("download_pic_info")
    public DownloadInfo downloadPicInfo;

    @SerializedName("download_video_info")
    public DownloadInfo downloadVideoInfo;

    @SerializedName("edit_flow_control")
    public EditFlowControl editFlowControl;

    @SerializedName("filter_config")
    public FilterConfig filterConfig;

    @SerializedName("hdr")
    public Boolean hdr;

    @SerializedName("image_album")
    public ImageAlbum imageAlbum;

    /* renamed from: import, reason: not valid java name */
    @SerializedName("import")
    public Import f79import;

    @SerializedName("interact_area")
    public InteractArea interactArea;

    @SerializedName("music")
    public Music music;

    @SerializedName("photo_mv")
    public PhotoMv photoMv;

    @SerializedName("rich_text")
    public RichText richText;

    @SerializedName("sticker_config")
    public StickersConfig stickerConfig;

    @SerializedName("text")
    public com.ss.ugc.aweme.creation.base.Text text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.canvas, i);
        dest.writeParcelable(this.imageAlbum, i);
        dest.writeParcelable(this.music, i);
        dest.writeParcelable(this.stickerConfig, i);
        dest.writeParcelable(this.bizData, i);
        dest.writeParcelable(this.f79import, i);
        Boolean bool = this.hdr;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
        dest.writeParcelable(this.filterConfig, i);
        dest.writeParcelable(this.photoMv, i);
        dest.writeParcelable(this.text, i);
        dest.writeParcelable(this.editFlowControl, i);
        dest.writeParcelable(this.richText, i);
        dest.writeParcelable(this.basicInfo, i);
        dest.writeParcelable(this.interactArea, i);
        dest.writeParcelable(this.downloadVideoInfo, i);
        dest.writeParcelable(this.downloadPicInfo, i);
    }

    public final EditComposerBasicInfo getBasicInfo() {
        return this.basicInfo;
    }

    public final BizData getBizData() {
        return this.bizData;
    }

    public final Canvas getCanvas() {
        return this.canvas;
    }

    public final DownloadInfo getDownloadPicInfo() {
        return this.downloadPicInfo;
    }

    public final DownloadInfo getDownloadVideoInfo() {
        return this.downloadVideoInfo;
    }

    public final EditFlowControl getEditFlowControl() {
        return this.editFlowControl;
    }

    public final FilterConfig getFilterConfig() {
        return this.filterConfig;
    }

    public final Boolean getHdr() {
        return this.hdr;
    }

    public final ImageAlbum getImageAlbum() {
        return this.imageAlbum;
    }

    public final Import getImport() {
        return this.f79import;
    }

    public final InteractArea getInteractArea() {
        return this.interactArea;
    }

    public final Music getMusic() {
        return this.music;
    }

    public final PhotoMv getPhotoMv() {
        return this.photoMv;
    }

    public final RichText getRichText() {
        return this.richText;
    }

    public final StickersConfig getStickerConfig() {
        return this.stickerConfig;
    }

    public final com.ss.ugc.aweme.creation.base.Text getText() {
        return this.text;
    }

    public EditComposerModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setBasicInfo(EditComposerBasicInfo editComposerBasicInfo) {
        this.basicInfo = editComposerBasicInfo;
    }

    public final void setBizData(BizData bizData) {
        this.bizData = bizData;
    }

    public final void setCanvas(Canvas canvas) {
        this.canvas = canvas;
    }

    public final void setDownloadPicInfo(DownloadInfo downloadInfo) {
        this.downloadPicInfo = downloadInfo;
    }

    public final void setDownloadVideoInfo(DownloadInfo downloadInfo) {
        this.downloadVideoInfo = downloadInfo;
    }

    public final void setEditFlowControl(EditFlowControl editFlowControl) {
        this.editFlowControl = editFlowControl;
    }

    public final void setFilterConfig(FilterConfig filterConfig) {
        this.filterConfig = filterConfig;
    }

    public final void setHdr(Boolean bool) {
        this.hdr = bool;
    }

    public final void setImageAlbum(ImageAlbum imageAlbum) {
        this.imageAlbum = imageAlbum;
    }

    public final void setImport(Import r1) {
        this.f79import = r1;
    }

    public final void setInteractArea(InteractArea interactArea) {
        this.interactArea = interactArea;
    }

    public final void setMusic(Music music) {
        this.music = music;
    }

    public final void setPhotoMv(PhotoMv photoMv) {
        this.photoMv = photoMv;
    }

    public final void setRichText(RichText richText) {
        this.richText = richText;
    }

    public final void setStickerConfig(StickersConfig stickersConfig) {
        this.stickerConfig = stickersConfig;
    }

    public final void setText(com.ss.ugc.aweme.creation.base.Text text) {
        this.text = text;
    }

    public EditComposerModel(Canvas canvas, ImageAlbum imageAlbum, Music music, StickersConfig stickersConfig, BizData bizData, Import r7, Boolean bool, FilterConfig filterConfig, PhotoMv photoMv, com.ss.ugc.aweme.creation.base.Text text, EditFlowControl editFlowControl, RichText richText, EditComposerBasicInfo editComposerBasicInfo, InteractArea interactArea, DownloadInfo downloadInfo, DownloadInfo downloadInfo2) {
        this.canvas = canvas;
        this.imageAlbum = imageAlbum;
        this.music = music;
        this.stickerConfig = stickersConfig;
        this.bizData = bizData;
        this.f79import = r7;
        this.hdr = bool;
        this.filterConfig = filterConfig;
        this.photoMv = photoMv;
        this.text = text;
        this.editFlowControl = editFlowControl;
        this.richText = richText;
        this.basicInfo = editComposerBasicInfo;
        this.interactArea = interactArea;
        this.downloadVideoInfo = downloadInfo;
        this.downloadPicInfo = downloadInfo2;
    }
}
