package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter;

import X.C725320SQl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FilterEditorImplRuntime extends FilterEditorImpl {
    public final Function0<C725320SQl> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public FilterEditorImplRuntime(Function0<? extends C725320SQl> nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        this.LIZJ = nleSession;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.FilterEditorImpl, com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor
    public final void LJJJJ(String clipId, boolean z) {
        Intrinsics.checkNotNullParameter(clipId, "clipId");
        super.LJJJJ(clipId, z);
    }
}
