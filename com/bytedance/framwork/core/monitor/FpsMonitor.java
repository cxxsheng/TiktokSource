package com.bytedance.framwork.core.monitor;

/* loaded from: classes50.dex */
public class FpsMonitor {

    public interface IFPSCallBack {
        void fpsCallBack(String str, double d);
    }

    public interface IFrameCallBack {
        void onFrame(String str, long j);
    }

    public static void start(String str) {
    }

    public static void stop() {
    }

    public boolean getMonitorFPSStatus(String str) {
        return false;
    }

    public void setIFPSCallBack(IFPSCallBack iFPSCallBack) {
    }

    public void setIFrameCallBack(IFrameCallBack iFrameCallBack) {
    }
}
