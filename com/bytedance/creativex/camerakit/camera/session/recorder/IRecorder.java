package com.bytedance.creativex.camerakit.camera.session.recorder;

import X.C1764500vuP;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.duet.IDuetController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.asve.scanner.IScanController;
import com.ss.android.vesdk.VERecorder;

/* loaded from: classes9.dex */
public interface IRecorder {
    void LIZ(C1764500vuP c1764500vuP, String str);

    long LIZIZ();

    VERecorder LIZJ();

    void LIZLLL();

    IAudioController getAudioController();

    ICameraController getCameraController();

    IDuetController getDuetController();

    IEffectController getEffectController();

    IMediaController getMediaController();

    IRecorderCallbackRegistry getRecorderCallbackRegistry();

    IScanController getScanController();

    void init();

    void release();

    void requestInterceptVECallback(boolean z);
}
