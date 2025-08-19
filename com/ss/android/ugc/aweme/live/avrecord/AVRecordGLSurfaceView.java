package com.ss.android.ugc.aweme.live.avrecord;

import X.C0XNL;
import X.C1784110wQ2;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AVRecordGLSurfaceView extends GLSurfaceView {
    public AsyncContext _async_context;
    public C1784110wQ2 a;

    public final SurfaceTexture getSurfaceTexture() {
        C1784110wQ2 c1784110wQ2 = this.a;
        if (c1784110wQ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRenderer");
            c1784110wQ2 = null;
        }
        return c1784110wQ2.b;
    }

    public final void LIZ() {
        C1784110wQ2 c1784110wQ2 = this.a;
        if (c1784110wQ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRenderer");
            c1784110wQ2 = null;
        }
        if (!Intrinsics.areEqual(c1784110wQ2.o, EGL14.EGL_NO_CONTEXT)) {
            EGL14.eglDestroyContext(c1784110wQ2.n, c1784110wQ2.o);
        }
        if (!Intrinsics.areEqual(c1784110wQ2.p, EGL14.EGL_NO_SURFACE)) {
            EGL14.eglDestroySurface(c1784110wQ2.n, c1784110wQ2.p);
        }
        c1784110wQ2.h = null;
        c1784110wQ2.n = null;
        c1784110wQ2.o = null;
        c1784110wQ2.p = null;
    }

    public final void setEncoderSurface(Surface surface) {
        C1784110wQ2 c1784110wQ2 = this.a;
        if (c1784110wQ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRenderer");
            c1784110wQ2 = null;
        }
        c1784110wQ2.h = surface;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.avrecord.AVRecordGLSurfaceView", "com_ss_android_ugc_aweme_live_avrecord_AVRecordGLSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setModelMatrix(float[] modelMatrix) {
        Intrinsics.checkNotNullParameter(modelMatrix, "modelMatrix");
        C1784110wQ2 c1784110wQ2 = this.a;
        C1784110wQ2 c1784110wQ22 = null;
        if (c1784110wQ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRenderer");
            c1784110wQ2 = null;
        }
        c1784110wQ2.j = modelMatrix;
        C1784110wQ2 c1784110wQ23 = this.a;
        if (c1784110wQ23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRenderer");
        } else {
            c1784110wQ22 = c1784110wQ23;
        }
        float[] fArr = c1784110wQ22.j;
        if (fArr != null) {
            Matrix.multiplyMM(c1784110wQ22.f3750m, 0, c1784110wQ22.k, 0, fArr, 0);
            float[] fArr2 = c1784110wQ22.f3750m;
            Matrix.multiplyMM(fArr2, 0, c1784110wQ22.l, 0, fArr2, 0);
        }
    }

    public AVRecordGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setEGLContextClientVersion(2);
        C1784110wQ2 c1784110wQ2 = new C1784110wQ2(this);
        this.a = c1784110wQ2;
        setRenderer(c1784110wQ2);
        setRenderMode(0);
    }
}
