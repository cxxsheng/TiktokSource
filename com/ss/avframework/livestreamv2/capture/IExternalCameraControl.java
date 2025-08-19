package com.ss.avframework.livestreamv2.capture;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface IExternalCameraControl {

    public interface ExternalCameraListener {

        /* renamed from: com.ss.avframework.livestreamv2.capture.IExternalCameraControl$ExternalCameraListener$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static long $default$getAverageExposureTime(ExternalCameraListener externalCameraListener) {
                return 0L;
            }

            public static long $default$getAvgFps(ExternalCameraListener externalCameraListener) {
                return 0L;
            }

            public static long $default$getISOInfo(ExternalCameraListener externalCameraListener) {
                return 0L;
            }

            public static JSONObject $default$getRealCameraStatus(ExternalCameraListener externalCameraListener) {
                return null;
            }

            public static void $default$onUpdateSetting(ExternalCameraListener externalCameraListener, JSONObject jSONObject) {
            }

            public static void $default$startCamera(ExternalCameraListener externalCameraListener, int i, int i2, int i3, int i4) {
            }

            public static void $default$stopCamera(ExternalCameraListener externalCameraListener) {
            }
        }

        void LIZ(JSONObject jSONObject);

        void LIZIZ(int i, int i2, int i3, int i4);

        long getAverageExposureTime();

        long getAvgFps();

        long getISOInfo();

        JSONObject getRealCameraStatus();

        void stopCamera();
    }

    void NoticeSetting(JSONObject jSONObject);

    void registerControl(ExternalCameraListener externalCameraListener);

    void unregisterControl();
}
