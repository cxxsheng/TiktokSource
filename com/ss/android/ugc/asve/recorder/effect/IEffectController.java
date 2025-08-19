package com.ss.android.ugc.asve.recorder.effect;

import X.C0RKR;
import X.C0ROA;
import X.C0ROI;
import X.C1392840mEx;
import X.C1763080vs7;
import X.C697890RIy;
import X.C700760RTz;
import X.C702790Rak;
import X.C705010ReK;
import X.InterfaceC1761720vpv;
import X.InterfaceC1762070vqU;
import X.InterfaceC1773750w9K;
import X.InterfaceC698210RKe;
import X.InterfaceC699400ROt;
import androidx.appcompat.app.AppCompatActivity;
import com.bef.effectsdk.message.MessageCenter;
import com.ss.android.medialib.presenter.IStickerRequestCallback;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.vesdk.VEARCoreParam;
import com.ss.android.vesdk.VEEffectFilterTime;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VEPreloadContext;
import com.ss.android.vesdk.VEPreloadNodeParam;
import com.ss.android.vesdk.VEPreloadNodesResult;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VETouchPointer;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.android.vesdk.lens.VEBaseRecorderLensParams;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public interface IEffectController extends InterfaceC1762070vqU {
    void LIZ();

    void LIZIZ(double d, double d2, double d3, double d4);

    void LIZJ(int i, long j, long j2, String str);

    void LIZLLL(double d, double d2, double d3, double d4);

    void LJ(boolean z, boolean z2, boolean z3, boolean z4);

    void LJFF(double d, double d2, double d3, double d4);

    void LJI(AppCompatActivity appCompatActivity);

    void LJII(String str, String str2);

    void LJIIIIZZ(float f, float f2);

    int LJIIIZ();

    void LJIIJJI(boolean z);

    void LJIIL(float f, float f2);

    void LJIILIIL(float f, float f2);

    void LJIILJJIL(float f, float f2, float f3, float f4, float f5);

    void LJIILL(String str);

    void LJIILLIIL(float f, float f2, int i, int i2);

    void LJIIZILJ(float f);

    void LJIJI();

    void LJIJJ(int i, int i2, String str, String str2);

    int LJIJJLI(VEEffectFilterParam vEEffectFilterParam);

    void LJIL(VEFrame vEFrame, VEGetFrameSettings vEGetFrameSettings);

    void LJJ(double[] dArr, double d);

    void LJJI(C0RKR c0rkr);

    void LJJIFFI(MessageCenter.Listener listener);

    void LJJIII(C1392840mEx c1392840mEx);

    void LJJIIJ(C0ROA c0roa);

    void LJJIIJZLJL(double d);

    void LJJIIZ();

    void LJJIIZI();

    void LJJIJ();

    C702790Rak LJJIJIIJI();

    void LJJIJIIJIL(boolean z);

    int LJJIJIL();

    void LJJIJL(C0ROI c0roi);

    void LJJIJLIJ();

    void LJJIL(int i, boolean z);

    void LJJIZ(String str, Map<Integer, Float> map);

    void LJJJ(C0ROI c0roi);

    void LJJJI();

    void LJJJIL(Function1<? super C1763080vs7, Unit> function1);

    void LJJJJ(C705010ReK c705010ReK);

    int LJJJJI(List<String> list, List<String> list2);

    C697890RIy LJJJJIZL();

    String LJJJJJ(int i);

    void LJJJJJL();

    int LJJJJL();

    void LJJJJLI(String str, float f, float f2);

    int LJJJJLL(List<String> list, List<? extends VEFrame> list2);

    void LJJJJZ(String str);

    void LJJJJZI(boolean z);

    void LJJJLL(C700760RTz c700760RTz);

    void LJJJLZIJ(IStickerRequestCallback iStickerRequestCallback);

    void LJJJZ();

    void LJJLI();

    @Deprecated(message = "")
    int LJJLIIIIJ(String str, float f, float f2);

    void LJJLIIIJ(float f);

    boolean LJJLIIIJILLIZJL(VETouchPointer vETouchPointer, int i);

    void LJJLIIIJJI(InterfaceC698210RKe interfaceC698210RKe);

    void LJJLIIIJJIZ(boolean z);

    void LJJLIIIJL(MessageCenter.Listener listener);

    void LJJLIIIJLJLI(boolean z);

    void LJJLIIIJLLLLLLLZ(String[] strArr, double[] dArr, boolean[] zArr);

    void LJJLIIJ(int i, String str);

    void LJJLIL(String str, String str2, String str3);

    int addVeBlurTrackWithCameraIndex(Integer num, int i, int i2, Function0<Unit> function0);

    int animateImageToPreview(String str, String str2, boolean z);

    void b6(float f, String str);

    @Override // X.InterfaceC1762070vqU
    /* synthetic */ void batchAddNodes(List<ComposerInfo> list, int i);

    @Override // X.InterfaceC1762070vqU
    /* synthetic */ void batchRemoveNodes(List<ComposerInfo> list, int i);

    @Override // X.InterfaceC1762070vqU
    /* synthetic */ InterfaceC1773750w9K beginComposerTransition();

    int cancelMemoryPreloadEffects(List<? extends VEPreloadNodeParam> list);

    void enable34To916RatioForEffectRender(boolean z);

    @Override // X.InterfaceC1762070vqU
    /* synthetic */ void enableComposerMode(boolean z);

    void enableEffect(boolean z);

    void enableFastCVProcess(int i, boolean z);

    int exportResource(String str);

    @Override // X.InterfaceC1762070vqU
    /* synthetic */ void forceResetNodes(List<ComposerInfo> list, int i);

    VEEffectFilterTime getEffectFilterTime(long j);

    long getEffectHandler();

    float getFilterIntensity(String str);

    Object getFrameByConfig(String str, Continuation<? super VEFrame> continuation);

    VEPreloadNodesResult getMemoryPreloadEffectsInfo();

    @Override // X.InterfaceC1762070vqU
    /* synthetic */ List<ComposerInfo> getNodesByType(int i);

    InterfaceC699400ROt getVideoController();

    void pauseEffectAudio(boolean z);

    void processTouchEvent(float f, float f2);

    @Override // X.InterfaceC1762070vqU
    /* synthetic */ void removeNodes(List<ComposerInfo> list);

    void removeVeBlurTrackWithIndex(int i);

    @Override // X.InterfaceC1762070vqU
    /* synthetic */ void replaceNodes(List<ComposerInfo> list, List<ComposerInfo> list2, int i);

    @Override // X.InterfaceC1762070vqU
    /* synthetic */ void replaceNodesByType(List<ComposerInfo> list, int i);

    void setARCoreParam(VEARCoreParam vEARCoreParam);

    void setFilter(String str);

    void setFilter(String str, String str2, float f, float f2, float f3);

    void setLensParams(VEBaseRecorderLensParams vEBaseRecorderLensParams, VERecorder.VERecorderLensCallback vERecorderLensCallback);

    int setModelDownloadInterface(InterfaceC1761720vpv interfaceC1761720vpv);

    @Override // X.InterfaceC1762070vqU
    /* synthetic */ void setNodesByType(List<ComposerInfo> list, int i);

    void setRenderCacheString(String str, String str2);

    int updateMemoryPreloadEffects(List<? extends VEPreloadNodeParam> list, VEPreloadContext vEPreloadContext);

    @Override // X.InterfaceC1762070vqU
    /* synthetic */ int updateMultiComposerNodes(int i, String[] strArr, String[] strArr2, float[] fArr);

    public static final class DefaultImpls {
        public static /* synthetic */ int animateImageToPreview$default(IEffectController iEffectController, String str, String str2, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    z = false;
                }
                return iEffectController.animateImageToPreview(str, str2, z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateImageToPreview");
        }
    }
}
