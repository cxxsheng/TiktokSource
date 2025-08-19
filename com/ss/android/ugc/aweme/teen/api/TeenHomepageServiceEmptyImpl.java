package com.ss.android.ugc.aweme.teen.api;

import android.app.Activity;
import android.view.View;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenHomepageServiceEmptyImpl implements ITeenHomepageService {
    @Override // com.ss.android.ugc.aweme.teen.api.ITeenHomepageService
    public final boolean LIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenHomepageService
    public final <T extends AbsGlobalNitaView> View LIZIZ(Activity activity, int i, String viewTag) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenHomepageService
    public final View LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenHomepageService
    public final boolean LJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenHomepageService
    public final void addNitaView() {
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenHomepageService
    public final VideoUrlHook preCacheVideoHook() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenHomepageService
    public final void preloadNitaView() {
    }
}
