package com.ss.android.ugc.aweme.player.sdk.api;

import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.util.SurfaceWrapper;

/* loaded from: classes36.dex */
public interface IVideoSurfaceListener {

    /* renamed from: com.ss.android.ugc.aweme.player.sdk.api.IVideoSurfaceListener$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$onSurfaceAvailable(IVideoSurfaceListener iVideoSurfaceListener, Surface surface) {
        }

        public static void $default$onSurfaceDestroyed(IVideoSurfaceListener iVideoSurfaceListener, Surface surface) {
        }

        public static void $default$onSurfaceTextureUpdated(IVideoSurfaceListener iVideoSurfaceListener, Surface surface) {
        }
    }

    void LIZ();

    void LIZIZ();

    void LIZJ(SurfaceWrapper surfaceWrapper);
}
