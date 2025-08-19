package com.bytedance.creativex.camerakit.camera.recorder.lifecycle;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import java.util.List;

/* loaded from: classes9.dex */
public interface IPlatformLifecycleObserverFactory {
    List<IPlatformLifecycleObserver> LIZ(ICaptureSessionProtoService iCaptureSessionProtoService);

    LifecycleOwner getLifecycleOwner();
}
