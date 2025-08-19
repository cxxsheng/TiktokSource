package com.tt.miniapp.livecast.core;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FrameWriter {
    public Canvas cacheCanvas;
    public Bitmap mSnapshot;
    public Surface mSurface;
    public SurfaceHolder mSurfaceHolder;

    public final synchronized void release() {
        this.cacheCanvas = null;
        this.mSurfaceHolder = null;
        this.mSurface = null;
    }

    public final void setSurface(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.mSurface = surface;
    }

    public final synchronized void tryPushSnapshotFrame(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Bitmap bitmap = this.mSnapshot;
        if (bitmap != null) {
            realPushFrame(bitmap, rect);
        }
    }

    public final synchronized void pushFrame(Bitmap buffer, Rect rect) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(rect, "rect");
        realPushFrame(buffer, rect);
        Bitmap bitmap = this.mSnapshot;
        if (bitmap != null) {
            LiveCastCache.INSTANCE.put(bitmap);
        }
        this.mSnapshot = buffer;
    }

    private final void realPushFrame(Bitmap bitmap, Rect rect) throws Throwable {
        if (bitmap.isRecycled()) {
            BdpLogger.e("SurfaceWriter", "pushFrame with Recycled bitmap");
            return;
        }
        Surface surface = this.mSurface;
        if (surface != null) {
            Canvas canvas = null;
            try {
                try {
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e = e;
            }
            if (!surface.isValid()) {
                return;
            }
            if (surface.isValid()) {
                Canvas canvasLockCanvas = surface.lockCanvas(null);
                try {
                    this.cacheCanvas = canvasLockCanvas;
                    canvasLockCanvas.drawBitmap(bitmap, rect, new Rect(0, 0, canvasLockCanvas.getWidth(), canvasLockCanvas.getHeight()), (Paint) null);
                    if (surface.isValid()) {
                        try {
                            surface.unlockCanvasAndPost(canvasLockCanvas);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.tt.m.liv7.co.fra7", "rea1pusfra", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("SurfaceWriter", "drawBitmapSync finally", e2);
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    canvas = canvasLockCanvas;
                    CatcherTrace.reportThrowable(e, "c.tt.m.liv7.co.fra7", "rea1pusfra", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("SurfaceWriter", "drawBitmapSync", e);
                    if (canvas != null && surface.isValid()) {
                        try {
                            surface.unlockCanvasAndPost(canvas);
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.tt.m.liv7.co.fra7", "rea1pusfra", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("SurfaceWriter", "drawBitmapSync finally", e4);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    canvas = canvasLockCanvas;
                    if (canvas != null && surface.isValid()) {
                        try {
                            surface.unlockCanvasAndPost(canvas);
                            throw th;
                        } catch (Exception e5) {
                            CatcherTrace.reportThrowable(e5, "c.tt.m.liv7.co.fra7", "rea1pusfra", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("SurfaceWriter", "drawBitmapSync finally", e5);
                            throw th;
                        }
                    }
                    throw th;
                }
            }
        }
    }
}
