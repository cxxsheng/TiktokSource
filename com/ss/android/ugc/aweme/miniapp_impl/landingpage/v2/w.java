package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class w implements n1 {
    public final /* synthetic */ MiniAppLandingPageActivityV2 LIZ;

    public w(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2) {
        this.LIZ = miniAppLandingPageActivityV2;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.n1
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            this.LIZ.Z3(false);
        } else {
            if (ev.getAction() != 1) {
                return;
            }
            this.LIZ.Z3(true);
        }
    }
}
