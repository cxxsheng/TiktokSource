package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import android.view.View;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class e implements i1 {
    public final /* synthetic */ MiniAppLandingPageActivityV2 LIZ;

    public e(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2) {
        this.LIZ = miniAppLandingPageActivityV2;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.i1
    public final void LIZ(View item, LandingPageMiniAppInfo miniAppInfo, MiniAppType type) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ.a4(item, miniAppInfo, type);
    }
}
