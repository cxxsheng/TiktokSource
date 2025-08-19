package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect;

import X.C714730Ru0;
import X.C725320SQl;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NLEEffectEditorImplRuntime extends NLEEffectEditorImpl implements INLEEffectEditorRuntime {
    public final Function0<C725320SQl> LJ;
    public final ConcurrentHashMap<Integer, MutableLiveData<C714730Ru0>> LJFF;
    public final MutableLiveData<C714730Ru0> LJI;
    public boolean LJII;
    public final Lazy LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime
    public final NLEEffectEditorImplRuntime$runtimeApi$2$1 LIZ() {
        return (NLEEffectEditorImplRuntime$runtimeApi$2$1) this.LJIIIIZZ.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NLEEffectEditorImplRuntime(NLEModel nleModel, Function0<? extends C725320SQl> nleSession) {
        super(nleModel);
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        this.LJ = nleSession;
        this.LJFF = new ConcurrentHashMap<>();
        this.LJI = new MutableLiveData<>();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 476));
    }
}
