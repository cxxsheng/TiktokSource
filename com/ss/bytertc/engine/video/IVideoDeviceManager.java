package com.ss.bytertc.engine.video;

import java.util.List;

/* loaded from: classes49.dex */
public interface IVideoDeviceManager {
    List<VideoDeviceInfo> enumerateVideoCaptureDevices();

    int setVideoCaptureDevice(String str);
}
