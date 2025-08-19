package com.bytedance.android.livesdkapi.eventbus;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSJumpCameraEventKt {
    public static final void applyCameraEvent(Bundle bundle, VSJumpCameraEvent event) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        applyCamera(bundle, event.getCameraId(), event.LIZLLL, event.getStyle());
    }

    public static final void applyCamera(Bundle bundle, long j, long j2, int i) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        bundle.putLong("live.intent.extra.EXTRA_VS_CAMERA_ID", j);
        bundle.putLong("live.intent.extra.EXTRA_VS_MATCH_ID", j2);
        bundle.putInt("live.intent.extra.EXTRA_VS_CAMERA_STYLE", i);
    }
}
