package com.ss.android.ugc.aweme.services.composer.flow;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.social.composer.slabs.UiConfig;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class FlowConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<FlowConfig> CREATOR = new Creator();

    @SerializedName("album_edit_mode")
    public AlbumEditMode albumEditMode;

    @SerializedName("flow_album")
    public FlowAlbum flowAlbum;

    @SerializedName("flow_camera")
    public FlowCamera flowCamera;

    @SerializedName("flow_editor")
    public FlowEditor flowEditor;

    @SerializedName("flow_publish")
    public FlowPublish flowPublish;
    public PublishNoLandingStack publishNoLandingStack;
    public UiConfig uiConfig;

    public static final class Creator implements Parcelable.Creator<FlowConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FlowConfig((FlowAlbum) parcel.readParcelable(FlowConfig.class.getClassLoader()), (AlbumEditMode) parcel.readParcelable(FlowConfig.class.getClassLoader()), (FlowCamera) parcel.readParcelable(FlowConfig.class.getClassLoader()), (FlowEditor) parcel.readParcelable(FlowConfig.class.getClassLoader()), (FlowPublish) parcel.readParcelable(FlowConfig.class.getClassLoader()), (PublishNoLandingStack) parcel.readSerializable(), (UiConfig) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowConfig[] newArray(int i) {
            return new FlowConfig[i];
        }
    }

    @Deprecated(message = "兼容老转发，新的直接用FlowConfig就行")
    public static /* synthetic */ void getUiConfig$annotations() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.flowAlbum, i);
        dest.writeParcelable(this.albumEditMode, i);
        dest.writeParcelable(this.flowCamera, i);
        dest.writeParcelable(this.flowEditor, i);
        dest.writeParcelable(this.flowPublish, i);
        dest.writeSerializable(this.publishNoLandingStack);
        dest.writeSerializable(this.uiConfig);
    }

    public final AlbumEditMode getAlbumEditMode() {
        return this.albumEditMode;
    }

    public final FlowAlbum getFlowAlbum() {
        return this.flowAlbum;
    }

    public final FlowCamera getFlowCamera() {
        return this.flowCamera;
    }

    public final FlowEditor getFlowEditor() {
        return this.flowEditor;
    }

    public final FlowPublish getFlowPublish() {
        return this.flowPublish;
    }

    public final PublishNoLandingStack getPublishNoLandingStack() {
        return this.publishNoLandingStack;
    }

    public final UiConfig getUiConfig() {
        return this.uiConfig;
    }

    public FlowConfig() {
        this(null, null, null, null, null, null, null);
    }

    public final void setAlbumEditMode(AlbumEditMode albumEditMode) {
        this.albumEditMode = albumEditMode;
    }

    public final void setFlowAlbum(FlowAlbum flowAlbum) {
        this.flowAlbum = flowAlbum;
    }

    public final void setFlowCamera(FlowCamera flowCamera) {
        this.flowCamera = flowCamera;
    }

    public final void setFlowEditor(FlowEditor flowEditor) {
        this.flowEditor = flowEditor;
    }

    public final void setFlowPublish(FlowPublish flowPublish) {
        this.flowPublish = flowPublish;
    }

    public final void setPublishNoLandingStack(PublishNoLandingStack publishNoLandingStack) {
        this.publishNoLandingStack = publishNoLandingStack;
    }

    public final void setUiConfig(UiConfig uiConfig) {
        this.uiConfig = uiConfig;
    }

    public FlowConfig(FlowAlbum flowAlbum, AlbumEditMode albumEditMode, FlowCamera flowCamera, FlowEditor flowEditor, FlowPublish flowPublish, PublishNoLandingStack publishNoLandingStack, UiConfig uiConfig) {
        this.flowAlbum = flowAlbum;
        this.albumEditMode = albumEditMode;
        this.flowCamera = flowCamera;
        this.flowEditor = flowEditor;
        this.flowPublish = flowPublish;
        this.publishNoLandingStack = publishNoLandingStack;
        this.uiConfig = uiConfig;
    }
}
