package com.bytedance.sonic.camera;

import android.graphics.SurfaceTexture;
import android.util.Size;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.camera.SonicCameraService;
import com.bytedance.sonic.permission.PermissionType;
import com.bytedance.sonic.permission.SonicPermissionService;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS33S0000100_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicCameraContext {
    public static final Companion LIZJ = new Companion();
    public final SonicCameraService.SonicCamera LIZ;
    public SurfaceTexture LIZIZ;

    @JvmStatic
    public static final void getCameraPermission(SonicApp sonicApp, long j) {
        LIZJ.getCameraPermission(sonicApp, j);
    }

    @JvmStatic
    public static final native void nativeCallbackPermission(boolean z, long j);

    @JvmStatic
    public static final SonicCameraContext requestCamera(SonicApp sonicApp, String str, boolean z, int i) {
        return LIZJ.requestCamera(sonicApp, str, z, i);
    }

    private final void focus() {
        this.LIZ.focus();
    }

    private final int getHeight() {
        return this.LIZ.getHeight();
    }

    private final int getWidth() {
        return this.LIZ.getWidth();
    }

    private final void pause() {
        this.LIZ.pause();
    }

    private final void updateTexture() {
        SurfaceTexture surfaceTexture = this.LIZIZ;
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
        }
    }

    private final void dispose() {
        this.LIZ.release();
        SurfaceTexture surfaceTexture = this.LIZIZ;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.LIZIZ = null;
    }

    private final void resume() {
        SurfaceTexture surfaceTexture = this.LIZIZ;
        if (surfaceTexture != null) {
            this.LIZ.resume(surfaceTexture);
        }
    }

    public SonicCameraContext(SonicCameraService.SonicCamera cameraImpl) {
        Intrinsics.checkNotNullParameter(cameraImpl, "cameraImpl");
        this.LIZ = cameraImpl;
    }

    private final void play(int i) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(i);
        this.LIZ.play(surfaceTexture);
        this.LIZIZ = surfaceTexture;
    }

    private final boolean isGranted(SonicApp sonicApp) {
        return ((SonicPermissionService) sonicApp.getService(SonicPermissionService.class)).requestGranted(CollectionsKt__CollectionsJVMKt.listOf(PermissionType.CAMERA));
    }

    public static final class Companion {
        @JvmStatic
        public final void getCameraPermission(SonicApp sonicApp, long j) {
            Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
            ((SonicPermissionService) sonicApp.getService(SonicPermissionService.class)).requestPermission(CollectionsKt__CollectionsJVMKt.listOf(PermissionType.CAMERA), new ALambdaS33S0000100_35(j, 2));
        }

        @JvmStatic
        public final SonicCameraContext requestCamera(SonicApp sonicApp, String position, boolean z, int i) {
            Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
            Intrinsics.checkNotNullParameter(position, "position");
            return new SonicCameraContext(((SonicCameraService) sonicApp.getService(SonicCameraService.class)).requestCamera(new SonicCameraConfig(position, z, new Size(0, 0), i)));
        }
    }
}
