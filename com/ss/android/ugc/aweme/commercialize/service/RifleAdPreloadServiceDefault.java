package com.ss.android.ugc.aweme.commercialize.service;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RifleAdPreloadServiceDefault implements IRifleAdPreloadService {
    @Override // com.ss.android.ugc.aweme.commercialize.service.IRifleAdPreloadService
    public final View LIZ(Activity context, int i, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IRifleAdPreloadService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IRifleAdPreloadService
    public final void LIZJ(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IRifleAdPreloadService
    public final void LIZLLL(Map<String, int[]> views) {
        Intrinsics.checkNotNullParameter(views, "views");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IRifleAdPreloadService
    public final View getContainerLoadingView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IRifleAdPreloadService
    public final void unbind() {
    }
}
