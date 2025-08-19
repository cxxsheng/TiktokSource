package com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin;

import X.C0BIW;
import X.C0RA2;
import X.C0RAN;
import X.C0RAP;
import X.C0RAV;
import X.C1099304Bo;
import X.C632030Oju;
import X.InterfaceC705130ReW;
import android.animation.AnimatorSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.view.CameraViewHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BuiltInCameraFunctionImpl implements InterfaceC705130ReW<IBuiltInCameraFunctionApi>, IBuiltInCameraFunctionApi {
    public final C0RAP a;
    public final ICameraController b;
    public final int c;
    public final C0RAN d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Lazy h;
    public final Lazy i;
    public boolean j;

    @Override // X.InterfaceC705130ReW
    public final C0RA2 getApi() {
        return this;
    }

    @Override // X.InterfaceC705130ReW
    public final void onDestroy() {
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final boolean getExposureCompensationEnable() {
        return this.j;
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final C632030Oju getCameraECInfo() {
        return this.b.getCameraECInfo();
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final boolean isExposureSeekBarShowing() {
        return LJIJJLI().LJFF;
    }

    public final CameraViewHelper LJIJJLI() {
        return (CameraViewHelper) this.i.getValue();
    }

    @Override // X.InterfaceC705130ReW
    public final void init() {
        C0RAV ckCameraViewLikeFunction = this.d.getCkCameraViewLikeFunction();
        final AppCompatActivity activity = this.a.getActivity();
        ckCameraViewLikeFunction.addView(new FrameLayout(activity) { // from class: X.0BIV
            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                ((C0BIW) this.a.h.getValue()).onTouchEvent(event);
                if (Boolean.TRUE != null) {
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(true, event, this);
                            return true;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.cre.cam5.cam1.pre2.ckcameraview.injectfunction.bui5.BuiltInCameraFunctionImpl$init$1", "com_bytedance_creativex_camerakit_camera_preview_ckcameraview_injectfunction_builtin_BuiltInCameraFunctionImpl$init$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        }, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void hideExposureSeekBar() {
        CameraViewHelper cameraViewHelperLJIJJLI = LJIJJLI();
        if (cameraViewHelperLJIJJLI.LJFF) {
            if (cameraViewHelperLJIJJLI.LJIILIIL) {
                ((AnimatorSet) cameraViewHelperLJIJJLI.LJIIJ.getValue()).end();
            } else {
                ((AnimatorSet) cameraViewHelperLJIJJLI.LJIIJJI.getValue()).end();
            }
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void hideFocusIcon() {
        CameraViewHelper cameraViewHelperLJIJJLI = LJIJJLI();
        if (cameraViewHelperLJIJJLI.LJ) {
            if (cameraViewHelperLJIJJLI.LJIILIIL) {
                ((AnimatorSet) cameraViewHelperLJIJJLI.LJIIJ.getValue()).end();
            } else {
                ((AnimatorSet) cameraViewHelperLJIJJLI.LJIIL.getValue()).end();
            }
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void enableDoubleClick(boolean z) {
        this.e = z;
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void enableFocusClick(boolean z) {
        this.f = z;
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void enableScale(boolean z) {
        this.g = z;
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void setExposureCompensationEnable(boolean z) {
        this.j = z;
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void enableFocusIcon(boolean z) {
        LJIJJLI().LJIILJJIL = z;
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void setExposureCompensation(int i) {
        this.b.setExposureCompensation(i);
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void delegateTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((C0BIW) this.h.getValue()).onTouchEvent(event);
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void setExposureSeekBarProgress(float f) {
        CameraViewHelper cameraViewHelperLJIJJLI = LJIJJLI();
        if (cameraViewHelperLJIJJLI.LJIILIIL) {
            ((AnimatorSet) cameraViewHelperLJIJJLI.LJIIJ.getValue()).end();
            cameraViewHelperLJIJJLI.LIZJ().removeView(cameraViewHelperLJIJJLI.LJII);
            cameraViewHelperLJIJJLI.LIZJ().removeView(cameraViewHelperLJIJJLI.LIZIZ());
            cameraViewHelperLJIJJLI.LIZJ().addView(cameraViewHelperLJIJJLI.LIZIZ());
            cameraViewHelperLJIJJLI.LIZJ().addView(cameraViewHelperLJIJJLI.LJII);
            cameraViewHelperLJIJJLI.LJFF = true;
            cameraViewHelperLJIJJLI.LJ = true;
        } else {
            ((AnimatorSet) cameraViewHelperLJIJJLI.LJIIL.getValue()).end();
            ((AnimatorSet) cameraViewHelperLJIJJLI.LJIIJJI.getValue()).end();
            cameraViewHelperLJIJJLI.LIZJ().removeView(cameraViewHelperLJIJJLI.LJII);
            cameraViewHelperLJIJJLI.LIZJ().removeView(cameraViewHelperLJIJJLI.LIZIZ());
            cameraViewHelperLJIJJLI.LIZJ().addView(cameraViewHelperLJIJJLI.LIZIZ());
            cameraViewHelperLJIJJLI.LIZJ().addView(cameraViewHelperLJIJJLI.LJII);
            cameraViewHelperLJIJJLI.LJFF = true;
            cameraViewHelperLJIJJLI.LJ = true;
        }
        cameraViewHelperLJIJJLI.LIZIZ().setProgress(f);
        float progress = cameraViewHelperLJIJJLI.LIZIZ().getProgress();
        C632030Oju cameraECInfo = cameraViewHelperLJIJJLI.LIZJ.getCameraECInfo();
        if (cameraECInfo != null) {
            int i = cameraECInfo.LIZJ;
            int i2 = cameraECInfo.LIZ;
            if (Math.abs(i) < Math.abs(i2)) {
                i2 = -i;
            } else if (Math.abs(i2) < Math.abs(i)) {
                i = -i2;
            }
            cameraViewHelperLJIJJLI.LIZJ.setExposureCompensation((int) ((progress * (i2 - i)) + i));
        }
        ((AnimatorSet) cameraViewHelperLJIJJLI.LJIIJJI.getValue()).start();
        ((AnimatorSet) cameraViewHelperLJIJJLI.LJIIL.getValue()).start();
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void setScreenAdapterMarginForUI(int i, int i2) {
        CameraViewHelper cameraViewHelperLJIJJLI = LJIJJLI();
        cameraViewHelperLJIJJLI.LJIIIIZZ = i;
        cameraViewHelperLJIJJLI.LJIIIZ = i2;
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void showExposureSeekBar(float f, float f2) {
        float fDip2Px;
        CameraViewHelper cameraViewHelperLJIJJLI = LJIJJLI();
        if (cameraViewHelperLJIJJLI.LJFF) {
            ((AnimatorSet) cameraViewHelperLJIJJLI.LJIIJJI.getValue()).end();
        }
        cameraViewHelperLJIJJLI.LIZJ().removeView(cameraViewHelperLJIJJLI.LIZIZ());
        if (f > UIUtils.getScreenWidth(cameraViewHelperLJIJJLI.LIZ) - UIUtils.dip2Px(cameraViewHelperLJIJJLI.LIZ, 64.0f)) {
            fDip2Px = f - UIUtils.dip2Px(cameraViewHelperLJIJJLI.LIZ, 51.5f);
        } else {
            fDip2Px = f + UIUtils.dip2Px(cameraViewHelperLJIJJLI.LIZ, 51.5f);
        }
        double seekBarTotalLength = (cameraViewHelperLJIJJLI.LJIIIIZZ + cameraViewHelperLJIJJLI.LJIIIZ) - (cameraViewHelperLJIJJLI.LIZIZ().getSeekBarTotalLength() * 0.5d);
        double d = f2;
        if (cameraViewHelperLJIJJLI.LJIIIIZZ + (cameraViewHelperLJIJJLI.LIZIZ().getSeekBarTotalLength() * 0.5d) <= d && d <= seekBarTotalLength) {
            float[] fArr = {fDip2Px, f2};
            cameraViewHelperLJIJJLI.LJFF = true;
            C1099304Bo c1099304BoLIZIZ = cameraViewHelperLJIJJLI.LIZIZ();
            float f3 = fArr[0];
            float f4 = fArr[1];
            c1099304BoLIZIZ.f = f3;
            c1099304BoLIZIZ.g = f4;
            C1099304Bo c1099304BoLIZIZ2 = cameraViewHelperLJIJJLI.LIZIZ();
            c1099304BoLIZIZ2.k = false;
            c1099304BoLIZIZ2.h = 0.5f;
            c1099304BoLIZIZ2.invalidate();
            cameraViewHelperLJIJJLI.LIZIZ().setAlpha(1.0f);
            cameraViewHelperLJIJJLI.LIZJ.setExposureCompensation(0);
            cameraViewHelperLJIJJLI.LIZJ().addView(cameraViewHelperLJIJJLI.LIZIZ());
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void showFocusIcon(int i, int i2) {
        CameraViewHelper cameraViewHelperLJIJJLI = LJIJJLI();
        if ((!cameraViewHelperLJIJJLI.LJ || cameraViewHelperLJIJJLI.LIZJ.getExposureCompensationEnable()) && cameraViewHelperLJIJJLI.LJIILJJIL) {
            ImageView imageView = cameraViewHelperLJIJJLI.LJII;
            imageView.setImageResource(cameraViewHelperLJIJJLI.LIZLLL);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            ImageView imageView2 = cameraViewHelperLJIJJLI.LJII;
            int iDip2Px = (int) UIUtils.dip2Px(cameraViewHelperLJIJJLI.LIZ, 65.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDip2Px, iDip2Px);
            layoutParams.leftMargin = (int) (i - (UIUtils.dip2Px(cameraViewHelperLJIJJLI.LIZ, 60.0f) / 2));
            if (UIUtils.isRTL(cameraViewHelperLJIJJLI.LIZ)) {
                layoutParams.rightMargin = (UIUtils.getScreenWidth(cameraViewHelperLJIJJLI.LIZ) - layoutParams.leftMargin) - iDip2Px;
            }
            layoutParams.topMargin = i2 - (((int) UIUtils.dip2Px(cameraViewHelperLJIJJLI.LIZ, 60.0f)) / 2);
            if (layoutParams.leftMargin > UIUtils.getScreenWidth(cameraViewHelperLJIJJLI.LIZ) - iDip2Px) {
                layoutParams.leftMargin = UIUtils.getScreenWidth(cameraViewHelperLJIJJLI.LIZ) - iDip2Px;
            }
            if (UIUtils.isRTL(cameraViewHelperLJIJJLI.LIZ) && layoutParams.rightMargin > UIUtils.getScreenWidth(cameraViewHelperLJIJJLI.LIZ) - iDip2Px) {
                layoutParams.rightMargin = UIUtils.getScreenWidth(cameraViewHelperLJIJJLI.LIZ) - iDip2Px;
            }
            if (layoutParams.leftMargin < 0) {
                layoutParams.leftMargin = 0;
            }
            if (UIUtils.isRTL(cameraViewHelperLJIJJLI.LIZ) && layoutParams.rightMargin < 0) {
                layoutParams.rightMargin = 0;
            }
            if (layoutParams.topMargin > UIUtils.getScreenHeight(cameraViewHelperLJIJJLI.LIZ) - iDip2Px) {
                layoutParams.topMargin = UIUtils.getScreenHeight(cameraViewHelperLJIJJLI.LIZ) - iDip2Px;
            }
            if (layoutParams.topMargin < 0) {
                layoutParams.topMargin = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams);
            if (cameraViewHelperLJIJJLI.LJ) {
                if (cameraViewHelperLJIJJLI.LJIILIIL) {
                    ((AnimatorSet) cameraViewHelperLJIJJLI.LJIIJ.getValue()).end();
                } else {
                    ((AnimatorSet) cameraViewHelperLJIJJLI.LJIIL.getValue()).end();
                }
            }
            cameraViewHelperLJIJJLI.LIZJ().removeView(cameraViewHelperLJIJJLI.LJII);
            cameraViewHelperLJIJJLI.LJII.setAlpha(1.0f);
            cameraViewHelperLJIJJLI.LIZJ().addView(cameraViewHelperLJIJJLI.LJII);
            ((AnimatorSet) cameraViewHelperLJIJJLI.LJIIJ.getValue()).start();
            cameraViewHelperLJIJJLI.LJ = true;
        }
    }

    public BuiltInCameraFunctionImpl(C0RAP cameraContext, ICameraController cameraController, int i) {
        Intrinsics.checkNotNullParameter(cameraContext, "cameraContext");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        this.a = cameraContext;
        this.b = cameraController;
        this.c = i;
        this.d = cameraContext.LIZ();
        this.e = true;
        this.f = true;
        this.g = true;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 16));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 17));
    }
}
