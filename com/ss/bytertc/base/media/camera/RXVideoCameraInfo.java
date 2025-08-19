package com.ss.bytertc.base.media.camera;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import java.util.ArrayList;

/* loaded from: classes30.dex */
public class RXVideoCameraInfo {
    public ArrayList<DeviceInfo> deviceInfos;

    public int getDeviceNumbers() {
        return this.deviceInfos.size();
    }

    public RXVideoCameraInfo() {
        RXLogging.i("RXVideoCameraInfo", "RXVideoCameraInfo Created...");
        this.deviceInfos = new ArrayList<>();
        try {
            Camera1Enumerator camera1Enumerator = new Camera1Enumerator(true, false);
            for (String str : camera1Enumerator.getDeviceNames()) {
                DeviceInfo deviceInfo = new DeviceInfo();
                deviceInfo.name = str;
                if (camera1Enumerator.isFrontFacing(str)) {
                    deviceInfo.cameraId = 0;
                } else if (camera1Enumerator.isBackFacing(str)) {
                    deviceInfo.cameraId = 1;
                } else {
                    deviceInfo.cameraId = 2;
                }
                this.deviceInfos.add(deviceInfo);
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.RXVideoCameraInfo", "<i", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            RXLogging.i("RXVideoCameraInfo", O.C("Create VideoCapture failed : ", e.getMessage()));
        }
    }

    public class DeviceInfo {
        public int cameraId;
        public String name;

        public DeviceInfo() {
        }
    }

    public int getCameraId(int i) {
        if (i >= this.deviceInfos.size()) {
            return 3;
        }
        return this.deviceInfos.get(i).cameraId;
    }

    public String getDeviceName(int i) {
        if (i >= this.deviceInfos.size()) {
            return null;
        }
        return this.deviceInfos.get(i).name;
    }
}
