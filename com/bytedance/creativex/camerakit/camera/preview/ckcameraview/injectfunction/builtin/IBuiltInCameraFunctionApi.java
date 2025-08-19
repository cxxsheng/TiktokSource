package com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin;

import X.C0RA2;
import X.C632030Oju;
import android.view.MotionEvent;

/* loaded from: classes9.dex */
public interface IBuiltInCameraFunctionApi extends C0RA2 {
    void delegateTouchEvent(MotionEvent motionEvent);

    void enableDoubleClick(boolean z);

    void enableFocusClick(boolean z);

    /* synthetic */ void enableFocusIcon(boolean z);

    void enableScale(boolean z);

    C632030Oju getCameraECInfo();

    boolean getExposureCompensationEnable();

    /* synthetic */ void hideExposureSeekBar();

    /* synthetic */ void hideFocusIcon();

    /* synthetic */ boolean isExposureSeekBarShowing();

    void setExposureCompensation(int i);

    void setExposureCompensationEnable(boolean z);

    /* synthetic */ void setExposureSeekBarProgress(float f);

    /* synthetic */ void setScreenAdapterMarginForUI(int i, int i2);

    /* synthetic */ void showExposureSeekBar(float f, float f2);

    /* synthetic */ void showFocusIcon(int i, int i2);
}
