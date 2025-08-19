package com.ss.android.ugc.aweme.search.components.filter.mob;

import X.AbstractC20793016Ib;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FilterPanelPatchMobEvent extends AbstractC20793016Ib<FilterPanelPatchMobEvent> {
    public final String LJIJJ;

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        LIZLLL("patchResult", this.LJIJJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterPanelPatchMobEvent(String patchResult) {
        super("filter_panel_patch_result");
        Intrinsics.checkNotNullParameter(patchResult, "patchResult");
        this.LJIJJ = patchResult;
    }
}
