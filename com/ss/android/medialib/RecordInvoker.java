package com.ss.android.medialib;

import X.C1756300vhB;
import android.opengl.EGLContext;
import com.ss.android.vesdk.faceinfo.FaceAttributeInfo;
import com.ss.android.vesdk.faceinfo.FaceDetectInfo;
import com.ss.android.vesdk.faceinfo.SkeletonInfo;
import com.ss.android.vesdk.model.BefTextLayout;
import com.ss.android.vesdk.model.BefTextLayoutResult;
import com.ss.android.vesdk.model.SceneDetectInfo;
import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public class RecordInvoker {

    public interface EffectAlgorithmCallback {
        void onResult(int[] iArr, long[] jArr, float f);
    }

    public interface FaceResultCallback {
        void onResult(FaceAttributeInfo faceAttributeInfo, FaceDetectInfo faceDetectInfo);
    }

    public interface OnARTextBitmapCallback {
        BefTextLayoutResult onResult(String str, BefTextLayout befTextLayout);
    }

    public interface OnARTextContentCallback {
        void onResult(String[] strArr);
    }

    public interface OnARTextCountCallback {
        void onResult(int i);
    }

    public interface OnCherEffectParmaCallback {
        void onCherEffect(String[] strArr, double[] dArr, boolean[] zArr);
    }

    public interface OnFrameCallback {
        void onFrame(int i, double d);

        void onFrame(ByteBuffer byteBuffer, int i, int i2, int i3, double d);

        void onInit(EGLContext eGLContext, int i, int i2, int i3, long j);
    }

    public interface OnHandDetectCallback {
        void onResult(int[] iArr);
    }

    public interface OnLensResultCallback {
        void onError(int i, int i2, String str);

        void onInfo(int i, int i2, int i3, String str);

        void onSuccess(int i, float f, int i2);
    }

    public interface OnPictureCallback {
        void onResult(int[] iArr, int i, int i2);
    }

    public interface OnPictureCallbackV2 {
        void onImage(int[] iArr, int i, int i2);

        void onResult(int i, int i2);
    }

    public interface OnPreviewRadioListener {
        void onInfo(int i, int i2);
    }

    public interface OnRunningErrorCallback {
        void onAccurateInfo(int i, double d);

        void onError(int i);

        void onInfo(int i, int i2);
    }

    public interface OnSceneDetectCallback {
        void onResult(SceneDetectInfo sceneDetectInfo);
    }

    public interface OnSkeletonDetectCallback {
        void onResult(SkeletonInfo skeletonInfo);
    }

    public interface OnSmartBeautyCallback {
        void onResult(C1756300vhB c1756300vhB);
    }
}
