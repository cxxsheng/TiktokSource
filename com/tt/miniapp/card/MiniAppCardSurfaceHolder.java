package com.tt.miniapp.card;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MiniAppCardSurfaceHolder implements SurfaceHolder {
    public ArrayList<SurfaceHolder.Callback> mCallbacks = new ArrayList<>();
    public Surface mSurface;

    @Override // android.view.SurfaceHolder
    public boolean isCreating() {
        return false;
    }

    @Override // android.view.SurfaceHolder
    public void setFixedSize(int i, int i2) {
    }

    @Override // android.view.SurfaceHolder
    public void setFormat(int i) {
    }

    @Override // android.view.SurfaceHolder
    public void setKeepScreenOn(boolean z) {
    }

    @Override // android.view.SurfaceHolder
    public void setSizeFromLayout() {
    }

    @Override // android.view.SurfaceHolder
    public void setType(int i) {
    }

    @Override // android.view.SurfaceHolder
    public void unlockCanvasAndPost(Canvas canvas) {
    }

    @Override // android.view.SurfaceHolder
    public Surface getSurface() {
        return this.mSurface;
    }

    @Override // android.view.SurfaceHolder
    public Rect getSurfaceFrame() {
        return new Rect();
    }

    @Override // android.view.SurfaceHolder
    public Canvas lockCanvas() {
        return new Canvas();
    }

    private final ArrayList<SurfaceHolder.Callback> getSurfaceCallbacks() {
        ArrayList<SurfaceHolder.Callback> arrayList = new ArrayList<>();
        synchronized (this.mCallbacks) {
            Iterator<SurfaceHolder.Callback> it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return arrayList;
    }

    public MiniAppCardSurfaceHolder(Surface surface) {
        this.mSurface = surface;
    }

    @Override // android.view.SurfaceHolder
    public Canvas lockCanvas(Rect rect) {
        return new Canvas();
    }

    @Override // android.view.SurfaceHolder
    public void removeCallback(SurfaceHolder.Callback callback) {
        if (callback == null) {
            return;
        }
        synchronized (this.mCallbacks) {
            this.mCallbacks.remove(callback);
        }
    }

    @Override // android.view.SurfaceHolder
    public void addCallback(SurfaceHolder.Callback callback) {
        if (callback == null) {
            return;
        }
        synchronized (this.mCallbacks) {
            if (!this.mCallbacks.contains(callback)) {
                this.mCallbacks.add(callback);
            }
        }
    }

    public final void surfaceDestroyed(Surface surface) {
        this.mSurface = null;
        Iterator<SurfaceHolder.Callback> it = getSurfaceCallbacks().iterator();
        while (it.hasNext()) {
            it.next().surfaceDestroyed(this);
        }
    }

    public final void surfaceChanged(Surface surface, int i, int i2) {
        Iterator<SurfaceHolder.Callback> it = getSurfaceCallbacks().iterator();
        while (it.hasNext()) {
            it.next().surfaceChanged(this, 1, i, i2);
        }
    }

    public final void surfaceCreated(Surface surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.mSurface = surface;
        Iterator<SurfaceHolder.Callback> it = getSurfaceCallbacks().iterator();
        while (it.hasNext()) {
            it.next().surfaceCreated(this);
        }
    }
}
