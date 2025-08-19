package com.bytedance.creativex.camerakit.camera.recorder.factory;

import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiRecorderImpl;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BizApiRecorderFactory implements IRecorderFactory {
    @Override // com.bytedance.creativex.camerakit.camera.recorder.factory.IRecorderFactory
    public final IRecorder LIZ(RecorderConfig recoderConfig) {
        Intrinsics.checkNotNullParameter(recoderConfig, "recoderConfig");
        return new BizApiRecorderImpl(recoderConfig);
    }
}
