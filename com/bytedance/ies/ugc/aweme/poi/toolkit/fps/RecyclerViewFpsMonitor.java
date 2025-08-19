package com.bytedance.ies.ugc.aweme.poi.toolkit.fps;

import X.AbstractViewTreeObserverOnWindowAttachListenerC1917200zsh;
import Y.ASListenerS25S0100000_37;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class RecyclerViewFpsMonitor extends AbstractViewTreeObserverOnWindowAttachListenerC1917200zsh<RecyclerView> {
    public final ASListenerS25S0100000_37 e;

    @Override // X.AbstractViewTreeObserverOnWindowAttachListenerC1917200zsh
    public final void LIZ() {
        super.LIZ();
        ((RecyclerView) this.a).removeOnScrollListener(this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerViewFpsMonitor(RecyclerView view, String scene) {
        super(view, scene);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(scene, "scene");
        ASListenerS25S0100000_37 aSListenerS25S0100000_37 = new ASListenerS25S0100000_37(this, 6);
        this.e = aSListenerS25S0100000_37;
        view.addOnScrollListener(aSListenerS25S0100000_37);
    }
}
