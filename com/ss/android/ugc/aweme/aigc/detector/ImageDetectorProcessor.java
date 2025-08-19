package com.ss.android.ugc.aweme.aigc.detector;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ImageDetectorProcessor implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int a = 0;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public static void LIZ(LifecycleOwner lifecycleOwner, String imagePath, Function1 result) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(result, "result");
        LifecycleOwnerKt.getLifecycleScope(lifecycleOwner).launchWhenCreated(new ImageDetectorProcessor$startFaceDetector$1(result, imagePath, null));
    }
}
