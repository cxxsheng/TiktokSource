package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.EditComposerModel;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.ComposerApi;
import com.ss.ugc.aweme.creation.ComposerFeature;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.richtext.RichText;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class ComposerApi implements Parcelable, Serializable {
    public static final Parcelable.Creator<ComposerApi> CREATOR = new Parcelable.Creator<ComposerApi>() { // from class: X.0f4S
        @Override // android.os.Parcelable.Creator
        public final ComposerApi[] newArray(int i) {
            return new ComposerApi[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ComposerApi createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ComposerApi((CommonData) parcel.readParcelable(ComposerApi.class.getClassLoader()), (BizData) parcel.readParcelable(ComposerApi.class.getClassLoader()), (CameraComposer) parcel.readParcelable(ComposerApi.class.getClassLoader()), (AlbumComposer) parcel.readParcelable(ComposerApi.class.getClassLoader()), (EditorComposer) parcel.readParcelable(ComposerApi.class.getClassLoader()), (PublishComposer) parcel.readParcelable(ComposerApi.class.getClassLoader()), (ComposerFeature) parcel.readParcelable(ComposerApi.class.getClassLoader()), (DataConfig) parcel.readParcelable(ComposerApi.class.getClassLoader()), (RichText) parcel.readParcelable(ComposerApi.class.getClassLoader()), (EditComposerModel) parcel.readParcelable(ComposerApi.class.getClassLoader()));
        }
    };

    @SerializedName("album")
    public AlbumComposer album;

    @SerializedName("biz_data")
    public BizData bizData;

    @SerializedName("camera")
    public CameraComposer camera;

    @SerializedName("common_data")
    public CommonData commonData;

    @SerializedName("composer_feature")
    public ComposerFeature composerFeature;

    @SerializedName("data_config")
    public DataConfig dataConfig;

    @SerializedName("editor")
    public EditComposerModel editor;

    @SerializedName("infini_editor")
    public EditorComposer infiniEditor;

    @SerializedName("publish")
    public PublishComposer publish;

    @SerializedName("rich_text")
    public RichText richText;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.commonData, i);
        dest.writeParcelable(this.bizData, i);
        dest.writeParcelable(this.camera, i);
        dest.writeParcelable(this.album, i);
        dest.writeParcelable(this.infiniEditor, i);
        dest.writeParcelable(this.publish, i);
        dest.writeParcelable(this.composerFeature, i);
        dest.writeParcelable(this.dataConfig, i);
        dest.writeParcelable(this.richText, i);
        dest.writeParcelable(this.editor, i);
    }

    public final AlbumComposer getAlbum() {
        return this.album;
    }

    public final BizData getBizData() {
        return this.bizData;
    }

    public final CameraComposer getCamera() {
        return this.camera;
    }

    public final CommonData getCommonData() {
        return this.commonData;
    }

    public final ComposerFeature getComposerFeature() {
        return this.composerFeature;
    }

    public final DataConfig getDataConfig() {
        return this.dataConfig;
    }

    public final EditComposerModel getEditor() {
        return this.editor;
    }

    public final EditorComposer getInfiniEditor() {
        return this.infiniEditor;
    }

    public final PublishComposer getPublish() {
        return this.publish;
    }

    public final RichText getRichText() {
        return this.richText;
    }

    public ComposerApi() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAlbum(AlbumComposer albumComposer) {
        this.album = albumComposer;
    }

    public final void setBizData(BizData bizData) {
        this.bizData = bizData;
    }

    public final void setCamera(CameraComposer cameraComposer) {
        this.camera = cameraComposer;
    }

    public final void setCommonData(CommonData commonData) {
        this.commonData = commonData;
    }

    public final void setComposerFeature(ComposerFeature composerFeature) {
        this.composerFeature = composerFeature;
    }

    public final void setDataConfig(DataConfig dataConfig) {
        this.dataConfig = dataConfig;
    }

    public final void setEditor(EditComposerModel editComposerModel) {
        this.editor = editComposerModel;
    }

    public final void setInfiniEditor(EditorComposer editorComposer) {
        this.infiniEditor = editorComposer;
    }

    public final void setPublish(PublishComposer publishComposer) {
        this.publish = publishComposer;
    }

    public final void setRichText(RichText richText) {
        this.richText = richText;
    }

    public ComposerApi(CommonData commonData, BizData bizData, CameraComposer cameraComposer, AlbumComposer albumComposer, EditorComposer editorComposer, PublishComposer publishComposer, ComposerFeature composerFeature, DataConfig dataConfig, RichText richText, EditComposerModel editComposerModel) {
        this.commonData = commonData;
        this.bizData = bizData;
        this.camera = cameraComposer;
        this.album = albumComposer;
        this.infiniEditor = editorComposer;
        this.publish = publishComposer;
        this.composerFeature = composerFeature;
        this.dataConfig = dataConfig;
        this.richText = richText;
        this.editor = editComposerModel;
    }
}
