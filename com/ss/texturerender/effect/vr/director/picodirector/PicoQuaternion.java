package com.ss.texturerender.effect.vr.director.picodirector;

import com.ss.texturerender.math.Quaternion;
import com.ss.texturerender.math.Vector3d;
import java.util.ArrayList;

/* loaded from: classes47.dex */
public class PicoQuaternion {
    public static Vector3d mCameraForward;
    public static float mFieldView;
    public static ArrayList<Integer> mSubIndexArray = new ArrayList<>();
    public static Quaternion mVRQuaternion;

    public static Vector3d getCameraForward() {
        return mCameraForward;
    }

    public static float getFieldView() {
        return mFieldView;
    }

    public static ArrayList<Integer> getSubIndexArray() {
        return mSubIndexArray;
    }

    public static Quaternion getVRQuaternion() {
        return mVRQuaternion;
    }

    public static void updateVRSubIndex(int[] iArr, int i) {
        mSubIndexArray.clear();
        for (int i2 = 0; i2 < i; i2++) {
            mSubIndexArray.add(Integer.valueOf(iArr[i2]));
        }
    }

    public static void updateVRCameraForaward(float f, float f2, float f3, float f4) {
        mCameraForward = new Vector3d(f, f2, f3);
        mFieldView = f4;
    }

    public static void updateVRQuaternion(float f, float f2, float f3, float f4, int i) {
        double d;
        double d2 = f;
        double d3 = f2;
        if (i == 1) {
            d = f3;
        } else {
            d = -f3;
        }
        mVRQuaternion = new Quaternion(d2, d3, d, f4);
    }
}
