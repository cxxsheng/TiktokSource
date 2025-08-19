package com.ss.android.ugc.aweme.nita.inflate;

import android.app.Activity;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DetailInflateService implements IDetailInflaterCommitter {
    public static final DetailInflateService INSTANCE = new DetailInflateService();
    public final /* synthetic */ IDetailInflaterCommitter $$delegate_0 = DetailInflateCommitter.LIZ();

    @Override // com.ss.android.ugc.aweme.nita.inflate.IDetailInflaterCommitter
    public int[] getDetailV3LayoutArray(boolean z) {
        return this.$$delegate_0.getDetailV3LayoutArray(z);
    }

    @Override // com.ss.android.ugc.aweme.nita.inflate.IDetailInflaterCommitter
    @Deprecated(message = "抖音上不会再用了")
    public boolean preLoadView(Activity activity, int i, int i2) {
        return this.$$delegate_0.preLoadView(activity, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.nita.inflate.IDetailInflaterCommitter
    public void preloadOtherView(Activity activity, int[] layoutArray) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(layoutArray, "layoutArray");
        this.$$delegate_0.preloadOtherView(activity, layoutArray);
    }
}
