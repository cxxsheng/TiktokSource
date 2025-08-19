package com.bytedance.classroom.hostapi.platform.base;

import X.C0K5G;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.classroom.hostapi.dependency.filepicker.CameraParam;
import com.bytedance.classroom.hostapi.dependency.filepicker.ImagePickParam;

/* loaded from: classes31.dex */
public interface IBaseHostFilePicker {
    void openCamera(FragmentActivity fragmentActivity, CameraParam cameraParam);

    void pickAudio(FragmentActivity fragmentActivity, C0K5G c0k5g);

    void pickPhoto(FragmentActivity fragmentActivity, ImagePickParam imagePickParam);
}
