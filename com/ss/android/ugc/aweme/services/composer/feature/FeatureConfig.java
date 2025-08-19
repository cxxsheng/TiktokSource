package com.ss.android.ugc.aweme.services.composer.feature;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.preview.PagePreview;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublish;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureConfig> CREATOR = new Creator();

    @SerializedName("in_main_shoot")
    public Boolean inMainShoot;

    @SerializedName("page_album")
    public PageAlbum pageAlbum;

    @SerializedName("page_camera")
    public PageCamera pageCamera;

    @SerializedName("page_editor")
    public PageEditor pageEditor;

    @SerializedName("page_preview")
    public PagePreview pagePreview;

    @SerializedName("page_publish")
    public PagePublish pagePublish;

    public static final class Creator implements Parcelable.Creator<FeatureConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureConfig createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            PageAlbum pageAlbum = (PageAlbum) parcel.readParcelable(FeatureConfig.class.getClassLoader());
            PageCamera pageCamera = (PageCamera) parcel.readParcelable(FeatureConfig.class.getClassLoader());
            PageEditor pageEditor = (PageEditor) parcel.readParcelable(FeatureConfig.class.getClassLoader());
            PagePublish pagePublish = (PagePublish) parcel.readParcelable(FeatureConfig.class.getClassLoader());
            PagePreview pagePreview = (PagePreview) parcel.readParcelable(FeatureConfig.class.getClassLoader());
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureConfig(pageAlbum, pageCamera, pageEditor, pagePublish, pagePreview, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureConfig[] newArray(int i) {
            return new FeatureConfig[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.pageAlbum, i);
        dest.writeParcelable(this.pageCamera, i);
        dest.writeParcelable(this.pageEditor, i);
        dest.writeParcelable(this.pagePublish, i);
        dest.writeParcelable(this.pagePreview, i);
        Boolean bool = this.inMainShoot;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final Boolean getInMainShoot() {
        return this.inMainShoot;
    }

    public final PageAlbum getPageAlbum() {
        return this.pageAlbum;
    }

    public final PageCamera getPageCamera() {
        return this.pageCamera;
    }

    public final PageEditor getPageEditor() {
        return this.pageEditor;
    }

    public final PagePreview getPagePreview() {
        return this.pagePreview;
    }

    public final PagePublish getPagePublish() {
        return this.pagePublish;
    }

    public FeatureConfig() {
        this(null, null, null, null, null, null);
    }

    public final void setInMainShoot(Boolean bool) {
        this.inMainShoot = bool;
    }

    public final void setPageAlbum(PageAlbum pageAlbum) {
        this.pageAlbum = pageAlbum;
    }

    public final void setPageCamera(PageCamera pageCamera) {
        this.pageCamera = pageCamera;
    }

    public final void setPageEditor(PageEditor pageEditor) {
        this.pageEditor = pageEditor;
    }

    public final void setPagePreview(PagePreview pagePreview) {
        this.pagePreview = pagePreview;
    }

    public final void setPagePublish(PagePublish pagePublish) {
        this.pagePublish = pagePublish;
    }

    public FeatureConfig(PageAlbum pageAlbum, PageCamera pageCamera, PageEditor pageEditor, PagePublish pagePublish, PagePreview pagePreview, Boolean bool) {
        this.pageAlbum = pageAlbum;
        this.pageCamera = pageCamera;
        this.pageEditor = pageEditor;
        this.pagePublish = pagePublish;
        this.pagePreview = pagePreview;
        this.inMainShoot = bool;
    }
}
