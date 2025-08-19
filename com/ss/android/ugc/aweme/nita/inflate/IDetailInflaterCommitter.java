package com.ss.android.ugc.aweme.nita.inflate;

import android.app.Activity;
import kotlin.Deprecated;

/* loaded from: classes22.dex */
public interface IDetailInflaterCommitter {
    int[] getDetailV3LayoutArray(boolean z);

    @Deprecated(message = "抖音上不会再用了")
    boolean preLoadView(Activity activity, int i, int i2);

    void preloadOtherView(Activity activity, int[] iArr);
}
