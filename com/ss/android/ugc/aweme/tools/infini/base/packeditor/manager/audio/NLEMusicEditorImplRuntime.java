package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio;

import X.C725320SQl;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NLEMusicEditorImplRuntime extends NLEMusicEditorImpl implements INLEMusicEditorRuntime {
    public final Function0<C725320SQl> LJI;
    public final Lazy LJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NLEMusicEditorImplRuntime(NLEModel nleModel, Function0<? extends C725320SQl> nleSession) {
        super(nleModel);
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        this.LJI = nleSession;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 475));
    }
}
