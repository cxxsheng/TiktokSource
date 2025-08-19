package com.ss.android.ugc.aweme.familiar.portrait;

import X.C1074500dxV;
import X.C1341050ktQ;
import com.ss.android.ugc.aweme.familiar.utils.FTPortraitBuildManager;
import com.ss.android.ugc.aweme.feed.helper.IFTVideoInteractionObserver;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FTPortraitInteractionObserver implements IFTVideoInteractionObserver {
    public static volatile FTPortraitInteractionObserver LIZ;

    public static FTPortraitInteractionObserver LJ() {
        if (LIZ == null) {
            synchronized (FTPortraitInteractionObserver.class) {
                if (LIZ == null) {
                    LIZ = new FTPortraitInteractionObserver();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.helper.IFTVideoInteractionObserver
    public final void LIZ() {
        FTPortraitBuildManager.LJII();
    }

    @Override // com.ss.android.ugc.aweme.feed.helper.IFTVideoInteractionObserver
    public final void LIZLLL() {
        FTPortraitBuildManager.LJII();
    }

    @Override // com.ss.android.ugc.aweme.feed.helper.IFTVideoInteractionObserver
    public final void LIZJ(C1074500dxV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ) {
            FTPortraitBuildManager.LJII();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.helper.IFTVideoInteractionObserver
    public final void LIZIZ(Pair<? extends C1341050ktQ, Boolean> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getSecond().booleanValue()) {
            FTPortraitBuildManager.LJII();
        }
    }
}
