package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class f implements c {
    public final /* synthetic */ MiniAppLandingPageActivityV2 LIZ;

    public f(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2) {
        this.LIZ = miniAppLandingPageActivityV2;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.c
    public final void LIZ(View item, MiniAppType type) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ.onPostFmp(item);
    }
}
