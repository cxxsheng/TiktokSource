package com.bytedance.ies.nle.mediapublic.nlesession;

import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEAlgorithmController;
import com.bytedance.ies.nle.editor_jni.NLEBrushRuntimeController;
import com.bytedance.ies.nle.editor_jni.NLEEffectRuntimeController;
import com.bytedance.ies.nle.editor_jni.NLEEventTrace;
import com.bytedance.ies.nle.editor_jni.NLEExporterController;
import com.bytedance.ies.nle.editor_jni.NLEFilterRuntimeController;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEMVInfoController;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEMediaRuntimeController;
import com.bytedance.ies.nle.editor_jni.NLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLEMediaSettingsController;
import com.bytedance.ies.nle.editor_jni.NLEMetricsRuntimeController;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEStickerController;
import com.bytedance.ies.nleeditor.NLE;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NLEMediaSessionWrapper {
    public NLEMediaSession LIZ;
    public NLEModel LIZJ;
    public final Object LIZIZ = new Object();
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 54));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 56));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 50));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 52));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 51));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 53));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 47));
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 48));
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 57));
    public final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 49));
    public final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 55));

    public final void LIZ() {
        NLEMediaConfig nLEMediaConfigLJIIIZ;
        NLEMediaSession nLEMediaSession = this.LIZ;
        if (nLEMediaSession != null && (nLEMediaConfigLJIIIZ = nLEMediaSession.LJIIIZ()) != null && nLEMediaConfigLJIIIZ.LJ()) {
            synchronized (this.LIZIZ) {
                LIZLLL();
            }
        } else {
            LIZLLL();
        }
    }

    public final NLEPlayer LIZJ() {
        if (this.LIZ != null && !this.LIZLLL.get()) {
            return (NLEPlayer) this.LJFF.getValue();
        }
        return null;
    }

    public final void LIZLLL() {
        NLEMediaSession nLEMediaSession;
        NLEMetricsRuntimeController nLEMetricsRuntimeControllerLJIIL;
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic2: destroy native media session");
        }
        this.LIZLLL.set(true);
        NLEMediaRuntimeController nLEMediaRuntimeController = (NLEMediaRuntimeController) this.LJ.getValue();
        if (nLEMediaRuntimeController != null) {
            nLEMediaRuntimeController.LIZLLL();
        }
        NLEPlayer nLEPlayer = (NLEPlayer) this.LJFF.getValue();
        if (nLEPlayer != null) {
            nLEPlayer.LIZJ();
        }
        NLEExporterController nLEExporterController = (NLEExporterController) this.LJI.getValue();
        if (nLEExporterController != null) {
            nLEExporterController.LJ();
        }
        NLEMVInfoController nLEMVInfoController = (NLEMVInfoController) this.LJII.getValue();
        if (nLEMVInfoController != null) {
            nLEMVInfoController.LIZ();
        }
        NLEFilterRuntimeController nLEFilterRuntimeController = (NLEFilterRuntimeController) this.LJIIIIZZ.getValue();
        if (nLEFilterRuntimeController != null) {
            nLEFilterRuntimeController.LIZIZ();
        }
        NLEAlgorithmController nLEAlgorithmController = (NLEAlgorithmController) this.LJIIJ.getValue();
        if (nLEAlgorithmController != null) {
            nLEAlgorithmController.LIZLLL();
        }
        NLEBrushRuntimeController nLEBrushRuntimeController = (NLEBrushRuntimeController) this.LJIIJJI.getValue();
        if (nLEBrushRuntimeController != null) {
            nLEBrushRuntimeController.LIZIZ();
        }
        NLEStickerController nLEStickerController = (NLEStickerController) this.LJIIL.getValue();
        if (nLEStickerController != null) {
            nLEStickerController.LIZLLL();
        }
        NLEEffectRuntimeController nLEEffectRuntimeController = (NLEEffectRuntimeController) this.LJIILIIL.getValue();
        if (nLEEffectRuntimeController != null) {
            nLEEffectRuntimeController.LIZ();
        }
        if (this.LIZ != null && !this.LIZLLL.get() && (nLEMediaSession = this.LIZ) != null && (nLEMetricsRuntimeControllerLJIIL = nLEMediaSession.LJIIL()) != null) {
            nLEMetricsRuntimeControllerLJIIL.LIZ();
        }
        NLEMediaSettingsController nLEMediaSettingsController = (NLEMediaSettingsController) this.LJIILJJIL.getValue();
        if (nLEMediaSettingsController != null) {
            nLEMediaSettingsController.LIZ();
        }
        NLEMediaSession nLEMediaSession2 = this.LIZ;
        if (nLEMediaSession2 != null) {
            nLEMediaSession2.LIZ();
        }
        this.LIZ = null;
    }

    public final HashMap<String, NLEEventTrace> LIZIZ(String scene) {
        HashMap<String, NLEEventTrace> mapLJ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.LIZLLL.get()) {
            return new HashMap<>();
        }
        NLEMediaSession nLEMediaSession = this.LIZ;
        if (nLEMediaSession == null || (mapLJ = nLEMediaSession.LJ(scene)) == null) {
            return new HashMap<>();
        }
        return mapLJ;
    }

    public final void LJ(NLEModel nLEModel) {
        NLEMediaConfig nLEMediaConfigLJIIIZ;
        NLEMediaSession nLEMediaSession = this.LIZ;
        if (nLEMediaSession != null && (nLEMediaConfigLJIIIZ = nLEMediaSession.LJIIIZ()) != null && nLEMediaConfigLJIIIZ.LJ()) {
            synchronized (this.LIZIZ) {
                this.LIZJ = nLEModel;
                NLEMediaSession nLEMediaSession2 = this.LIZ;
                if (nLEMediaSession2 != null) {
                    nLEMediaSession2.LJIILL(nLEModel);
                }
            }
            return;
        }
        this.LIZJ = nLEModel;
        NLEMediaSession nLEMediaSession3 = this.LIZ;
        if (nLEMediaSession3 != null) {
            nLEMediaSession3.LJIILL(nLEModel);
        }
    }

    public NLEMediaSessionWrapper(NLEMediaSession nLEMediaSession) {
        this.LIZ = nLEMediaSession;
    }
}
