package com.ss.android.ugc.asve.recorder.media;

import X.AbstractC1757240vih;
import X.C0R95;
import X.C0RFU;
import X.C1759690vme;
import X.C695270R8w;
import X.C695670RAk;
import X.C703920RcZ;
import X.C704200Rd1;
import X.InterfaceC1756310vhC;
import X.InterfaceC1759540vmP;
import X.InterfaceC1761400vpP;
import X.InterfaceC1761460vpV;
import X.InterfaceC1767010vyS;
import android.graphics.Bitmap;
import android.view.Surface;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.asve.recorder.RecorderConcatResult;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VERecordMode;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VEShotScreenSettings;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEVolumeParam;
import com.ss.android.vesdk.listener.VERetCallback;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes9.dex */
public interface IMediaController {
    void LIZ(int i, int i2);

    String[] LIZIZ();

    float LIZJ();

    String LIZLLL(String str);

    void LJ(Function1 function1, boolean z);

    void LJFF(Function1<? super Integer, Unit> function1);

    int LJI();

    int LJII();

    void LJIIIIZZ();

    void LJIIIZ(Surface surface, int i, int i2, boolean z);

    void LJIIJ(VEVolumeParam vEVolumeParam);

    void LJIIJJI(Surface surface, String str, Function1<? super Integer, Unit> function1);

    int LJIIL(VEDisplaySettings vEDisplaySettings);

    float LJIILIIL();

    void LJIILJJIL(Function1<? super VEDisplaySettings.Builder, Unit> function1);

    void LJIILL(InterfaceC1761460vpV interfaceC1761460vpV);

    int LJIILLIIL();

    void LJIIZILJ(String str, int i, int i2, Bitmap.CompressFormat compressFormat, InterfaceC1759540vmP interfaceC1759540vmP, boolean z, VERecorder.IVEFrameShotScreenCallback iVEFrameShotScreenCallback, int i3);

    void LJIJ(Surface surface, VERetCallback vERetCallback);

    int LJIJI();

    void LJIJJ(Function2<? super Integer, ? super Integer, Unit> function2);

    void LJIJJLI(C0RFU c0rfu);

    void LJIL(boolean z);

    void LJJ(String str, int i, int i2, Bitmap.CompressFormat compressFormat, Function1 function1, Function2 function2, InterfaceC1759540vmP interfaceC1759540vmP, boolean z, int i3);

    void LJJI(int i);

    int LJJIFFI();

    void LJJII(Function1<? super VEShotScreenSettings.Builder, Unit> function1);

    void LJJIII(VEListener.VECallListener vECallListener);

    void LJJIIJ();

    void LJJIIJZLJL(VESize vESize);

    void LJJIIZ(long j, String str);

    void LJJIIZI();

    int LJJIJ();

    void LJJIJIIJI(long j);

    void LJJIJIIJIL(Function0 function0, Function1 function1);

    boolean LJJIJIL(String str, boolean z);

    float[] LJJIJL();

    void LJJIJLIJ(String str, int i, int i2, boolean z, Bitmap.CompressFormat compressFormat, Function1<? super Integer, Unit> function1, boolean z2, int i3);

    void LJJIL(boolean z);

    long LJJIZ();

    float LJJJ();

    void LJJJI(C704200Rd1 c704200Rd1);

    void LJJJIL(C695670RAk c695670RAk);

    float LJJJJ();

    void LJJJJI(boolean z);

    boolean LJJJJIZL();

    void LJJJJJ(boolean z);

    float LJJJJJL();

    void LJJJJL();

    void LJJJJLI(Function1<? super VEVideoEncodeSettings.Builder, Unit> function1);

    boolean LJJJJLL();

    boolean LJJJJZ();

    VEDisplaySettings LJJJJZI();

    void LJJJLIIL(int i, int i2, Bitmap.CompressFormat compressFormat, boolean z, boolean z2, Function2 function2, Function2 function22, InterfaceC1759540vmP interfaceC1759540vmP, boolean z3, boolean z4, boolean z5, boolean z6, int i3, boolean z7);

    int LJJJLL();

    void LJJJLZIJ(Surface surface);

    void LJJJZ(List list, String str, String str2, int i, C703920RcZ c703920RcZ);

    void LJJL(InterfaceC1761400vpP interfaceC1761400vpP);

    void LJJLI(C0RFU c0rfu);

    float LJJLIIIIJ();

    void LJJLIIIJ(Function1<? super C1759690vme, Unit> function1);

    void LJJLIIIJILLIZJL(C695270R8w c695270R8w);

    boolean LJJLIIIJJI(boolean z);

    MutableLiveData LJJLIIIJJIZ();

    void LJJLIIIJL(float f, Function1<? super Integer, Unit> function1);

    void LJJLIIIJLJLI(long j, long j2, String str, boolean z);

    int LJJLIIIJLLLLLLLZ();

    float LJJLIIJ();

    void changeRecordMode(VERecordMode vERecordMode);

    void clearAllFrags();

    void concatAsync(String str, String str2, boolean z, String str3, String str4, Function1<? super RecorderConcatResult, Unit> function1, AbstractC1757240vih abstractC1757240vih, boolean z2);

    void enableAudio(boolean z);

    void enablePhotoCamFlip(boolean z);

    void enablePreviewPureColorFakeFrame(boolean z);

    void enableRecordCamFlip(boolean z);

    int getCurrentMotionPhotoDuration();

    C0R95 getRecordDraft();

    int loadRecordDraft(C0R95 c0r95);

    void motionPhotoFlush(int i);

    int refreshMotionPhoto();

    void renderFrame(int i, int i2, Bitmap bitmap);

    void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS);

    void setSpeed(float f);

    void shotScreen(int i, int i2, boolean z, boolean z2, boolean z3, Function2<? super Bitmap, ? super Integer, Unit> function2);

    void shotScreen(String str, int i, int i2, boolean z, boolean z2, Bitmap.CompressFormat compressFormat, InterfaceC1756310vhC interfaceC1756310vhC);

    void startRecordAsync(float f, Function1<? super Integer, Unit> function1);

    void startRecordMp4(String str, float f, Function1<? super Integer, Unit> function1);

    void startRecordMp4Async(String str, float f, Function1<? super Integer, Unit> function1);

    int stopRecord(VEListener.VECallListener vECallListener);

    void stopRecordVe();

    public static final class DefaultImpls {
        public static /* synthetic */ void stopPrePlay$default(IMediaController iMediaController, VEListener.VECallListener vECallListener, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    vECallListener = null;
                }
                iMediaController.LJJIII(vECallListener);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopPrePlay");
        }

        public static /* synthetic */ void deleteLastFrag$default(IMediaController iMediaController, Function1 function1, Function0 function0, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    function0 = null;
                }
                iMediaController.LJJIJIIJIL(function0, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteLastFrag");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void startRecordAsyncVe$default(IMediaController iMediaController, float f, Function1 function1, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    function1 = null;
                }
                iMediaController.LJJLIIIJL(f, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startRecordAsyncVe");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void shotScreen$default(IMediaController iMediaController, int i, int i2, boolean z, boolean z2, boolean z3, Function2 function2, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 4) != 0) {
                    z = false;
                }
                if ((i3 & 8) != 0) {
                    z2 = true;
                }
                if ((i3 & 16) != 0) {
                    z3 = false;
                }
                if ((i3 & 32) != 0) {
                    function2 = null;
                }
                iMediaController.shotScreen(i, i2, z, z2, z3, function2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shotScreen");
        }
    }
}
