package com.bytedance.sonic.canvas;

import X.C1792090wcu;
import X.ViewOnTouchListenerC1791990wck;
import android.content.ContextWrapper;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.Surface;
import android.view.WindowManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.SonicService;
import com.bytedance.sonic.base.service.ui.SonicFrameService;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicCanvasService implements SonicService, SonicFrameService.FrameCallback {
    public static final Companion LJI = new Companion();
    public long LIZ;
    public List<SonicView> LIZIZ;
    public SonicFrameService LIZJ;
    public boolean LIZLLL;
    public float LJ;
    public Handler LJFF;

    private final native long nativeCreateInstance(long j, float f);

    private final native long nativeCreateView(long j);

    private final native void nativeFinish(long j);

    private final native void nativeFlush(long j);

    private final native String nativeGetMonitorData(long j);

    private final native void nativeOnFrame(long j);

    private final native void nativeOnStop(long j);

    private final native void nativeOperateMonitor(long j, boolean z);

    private final native void nativeRemoveView(long j, long j2);

    private final native boolean nativeScreenshot(long j, long j2, int i, int i2, ByteBuffer byteBuffer);

    @JvmStatic
    public static final void onContentDrawing(SonicApp sonicApp, long j) {
        LJI.onContentDrawing(sonicApp, j);
    }

    @JvmStatic
    public static final void setFPS(SonicApp sonicApp, int i) {
        LJI.setFPS(sonicApp, i);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onPause() {
        SonicService.DefaultImpls.onPause(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onResume() {
        SonicService.DefaultImpls.onResume(this);
    }

    public final String getMonitorData() {
        if (!this.LIZLLL) {
            return null;
        }
        return nativeGetMonitorData(this.LIZ);
    }

    public final void closeMonitor() {
        if (!this.LIZLLL) {
            return;
        }
        this.LIZLLL = false;
        C1792090wcu.LIZIZ("SonicCanvasService", "Close monitor.");
        nativeOperateMonitor(this.LIZ, false);
    }

    public final void openMonitor() {
        if (this.LIZLLL) {
            return;
        }
        C1792090wcu.LIZIZ("SonicCanvasService", "Monitor open.");
        this.LIZLLL = true;
        nativeOperateMonitor(this.LIZ, true);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onDestroy() {
        SonicService.DefaultImpls.onDestroy(this);
        nativeFlush(this.LIZ);
        nativeOnStop(this.LIZ);
        SonicFrameService sonicFrameService = this.LIZJ;
        if (sonicFrameService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFrameService");
        }
        sonicFrameService.LIZIZ(this);
        List<SonicView> list = this.LIZIZ;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCanvases");
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            SonicView sonicView = (SonicView) it.next();
            nativeRemoveView(this.LIZ, sonicView.LIZIZ.c);
            C1792090wcu.LIZIZ("SonicOnFrameSurface", "SonicView::unbindPlatformView");
            ViewOnTouchListenerC1791990wck viewOnTouchListenerC1791990wck = sonicView.LIZIZ;
            synchronized (viewOnTouchListenerC1791990wck) {
                viewOnTouchListenerC1791990wck.d.nativeDestroy(viewOnTouchListenerC1791990wck.c);
                viewOnTouchListenerC1791990wck.c = 0L;
            }
        }
        List<SonicView> list2 = this.LIZIZ;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCanvases");
        }
        ((ArrayList) list2).clear();
        nativeFinish(this.LIZ);
        this.LIZ = 0L;
        C1792090wcu.LIZIZ("SonicCanvasService", "SonicCanvasService destroyed.");
    }

    @Override // com.bytedance.sonic.base.service.ui.SonicFrameService.FrameCallback
    public final void doFrame(long j) {
        nativeOnFrame(this.LIZ);
    }

    public final void LIZJ(SonicView view) {
        Object next;
        Intrinsics.checkNotNullParameter(view, "view");
        List<SonicView> list = this.LIZIZ;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCanvases");
        }
        Iterator it = ((ArrayList) list).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next, view)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        SonicView sonicView = (SonicView) next;
        if (sonicView != null) {
            nativeFlush(this.LIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove view: ");
            sb.append(sonicView);
            C1792090wcu.LIZIZ("SonicCanvasService", StringBuilderCache.release(sb));
            List<SonicView> list2 = this.LIZIZ;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCanvases");
            }
            ((ArrayList) list2).remove(sonicView);
            nativeRemoveView(this.LIZ, sonicView.LIZIZ.c);
            C1792090wcu.LIZIZ("SonicOnFrameSurface", "SonicView::unbindPlatformView");
            ViewOnTouchListenerC1791990wck viewOnTouchListenerC1791990wck = sonicView.LIZIZ;
            synchronized (viewOnTouchListenerC1791990wck) {
                viewOnTouchListenerC1791990wck.d.nativeDestroy(viewOnTouchListenerC1791990wck.c);
                viewOnTouchListenerC1791990wck.c = 0L;
            }
        }
    }

    public final void addView(SonicView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add View ");
        sb.append(view);
        C1792090wcu.LIZIZ("SonicCanvasService", StringBuilderCache.release(sb));
        view.LIZIZ.b = this.LJFF;
        long jNativeCreateView = nativeCreateView(this.LIZ);
        ViewOnTouchListenerC1791990wck viewOnTouchListenerC1791990wck = view.LIZIZ;
        synchronized (viewOnTouchListenerC1791990wck) {
            viewOnTouchListenerC1791990wck.c = jNativeCreateView;
            Surface surface = viewOnTouchListenerC1791990wck.a;
            if (surface != null) {
                viewOnTouchListenerC1791990wck.d.nativeSurfaceCreated(jNativeCreateView, surface);
            }
            SonicView sonicView = viewOnTouchListenerC1791990wck.d;
            if (sonicView.LIZ != null) {
                sonicView.nativeSetOnContentDrawing(jNativeCreateView);
            }
        }
        List<SonicView> list = this.LIZIZ;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCanvases");
        }
        ((ArrayList) list).add(view);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onInit(SonicApp sonicApp) {
        Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
        SonicService.DefaultImpls.onInit(this, sonicApp);
        SonicCanvasServiceKt.LIZ.getValue();
        this.LJFF = sonicApp.LIZIZ;
        ContextWrapper contextWrapper = sonicApp.LIZJ;
        if (contextWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
        }
        Object systemService = contextWrapper.getSystemService("window");
        if (systemService != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
            this.LJ = displayMetrics.density;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SonicCanvasService init, pixel ratio = ");
            sb.append(this.LJ);
            C1792090wcu.LIZIZ("SonicCanvasService", StringBuilderCache.release(sb));
            this.LIZ = nativeCreateInstance(sonicApp.LIZ, this.LJ);
            this.LIZIZ = new ArrayList();
            SonicFrameService sonicFrameService = (SonicFrameService) sonicApp.getService(SonicFrameService.class);
            this.LIZJ = sonicFrameService;
            if (sonicFrameService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFrameService");
            }
            sonicFrameService.addFrameCallback(this);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
    }

    public static final class Companion {
        @JvmStatic
        public final void setFPS(SonicApp sonicApp, int i) {
            ((SonicFrameService) sonicApp.getService(SonicFrameService.class)).LIZ(i);
        }

        @JvmStatic
        public final void onContentDrawing(SonicApp sonicApp, long j) {
            SonicView next;
            Runnable runnable;
            SonicCanvasService sonicCanvasService = (SonicCanvasService) sonicApp.getService(SonicCanvasService.class);
            String strValueOf = String.valueOf(j);
            List<SonicView> list = sonicCanvasService.LIZIZ;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCanvases");
            }
            Iterator<SonicView> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getId(), strValueOf)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SonicView sonicView = next;
            if (sonicView != null) {
                synchronized (sonicView) {
                    runnable = sonicView.LIZ;
                }
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    public final boolean screenshot(String viewId, int i, int i2, ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return nativeScreenshot(this.LIZ, Long.parseLong(viewId), i, i2, buffer);
    }
}
