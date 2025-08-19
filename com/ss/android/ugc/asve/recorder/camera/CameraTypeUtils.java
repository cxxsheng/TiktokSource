package com.ss.android.ugc.asve.recorder.camera;

import com.ss.android.vesdk.VECameraSettings;
import kotlin.jvm.JvmStatic;

/* loaded from: classes30.dex */
public final class CameraTypeUtils {
    public static final CameraTypeUtils LIZ = new CameraTypeUtils();
    public static int LIZIZ = -1;

    @JvmStatic
    public static final boolean isCamera2Unit() {
        return isCamera2Unit(LIZIZ);
    }

    @JvmStatic
    public static final boolean isNotCamera1() {
        return isNotCamera1(LIZIZ);
    }

    public final void setCurrentCameraType(int i) {
        LIZIZ = i;
    }

    @JvmStatic
    public static final boolean isCamera2Unit(int i) {
        if (i == VECameraSettings.CAMERA_TYPE.TYPE2.ordinal()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isNotCamera1(int i) {
        if (i != VECameraSettings.CAMERA_TYPE.TYPE1.ordinal()) {
            return true;
        }
        return false;
    }
}
