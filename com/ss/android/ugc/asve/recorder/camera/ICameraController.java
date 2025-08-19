package com.ss.android.ugc.asve.recorder.camera;

import X.C0RAY;
import X.C0RM2;
import X.C1764140vtp;
import X.C632030Oju;
import X.C704090Rcq;
import X.C704530RdY;
import X.C705560RfD;
import X.InterfaceC1767010vyS;
import X.InterfaceC1767150vyg;
import X.InterfaceC1767270vys;
import X.InterfaceC703850RcS;
import X.InterfaceC704180Rcz;
import X.InterfaceC704500RdV;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.vesdk.EventTrace;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraFrameTime;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEFocusSettings;
import com.ss.android.vesdk.VESize;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes9.dex */
public interface ICameraController {
    void Hi();

    int K5();

    HashMap<String, EventTrace> LIZIZ(String str);

    void LIZJ(Cert cert, boolean z);

    boolean LIZLLL();

    float LJ();

    void LJFF(int i);

    void LJI(int i);

    boolean LJII(int i, float f, float[] fArr, int i2);

    Bundle LJIIIIZZ();

    List<TEFrameSizei> LLD();

    VESize LLIILZL();

    void LLIIZ(C0RM2 c0rm2);

    void LLIL(float f);

    void LLILII(Function1<? super float[], Unit> function1);

    void LLILIL();

    boolean LLILL(VESize vESize);

    void LLILLIZIL();

    void LLILLJJLI(InterfaceC1767150vyg interfaceC1767150vyg);

    InterfaceC704180Rcz LLILLL();

    int LLILZ();

    void LLILZIL(InterfaceC1767270vys interfaceC1767270vys);

    boolean LLILZLL();

    VECameraSettings LLIZ();

    void LLIZLLLIL(boolean z);

    void LLJ(C0RAY c0ray, Cert cert);

    boolean LLJI();

    void LLJIJIL();

    void LLJILJIL(C704530RdY c704530RdY, Cert cert);

    void LLJILJILJ(int i, int i2, C1764140vtp c1764140vtp);

    boolean LLJILLL(VEFocusSettings vEFocusSettings);

    void LLJJ(C704090Rcq c704090Rcq);

    VECameraCapture LLJJI();

    void LLJJIII(VECameraCapture vECameraCapture);

    void LLJJIJI(TECameraSettings.ARConfig aRConfig, TokenCert tokenCert);

    void LLJJIJIIJIL();

    void LLJJIJIL(TokenCert tokenCert);

    void LLJJJ(Function0<Unit> function0);

    boolean LLJJJIL(float f);

    void LLJJJJ(int i, InterfaceC704500RdV interfaceC704500RdV, Cert cert);

    void LLJJJJJIL(InterfaceC703850RcS interfaceC703850RcS);

    int LLJJJJLIIL();

    void LLJJL(CameraRecordMode cameraRecordMode);

    void LLJJLIIIJLLLLLLLZ();

    int LLJL(Cert cert);

    void LLJLIL(C705560RfD c705560RfD);

    void LLJLILLLLZIIL(Function3<? super Integer, ? super Integer, ? super String, Unit> function3);

    void LLJLL(int i);

    boolean LLJLLIL();

    void LLJLLL(InterfaceC1767150vyg interfaceC1767150vyg);

    void LLJZ(float[] fArr, double d);

    void LLJZIJLIL(InterfaceC704500RdV interfaceC704500RdV);

    float LLL();

    void LLLF(int i);

    void LLLFF(Cert cert);

    void LLLFFI(Function1<? super VECameraSettings.Builder, Unit> function1);

    void LLLFZ(int i, InterfaceC704500RdV interfaceC704500RdV, Cert cert);

    void LLLI(boolean z);

    String LLLII();

    void LLLIIII(int i);

    List<Integer> LLLIIIIL();

    void LLLIIIL(InterfaceC704500RdV interfaceC704500RdV);

    boolean LLLIIL();

    VECameraSettings LLLIILIL();

    int LLLIL();

    void LLLILZ(InterfaceC703850RcS interfaceC703850RcS);

    long getAvgExpTime(boolean z);

    int getBackCameraPos();

    C632030Oju getCameraECInfo();

    VECameraFrameTime getCameraFrameTime();

    int getCameraPosition();

    int getCameraState();

    int getFrontCameraPos();

    LiveData<Boolean> getOpenGLCreate();

    int gi();

    int i0();

    void resetCameraFrameTime();

    boolean scaleCamera(float f, float f2);

    boolean scaleCameraByRatio(float f);

    void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS);

    void setExposureCompensation(int i);

    void startPreview();

    boolean startZoom(float f);

    void yi(VESize vESize);
}
