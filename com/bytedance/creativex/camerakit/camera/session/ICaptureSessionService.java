package com.bytedance.creativex.camerakit.camera.session;

import X.C0RA8;
import X.C0RAC;
import X.C0RSH;
import X.InterfaceC1767010vyS;
import X.InterfaceC700340RSj;
import X.InterfaceC705330Req;
import android.graphics.Bitmap;
import com.bytedance.creativex.camerakit.camera.session.event.SessionContextChangeEvent;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderConfig;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.duet.IDuetController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.Enum;

/* loaded from: classes9.dex */
public interface ICaptureSessionService<KEY extends Enum<KEY>> extends ICaptureSessionProtoService {
    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    /* synthetic */ IAudioController getAudioController();

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    /* synthetic */ ICameraController getCameraController();

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    /* synthetic */ CompositeDisposable getCompositeDisposable();

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    /* synthetic */ IDuetController getDuetController();

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    /* synthetic */ IEffectController getEffectController();

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    /* synthetic */ C0RSH getGlobalContext();

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    /* synthetic */ IRecorder getIRecorder();

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    /* synthetic */ IMediaController getMediaController();

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    /* synthetic */ IRecorderCallbackRegistry getRecordCallbackRegistry();

    /* synthetic */ InterfaceC700340RSj<KEY> getSession();

    /* synthetic */ void init(RecorderConfig recorderConfig);

    /* synthetic */ Observable<SessionContextChangeEvent> observeSessionContextChangeEvent();

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    /* synthetic */ Observable<C0RAC> observeSessionContextRatioChangeEvent();

    /* synthetic */ void registerOnCameraListener(InterfaceC705330Req interfaceC705330Req);

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    /* synthetic */ void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS);

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    /* synthetic */ Observable<Bitmap> shotScreenAndBlur(int i, int i2);

    /* synthetic */ void switchSession(C0RA8<KEY> c0ra8);

    /* JADX WARN: Incorrect types in method signature: <STRATEGY:Ljava/lang/Enum<*>;:LX/0ReC;>([TSTRATEGY;)V */
    /* synthetic */ void updateSession(Enum... enumArr);
}
