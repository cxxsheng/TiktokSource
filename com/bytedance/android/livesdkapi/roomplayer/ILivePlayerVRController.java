package com.bytedance.android.livesdkapi.roomplayer;

import X.C1659906Ve;
import X.C902420ZLp;
import android.view.MotionEvent;

/* loaded from: classes16.dex */
public interface ILivePlayerVRController {
    public static final C1659906Ve LLLLIIL = C1659906Ve.LIZ;

    void applyVrEffect(C902420ZLp c902420ZLp, boolean z);

    boolean checkSeiRawForVrMode(String str);

    int getGyroStatusInitial();

    int getVRFov();

    void gyroEnable(boolean z);

    void onHeadPoseUpdate(float f, float f2, float f3, float f4, float f5, float f6, float f7);

    void onTouchEvent(MotionEvent motionEvent);

    void recenter(boolean z);

    void setGyroStatusInitial(int i);

    void setVrDirectMode(int i);

    void setVrFovParsed(boolean z);

    void toggleVr(boolean z);

    void vrWatchMode(int i);

    /* loaded from: classes34.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void recenter$default(ILivePlayerVRController iLivePlayerVRController, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = true;
                }
                iLivePlayerVRController.recenter(z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recenter");
        }
    }
}
