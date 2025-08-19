package com.bytedance.common.ultra.danmaku.view;

import X.C0XNL;
import X.C1783350wOo;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.render.IRender;
import com.bytedance.common.ultra.danmaku.util.ViewExtKt;
import com.bytedance.common.ultra.danmaku.view.IDanmakuView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes14.dex */
public final class DanmakuTextureView extends TextureView implements IDanmakuView {
    public static final Paint CLEAN_PAINT;
    public final Rect inOutDirty;
    public final Object lock;
    public volatile Surface mSurface;
    public IRender render;
    public final MutableStateFlow<Boolean> viewVisibleState;
    public static final Companion Companion = new Companion();
    public static final int $stable = 8;

    public static final class Companion {
    }

    public boolean com_bytedance_common_ultra_danmaku_view_DanmakuTextureView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_common_ultra_danmaku_view_DanmakuTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public boolean renderOnUIThread() {
        return false;
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void clearContents() {
        IDanmakuView.DefaultImpls.clearContents(this);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public MutableStateFlow<Boolean> getViewVisibleState() {
        return this.viewVisibleState;
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void prepareRenderCanvas() {
        IDanmakuView.DefaultImpls.prepareRenderCanvas(this);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public KClass<?> canvasType() {
        return IDanmakuView.DefaultImpls.canvasType(this);
    }

    private final boolean isViewRealVisible() {
        if (getVisibility() == 0 && ViewExtKt.getContainerVisible(this)) {
            return true;
        }
        return false;
    }

    public final boolean needAdapterSurfaceTextureBlack() {
        boolean z;
        String str = C1783350wOo.LIZ;
        int i = Build.VERSION.SDK_INT;
        if (i > 28) {
            return false;
        }
        if (i == 28) {
            z = true;
        } else {
            z = false;
        }
        if (z & (!C1783350wOo.LIZLLL)) {
            return false;
        }
        return true;
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (DanmakuGlobalConfig.Companion.getInstance().getViewVisibilityFix()) {
            getViewVisibleState().setValue(Boolean.valueOf(isViewRealVisible()));
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (DanmakuGlobalConfig.Companion.getInstance().getViewVisibilityFix()) {
            getViewVisibleState().setValue(Boolean.FALSE);
        }
    }

    static {
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint.setColor(0);
        CLEAN_PAINT = paint;
    }

    public final void clearSurfaceText() {
        Canvas canvasLockCanvas;
        Surface surface = this.mSurface;
        if (surface == null) {
            return;
        }
        synchronized (this.lock) {
            try {
                canvasLockCanvas = surface.lockCanvas(this.inOutDirty);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.ul.dan.v.dan5", "clesurte", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (canvasLockCanvas == null) {
                return;
            }
            canvasLockCanvas.drawRect(this.inOutDirty, CLEAN_PAINT);
            surface.unlockCanvasAndPost(canvasLockCanvas);
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void setDanmakuContext(DanmakuContext danmakuContext) {
        IDanmakuView.DefaultImpls.setDanmakuContext(this, danmakuContext);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void setRender(IRender iRender) {
        this.render = iRender;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuTextureView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewVisibleState = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.inOutDirty = new Rect();
        this.lock = new Object();
        setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.bytedance.common.ultra.danmaku.view.DanmakuTextureView.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                DanmakuTextureView danmakuTextureView = DanmakuTextureView.this;
                synchronized (danmakuTextureView.lock) {
                    Surface surface2 = danmakuTextureView.mSurface;
                    if (surface2 != null) {
                        surface2.release();
                    }
                    danmakuTextureView.mSurface = null;
                }
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                DanmakuTextureView.this.inOutDirty.set(0, 0, i, i2);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                DanmakuTextureView danmakuTextureView = DanmakuTextureView.this;
                synchronized (danmakuTextureView.lock) {
                    danmakuTextureView.mSurface = new Surface(surface);
                    danmakuTextureView.inOutDirty.set(0, 0, i, i2);
                    if (danmakuTextureView.needAdapterSurfaceTextureBlack()) {
                        danmakuTextureView.clearSurfaceText();
                    }
                }
            }
        });
        setOpaque(false);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void requestNextFrame(int i) {
        synchronized (this.lock) {
            Surface surface = this.mSurface;
            if (surface != null) {
                Canvas canvasLockCanvas = surface.lockCanvas(this.inOutDirty);
                if (canvasLockCanvas == null) {
                    return;
                }
                canvasLockCanvas.drawRect(this.inOutDirty, CLEAN_PAINT);
                try {
                    IRender iRender = this.render;
                    if (iRender != null) {
                        iRender.render(canvasLockCanvas);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.ul.dan.v.dan5", "renexfra", "java/lang/Exception", ProfileManager.VERSION);
                }
                surface.unlockCanvasAndPost(canvasLockCanvas);
            }
        }
    }

    public static boolean com_bytedance_common_ultra_danmaku_view_DanmakuTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DanmakuTextureView danmakuTextureView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(danmakuTextureView.com_bytedance_common_ultra_danmaku_view_DanmakuTextureView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, danmakuTextureView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.ul.dan.v.dan5", "com_bytedance_common_ultra_danmaku_view_DanmakuTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.TextureView, android.view.View
    public void onVisibilityChanged(View changedView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (DanmakuGlobalConfig.Companion.getInstance().getViewVisibilityFix()) {
            if (i != 0) {
                getViewVisibleState().setValue(Boolean.FALSE);
                return;
            } else {
                getViewVisibleState().setValue(Boolean.valueOf(isViewRealVisible()));
                return;
            }
        }
        MutableStateFlow<Boolean> viewVisibleState = getViewVisibleState();
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        viewVisibleState.setValue(Boolean.valueOf(z));
    }
}
