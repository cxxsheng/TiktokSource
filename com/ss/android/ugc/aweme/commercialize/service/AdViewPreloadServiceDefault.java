package com.ss.android.ugc.aweme.commercialize.service;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdViewPreloadServiceDefault implements IAdViewPreloadService {
    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdViewPreloadService
    public final void LIZ(Activity activity, List<Integer> list) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdViewPreloadService
    public final void LIZIZ(Activity activity, int[] resIds, String tag, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(resIds, "resIds");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdViewPreloadService
    public final void release(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdViewPreloadService
    public final View LIZJ(Activity activity, ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        View viewInflate = viewStub.inflate();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdViewPreloadService
    public final View LIZLLL(Activity activity, int i, String tag, ViewGroup viewGroup, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new View(activity);
    }
}
