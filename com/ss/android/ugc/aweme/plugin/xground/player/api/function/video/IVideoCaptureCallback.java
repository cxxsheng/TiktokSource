package com.ss.android.ugc.aweme.plugin.xground.player.api.function.video;

import android.util.Size;

/* loaded from: classes35.dex */
public interface IVideoCaptureCallback {
    void onCameraInitialized(Size size);

    void onError(int i, String str);
}
