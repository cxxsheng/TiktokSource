package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.InterfaceC1659530tB6;
import X.InterfaceC1701350uGY;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class RTSDialogUtilImpl implements InterfaceC1701350uGY {
    public final InterfaceC1659530tB6 LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC1701350uGY
    public final boolean LIZ() {
        DialogShowingManager dialogShowingManager = (DialogShowingManager) this.LIZIZ.getValue();
        if (dialogShowingManager == null || !dialogShowingManager.isCommentPanelShowing(true)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1701350uGY
    public final boolean LIZIZ() {
        DialogShowingManager dialogShowingManager = (DialogShowingManager) this.LIZIZ.getValue();
        if (dialogShowingManager == null || !dialogShowingManager.getMovieAnchorDialogShowing(true)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1701350uGY
    public final boolean LIZJ() {
        DialogShowingManager dialogShowingManager = (DialogShowingManager) this.LIZIZ.getValue();
        if (dialogShowingManager == null || !dialogShowingManager.isLongPressLayerShowing(true)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1701350uGY
    public final boolean LIZLLL() {
        DialogShowingManager dialogShowingManager = (DialogShowingManager) this.LIZIZ.getValue();
        if (dialogShowingManager == null || !dialogShowingManager.isSharePanelShowing(true)) {
            return false;
        }
        return true;
    }

    public RTSDialogUtilImpl(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.LIZ = feedContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 924));
    }
}
