package com.bytedance.creativex.camerakit.camera.preview.ckcameraview.basefunction.view;

import X.C0RAQ;
import X.C0RAV;
import X.C705160ReZ;
import X.InterfaceC704210Rd2;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.basefunction.CKCameraViewLayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class CameraViewLayerMgr implements C0RAV {
    public final CKCameraView LIZ;
    public FrameLayout LIZIZ;
    public FrameLayout LIZJ;
    public FrameLayout LIZLLL;
    public final Lazy LJ;

    @Override // X.C0RAV
    public final CKCameraView getView() {
        return this.LIZ;
    }

    @Override // X.C0RAV
    public final int LIZJ() {
        return ((InterfaceC704210Rd2) this.LJ.getValue()).od().getWidth();
    }

    @Override // X.C0RAV
    public final int LIZLLL() {
        return ((InterfaceC704210Rd2) this.LJ.getValue()).od().getHeight();
    }

    @Override // X.C0RAV
    public final boolean LIZ(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return TimonTransmit.android_view_View_postDelayed(this.LIZ, action, 1000L);
    }

    @Override // X.C0RAV
    public final void removeView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LIZIZ(view, C705160ReZ.LIZ);
    }

    public CameraViewLayerMgr(CKCameraView ckCameraView) {
        Intrinsics.checkNotNullParameter(ckCameraView, "ckCameraView");
        this.LIZ = ckCameraView;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 15));
    }

    @Override // X.C0RAV
    public final void addView(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        FrameLayout frameLayout = this.LIZJ;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleLayer");
            frameLayout = null;
        }
        frameLayout.addView(child);
    }

    @Override // X.C0RAV
    public final void addView(View child, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        LJ(child, params, C705160ReZ.LIZ);
    }

    @Override // X.C0RAV
    public final void LIZIZ(View view, CKCameraViewLayer layer) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layer, "layer");
        FrameLayout frameLayout = null;
        if (Intrinsics.areEqual(layer, CKCameraViewLayer.Bottom.LIZ)) {
            FrameLayout frameLayout2 = this.LIZIZ;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomLayer");
            } else {
                frameLayout = frameLayout2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view);
            return;
        }
        if (Intrinsics.areEqual(layer, C705160ReZ.LIZ)) {
            FrameLayout frameLayout3 = this.LIZJ;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("middleLayer");
            } else {
                frameLayout = frameLayout3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view);
            return;
        }
        if (Intrinsics.areEqual(layer, C0RAQ.LIZ)) {
            FrameLayout frameLayout4 = this.LIZLLL;
            if (frameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topLayer");
            } else {
                frameLayout = frameLayout4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // X.C0RAV
    public final void LJ(View child, ViewGroup.LayoutParams params, CKCameraViewLayer layer) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(layer, "layer");
        FrameLayout frameLayout = null;
        if (Intrinsics.areEqual(layer, CKCameraViewLayer.Bottom.LIZ)) {
            FrameLayout frameLayout2 = this.LIZIZ;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomLayer");
            } else {
                frameLayout = frameLayout2;
            }
            frameLayout.addView(child, params);
            return;
        }
        if (Intrinsics.areEqual(layer, C705160ReZ.LIZ)) {
            FrameLayout frameLayout3 = this.LIZJ;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("middleLayer");
            } else {
                frameLayout = frameLayout3;
            }
            frameLayout.addView(child, params);
            return;
        }
        if (Intrinsics.areEqual(layer, C0RAQ.LIZ)) {
            FrameLayout frameLayout4 = this.LIZLLL;
            if (frameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topLayer");
            } else {
                frameLayout = frameLayout4;
            }
            frameLayout.addView(child, params);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }
}
