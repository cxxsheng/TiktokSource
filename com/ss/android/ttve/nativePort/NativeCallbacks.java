package com.ss.android.ttve.nativePort;

import com.ss.android.ttve.model.VEFrame;
import com.ss.android.vesdk.model.BefTextLayout;
import com.ss.android.vesdk.model.BefTextLayoutResult;
import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public class NativeCallbacks {

    public interface AudioManagerCallback {
        boolean onIntercept();

        String onResult(String str, String str2);
    }

    public interface IAudioCaptureCallback {
        void onReceive(ByteBuffer byteBuffer);
    }

    public interface ICameraFrameCallback {
        void onResult(int i, float[] fArr, int i2, int i3, int i4, long j);

        void onResult(ByteBuffer byteBuffer, int i, int i2, long j);
    }

    public interface IFrameEffectCallback {
        void onResult(long j);
    }

    public interface IGetFrameCallback {

        /* renamed from: com.ss.android.ttve.nativePort.NativeCallbacks$IGetFrameCallback$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$onResult(IGetFrameCallback iGetFrameCallback, VEFrame vEFrame, boolean z) {
            }
        }

        void onResult(VEFrame vEFrame, boolean z);

        void onResult(int[] iArr, int i, int i2, long j, boolean z);
    }

    public interface ILensCallback {
        void onError(int i, int i2, String str);

        void onInfo(int i, int i2, int i3, String str);

        void onSuccess(int i, float f, int i2);
    }

    public interface OnARTextBitmapCallback {
        BefTextLayoutResult onResult(String str, BefTextLayout befTextLayout);
    }

    public interface OnARTextContentCallback {
        void onResult(String[] strArr);
    }

    public interface VEDistortionInfoCallback {
        void onResult(String str, String str2);
    }
}
