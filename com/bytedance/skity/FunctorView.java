package com.bytedance.skity;

import X.C0XNL;
import X.InterfaceC1101004Cf;
import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.skity.SkityFunctorCanvas;
import defpackage.v2;

/* loaded from: classes12.dex */
public class FunctorView extends View {
    public InterfaceC1101004Cf a;

    private native int nativeCreateFunctorHandler(long j, long j2);

    private native long nativeCreateInstance(int i, AssetManager assetManager, int i2);

    private native long nativeCreateInstanceLegacy();

    private native void nativeOnSizeChange(long j, int i, int i2);

    private native int nativeQueryRenderMode(long j);

    private native void nativeReleaseFunctor(long j, int i);

    private native void nativeReleaseInstance(long j);

    private native void nativeSetClient(long j, long j2);

    public int getNativeRenderMode() {
        return 0;
    }

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("skity");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void setClient(InterfaceC1101004Cf interfaceC1101004Cf) {
        if (this.a == null) {
            this.a = interfaceC1101004Cf;
            nativeSetClient(0L, ((SkityFunctorCanvas) interfaceC1101004Cf).LIZ());
            return;
        }
        throw new IllegalArgumentException("setClient already be called for this instance !!");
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
                CatcherTrace.reportThrowable(e, "c.b.skity.FunctorView", "com_bytedance_skity_FunctorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        nativeOnSizeChange(0L, getWidth(), getHeight());
    }
}
