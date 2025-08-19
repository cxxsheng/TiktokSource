package com.bytedance.ui_component;

import X.C2274461DtZ;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes19.dex */
public final class InfiniSurfaceHolder implements SurfaceHolder {
    public final SurfaceHolder LIZ;
    public final InfiniSurfaceView LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public final List<SurfaceHolder.Callback> LJI;

    @Override // android.view.SurfaceHolder
    public final void setType(int i) {
    }

    @Override // android.view.SurfaceHolder
    public final boolean isCreating() {
        return this.LIZ.isCreating();
    }

    @Override // android.view.SurfaceHolder
    public final void setSizeFromLayout() {
        this.LIZ.setSizeFromLayout();
    }

    @Override // android.view.SurfaceHolder
    public final Surface getSurface() {
        Surface surface = this.LIZ.getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
        return surface;
    }

    @Override // android.view.SurfaceHolder
    public final Rect getSurfaceFrame() {
        Rect surfaceFrame = this.LIZ.getSurfaceFrame();
        Intrinsics.checkNotNullExpressionValue(surfaceFrame, "getSurfaceFrame(...)");
        return surfaceFrame;
    }

    @Override // android.view.SurfaceHolder
    public final Canvas lockCanvas() {
        Canvas canvasLockCanvas = this.LIZ.lockCanvas();
        Intrinsics.checkNotNullExpressionValue(canvasLockCanvas, "lockCanvas(...)");
        return canvasLockCanvas;
    }

    @Override // android.view.SurfaceHolder
    public final void setFormat(int i) {
        this.LIZ.setFormat(i);
    }

    @Override // android.view.SurfaceHolder
    public final void setKeepScreenOn(boolean z) {
        this.LIZ.setKeepScreenOn(z);
    }

    @Override // android.view.SurfaceHolder
    public final void removeCallback(SurfaceHolder.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((CopyOnWriteArrayList) this.LJI).remove(callback);
    }

    @Override // android.view.SurfaceHolder
    public final void unlockCanvasAndPost(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.LIZ.unlockCanvasAndPost(canvas);
    }

    @Override // android.view.SurfaceHolder
    public final Canvas lockCanvas(Rect dirty) {
        Intrinsics.checkNotNullParameter(dirty, "dirty");
        Canvas canvasLockCanvas = this.LIZ.lockCanvas(dirty);
        Intrinsics.checkNotNullExpressionValue(canvasLockCanvas, "lockCanvas(...)");
        return canvasLockCanvas;
    }

    @Override // android.view.SurfaceHolder
    public final void addCallback(SurfaceHolder.Callback callback) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZJ) {
            callback.surfaceCreated(this);
            int i3 = this.LIZLLL;
            if (i3 != -1 && (i = this.LJ) != -1 && (i2 = this.LJFF) != -1) {
                callback.surfaceChanged(this, i3, i, i2);
            }
        }
        if (!((CopyOnWriteArrayList) this.LJI).contains(callback)) {
            ((CopyOnWriteArrayList) this.LJI).add(callback);
        }
    }

    @Override // android.view.SurfaceHolder
    public final void setFixedSize(int i, int i2) {
        this.LIZ.setFixedSize(i, i2);
    }

    public InfiniSurfaceHolder(SurfaceHolder target, InfiniSurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        this.LIZ = target;
        this.LIZIZ = surfaceView;
        this.LIZLLL = -1;
        this.LJ = -1;
        this.LJFF = -1;
        this.LJI = new CopyOnWriteArrayList();
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: com.bytedance.ui_component.InfiniSurfaceHolder$innerCallback$1
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder holder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    InfiniSurfaceHolder infiniSurfaceHolder = this.a;
                    infiniSurfaceHolder.LIZJ = true;
                    Iterator it = ((CopyOnWriteArrayList) infiniSurfaceHolder.LJI).iterator();
                    while (it.hasNext()) {
                        ((SurfaceHolder.Callback) it.next()).surfaceCreated(holder);
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder) {
                CoroutineScope coroutineScope;
                FragmentActivity fragmentActivity;
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.a.LIZJ = false;
                Lazy lazy = SCreationConfig.LIZ;
                if (((Boolean) SCreationConfig.LJJIIZI.getValue()).booleanValue()) {
                    Context context = this.a.LIZIZ.getContext();
                    if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || (coroutineScope = (LifecycleCoroutineScope) C2274461DtZ.LIZ(fragmentActivity, new ALambdaS844S0100000_13(fragmentActivity, 63))) == null) {
                        coroutineScope = GlobalScope.INSTANCE;
                    }
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new InfiniSurfaceHolder$innerCallback$1$surfaceDestroyed$1(this.a, holder, null), 2, null);
                    return;
                }
                CukaieManifest.LJFF().i("StickySurfaceHolder surfaceDestroyed callback");
                Iterator it = ((CopyOnWriteArrayList) this.a.LJI).iterator();
                while (it.hasNext()) {
                    ((SurfaceHolder.Callback) it.next()).surfaceDestroyed(holder);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                InfiniSurfaceHolder infiniSurfaceHolder = this.a;
                infiniSurfaceHolder.LIZLLL = i;
                infiniSurfaceHolder.LJ = i2;
                infiniSurfaceHolder.LJFF = i3;
                Iterator it = ((CopyOnWriteArrayList) infiniSurfaceHolder.LJI).iterator();
                while (it.hasNext()) {
                    ((SurfaceHolder.Callback) it.next()).surfaceChanged(holder, i, i2, i3);
                }
            }
        };
        CallbackContextCarrier.captureAndSet(callback);
        target.addCallback(callback);
    }
}
