package com.ss.android.ugc.aweme.services.composer.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.ugc.aweme.creation.camera.CameraMusic;
import com.ss.ugc.aweme.creation.camera.DuetMovie;
import com.ss.ugc.aweme.creation.camera.Effect;
import com.ss.ugc.aweme.creation.camera.Feature;
import com.ss.ugc.aweme.creation.camera.Mode;
import com.ss.ugc.aweme.creation.camera.ToolsBar;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CameraComposerDsl extends CameraComposerCompat implements Slab {
    public static final Parcelable.Creator<CameraComposerDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<CameraComposerDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraComposerDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new CameraComposerDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraComposerDsl[] newArray(int i) {
            return new CameraComposerDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.camera.CameraComposerCompat, com.ss.ugc.aweme.creation.camera.CameraComposer, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final DuetMovie duetMovie(Function1<? super DuetMovieDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        DuetMovieDsl duetMovieDsl = new DuetMovieDsl();
        init.invoke(duetMovieDsl);
        setDuetMovie(duetMovieDsl);
        return duetMovieDsl;
    }

    public final Effect effect(Function1<? super EffectDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        EffectDsl effectDsl = new EffectDsl();
        init.invoke(effectDsl);
        setEffect(effectDsl);
        return effectDsl;
    }

    public final Feature feature(Function1<? super FeatureDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureDsl featureDsl = new FeatureDsl();
        init.invoke(featureDsl);
        setFeature(featureDsl);
        return featureDsl;
    }

    public final Mode mode(Function1<? super ModeDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ModeDsl modeDsl = new ModeDsl();
        init.invoke(modeDsl);
        setMode(modeDsl);
        return modeDsl;
    }

    public final CameraMusic music(Function1<? super MusicDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        MusicDsl musicDsl = new MusicDsl();
        init.invoke(musicDsl);
        setMusic(musicDsl);
        return musicDsl;
    }

    public final CameraStickerCompat stickerConfig(Function1<? super CameraStickerDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CameraStickerDSL cameraStickerDSL = new CameraStickerDSL();
        init.invoke(cameraStickerDSL);
        setStickerConfig(cameraStickerDSL);
        return cameraStickerDSL;
    }

    public final ToolsBar toolsBar(Function1<? super ToolsBarDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ToolsBarDsl toolsBarDsl = new ToolsBarDsl();
        init.invoke(toolsBarDsl);
        setToolsBar(toolsBarDsl);
        return toolsBarDsl;
    }
}
