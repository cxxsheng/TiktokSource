package com.ss.ugc.aweme.creation.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.CameraMusic;
import com.ss.ugc.aweme.creation.camera.CameraSticker;
import com.ss.ugc.aweme.creation.camera.DemonstrationContent;
import com.ss.ugc.aweme.creation.camera.DuetMovie;
import com.ss.ugc.aweme.creation.camera.Effect;
import com.ss.ugc.aweme.creation.camera.Feature;
import com.ss.ugc.aweme.creation.camera.Mode;
import com.ss.ugc.aweme.creation.camera.ToolsBar;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class CameraComposer implements Parcelable, Serializable {
    public static final Parcelable.Creator<CameraComposer> CREATOR = new Parcelable.Creator<CameraComposer>() { // from class: X.0Gb8
        @Override // android.os.Parcelable.Creator
        public final CameraComposer[] newArray(int i) {
            return new CameraComposer[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CameraComposer createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CameraComposer((CameraMusic) parcel.readParcelable(CameraComposer.class.getClassLoader()), (Effect) parcel.readParcelable(CameraComposer.class.getClassLoader()), (CameraSticker) parcel.readParcelable(CameraComposer.class.getClassLoader()), (DuetMovie) parcel.readParcelable(CameraComposer.class.getClassLoader()), (Feature) parcel.readParcelable(CameraComposer.class.getClassLoader()), (ToolsBar) parcel.readParcelable(CameraComposer.class.getClassLoader()), (Mode) parcel.readParcelable(CameraComposer.class.getClassLoader()), (DemonstrationContent) parcel.readParcelable(CameraComposer.class.getClassLoader()));
        }
    };

    @SerializedName("demonstration_content")
    public DemonstrationContent demonstrationContent;

    @SerializedName("duet_movie")
    public DuetMovie duetMovie;

    @SerializedName("effect")
    public Effect effect;

    @SerializedName("feature")
    public Feature feature;

    @SerializedName("mode")
    public Mode mode;

    @SerializedName("music")
    public CameraMusic music;

    @SerializedName("sticker_config")
    public CameraSticker stickerConfig;

    @SerializedName("tools_bar")
    public ToolsBar toolsBar;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.music, i);
        dest.writeParcelable(this.effect, i);
        dest.writeParcelable(this.stickerConfig, i);
        dest.writeParcelable(this.duetMovie, i);
        dest.writeParcelable(this.feature, i);
        dest.writeParcelable(this.toolsBar, i);
        dest.writeParcelable(this.mode, i);
        dest.writeParcelable(this.demonstrationContent, i);
    }

    public final DemonstrationContent getDemonstrationContent() {
        return this.demonstrationContent;
    }

    public final DuetMovie getDuetMovie() {
        return this.duetMovie;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final Feature getFeature() {
        return this.feature;
    }

    public final Mode getMode() {
        return this.mode;
    }

    public final CameraMusic getMusic() {
        return this.music;
    }

    public final CameraSticker getStickerConfig() {
        return this.stickerConfig;
    }

    public final ToolsBar getToolsBar() {
        return this.toolsBar;
    }

    public CameraComposer() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setDemonstrationContent(DemonstrationContent demonstrationContent) {
        this.demonstrationContent = demonstrationContent;
    }

    public final void setDuetMovie(DuetMovie duetMovie) {
        this.duetMovie = duetMovie;
    }

    public final void setEffect(Effect effect) {
        this.effect = effect;
    }

    public final void setFeature(Feature feature) {
        this.feature = feature;
    }

    public final void setMode(Mode mode) {
        this.mode = mode;
    }

    public final void setMusic(CameraMusic cameraMusic) {
        this.music = cameraMusic;
    }

    public final void setStickerConfig(CameraSticker cameraSticker) {
        this.stickerConfig = cameraSticker;
    }

    public final void setToolsBar(ToolsBar toolsBar) {
        this.toolsBar = toolsBar;
    }

    public CameraComposer(CameraMusic cameraMusic, Effect effect, CameraSticker cameraSticker, DuetMovie duetMovie, Feature feature, ToolsBar toolsBar, Mode mode, DemonstrationContent demonstrationContent) {
        this.music = cameraMusic;
        this.effect = effect;
        this.stickerConfig = cameraSticker;
        this.duetMovie = duetMovie;
        this.feature = feature;
        this.toolsBar = toolsBar;
        this.mode = mode;
        this.demonstrationContent = demonstrationContent;
    }
}
