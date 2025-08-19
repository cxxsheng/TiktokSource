package com.ss.android.ugc.aweme.tools.beauty.impl.view;

import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.tools.beauty.manager.BeautyDownloadManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class InternalBeautyListView$updateExclusiveData$1$check$1$1$1$1$4$1 extends AdaptedFunctionReference implements Function1<ComposerBeauty, Boolean> {
    public InternalBeautyListView$updateExclusiveData$1$check$1$1$1$1$4$1(Object obj) {
        super(1, obj, BeautyDownloadManager.class, "isBeautyAvailable", "isBeautyAvailable(Lcom/ss/android/ugc/aweme/beauty/ComposerBeauty;Z)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(ComposerBeauty p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((BeautyDownloadManager) this.receiver).LJ(p0, false));
    }
}
