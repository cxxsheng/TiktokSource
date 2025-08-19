package com.bytedance.ies.nlemediajava.nlesession;

import X.C1096360eWl;
import X.C1096400eWp;
import X.C1096420eWr;
import X.C1096450eWu;
import X.C1096540eX3;
import X.C1096600eX9;
import X.C1096630eXC;
import X.C1096820eXV;
import X.C729770SdA;
import X.C778170UXs;
import X.InterfaceExecutorC1096430eWs;
import Y.ARunnableS159S0200000_25;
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
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nlemediajava.nlesession.componentapiimpl.NLE2VEEditor;
import com.bytedance.ies.nlemediajava.utils.concurrent.NLETaskType;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NLEMediaSessionJava implements INLEMediaSession {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final NLE2VEEditor LIZ;
    public final NLEEditor LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final void LJII(NLEEditor nLEEditor) {
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final NLEModel getDataSource() {
        return this.LIZ.LJIJJLI;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEMVInfo LIZ() {
        return (C1096420eWr) this.LJI.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEStickerRuntime LIZJ() {
        return (C1096600eX9) this.LJIIJ.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEEffectRuntime LIZLLL() {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEFilterRuntime LJ() {
        return (C1096360eWl) this.LJFF.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEMediaSettings LJFF() {
        return (C1096540eX3) this.LJ.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEMediaRuntime LJI() {
        return (C1096630eXC) this.LIZLLL.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEPlayer LJIIIIZZ() {
        return (C1096820eXV) this.LIZJ.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEExporter LJIIJ() {
        return (C1096450eWu) this.LJII.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLERhythmPointRuntime LJIIJJI() {
        return (C729770SdA) this.LJIIIIZZ.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEBrushRuntime LJIIL() {
        return (C1096400eWp) this.LJIIIZ.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final HashMap<String, NLEEventTrace> LIZIZ(String str) {
        return new HashMap<>();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final void LJIIIZ(NLEModel nLEModel) {
        ((InterfaceExecutorC1096430eWs) this.LIZ.LIZJ.getValue()).LJIIJ(new C778170UXs("SET_DATA_SOURCE", NLETaskType.SINGLE_TASK, new ARunnableS159S0200000_25(this, nLEModel, 1)));
    }

    public NLEMediaSessionJava(NLE2VEEditor nlE2VEEditor, NLEEditor nLEEditor) {
        Intrinsics.checkNotNullParameter(nlE2VEEditor, "nlE2VEEditor");
        this.LIZ = nlE2VEEditor;
        this.LIZIZ = nLEEditor;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 66));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 63));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 64));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 62));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 65));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 61));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 59));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 60));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 67));
    }
}
