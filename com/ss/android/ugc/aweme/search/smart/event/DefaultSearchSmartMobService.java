package com.ss.android.ugc.aweme.search.smart.event;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DefaultSearchSmartMobService implements ISearchSmartMobService {
    @Override // com.ss.android.ugc.aweme.search.smart.event.ISearchSmartMobService
    public final void LIZ(int i, String businessName, String scene, String str) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.aweme.search.smart.event.ISearchSmartMobService
    public final void LIZIZ(int i, String businessName, String scene) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(scene, "scene");
    }
}
