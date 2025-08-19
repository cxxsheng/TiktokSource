package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager;

import X.C0SR7;
import X.C725360SQp;
import X.C725390SQs;
import X.C725410SQu;
import X.InterfaceC714670Rtu;
import X.InterfaceC725460SQz;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audioeffect.INLEAudioEffectEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.beauty.INLEBeautyEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.cutout.INLECutoutEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.pip.INLEPipEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.IUndoEditor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class PackEditor {
    public static final /* synthetic */ int LJIJ = 0;
    public final NLEEditor LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final C725360SQp LJIIZILJ;

    public C725360SQp LJIILLIIL() {
        return this.LJIIZILJ;
    }

    public final synchronized void LIZIZ() {
        LJIILLIIL().LIZIZ();
    }

    public IAdjustmentEditor LIZJ() {
        return (IAdjustmentEditor) this.LJII.getValue();
    }

    public INLEAudioEffectEditor LIZLLL() {
        return (INLEAudioEffectEditor) this.LJIIIZ.getValue();
    }

    public INLEBeautyEditor LJ() {
        return (INLEBeautyEditor) this.LJIILIIL.getValue();
    }

    public final INLECutoutEditor LJFF() {
        return (INLECutoutEditor) this.LJIILJJIL.getValue();
    }

    public INLEEffectEditor LJI() {
        return (INLEEffectEditor) this.LJIIJ.getValue();
    }

    public InterfaceC725460SQz<? extends INLETrackEditor> LJII() {
        return (InterfaceC725460SQz) this.LIZLLL.getValue();
    }

    public IFilterEditor LJIIIIZZ() {
        return (IFilterEditor) this.LJI.getValue();
    }

    public INLEFilterTypeEffectsEditor LJIIIZ() {
        return (INLEFilterTypeEffectsEditor) this.LJFF.getValue();
    }

    public INLETrackEditor LJIIJ() {
        return (INLETrackEditor) this.LIZJ.getValue();
    }

    public INLEMusicEditor LJIIJJI() {
        return (INLEMusicEditor) this.LJ.getValue();
    }

    public final NLEModel LJIIL() {
        NLEModel nLEModelLJIIIZ = this.LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        return nLEModelLJIIIZ;
    }

    public INLEPipEditor LJIILIIL() {
        return (INLEPipEditor) this.LJIIL.getValue();
    }

    public INLEStickerEditor LJIILJJIL() {
        return (INLEStickerEditor) this.LJIIIIZZ.getValue();
    }

    public final C0SR7 LJIILL() {
        return (C0SR7) this.LIZIZ.getValue();
    }

    public final IUndoEditor LJIIZILJ() {
        return (IUndoEditor) this.LJIILL.getValue();
    }

    public final void LJIJI() {
        C725390SQs.LIZIZ("start | PackEditor | reload");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJIIJ().LJFF(LJIIL());
        LJII().LJFF(LJIIL());
        LJIIJJI().LJFF(LJIIL());
        LJIIIZ().LJFF(LJIIL());
        LJIILJJIL().LJFF(LJIIL());
        LJI().LJFF(LJIIL());
        LJIILIIL().LJFF(LJIIL());
        LJ().LJFF(LJIIL());
        LJFF().LJFF(LJIIL());
        LJIIIIZZ().LJFF(LJIIL());
        LIZJ().LJFF(LJIIL());
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end   | PackEditor | reload | totalTime(");
        sb.append(jCurrentTimeMillis2);
        sb.append(')');
        C725390SQs.LIZIZ(StringBuilderCache.release(sb));
    }

    public static void LIZ(PackEditor packEditor) {
        C725410SQu c725410SQu = new C725410SQu(4);
        synchronized (packEditor) {
            packEditor.LJIILLIIL().LIZ(c725410SQu);
        }
    }

    public PackEditor(NLEEditor editor) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.LIZ = editor;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(267));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 419));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 457));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 461));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 459));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 458));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 452));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 463));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 453));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 456));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 418));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 462));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 454));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 455));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 464));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 460));
        this.LJIIZILJ = new C725360SQp(this, editor, null);
    }

    public void LJIJ(INLEEditor subEditor, BaseOperation operation) {
        Intrinsics.checkNotNullParameter(subEditor, "subEditor");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (LJIILLIIL().LIZJ(subEditor, operation, (InterfaceC714670Rtu) this.LJIILLIIL.getValue())) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start | PackEditor | ");
        sb.append(operation.LIZIZ);
        C725390SQs.LIZIZ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJIILL().LIZJ(this, subEditor, operation);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        InterfaceC714670Rtu managerProxy = (InterfaceC714670Rtu) this.LJIILLIIL.getValue();
        Intrinsics.checkNotNullParameter(managerProxy, "managerProxy");
        operation.LIZJ = managerProxy;
        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        operation.LIZJ(LJIIL());
        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis5;
        long jCurrentTimeMillis7 = System.currentTimeMillis();
        if (!((Boolean) EditKitPackEditorCrash.LIZ.getValue()).booleanValue() || !operation.LJII()) {
            this.LIZ.LIZJ();
        }
        long jCurrentTimeMillis8 = System.currentTimeMillis() - jCurrentTimeMillis7;
        long jCurrentTimeMillis9 = System.currentTimeMillis();
        LJIILL().LIZIZ(this, subEditor, operation);
        long jCurrentTimeMillis10 = System.currentTimeMillis() - jCurrentTimeMillis9;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("end   | PackEditor | ");
        sb2.append(operation.LIZIZ);
        sb2.append(" | totalTime(");
        sb2.append(jCurrentTimeMillis2 + jCurrentTimeMillis4 + jCurrentTimeMillis6 + jCurrentTimeMillis8 + jCurrentTimeMillis10);
        sb2.append(") = beforeTraceTime(");
        sb2.append(jCurrentTimeMillis2);
        sb2.append(") + initTime(");
        sb2.append(jCurrentTimeMillis4);
        sb2.append(") + executeNLETime(");
        sb2.append(jCurrentTimeMillis6);
        sb2.append(") + commitTime(");
        sb2.append(jCurrentTimeMillis8);
        sb2.append(") + afterTraceTime(");
        sb2.append(jCurrentTimeMillis10);
        sb2.append(')');
        C725390SQs.LIZIZ(StringBuilderCache.release(sb2));
    }
}
