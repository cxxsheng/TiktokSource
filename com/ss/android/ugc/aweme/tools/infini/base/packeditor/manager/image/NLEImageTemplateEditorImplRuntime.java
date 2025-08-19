package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.image;

import X.C725320SQl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NLEImageTemplateEditorImplRuntime extends NLEImageTemplateEditorImpl implements INLEImageTemplateEditorRuntime {
    public final Function0<C725320SQl> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public NLEImageTemplateEditorImplRuntime(Function0<? extends C725320SQl> nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        this.LIZIZ = nleSession;
    }
}
