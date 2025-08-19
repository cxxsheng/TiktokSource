package com.ss.android.ttve.nativePort;

import X.C1755610vg4;
import X.C1755620vg5;
import X.C1755630vg6;
import X.C1755640vg7;
import X.HandlerC1755820vgP;
import X.InterfaceC1114790f0U;
import X.InterfaceC1755570vg0;
import X.InterfaceC1755590vg2;
import X.InterfaceC1755710vgE;
import X.InterfaceC1755720vgF;
import X.InterfaceC1755810vgO;
import X.InterfaceC1755840vgR;
import X.InterfaceC1755850vgS;
import X.InterfaceC1755870vgU;
import X.InterfaceC1755880vgV;
import X.InterfaceC1755890vgW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes30.dex */
public class TENativeServiceBase {
    public InterfaceC1755710vgE mAudioExtendToFileCallback;
    public InterfaceC1755840vgR mEncoderDataCallback;
    public InterfaceC1755720vgF mExtractFrameProcessCallback;
    public InterfaceC1755850vgS mGetCompileFirstFrameCallback;
    public InterfaceC1755590vg2 mGetImageCallback;
    public InterfaceC1755870vgU mKeyFrameCallback;
    public InterfaceC1755880vgV mMVInitedCallback;
    public InterfaceC1755890vgW mMattingCallback;
    public InterfaceC1755810vgO mOnErrorListener;
    public InterfaceC1755810vgO mOnInfoListener;
    public InterfaceC1755570vg0 mOpenGLCallback;
    public InterfaceC1755590vg2 mSeekFrameCallback;

    public void nativeCallback_onExtractFrameProcess(float f) {
    }

    public void nativeCallback_onMVInited() {
    }

    public void setExtractFrameProcessCallback(InterfaceC1755720vgF interfaceC1755720vgF) {
    }

    public void setmMVInitedCallback(InterfaceC1755880vgV interfaceC1755880vgV) {
    }

    public InterfaceC1755840vgR getEncoderDataListener() {
        return this.mEncoderDataCallback;
    }

    public InterfaceC1755810vgO getErrorListener() {
        return this.mOnErrorListener;
    }

    public InterfaceC1755810vgO getInfoListener() {
        return this.mOnInfoListener;
    }

    public InterfaceC1755570vg0 getOpenGLListeners() {
        return this.mOpenGLCallback;
    }

    public void nativeCallback_onAudioExtendToFileCancel() {
        InterfaceC1755710vgE interfaceC1755710vgE = this.mAudioExtendToFileCallback;
        if (interfaceC1755710vgE != null) {
            interfaceC1755710vgE.getClass();
        }
    }

    public void nativeCallback_onMattingStartedCallback() {
        InterfaceC1755890vgW interfaceC1755890vgW = this.mMattingCallback;
        if (interfaceC1755890vgW != null) {
            ((C1755610vg4) interfaceC1755890vgW).LIZ.getClass();
        }
    }

    public void setAudioExtendToFileCallback(InterfaceC1755710vgE interfaceC1755710vgE) {
        this.mAudioExtendToFileCallback = interfaceC1755710vgE;
    }

    public void setEncoderDataListener(InterfaceC1755840vgR interfaceC1755840vgR) {
        this.mEncoderDataCallback = interfaceC1755840vgR;
    }

    public void setErrorListener(InterfaceC1755810vgO interfaceC1755810vgO) {
        this.mOnErrorListener = interfaceC1755810vgO;
    }

    public void setGetCompileFirstFrameCallback(InterfaceC1755850vgS interfaceC1755850vgS) {
        this.mGetCompileFirstFrameCallback = interfaceC1755850vgS;
    }

    public void setGetImageCallback(InterfaceC1755590vg2 interfaceC1755590vg2) {
        this.mGetImageCallback = interfaceC1755590vg2;
    }

    public void setGetSeekFrameCallback(InterfaceC1755590vg2 interfaceC1755590vg2) {
        this.mGetImageCallback = interfaceC1755590vg2;
    }

