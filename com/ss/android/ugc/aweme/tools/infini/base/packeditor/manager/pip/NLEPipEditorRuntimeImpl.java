package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.pip;

import X.C714020Rsr;
import X.C714040Rst;
import X.C725320SQl;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NLEPipEditorRuntimeImpl extends NLEPipEditorImpl implements INLEPipEditorRuntime {
    public final Function0<C725320SQl> LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NLEPipEditorRuntimeImpl(NLEModel nleModel, Function0<? extends C725320SQl> nleSession) {
        super(nleModel);
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        this.LIZLLL = nleSession;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.pip.INLEPipEditorRuntime
    public final void LJLIL(String uuid, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C714020Rsr c714020Rsr = this.LIZJ.get(uuid);
        if (c714020Rsr != null) {
            c714020Rsr.l = f;
            c714020Rsr.f2097m = f2;
            c714020Rsr.j = f3;
            c714020Rsr.k = f4;
            this.LIZLLL.invoke().LIZLLL().LJLJJL(uuid, C714040Rst.LIZ(c714020Rsr.l) / 2.0f, -(C714040Rst.LIZIZ(c714020Rsr.f2097m) / 2.0f), c714020Rsr.j, c714020Rsr.k, c714020Rsr.i);
            this.LIZLLL.invoke().LJIIJ().LLIL();
        }
    }
}
