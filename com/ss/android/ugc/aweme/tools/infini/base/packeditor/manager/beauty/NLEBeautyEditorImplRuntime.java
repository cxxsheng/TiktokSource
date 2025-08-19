package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.beauty;

import X.C725320SQl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NLEBeautyEditorImplRuntime extends NLEBeautyEditorImpl implements INLEBeautyEditorRuntime {
    public final Function0<C725320SQl> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public NLEBeautyEditorImplRuntime(Function0<? extends C725320SQl> nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        this.LIZJ = nleSession;
    }
}
