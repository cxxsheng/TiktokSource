package com.ss.android.vesdk;

import android.graphics.Bitmap;
import com.ss.android.vesdk.algorithm.VECommAlgoInfo;
import java.util.HashMap;

/* loaded from: classes30.dex */
public class VEListener {

    public interface VEApplogListener {
        void LIZ();
    }

    /* loaded from: classes19.dex */
    public interface VECallListener {
        void onDone(int i);
    }

    public interface VECameraStateExtListener extends VECameraStateListener {

        /* renamed from: com.ss.android.vesdk.VEListener$VECameraStateExtListener$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$onInfoForTrack(VECameraStateExtListener vECameraStateExtListener, int i, int i2, String str, long j) {
            }
        }

        void onError(int i, String str);

        void onInfo(int i, int i2, String str);

        void onInfoForTrack(int i, int i2, String str, long j);
    }

    public interface VECameraStateListener {
        void cameraOpenFailed(int i);

        void cameraOpenSuccess();
    }

    /* loaded from: classes19.dex */
    public interface VECommAlgInfoListener {
        void LIZ(int i, HashMap<String, VECommAlgoInfo> map);
    }

    public interface VEEditorCompileListener {
        void onCompileDone();

        void onCompileError(int i, int i2, float f, String str);

        void onCompileProgress(float f);
    }

    public interface VEEditorEffectListener {
        void onDone();
    }

    /* loaded from: classes19.dex */
    public interface VEInfoStickerBufferListener {
        Bitmap onGetBuffer(int i);
    }

    public interface VEMessageCenterListener {
    }
}
