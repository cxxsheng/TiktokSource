package com.ss.android.ugc.aweme.services.composer.editor;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class EditorComposerCompat extends EditorComposer {
    public static final Parcelable.Creator<EditorComposerCompat> CREATOR = new Creator();

    @SerializedName("allow_recreate")
    public Boolean allowRecreate;

    @SerializedName("edit_insert_prop_param")
    public EditInsertPropParam editInsertPropParam;
    public Long firstClickTime;

    @SerializedName("live_photo_init_volume")
    public Float livePhotoInitVolume;

    @SerializedName("pixelPlasticModel")
    public PixelPlasticModel pixelPlasticModel;

    @SerializedName("res_choose_scene")
    public Integer resChooseScene;

    @SerializedName("support_live_photo")
    public boolean supportLivePhoto;

    public static final class Creator implements Parcelable.Creator<EditorComposerCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorComposerCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new EditorComposerCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorComposerCompat[] newArray(int i) {
            return new EditorComposerCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.EditorComposer, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final Boolean getAllowRecreate() {
        return this.allowRecreate;
    }

    public final EditInsertPropParam getEditInsertPropParam() {
        return this.editInsertPropParam;
    }

    public final Long getFirstClickTime() {
        return this.firstClickTime;
    }

    public final Float getLivePhotoInitVolume() {
        return this.livePhotoInitVolume;
    }

    public final PixelPlasticModel getPixelPlasticModel() {
        return this.pixelPlasticModel;
    }

    public final Integer getResChooseScene() {
        return this.resChooseScene;
    }

    public final boolean getSupportLivePhoto() {
        return this.supportLivePhoto;
    }

    public EditorComposerCompat() {
        super(new ArrayList(), null, null, null, null, null, null);
        this.firstClickTime = 0L;
    }

    public final void setAllowRecreate(Boolean bool) {
        this.allowRecreate = bool;
    }

    public final void setEditInsertPropParam(EditInsertPropParam editInsertPropParam) {
        this.editInsertPropParam = editInsertPropParam;
    }

    public final void setFirstClickTime(Long l) {
        this.firstClickTime = l;
    }

    public final void setLivePhotoInitVolume(Float f) {
        this.livePhotoInitVolume = f;
    }

    public final void setPixelPlasticModel(PixelPlasticModel pixelPlasticModel) {
        this.pixelPlasticModel = pixelPlasticModel;
    }

    public final void setResChooseScene(Integer num) {
        this.resChooseScene = num;
    }

    public final void setSupportLivePhoto(boolean z) {
        this.supportLivePhoto = z;
    }
}
