package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audioeffect;

import X.C725320SQl;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NLEAudioEffectEditorImplRuntime extends NLEAudioEffectEditorImpl implements INLEAudioEffectEditorRuntime {
    public final Function0<C725320SQl> LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NLEAudioEffectEditorImplRuntime(NLEModel nleModel, Function0<? extends C725320SQl> nleSession) {
        super(nleModel);
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        this.LIZJ = nleSession;
    }
}
