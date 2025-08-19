package com.lynx.canvas;

import android.graphics.Rect;
import android.view.MotionEvent;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes30.dex */
public class PlatformCanvasView {
    public float LIZIZ;
    public String LIZJ;
    public WeakReference<KryptonApp> LIZLLL;
    public long LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public Rect LJIIIZ;
    public Boolean LIZ = Boolean.FALSE;
    public boolean LJIIJ = false;

    private native long nativeCreateCanvasView(String str, long j, int i, int i2);

    private native void nativeDestroyCanvasView(long j);

    private native void nativeDispatchTouchEvent(long j, ByteBuffer byteBuffer);

    private native void nativeOnSurfaceChanged(long j, int i, int i2);

    private native void nativeOnSurfaceCreated(long j, long j2, int i, int i2, int i3);

    private native void nativeOnSurfaceDestroyed(long j);

    private native void nativeViewLayoutUpdate(long j, int i, int i2, int i3, int i4, int i5, int i6);

    public final void LIZIZ() {
        long j = this.LJ;
        if (j == 0) {
            return;
        }
        this.LJ = 0L;
        nativeDestroyCanvasView(j);
    }

    public final void LJFF() {
        long j = this.LJ;
        if (j == 0) {
            return;
        }
        this.LJIIJ = false;
        nativeOnSurfaceDestroyed(j);
    }

    public final void LIZJ(int i, int i2, Rect rect) {
        synchronized (this) {
            if (rect.equals(this.LJIIIZ) && this.LJFF == i && this.LJI == i2) {
                return;
            }
            this.LJIIIZ = rect;
            this.LJFF = i;
            this.LJI = i2;
            long j = this.LJ;
            if (j != 0) {
                nativeViewLayoutUpdate(j, rect.left, rect.right, rect.top, rect.bottom, i, i2);
            }
        }
    }

    public final void LIZ(MotionEvent motionEvent, Rect rect, Rect rect2) {
        int actionIndex = motionEvent.getActionIndex();
        int i = 5;
        if (actionIndex >= 5) {
            return;
        }
        int pointerCount = motionEvent.getPointerCount();
        if (pointerCount <= 5) {
            i = pointerCount;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(112);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocateDirect.clear();
        byteBufferAllocateDirect.put((byte) motionEvent.getActionMasked());
        byteBufferAllocateDirect.put((byte) i);
        byteBufferAllocateDirect.put((byte) actionIndex);
        byteBufferAllocateDirect.put((byte) 1);
        byteBufferAllocateDirect.putInt((int) ((rect2.left / this.LIZIZ) + 0.5f));
        byteBufferAllocateDirect.putInt((int) ((rect2.top / this.LIZIZ) + 0.5f));
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        for (int i2 = 0; i2 < i; i2++) {
            float x = (rect.left - rect2.left) + motionEvent.getX(i2);
            float y = (rect.top - rect2.top) + motionEvent.getY(i2);
            byteBufferAllocateDirect.putInt(motionEvent.getPointerId(i2));
            byteBufferAllocateDirect.putFloat(x / this.LIZIZ);
            byteBufferAllocateDirect.putFloat(y / this.LIZIZ);
            byteBufferAllocateDirect.putFloat((motionEvent.getX(i2) + rawX) / this.LIZIZ);
            byteBufferAllocateDirect.putFloat((motionEvent.getY(i2) + rawY) / this.LIZIZ);
        }
        long j = this.LJ;
        if (j != 0) {
            nativeDispatchTouchEvent(j, byteBufferAllocateDirect);
        }
    }

    public final void LJ(long j, int i, int i2, SurfaceScaleMode surfaceScaleMode) {
        if (i != 0 && i2 != 0) {
            long j2 = this.LJ;
            if (j2 != 0 && j != 0) {
                this.LJIIJ = true;
                nativeOnSurfaceCreated(j2, j, i, i2, surfaceScaleMode.value);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surface created but mNativeCanvasViewPtr ");
            sb.append(this.LJ);
            sb.append(" glSurfacePtr ");
            sb.append(j);
            KryptonLLog.e("PlatformCanvasView", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ignore notify surface created w ");
        sb2.append(i);
        sb2.append(" h ");
        sb2.append(i2);
        KryptonLLog.i("PlatformCanvasView", StringBuilderCache.release(sb2));
    }

    public final void LIZLLL(long j, int i, int i2, SurfaceScaleMode surfaceScaleMode) {
        synchronized (this) {
            if (i != 0 && i2 != 0) {
                if (!this.LJIIJ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("notify surface created w ");
                    sb.append(i);
                    sb.append(" h ");
                    sb.append(i2);
                    sb.append(" scaleMode ");
                    sb.append(surfaceScaleMode);
                    KryptonLLog.i("PlatformCanvasView", StringBuilderCache.release(sb));
                    this.LJII = i;
                    this.LJIIIIZZ = i2;
                    LJ(j, i, i2, surfaceScaleMode);
                    return;
                }
                if (this.LJII == i && this.LJIIIIZZ == i2) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("notify surface changed w ");
                sb2.append(i);
                sb2.append(" h ");
                sb2.append(i2);
                KryptonLLog.i("PlatformCanvasView", StringBuilderCache.release(sb2));
                this.LJII = i;
                this.LJIIIIZZ = i2;
                long j2 = this.LJ;
                if (j2 == 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("surface changed but mNativeCanvasViewPtr ");
                    sb3.append(this.LJ);
                    KryptonLLog.e("PlatformCanvasView", StringBuilderCache.release(sb3));
                } else {
                    nativeOnSurfaceChanged(j2, i, i2);
                }
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("ignore notify surface changed w ");
            sb4.append(i);
            sb4.append(" h ");
            sb4.append(i2);
            sb4.append(" or platform view disposed");
            KryptonLLog.i("PlatformCanvasView", StringBuilderCache.release(sb4));
        }
    }

    public final boolean LJI(String str, KryptonApp kryptonApp, float f, int i, int i2) {
        if (this.LIZ.booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Set name to initialized canvas with old name ");
            sb.append(this.LIZJ);
            sb.append(" new name ");
            sb.append(str);
            KryptonLLog.e("PlatformCanvasView", StringBuilderCache.release(sb));
            return true;
        }
        this.LIZIZ = f;
        this.LIZJ = str;
        this.LJFF = i;
        this.LJI = i2;
        this.LIZLLL = new WeakReference<>(kryptonApp);
        if (!Krypton.inst().LIZ) {
            KryptonLLog.w("PlatformCanvasView", "initCanvasInternal but krypton do not init.");
        } else {
            KryptonApp kryptonApp2 = this.LIZLLL.get();
            if (kryptonApp2 == null) {
                KryptonLLog.w("PlatformCanvasView", "krypton app has been released.");
            } else {
                long jNewNativeWeakPtr = kryptonApp2.newNativeWeakPtr();
                if (jNewNativeWeakPtr == 0) {
                    KryptonLLog.w("PlatformCanvasView", "canvas app has been destroyed.");
                } else {
                    this.LJ = nativeCreateCanvasView(this.LIZJ, jNewNativeWeakPtr, this.LJFF, this.LJI);
                    this.LIZ = Boolean.TRUE;
                    return true;
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init canvas internal failed ");
        sb2.append(str);
        KryptonLLog.e("PlatformCanvasView", StringBuilderCache.release(sb2));
        return false;
    }
}
