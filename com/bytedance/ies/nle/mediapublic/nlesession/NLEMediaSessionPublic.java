package com.bytedance.ies.nle.mediapublic.nlesession;

import X.C1114420ezt;
import X.C1114520f03;
import X.C1114530f04;
import X.C1114540f05;
import X.C1114560f07;
import X.C1114570f08;
import X.C1114580f09;
import X.C1114620f0D;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.bytedance.ies.nle.editor_jni.INLEBrushRuntime;
import com.bytedance.ies.nle.editor_jni.INLEEffectRuntime;
import com.bytedance.ies.nle.editor_jni.INLEExporter;
import com.bytedance.ies.nle.editor_jni.INLEFilterRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMVInfo;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLERhythmPointRuntime;
import com.bytedance.ies.nle.editor_jni.INLEStickerRuntime;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEventTrace;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPlayer;
import com.bytedance.ies.nle.mediapublic.nlesession.runtimeapi.NLERhythmPointRuntimeImplPublic;
import com.bytedance.ies.nlemedia.NLESurfaceFlag;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NLEMediaSessionPublic implements INLEMediaSession {
    public static final /* synthetic */ int LJFF = 0;
    public final NLEMediaConfig LIZ;
    public SurfaceView LIZIZ;
    public final NLEEditor LIZJ;
    public final Lazy LIZLLL;
    public NLEModel LJ;

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final NLEModel getDataSource() {
        return this.LJ;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEMVInfo LIZ() {
        return (C1114580f09) LJIILIIL().LJI.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEStickerRuntime LIZJ() {
        return (C1114560f07) LJIILIIL().LJIIIZ.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEEffectRuntime LIZLLL() {
        return (C1114620f0D) LJIILIIL().LJIIJJI.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEFilterRuntime LJ() {
        return (C1114570f08) LJIILIIL().LJFF.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEMediaSettings LJFF() {
        return (C1114540f05) LJIILIIL().LJ.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEMediaRuntime LJI() {
        return (C1114520f03) LJIILIIL().LIZLLL.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEPlayer LJIIIIZZ() {
        return LJIILIIL().LIZ();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEExporter LJIIJ() {
        return (C1114420ezt) LJIILIIL().LJII.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLERhythmPointRuntime LJIIJJI() {
        return (NLERhythmPointRuntimeImplPublic) LJIILIIL().LJIIIIZZ.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEBrushRuntime LJIIL() {
        return (C1114530f04) LJIILIIL().LJIIJ.getValue();
    }

    public final NLEMediaSessionPublicWrapper LJIILIIL() {
        return (NLEMediaSessionPublicWrapper) this.LIZLLL.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final void LJIIIZ(NLEModel nLEModel) {
        this.LJ = nLEModel;
        LJIILIIL().LIZJ(nLEModel);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final HashMap<String, NLEEventTrace> LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return LJIILIIL().LIZIZ().LIZIZ(scene);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final void LJII(NLEEditor nLEEditor) {
        NLEMediaSessionPublicWrapper nLEMediaSessionPublicWrapperLJIILIIL = LJIILIIL();
        nLEMediaSessionPublicWrapperLJIILIIL.LIZ().LJFF = nLEEditor;
        ((NLERhythmPointRuntimeImplPublic) nLEMediaSessionPublicWrapperLJIILIIL.LJIIIIZZ.getValue()).LJ = nLEEditor;
    }

    public NLEMediaSessionPublic(NLEMediaConfig mediaConfig, SurfaceView surfaceView, NLEEditor nLEEditor) {
        Surface surface;
        NLEPlayer nLEPlayerLIZJ;
        Intrinsics.checkNotNullParameter(mediaConfig, "mediaConfig");
        this.LIZ = mediaConfig;
        this.LIZIZ = surfaceView;
        this.LIZJ = nLEEditor;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 35));
        SurfaceView surfaceView2 = this.LIZIZ;
        if (surfaceView2 != null) {
            SurfaceHolder holder = surfaceView2.getHolder();
            if (holder != null && (surface = holder.getSurface()) != null && (nLEPlayerLIZJ = LJIILIIL().LIZIZ().LIZJ()) != null) {
                nLEPlayerLIZJ.LJIJI(NLESurfaceFlag.PREVIEW_DEFAULT.getValue(), surface);
            }
            LJIILIIL().LIZ().LLILII(surfaceView2, NLESurfaceFlag.PREVIEW_DEFAULT);
        }
    }
}
