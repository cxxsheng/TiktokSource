package com.ss.android.ugc.aweme.commercialize.service;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes40.dex */
public final class AdPreloadViewProviderDefault implements IAdPreloadViewProvider {
    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final boolean LIZ(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final int[] LIZIZ(Aweme aweme) {
        return new int[0];
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final String tag() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final AdViewPreloadStage stage() {
        return AdViewPreloadStage.STAGE_NONE;
    }
}
