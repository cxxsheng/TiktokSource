package com.bytedance.creativex.camerakit.camera.preview.ckcameraview.basefunction.view;

import X.C0RAN;
import X.C0RAP;
import X.C0RAV;
import X.C0XNL;
import X.C705120ReV;
import X.C705140ReX;
import X.InterfaceC705130ReW;
import X.InterfaceC705150ReY;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.basefunction.view.CKCameraView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class CKCameraView extends FrameLayout implements C0RAN {
    public AppCompatActivity a;
    public boolean b;
    public final C705120ReV c;
    public final C705140ReX d;
    public final CameraViewLayerMgr e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CKCameraView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C0RAN
    public C0RAV getCkCameraViewLikeFunction() {
        return this.e;
    }

    @Override // X.C0RAN
    public InterfaceC705150ReY getFunctionApiMgr() {
        return this.d;
    }

    @Override // X.C0RAN
    public final void onDestroy() {
        C705140ReX c705140ReX = this.d;
        for (Map.Entry<Class<?>, InterfaceC705130ReW<?>> entry : c705140ReX.LIZJ.entrySet()) {
            Class<?> key = entry.getKey();
            InterfaceC705130ReW<?> value = entry.getValue();
            if (!c705140ReX.LIZLLL.contains(key)) {
                value.onDestroy();
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.b.cre.cam5.cam1.pre2.ckcameraview.basefunction.v.CKCameraView", "com_bytedance_creativex_camerakit_camera_preview_ckcameraview_basefunction_view_CKCameraView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0RAN
    public void init(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        CameraViewLayerMgr cameraViewLayerMgr = this.e;
        cameraViewLayerMgr.getClass();
        cameraViewLayerMgr.LIZIZ = new FrameLayout(cameraViewLayerMgr.LIZ.getContext());
        cameraViewLayerMgr.LIZJ = new FrameLayout(cameraViewLayerMgr.LIZ.getContext());
        cameraViewLayerMgr.LIZLLL = new FrameLayout(cameraViewLayerMgr.LIZ.getContext());
        CKCameraView cKCameraView = cameraViewLayerMgr.LIZ;
        FrameLayout frameLayout = cameraViewLayerMgr.LIZIZ;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLayer");
            frameLayout = null;
        }
        cKCameraView.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        CKCameraView cKCameraView2 = cameraViewLayerMgr.LIZ;
        FrameLayout frameLayout3 = cameraViewLayerMgr.LIZJ;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleLayer");
            frameLayout3 = null;
        }
        cKCameraView2.addView(frameLayout3, new FrameLayout.LayoutParams(-1, -1));
        CKCameraView cKCameraView3 = cameraViewLayerMgr.LIZ;
        FrameLayout frameLayout4 = cameraViewLayerMgr.LIZLLL;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLayer");
        } else {
            frameLayout2 = frameLayout4;
        }
        cKCameraView3.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        this.b = true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ReV] */
    public CKCameraView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        attributeSet = (i2 & 2) != 0 ? null : attributeSet;
        i = (i2 & 4) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, i);
        this.c = new C0RAP() { // from class: X.0ReV
            @Override // X.C0RAP
            public final CKCameraView LIZ() {
                return this.LIZ;
            }

            @Override // X.C0RAP
            public final AppCompatActivity getActivity() {
                AppCompatActivity appCompatActivity = this.LIZ.a;
                if (appCompatActivity == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hostActivity");
                    return null;
                }
                return appCompatActivity;
            }
        };
        this.d = new C705140ReX(new ALambdaS847S0100000_16(this, 13), new ALambdaS847S0100000_16(this, 14));
        this.e = new CameraViewLayerMgr(this);
    }
}
