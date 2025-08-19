package com.bytedance.skity.adapter;

import android.view.Surface;
import com.bytedance.skity.graphics.Canvas;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SurfaceCanvasAdapter implements ICanvasAdapter {
    public GPUSurface surface;

    @Override // com.bytedance.skity.adapter.ICanvasAdapter
    public void recycle() {
        this.surface = null;
    }

    public final void onSurfaceDestroyed() {
        recycle();
    }

    @Override // com.bytedance.skity.adapter.ICanvasAdapter
    public Canvas lockCanvas() {
        GPUSurface gPUSurface = this.surface;
        if (gPUSurface != null) {
            return gPUSurface.LIZ();
        }
        return null;
    }

    @Override // com.bytedance.skity.adapter.ICanvasAdapter
    public void unLockAndPost(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        GPUSurface gPUSurface = this.surface;
        if (gPUSurface != null) {
            gPUSurface.LIZJ(canvas);
        }
    }

    public final void onSurfaceChanged(Surface surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        GPUSurface gPUSurface = this.surface;
        if (gPUSurface != null && Intrinsics.areEqual(gPUSurface.a, surface)) {
            GPUSurface gPUSurface2 = this.surface;
            if (gPUSurface2 != null) {
                gPUSurface2.LIZIZ(i, i2);
                return;
            }
            return;
        }
        this.surface = new GPUSurface(surface, i, i2);
    }
}
