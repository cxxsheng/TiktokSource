package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager;

import X.C725320SQl;
import X.C725360SQp;
import X.C725390SQs;
import X.InterfaceC714670Rtu;
import X.InterfaceC725460SQz;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audioeffect.INLEAudioEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.beauty.INLEBeautyEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.pip.INLEPipEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PackEditorRuntime extends PackEditor {
    public final Function1<Integer, Unit> LJIJI;
    public final Function0<C725320SQl> LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public final Lazy LJJIFFI;
    public final Lazy LJJII;
    public final Lazy LJJIII;
    public final Lazy LJJIIJ;
    public final Lazy LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final Lazy LJJIIZI;
    public final Lazy LJJIJ;
    public final C725360SQp LJJIJIIJI;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor
    public final C725360SQp LJIILLIIL() {
        return this.LJJIJIIJI;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor
    public final IAdjustmentEditor LIZJ() {
        return (IAdjustmentEditor) this.LJJII.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor
    public final INLEBeautyEditor LJ() {
        return (INLEBeautyEditor) this.LJJIJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor
    public final InterfaceC725460SQz<INLEMainTrackEditorRuntime> LJII() {
        return (InterfaceC725460SQz) this.LJIL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor
    public final IFilterEditor LJIIIIZZ() {
        return (IFilterEditor) this.LJJIFFI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor
    /* renamed from: LJIJJ, reason: merged with bridge method [inline-methods] */
    public final INLEAudioEffectEditorRuntime LIZLLL() {
        return (INLEAudioEffectEditorRuntime) this.LJJIIJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor
    /* renamed from: LJIJJLI, reason: merged with bridge method [inline-methods] */
    public final INLEEffectEditorRuntime LJI() {
        return (INLEEffectEditorRuntime) this.LJJIIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor
    /* renamed from: LJIL, reason: merged with bridge method [inline-methods] */
    public final INLEFilterTypeEffectsEditorRuntime LJIIIZ() {
        return (INLEFilterTypeEffectsEditorRuntime) this.LJJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public final INLEMainTrackEditorRuntime LJIIJ() {
        return (INLEMainTrackEditorRuntime) this.LJIJJLI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor
    /* renamed from: LJJI, reason: merged with bridge method [inline-methods] */
    public final INLEMusicEditorRuntime LJIIJJI() {
        return (INLEMusicEditorRuntime) this.LJJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor
    /* renamed from: LJJIFFI, reason: merged with bridge method [inline-methods] */
    public final INLEPipEditorRuntime LJIILIIL() {
        return (INLEPipEditorRuntime) this.LJJIIZI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor
    /* renamed from: LJJII, reason: merged with bridge method [inline-methods] */
    public final INLEStickerEditorRuntime LJIILJJIL() {
        return (INLEStickerEditorRuntime) this.LJJIII.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor
    public final void LJIJ(INLEEditor subEditor, BaseOperation operation) {
        Intrinsics.checkNotNullParameter(subEditor, "subEditor");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (this.LJJIJIIJI.LIZJ(subEditor, operation, (InterfaceC714670Rtu) this.LJIILLIIL.getValue())) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start | PackEditorRuntime | ");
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
        operation.LIZIZ(this.LJIJJ.invoke());
        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis5;
        long jCurrentTimeMillis7 = System.currentTimeMillis();
        operation.LIZJ(LJIIL());
        long jCurrentTimeMillis8 = System.currentTimeMillis() - jCurrentTimeMillis7;
        long jCurrentTimeMillis9 = System.currentTimeMillis();
        if (!((Boolean) EditKitPackEditorCrash.LIZ.getValue()).booleanValue() || !operation.LJII()) {
            this.LIZ.LIZJ();
        }
        long jCurrentTimeMillis10 = System.currentTimeMillis() - jCurrentTimeMillis9;
        long jCurrentTimeMillis11 = System.currentTimeMillis();
        operation.LIZ(this.LJIJJ.invoke());
        long jCurrentTimeMillis12 = System.currentTimeMillis() - jCurrentTimeMillis11;
        long jCurrentTimeMillis13 = System.currentTimeMillis();
        LJIILL().LIZIZ(this, subEditor, operation);
        long jCurrentTimeMillis14 = System.currentTimeMillis() - jCurrentTimeMillis13;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("end   | PackEditorRuntime | ");
        sb2.append(operation.LIZIZ);
        sb2.append(" | totalTime(");
        sb2.append(jCurrentTimeMillis2 + jCurrentTimeMillis4 + jCurrentTimeMillis6 + jCurrentTimeMillis8 + jCurrentTimeMillis10 + jCurrentTimeMillis12 + jCurrentTimeMillis14);
        sb2.append(") = beforeTraceTime(");
        sb2.append(jCurrentTimeMillis2);
        sb2.append(") + initTime(");
        sb2.append(jCurrentTimeMillis4);
        sb2.append(") + beforeExecuteTime(");
        sb2.append(jCurrentTimeMillis6);
        sb2.append(") + executeNLETime(");
        sb2.append(jCurrentTimeMillis8);
        sb2.append(") + commitTime(");
        sb2.append(jCurrentTimeMillis10);
        sb2.append(") + afterCommitTime(");
        sb2.append(jCurrentTimeMillis12);
        sb2.append(") + afterTraceTime(");
        sb2.append(jCurrentTimeMillis14);
        sb2.append(')');
        C725390SQs.LIZIZ(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PackEditorRuntime(NLEEditor editor, Function1<? super Integer, Unit> editorConsumer, Function0<? extends C725320SQl> nleSession) {
        super(editor);
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(editorConsumer, "editorConsumer");
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        this.LJIJI = editorConsumer;
        this.LJIJJ = nleSession;
        editor.addConsumer(new NLEEditorListener() { // from class: X.0SQr
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                PackEditorRuntime packEditorRuntime = this.LIZ;
                packEditorRuntime.LJIJI.invoke(Integer.valueOf(packEditorRuntime.LJIJJ.invoke().LIZ));
                INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = this.LIZ.LJIIJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NLECommit ");
                sb.append(this.LIZ.LJIJJ.invoke().LIZ);
                iNLEMainTrackEditorRuntimeLJIIJ.LJJJLL(StringBuilderCache.release(sb));
            }
        });
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 421));
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 469));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 472));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 471));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 470));
        this.LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 465));
        this.LJJIII = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 474));
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 466));
        this.LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 420));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 468));
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 473));
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 467));
        this.LJJIJIIJI = new C725360SQp(this, editor, nleSession);
    }
}
