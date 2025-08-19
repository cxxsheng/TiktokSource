package com.ss.android.ugc.asve.recorder.audio;

import X.C0R6G;
import X.InterfaceC1767010vyS;
import X.InterfaceC691860QyD;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.vesdk.algorithm.VEAudioAlgorithmParam;
import com.ss.android.vesdk.audio.VEAudioCaptureListener;
import com.ss.android.vesdk.filterparam.VEBlurFilterParam;

/* loaded from: classes9.dex */
public interface IAudioController {
    InterfaceC691860QyD LIZ();

    boolean LIZIZ();

    int LIZJ(double d);

    boolean LIZLLL();

    void LJ(TokenCert tokenCert);

    void LJFF(TokenCert tokenCert);

    void LJI(Cert cert, boolean z);

    boolean LJII();

    boolean LJIIIIZZ();

    int LJIIIZ(VEAudioAlgorithmParam vEAudioAlgorithmParam);

    void LJIIJ(C0R6G c0r6g);

    void LJIIJJI(TokenCert tokenCert);

    void LJIIL(TokenCert tokenCert);

    void LJIILIIL(InterfaceC691860QyD interfaceC691860QyD);

    void LJIILJJIL(boolean z, boolean z2, boolean z3, boolean z4);

    boolean addAudioCaptureListener(VEAudioCaptureListener vEAudioCaptureListener);

    int addBlurTrackFilter(VEBlurFilterParam vEBlurFilterParam, int i, int i2);

    int getMicState();

    boolean removeAudioCaptureListener(VEAudioCaptureListener vEAudioCaptureListener);

    int removeTrackAlgorithm(int i);

    int removeTrackFilter(int i);

    void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS);

    void startAudioCapture();

    public static final class DefaultImpls {
        public static /* synthetic */ void enableAudioRecorder$default(IAudioController iAudioController, boolean z, Cert cert, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    cert = null;
                }
                iAudioController.LJI(cert, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enableAudioRecorder");
        }
    }
}
