package com.ss.bytertc.engine;

import com.ss.bytertc.engine.utils.LogUtil;
import com.ss.bytertc.engine.video.IVideoDeviceManager;
import com.ss.bytertc.engine.video.VideoDeviceInfo;
import java.util.List;

/* loaded from: classes49.dex */
public class VideoDeviceManager implements IVideoDeviceManager {
    public long mVideoDevicemanager;

    @Override // com.ss.bytertc.engine.video.IVideoDeviceManager
    public List<VideoDeviceInfo> enumerateVideoCaptureDevices() {
        long j = this.mVideoDevicemanager;
        if (j == 0) {
            LogUtil.e("VideoDeviceManager", "native VideoDeviceManager is invalid, enumerateVideoCaptureDevices failed.");
            return null;
        }
        return NativeVideoDeviceManagerFunctions.nativeEnumerateVideoCaptureDevices(j);
    }

    public VideoDeviceManager(long j) {
        this.mVideoDevicemanager = j;
    }

    @Override // com.ss.bytertc.engine.video.IVideoDeviceManager
    public int setVideoCaptureDevice(String str) {
        long j = this.mVideoDevicemanager;
        if (j == 0) {
            LogUtil.e("VideoDeviceManager", "native VideoDeviceManager is invalid, setVideoCaptureDevice failed.");
            return -1;
        }
        return NativeVideoDeviceManagerFunctions.nativeSetVideoCaptureDevice(j, str);
    }
}