    public void setInfoListener(InterfaceC1755810vgO interfaceC1755810vgO) {
        this.mOnInfoListener = interfaceC1755810vgO;
    }

    public void setKeyFrameCallback(InterfaceC1755870vgU interfaceC1755870vgU) {
        this.mKeyFrameCallback = interfaceC1755870vgU;
    }

    public void setMattingCallback(InterfaceC1755890vgW interfaceC1755890vgW) {
        this.mMattingCallback = interfaceC1755890vgW;
    }

    public void setOpenGLListeners(InterfaceC1755570vg0 interfaceC1755570vg0) {
        this.mOpenGLCallback = interfaceC1755570vg0;
    }

    public void setSeekFrameCallback(InterfaceC1755590vg2 interfaceC1755590vg2) {
        this.mSeekFrameCallback = interfaceC1755590vg2;
    }

    public void nativeCallback_onAudioExtendToFileFinish(boolean z) {
        InterfaceC1755710vgE interfaceC1755710vgE = this.mAudioExtendToFileCallback;
        if (interfaceC1755710vgE != null) {
            interfaceC1755710vgE.getClass();
        }
    }

    public void nativeCallback_onAudioExtendToFileProcess(float f) {
        InterfaceC1755710vgE interfaceC1755710vgE = this.mAudioExtendToFileCallback;
        if (interfaceC1755710vgE != null) {
            interfaceC1755710vgE.getClass();
        }
    }

    public void nativeCallback_onOpenGLCreate(int i) {
        InterfaceC1755570vg0 interfaceC1755570vg0 = this.mOpenGLCallback;
        if (interfaceC1755570vg0 != null) {
            interfaceC1755570vg0.LIZJ(i);
        }
    }

    public void nativeCallback_onOpenGLDestroy(int i) {
        InterfaceC1755570vg0 interfaceC1755570vg0 = this.mOpenGLCallback;
        if (interfaceC1755570vg0 != null) {
            interfaceC1755570vg0.LIZ(i);
        }
    }

    public void nativeCallback_onPreviewSurface(int i) {
        InterfaceC1755570vg0 interfaceC1755570vg0 = this.mOpenGLCallback;
        if (interfaceC1755570vg0 != null) {
            interfaceC1755570vg0.LIZLLL(i);
        }
    }

    public void nativeCallback_onMattingDoneCallback(float f) {
        InterfaceC1755890vgW interfaceC1755890vgW = this.mMattingCallback;
        if (interfaceC1755890vgW != null) {
            ((C1755610vg4) interfaceC1755890vgW).LIZ.getClass();
        }
    }

    public void nativeCallback_onOpenGLDrawAfter(int i, double d) {
        InterfaceC1755570vg0 interfaceC1755570vg0 = this.mOpenGLCallback;
        if (interfaceC1755570vg0 != null) {
            interfaceC1755570vg0.LIZIZ(d, i);
        }
    }

    public void nativeCallback_onOpenGLDrawBefore(int i, double d) {
        InterfaceC1755570vg0 interfaceC1755570vg0 = this.mOpenGLCallback;
        if (interfaceC1755570vg0 != null) {
            interfaceC1755570vg0.LJ(d);
        }
    }

    public void nativeCallback_onInfoListener(int i, int i2, float f) {
        InterfaceC1755810vgO interfaceC1755810vgO = this.mOnInfoListener;
        if (interfaceC1755810vgO != null) {
            interfaceC1755810vgO.onCallback(i, i2, f, null);
        }
    }

    public void nativeCallback_onMattingErrorCallback(int i, int i2, float f) {
        InterfaceC1755890vgW interfaceC1755890vgW = this.mMattingCallback;
        if (interfaceC1755890vgW != null) {
            ((C1755610vg4) interfaceC1755890vgW).LIZ.getClass();
        }
    }

    public void nativeCallback_onDisplayCallback(final int i, final int i2, final int i3) {
        HandlerC1755820vgP handlerC1755820vgP;
        InterfaceC1755870vgU interfaceC1755870vgU = this.mKeyFrameCallback;
        if (interfaceC1755870vgU != null) {
            final C1755620vg5 c1755620vg5 = (C1755620vg5) interfaceC1755870vgU;
            if (c1755620vg5.LIZ.mKeyFrameListener != null && (handlerC1755820vgP = c1755620vg5.LIZ.mMessageHandler) != null) {
                handlerC1755820vgP.post(new Runnable(i, i2, i3) { // from class: X.0vfw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.LIZ.mKeyFrameListener != null) {
                            this.a.LIZ.mKeyFrameListener.LIZIZ();
                        }
                    }
                });
            }
        }
    }

    public void nativeCallback_onProcessCallback(final int i, final int i2, final String str) {
        HandlerC1755820vgP handlerC1755820vgP;
        InterfaceC1755870vgU interfaceC1755870vgU = this.mKeyFrameCallback;
        if (interfaceC1755870vgU != null) {
            final C1755620vg5 c1755620vg5 = (C1755620vg5) interfaceC1755870vgU;
            if (c1755620vg5.LIZ.mKeyFrameListener != null && (handlerC1755820vgP = c1755620vg5.LIZ.mMessageHandler) != null) {
                handlerC1755820vgP.post(new Runnable(str, i, i2) { // from class: X.0vfq
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String a;
                    public final /* synthetic */ int b;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.c.LIZ.mKeyFrameListener != null) {
                            if (this.a != null) {
                                this.c.LIZ.mKeyFrameMap.put(Integer.valueOf(this.b), this.a);
                            }
                            this.c.LIZ.mKeyFrameListener.LIZ();
                        }
                    }
                });
            }
        }
    }

    public void nativeCallback_onErrorListener(int i, int i2, float f, String str) {
        InterfaceC1755810vgO interfaceC1755810vgO = this.mOnErrorListener;
        if (interfaceC1755810vgO != null) {
            interfaceC1755810vgO.onCallback(i, i2, f, str);
        }
    }

    public void nativeCallback_onMattingProgressCallback(int i, float f, float f2, boolean z) {
        InterfaceC1755890vgW interfaceC1755890vgW = this.mMattingCallback;
        if (interfaceC1755890vgW != null) {
            ((C1755610vg4) interfaceC1755890vgW).LIZ.getClass();
        }
    }

    public void nativeCallback_onCompressBuffer(byte[] bArr, long j, int i, boolean z) {
        InterfaceC1114790f0U interfaceC1114790f0U;
        InterfaceC1755840vgR interfaceC1755840vgR = this.mEncoderDataCallback;
        if (interfaceC1755840vgR != null) {
            C1755630vg6 c1755630vg6 = (C1755630vg6) interfaceC1755840vgR;
            c1755630vg6.getClass();
            if (bArr != null && j >= 0 && i > 0 && (interfaceC1114790f0U = c1755630vg6.LIZ.mEncoderListener) != null) {
                interfaceC1114790f0U.onEncoderDataAvailable(bArr, j, i, z);
            }
        }
    }

    public void nativeCallback_onCompileFirstFrame(int i, byte[] bArr, int i2, int i3, long j) {
        InterfaceC1755850vgS interfaceC1755850vgS = this.mGetCompileFirstFrameCallback;
        if (interfaceC1755850vgS != null) {
            ((C1755640vg7) interfaceC1755850vgS).LIZ.getClass();
        }
    }

    public int nativeCallback_onImageData(byte[] bArr, int i, int i2, int i3, float f) {
        InterfaceC1755590vg2 interfaceC1755590vg2 = this.mGetImageCallback;
        if (interfaceC1755590vg2 != null) {
            return interfaceC1755590vg2.LIZ(bArr, i, i2, i3, f);
        }
        return 0;
    }

    public int nativeCallback_onSeekFrameData(byte[] bArr, int i, int i2, int i3, float f) {
        InterfaceC1755590vg2 interfaceC1755590vg2 = this.mSeekFrameCallback;
        if (interfaceC1755590vg2 != null) {
            return interfaceC1755590vg2.LIZ(bArr, i, i2, i3, f);
        }
        return 0;
    }
}
