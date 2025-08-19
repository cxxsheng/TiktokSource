package com.bytedance.creativex.camerakit.camera.recorder.bizapi;

import X.C0R70;
import X.C0RKR;
import X.C0ROA;
import X.C0ROI;
import X.C1392840mEx;
import X.C1759690vme;
import X.C1759760vml;
import X.C1761750vpy;
import X.C1762330vqu;
import X.C1762410vr2;
import X.C1762440vr5;
import X.C1762470vr8;
import X.C1762500vrB;
import X.C1763080vs7;
import X.C1764170vts;
import X.C697890RIy;
import X.C700760RTz;
import X.C702790Rak;
import X.C705010ReK;
import X.C705580RfF;
import X.InterfaceC1761380vpN;
import X.InterfaceC1761720vpv;
import X.InterfaceC1761730vpw;
import X.InterfaceC1762070vqU;
import X.InterfaceC1762160vqd;
import X.InterfaceC1762380vqz;
import X.InterfaceC1762590vrK;
import X.InterfaceC1763570vsu;
import X.InterfaceC1764460vuL;
import X.InterfaceC1773750w9K;
import X.InterfaceC698210RKe;
import X.InterfaceC699400ROt;
import X.InterfaceC699930RQu;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.medialib.presenter.IStickerRequestCallback;
import com.ss.android.medialib.presenter.VEStickerRequestCallback;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.ugc.asve.wrap.ASSimpleFaceDetectInfo;
import com.ss.android.ugc.asve.wrap.ASSimpleFaceInfo;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VEARCoreParam;
import com.ss.android.vesdk.VEEffectFilterTime;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VEPreloadContext;
import com.ss.android.vesdk.VEPreloadNodeParam;
import com.ss.android.vesdk.VEPreloadNodesResult;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VETouchPointer;
import com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEFastCVAlgoParams;
import com.ss.android.vesdk.entities.VEEffectBGMStatus;
import com.ss.android.vesdk.entities.VEGestureTouchEvent;
import com.ss.android.vesdk.entities.VENormalTouchEvent;
import com.ss.android.vesdk.entities.VESensorEvent;
import com.ss.android.vesdk.entities.VESlamAction;
import com.ss.android.vesdk.entities.VETouchEvent;
import com.ss.android.vesdk.faceinfo.VEFaceAttributeInfo;
import com.ss.android.vesdk.faceinfo.VEFaceDetectInfo;
import com.ss.android.vesdk.faceinfo.VESkeleton;
import com.ss.android.vesdk.faceinfo.VESkeletonInfo;
import com.ss.android.vesdk.filterparam.VEBeautyFilterParam;
import com.ss.android.vesdk.filterparam.VEBlurFilterParam;
import com.ss.android.vesdk.filterparam.VEColorFilterParam;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.android.vesdk.filterparam.VEMakeUpFilterParam;
import com.ss.android.vesdk.filterparam.VEReshapeFilterParam;
import com.ss.android.vesdk.lens.VEBaseRecorderLensParams;
import com.ss.android.vesdk.lens.VELumaDetectParams;
import com.ss.android.vesdk.lens.VEOneKeyProcessParams;
import com.ss.android.vesdk.lens.VERhythmicMotionParam;
import com.ss.android.vesdk.lens.VETaintSceneDetectParams;
import com.ss.android.vesdk.listener.VEAlgorithmResultCallback;
import com.ss.android.vesdk.listener.VEGetFrameCallback;
import com.ss.android.vesdk.listener.VEOnARTextCallback;
import defpackage.u2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS100S1300000_35;
import kotlin.jvm.internal.ALambdaS42S0010000_35;
import kotlin.jvm.internal.ALambdaS48S0001000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BizApiEffectController implements IEffectController, InterfaceC1762070vqU {
    public final IVERecorderBusiness LIZ;
    public final InterfaceC1764460vuL LIZIZ;
    public final BizApiRecorderSettingsHolder LIZJ;
    public final InterfaceC1762070vqU LIZLLL;
    public final List<InterfaceC698210RKe> LJ;
    public int LJFF;
    public volatile boolean LJI;
    public final List<MessageCenter.Listener> LJII;
    public final C1762410vr2 LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public final C1762330vqu LJIIJJI;
    public final Map<Integer, Integer> LJIIL;
    public final Map<Integer, VEAlgorithmResultCallback> LJIILIIL;
    public C1764170vts LJIILJJIL;
    public int LJIILL;
    public C1762500vrB LJIILLIIL;
    public final Map<Integer, Integer> LJIIZILJ;
    public InterfaceC1761720vpv LJIJ;

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJI(AppCompatActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int LJIIIZ() {
        return -1;
    }

    @Override // X.InterfaceC1762070vqU
    public final int LJIIJ(String[] nodePaths) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        return this.LIZLLL.LJIIJ(nodePaths);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIIJJI(boolean z) {
    }

    @Override // X.InterfaceC1762070vqU
    public final int LJIJ(String[] nodePaths) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        return this.LIZLLL.LJIJ(nodePaths);
    }

    @Override // X.InterfaceC1762070vqU
    public final void LJJII(C1762470vr8 composerOperation) {
        Intrinsics.checkNotNullParameter(composerOperation, "composerOperation");
        this.LIZLLL.LJJII(composerOperation);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIIZ() {
        this.LJI = false;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJJ(C705010ReK callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int LJJJJI(List<String> keys, List<String> imagePaths) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        return -1;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int LJJJJL() {
        return 0;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJJZ(String str) {
    }

    @Override // X.InterfaceC1762070vqU
    public final int[][] LJJJLIIL(String[] nodePaths, String[] nodeKeys) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        Intrinsics.checkNotNullParameter(nodeKeys, "nodeKeys");
        return this.LIZLLL.LJJJLIIL(nodePaths, nodeKeys);
    }

    @Override // X.InterfaceC1762070vqU
    public final void LJJL() {
        this.LIZLLL.LJJL();
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIIIJLLLLLLLZ(String[] strArr, double[] dArr, boolean[] zArr) {
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void batchAddNodes(List<ComposerInfo> nodes, int i) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.LIZLLL.batchAddNodes(nodes, i);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void batchRemoveNodes(List<ComposerInfo> nodes, int i) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.LIZLLL.batchRemoveNodes(nodes, i);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final InterfaceC1773750w9K beginComposerTransition() {
        return this.LIZLLL.beginComposerTransition();
    }

    @Override // X.InterfaceC1762070vqU
    public final int[] checkComposerNodeExclusion(String nodePath, String nodeKey) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
        return this.LIZLLL.checkComposerNodeExclusion(nodePath, nodeKey);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void enableComposerMode(boolean z) {
        this.LIZLLL.enableComposerMode(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void forceResetNodes(List<ComposerInfo> nodes, int i) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.LIZLLL.forceResetNodes(nodes, i);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final List<ComposerInfo> getNodesByType(int i) {
        return this.LIZLLL.getNodesByType(i);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final InterfaceC699400ROt getVideoController() {
        return null;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void removeNodes(List<ComposerInfo> nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.LIZLLL.removeNodes(nodes);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void replaceNodes(List<ComposerInfo> oldNodes, List<ComposerInfo> newNodes, int i) {
        Intrinsics.checkNotNullParameter(oldNodes, "oldNodes");
        Intrinsics.checkNotNullParameter(newNodes, "newNodes");
        this.LIZLLL.replaceNodes(oldNodes, newNodes, i);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void replaceNodesByType(List<ComposerInfo> newNodes, int i) {
        Intrinsics.checkNotNullParameter(newNodes, "newNodes");
        this.LIZLLL.replaceNodesByType(newNodes, i);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void setNodesByType(List<ComposerInfo> nodes, int i) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.LIZLLL.setNodesByType(nodes, i);
    }

    @Override // X.InterfaceC1762070vqU
    public final int updateComposerNode(String nodePath, String str, float f) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        return this.LIZLLL.updateComposerNode(nodePath, "Filter_intensity", f);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final int updateMultiComposerNodes(int i, String[] nodePaths, String[] nodeKeys, float[] values) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        Intrinsics.checkNotNullParameter(nodeKeys, "nodeKeys");
        Intrinsics.checkNotNullParameter(values, "values");
        return this.LIZLLL.updateMultiComposerNodes(i, nodePaths, nodeKeys, values);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIJ() {
        this.LIZ.getEffectControl().LJJLJ(VEEffectBGMStatus.ENABLE);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final C702790Rak LJJIJIIJI() {
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        if (effectControl != null) {
            return effectControl.getFrameCostStatistics();
        }
        return null;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJI() {
        C1764170vts c1764170vts = this.LJIILJJIL;
        if (c1764170vts != null) {
            this.LIZ.getAlgorithmControl().LJJLIIIIJ(c1764170vts);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final C697890RIy LJJJJIZL() {
        return this.LIZ.getEffectControl().LJIILLIIL();
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJJJL() {
        this.LIZ.getEffectControl().LJIILIIL();
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJZ() {
        this.LIZJ.LIZJ(new ALambdaS48S0001000_35(3, 1));
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLI() {
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        if (effectControl != null) {
            effectControl.resetFrameCostStatistics();
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final long getEffectHandler() {
        return this.LIZ.getEffectControl().getEffectHandler();
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final VEPreloadNodesResult getMemoryPreloadEffectsInfo() {
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        if (effectControl != null) {
            return effectControl.getPreloadNodesResult();
        }
        return null;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIJI() {
        this.LIZ.getEffectControl().LJJLIIIJJIZ(new VESlamAction(VESlamAction.VESlamActionType.NotifyHideKeyBoard, new boolean[]{true}, null, null));
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int LJJIJIL() {
        InterfaceC1761380vpN modelControl = this.LIZ.getModelControl();
        VEReshapeFilterParam vEReshapeFilterParam = new VEReshapeFilterParam();
        vEReshapeFilterParam.resPath = "";
        vEReshapeFilterParam.eyeIntensity = 0.0f;
        vEReshapeFilterParam.cheekIntensity = 0.0f;
        return modelControl.LJIJ(0, UserPublishActiveness.INVALID_VALUE, vEReshapeFilterParam);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIIZI() {
        synchronized (this.LJII) {
            if (!this.LJII.isEmpty()) {
                ((ArrayList) this.LJII).clear();
                if (this.LJI) {
                    this.LIZ.getEffectControl().LJJJJI(null);
                    this.LJI = false;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIJLIJ() {
        if (this.LJIIIZ <= 0 && this.LJIIJ <= 0) {
            this.LJIIJ = this.LIZ.getAlgorithmControl().addAlgorithm(new C1759760vml() { // from class: X.0vmm
                @Override // X.C1759760vml, com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
                public final TEBundle getBundle() {
                    TEBundle bundle = super.getBundle();
                    bundle.setInt("FaceExtInfoFlag", 0);
                    return bundle;
                }
            });
            this.LJIIIZ = this.LIZ.getAlgorithmControl().LJJJJIZL(this.LJIIJJI);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJI(C0RKR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) this.LJ).remove(callback);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIIJZLJL(double d) {
        this.LIZ.getDuetControl().setSpeed((float) d);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJIL(Function1<? super C1763080vs7, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZJ.LIZJ(builder);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final String LJJJJJ(int i) {
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        if (effectControl != null) {
            return effectControl.LJJIII(i);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0vru] */
    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJLZIJ(final IStickerRequestCallback iStickerRequestCallback) {
        this.LIZ.getEffectControl().LJJJJZ(new VEStickerRequestCallback() { // from class: X.0vru
            @Override // com.ss.android.medialib.presenter.IStickerRequestCallback
            public final void onStickerRequested(long j, boolean z) {
                IStickerRequestCallback iStickerRequestCallback2 = iStickerRequestCallback;
                if (iStickerRequestCallback2 != null) {
                    iStickerRequestCallback2.onStickerRequested(j, z);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIIIJJI(InterfaceC698210RKe callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) this.LJ).add(callback);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIIIJJIZ(boolean z) {
        this.LIZJ.LIZJ(new ALambdaS42S0010000_35(z, 2));
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIIIJLJLI(boolean z) {
        this.LIZJ.LIZJ(new ALambdaS42S0010000_35(z, 1));
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void enable34To916RatioForEffectRender(boolean z) {
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        if (effectControl != null) {
            effectControl.LJJJ(z);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void enableEffect(boolean z) {
        this.LIZJ.LIZJ(new ALambdaS42S0010000_35(z, 0));
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int exportResource(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.LIZ.getEffectControl().exportResource(path);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final VEEffectFilterTime getEffectFilterTime(long j) {
        return this.LIZ.getEffectControl().getEffectFilterTime(j);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final float getFilterIntensity(String filterPath) {
        Intrinsics.checkNotNullParameter(filterPath, "filterPath");
        return this.LIZ.getEffectControl().getFilterIntensity(filterPath);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void pauseEffectAudio(boolean z) {
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        if (effectControl != null) {
            effectControl.LJJIJLIJ(z);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void setARCoreParam(VEARCoreParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.getEffectControl().setARCoreParam(param);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int setModelDownloadInterface(InterfaceC1761720vpv modelDownload) {
        Intrinsics.checkNotNullParameter(modelDownload, "modelDownload");
        this.LJIJ = modelDownload;
        return 0;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIILL(String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        this.LIZ.getEffectControl().LJJLIIIJJIZ(new VESlamAction(VESlamAction.VESlamActionType.SetLanguage, null, new String[]{language}, null));
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIIZILJ(float f) {
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        VEGestureTouchEvent vEGestureTouchEvent = new VEGestureTouchEvent();
        vEGestureTouchEvent.LJ = VEGestureTouchEvent.GestureEventType.ROTATE;
        vEGestureTouchEvent.LJIIIIZZ = f;
        vEGestureTouchEvent.LJII = 6.0f;
        effectControl.LJIIJJI(vEGestureTouchEvent);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0vts] */
    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIII(final C1392840mEx callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LJIILJJIL = new VEAlgorithmResultCallback() { // from class: X.0vts
            @Override // com.ss.android.vesdk.listener.VEAlgorithmResultCallback
            public final void onResult(int i, Object obj) {
                if (i == VEInfo.TE_INFO_SKELETON2_DETECT_RESULT) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.vesdk.faceinfo.VESkeletonInfo");
                    InterfaceC1392900mF3 interfaceC1392900mF3 = callBack;
                    VESkeleton[] info = ((VESkeletonInfo) obj).getInfo();
                    C802102y0[] c802102y0Arr = null;
                    if (info != null) {
                        if (info.length != 0) {
                            int length = info.length;
                            c802102y0Arr = new C802102y0[length];
                            for (int i2 = 0; i2 < length; i2++) {
                                c802102y0Arr[i2] = new C802102y0(info[i2].getID());
                            }
                        }
                    }
                    interfaceC1392900mF3.LIZ(c802102y0Arr);
                }
            }
        };
        this.LIZ.getAlgorithmControl().LJJJJIZL(this.LJIILJJIL);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIIJ(final C0ROA callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.getEffectControl().LJJIJL(new VEOnARTextCallback() { // from class: X.0vrt
            @Override // com.ss.android.vesdk.listener.VEOnARTextCallback
            public final void onContentResult(String[] strArr) {
                callback.onResult(strArr);
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIJIIJIL(boolean z) {
        if (z) {
            InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
            if (effectControl != null) {
                effectControl.LJJLJ(VEEffectBGMStatus.MUTE);
                return;
            }
            return;
        }
        InterfaceC1762160vqd effectControl2 = this.LIZ.getEffectControl();
        if (effectControl2 == null) {
            return;
        }
        effectControl2.LJJLJ(VEEffectBGMStatus.MUTE_CANCEL);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJJZI(boolean z) {
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        VEARCoreParam vEARCoreParam = new VEARCoreParam();
        vEARCoreParam.setEnableARCore(z);
        effectControl.setARCoreParam(vEARCoreParam);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJLL(C700760RTz callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onResult(this.LIZ.getEffectControl().LJJIIZI());
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIIIJ(float f) {
        InterfaceC1761380vpN modelControl = this.LIZ.getModelControl();
        VEBeautyFilterParam vEBeautyFilterParam = new VEBeautyFilterParam();
        vEBeautyFilterParam.smoothIntensity = f;
        vEBeautyFilterParam.brightenIntensity = 0.35f;
        modelControl.updateTrackFilterParam(0, vEBeautyFilterParam);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int cancelMemoryPreloadEffects(List<? extends VEPreloadNodeParam> nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        if (effectControl != null) {
            return effectControl.cancelPreloadNodes(nodes);
        }
        return -1;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int LJIJJLI(VEEffectFilterParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi switchEffect, path -> ");
        sb.append(param.effectPath);
        sb.append(", stickerId -> ");
        sb.append(param.stickerId);
        c705580RfF.logD(StringBuilderCache.release(sb));
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        if (effectControl != null) {
            return effectControl.LJIJJLI(param);
        }
        return -1;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIFFI(MessageCenter.Listener messageListener) {
        Intrinsics.checkNotNullParameter(messageListener, "messageListener");
        synchronized (this.LJII) {
            ((ArrayList) this.LJII).remove(messageListener);
            if (this.LJI && ((ArrayList) this.LJII).isEmpty()) {
                this.LIZ.getEffectControl().LJJJJI(null);
                this.LJI = false;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0vrB] */
    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIJL(final C0ROI landmarkListener) {
        Intrinsics.checkNotNullParameter(landmarkListener, "landmarkListener");
        if (this.LJIILL > 0) {
            return;
        }
        this.LJIILL = this.LIZ.getAlgorithmControl().addAlgorithm(new VEBaseAlgorithmParam() { // from class: X.0vsG
        });
        this.LJIILLIIL = new VEAlgorithmResultCallback() { // from class: X.0vrB
            @Override // com.ss.android.vesdk.listener.VEAlgorithmResultCallback
            public final void onResult(int i, Object obj) {
                if (i == VEInfo.TE_INFO_EFF_LAND_MARK_STATUS) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    landmarkListener.LIZ(((Boolean) obj).booleanValue());
                }
            }
        };
        this.LIZ.getAlgorithmControl().LJJJJIZL(this.LJIILLIIL);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJ(C0ROI landmarkListener) {
        Intrinsics.checkNotNullParameter(landmarkListener, "landmarkListener");
        if (this.LJIILL == -1) {
            return;
        }
        this.LIZ.getAlgorithmControl().LJJIIJ(this.LJIILL);
        this.LJIILL = -1;
        this.LIZ.getAlgorithmControl().LJJLIIIIJ(this.LJIILLIIL);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIIIJL(MessageCenter.Listener messageListener) {
        Intrinsics.checkNotNullParameter(messageListener, "messageListener");
        synchronized (this.LJII) {
            if (!((ArrayList) this.LJII).contains(messageListener)) {
                ((ArrayList) this.LJII).add(messageListener);
            }
            if (!this.LJI && (!this.LJII.isEmpty())) {
                this.LJI = true;
                this.LIZ.getEffectControl().LJJJJI(this.LJIIIIZZ);
            }
        }
    }

    public final void LJJLJ(int i) {
        Object obj = ((LinkedHashMap) this.LJIIL).get(Integer.valueOf(i));
        if (obj == null) {
            obj = -1;
        }
        if (((Number) obj).intValue() < 0) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            int iIntValue = num.intValue();
            this.LJIIL.put(Integer.valueOf(i), -1);
            this.LIZ.getAlgorithmControl().LJJIIJ(iIntValue);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void removeVeBlurTrackWithIndex(int i) {
        if (i != -1) {
            this.LIZ.getModelControl().removeTrackFilter(i);
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" => VEBlur # , removeVeBlurTrackWithIndex, ratioIndex is ");
            sb.append(i);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void setFilter(String str) {
        InterfaceC1761380vpN modelControl = this.LIZ.getModelControl();
        VEColorFilterParam vEColorFilterParam = new VEColorFilterParam();
        if (str == null) {
            str = "";
        }
        vEColorFilterParam.leftFilterPath = str;
        modelControl.LJIJ(0, UserPublishActiveness.INVALID_VALUE, vEColorFilterParam);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIL(int i, boolean z) {
        if (!z) {
            LJJLJ(i);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJII(String str, String str2) {
        this.LIZ.getEffectControl().LJII(str, str2);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIIIIZZ(float f, float f2) {
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        VEGestureTouchEvent vEGestureTouchEvent = new VEGestureTouchEvent();
        vEGestureTouchEvent.LJ = VEGestureTouchEvent.GestureEventType.TOUCH;
        vEGestureTouchEvent.LIZ = f;
        vEGestureTouchEvent.LIZIZ = f2;
        effectControl.LJIIJJI(vEGestureTouchEvent);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIIL(float f, float f2) {
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        VEGestureTouchEvent.GestureEventType gestureEventType = VEGestureTouchEvent.GestureEventType.DB_CLICK;
        VEGestureTouchEvent.GestureType gestureType = VEGestureTouchEvent.GestureType.TAP;
        VEGestureTouchEvent vEGestureTouchEvent = new VEGestureTouchEvent();
        vEGestureTouchEvent.LJ = gestureEventType;
        vEGestureTouchEvent.LJFF = gestureType;
        vEGestureTouchEvent.LIZ = f;
        vEGestureTouchEvent.LIZIZ = f2;
        effectControl.LJIIJJI(vEGestureTouchEvent);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIILIIL(float f, float f2) {
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        VEGestureTouchEvent vEGestureTouchEvent = new VEGestureTouchEvent();
        vEGestureTouchEvent.LJ = VEGestureTouchEvent.GestureEventType.SCALE;
        vEGestureTouchEvent.LJI = f;
        vEGestureTouchEvent.LJII = f2;
        effectControl.LJIIJJI(vEGestureTouchEvent);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIL(VEFrame veFrame, VEGetFrameSettings settings) {
        Intrinsics.checkNotNullParameter(veFrame, "veFrame");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.LIZ.getPreviewControl().LJIL(veFrame, settings);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJ(double[] wRbs, double d) {
        Intrinsics.checkNotNullParameter(wRbs, "wRbs");
        this.LIZ.getEffectControl().LJIILJJIL(new VESensorEvent(VESensorEvent.VESensorEventType.GameRotation, d, wRbs));
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIIJ(int i, String strBeautyFaceRes) {
        Intrinsics.checkNotNullParameter(strBeautyFaceRes, "strBeautyFaceRes");
        InterfaceC1761380vpN modelControl = this.LIZ.getModelControl();
        VEBeautyFilterParam vEBeautyFilterParam = new VEBeautyFilterParam();
        vEBeautyFilterParam.beautyType = i;
        vEBeautyFilterParam.beautyName = strBeautyFaceRes;
        modelControl.LJIJ(0, UserPublishActiveness.INVALID_VALUE, vEBeautyFilterParam);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void b6(float f, String str) {
        InterfaceC1761380vpN modelControl = this.LIZ.getModelControl();
        VEColorFilterParam vEColorFilterParam = new VEColorFilterParam();
        if (str == null) {
            str = "";
        }
        vEColorFilterParam.leftFilterPath = str;
        vEColorFilterParam.intensity = f;
        modelControl.LJIJ(0, UserPublishActiveness.INVALID_VALUE, vEColorFilterParam);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void processTouchEvent(float f, float f2) {
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        VEGestureTouchEvent vEGestureTouchEvent = new VEGestureTouchEvent();
        vEGestureTouchEvent.LJ = VEGestureTouchEvent.GestureEventType.TOUCH;
        vEGestureTouchEvent.LIZ = f;
        vEGestureTouchEvent.LIZIZ = f2;
        effectControl.LJIIJJI(vEGestureTouchEvent);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void setRenderCacheString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        if (effectControl != null) {
            effectControl.setRenderCacheString(key, value);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int updateMemoryPreloadEffects(List<? extends VEPreloadNodeParam> nodes, VEPreloadContext context) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        if (effectControl != null) {
            return effectControl.updatePreloadNodes(nodes, context);
        }
        return -1;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int LJJJJLL(List<String> keys, List<? extends VEFrame> list) {
        VEFrame[] vEFrameArr;
        Intrinsics.checkNotNullParameter(keys, "keys");
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        String[] strArr = (String[]) keys.toArray(new String[0]);
        if (list != null) {
            vEFrameArr = (VEFrame[]) list.toArray(new VEFrame[0]);
        } else {
            vEFrameArr = null;
        }
        return effectControl.LJIIZILJ(strArr, vEFrameArr, false);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final Object getFrameByConfig(String str, Continuation<? super VEFrame> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        InterfaceC1762380vqz previewControl = this.LIZ.getPreviewControl();
        VEGetFrameSettings vEGetFrameSettings = new C1759690vme().LIZ;
        vEGetFrameSettings.LJJII = str;
        vEGetFrameSettings.LJ = VEGetFrameSettings.VEGetFrameEffectType.CAPTURE_IMAGE;
        vEGetFrameSettings.LIZ = VEGetFrameSettings.VEGetFrameType.EFF_FRAME_BY_CONFIG;
        previewControl.LJJIJIIJIL(vEGetFrameSettings, new VEGetFrameCallback() { // from class: X.0vrX
            @Override // com.ss.android.vesdk.listener.VEGetFrameCallback
            public final void onGetFrame(VEFrame vEFrame, int i) {
                Continuation<VEFrame> continuation2 = safeContinuation;
                Result.m1866constructorimpl(vEFrame);
                continuation2.resumeWith(vEFrame);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIZ(String resourcePath, Map<Integer, Float> intensityDict) {
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        Intrinsics.checkNotNullParameter(intensityDict, "intensityDict");
        VEReshapeFilterParam vEReshapeFilterParam = new VEReshapeFilterParam();
        vEReshapeFilterParam.resPath = resourcePath;
        for (Map.Entry entry : ((HashMap) intensityDict).entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            float fFloatValue = ((Number) entry.getValue()).floatValue();
            if (iIntValue != 4) {
                if (iIntValue == 5) {
                    vEReshapeFilterParam.cheekIntensity = fFloatValue;
                }
            } else {
                vEReshapeFilterParam.eyeIntensity = fFloatValue;
            }
        }
        this.LIZ.getModelControl().LJIJ(0, UserPublishActiveness.INVALID_VALUE, vEReshapeFilterParam);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final boolean LJJLIIIJILLIZJL(VETouchPointer touchPointer, int i) {
        VENormalTouchEvent.NormalTouchEventType normalTouchEventType;
        Intrinsics.checkNotNullParameter(touchPointer, "touchPointer");
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        int pointerId = touchPointer.getPointerId();
        VETouchPointer.TouchEvent event = touchPointer.getEvent();
        Intrinsics.checkNotNullExpressionValue(event, "getEvent(...)");
        int i2 = C0R70.LIZ[event.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            normalTouchEventType = VENormalTouchEvent.NormalTouchEventType.CANCELED;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        normalTouchEventType = VENormalTouchEvent.NormalTouchEventType.ENDED;
                    }
                } else {
                    normalTouchEventType = VENormalTouchEvent.NormalTouchEventType.STATIONARY;
                }
            } else {
                normalTouchEventType = VENormalTouchEvent.NormalTouchEventType.MOVED;
            }
        } else {
            normalTouchEventType = VENormalTouchEvent.NormalTouchEventType.BEGAN;
        }
        effectControl.LJIIJJI(VETouchEvent.LIZ(pointerId, normalTouchEventType, touchPointer.getX(), touchPointer.getY(), touchPointer.getForce(), touchPointer.getMajorRadius(), i));
        return false;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void enableFastCVProcess(int i, boolean z) {
        if (z) {
            InterfaceC1762590vrK algorithmControl = this.LIZ.getAlgorithmControl();
            VEFastCVAlgoParams vEFastCVAlgoParams = new VEFastCVAlgoParams();
            vEFastCVAlgoParams.LIZ = i;
            int iAddAlgorithm = algorithmControl.addAlgorithm(vEFastCVAlgoParams);
            this.LJIIZILJ.put(Integer.valueOf(i), Integer.valueOf(iAddAlgorithm));
            return;
        }
        Object obj = ((LinkedHashMap) this.LJIIZILJ).get(Integer.valueOf(i));
        if (obj == null) {
            obj = -1;
        }
        if (((Number) obj).intValue() < 0) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        int iIntValue = num.intValue();
        this.LJIIZILJ.put(Integer.valueOf(i), -1);
        this.LIZ.getAlgorithmControl().LJJIIJ(iIntValue);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void setLensParams(final VEBaseRecorderLensParams param, final VERecorder.VERecorderLensCallback vERecorderLensCallback) {
        InterfaceC1761720vpv interfaceC1761720vpv;
        Intrinsics.checkNotNullParameter(param, "param");
        final InterfaceC1762590vrK algorithmControl = this.LIZ.getAlgorithmControl();
        if (vERecorderLensCallback == null) {
            if (param instanceof VELumaDetectParams) {
                LJJLJ(param.algorithmFlag);
                return;
            }
            return;
        }
        if (this.LJIILIIL.containsKey(Integer.valueOf(param.algorithmFlag))) {
            algorithmControl.LJJLIIIIJ((VEAlgorithmResultCallback) ((LinkedHashMap) this.LJIILIIL).get(Integer.valueOf(param.algorithmFlag)));
            this.LJIILIIL.remove(Integer.valueOf(param.algorithmFlag));
        }
        VEAlgorithmResultCallback vEAlgorithmResultCallback = new VEAlgorithmResultCallback() { // from class: X.0vs0
            @Override // com.ss.android.vesdk.listener.VEAlgorithmResultCallback
            public final void onResult(int i, Object obj) {
                if (i == VEInfo.TE_INFO_LENS_INFO) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.vesdk.entities.VELensCallbackInfo");
                    C1763040vs3 c1763040vs3 = (C1763040vs3) obj;
                    vERecorderLensCallback.onInfo(c1763040vs3.LIZ, c1763040vs3.LIZIZ, c1763040vs3.LIZJ, c1763040vs3.LIZLLL);
                } else if (i == VEInfo.TE_INFO_LENS_ERROR) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.vesdk.entities.VELensCallbackInfo");
                    C1763040vs3 c1763040vs32 = (C1763040vs3) obj;
                    vERecorderLensCallback.onError(c1763040vs32.LIZ, c1763040vs32.LIZJ, c1763040vs32.LIZLLL);
                } else {
                    if (i != VEInfo.TE_INFO_LENS_SUCCESS) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.vesdk.entities.VELensCallbackSuc");
                    C1763030vs2 c1763030vs2 = (C1763030vs2) obj;
                    vERecorderLensCallback.onSuccess(c1763030vs2.LIZ, c1763030vs2.LIZIZ, c1763030vs2.LIZJ);
                }
            }
        };
        algorithmControl.LJJJJIZL(vEAlgorithmResultCallback);
        this.LJIILIIL.put(Integer.valueOf(param.algorithmFlag), vEAlgorithmResultCallback);
        if ((param instanceof VETaintSceneDetectParams) && param.algorithmFlag == 21 && (interfaceC1761720vpv = this.LJIJ) != null) {
            ((C1761750vpy) interfaceC1761720vpv).LIZ(new InterfaceC1761730vpw() { // from class: com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiEffectController$setLensParams$1$4
                @Override // X.InterfaceC1761730vpw
                public final void onError() {
                }

                @Override // X.InterfaceC1761730vpw
                public final void onSuccess(String str) {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS100S1300000_35(param, str, this, algorithmControl, 1));
                }
            });
        }
        if ((param instanceof VELumaDetectParams) || (param instanceof VEOneKeyProcessParams) || (param instanceof VERhythmicMotionParam)) {
            Integer num = (Integer) ((LinkedHashMap) this.LJIIL).get(Integer.valueOf(param.algorithmFlag));
            if (num != null) {
                algorithmControl.LJJLI(num.intValue(), param);
            } else {
                this.LJIIL.put(Integer.valueOf(param.algorithmFlag), Integer.valueOf(algorithmControl.addAlgorithm(param)));
            }
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIL(String str, String str2, String str3) {
        this.LIZ.getDuetControl().LJJLIIIJLJLI(str2, str3, str);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJJLI(String str, float f, float f2) {
        InterfaceC1762590vrK algorithmControl = this.LIZ.getAlgorithmControl();
        if (algorithmControl != null) {
            C1762440vr5 c1762440vr5 = new C1762440vr5();
            c1762440vr5.LIZ = str;
            c1762440vr5.LIZIZ = f;
            c1762440vr5.LIZJ = f2;
            algorithmControl.addAlgorithm(c1762440vr5);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int LJJLIIIIJ(String strRes, float f, float f2) {
        Intrinsics.checkNotNullParameter(strRes, "strRes");
        InterfaceC1761380vpN modelControl = this.LIZ.getModelControl();
        VEMakeUpFilterParam vEMakeUpFilterParam = new VEMakeUpFilterParam();
        vEMakeUpFilterParam.a = strRes;
        vEMakeUpFilterParam.b = f;
        vEMakeUpFilterParam.c = f2;
        return modelControl.LJIJ(0, UserPublishActiveness.INVALID_VALUE, vEMakeUpFilterParam);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int animateImageToPreview(String key, String imagePath, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        VEFrame vEFrameCreateByteBufferFrame = VEFrame.createByteBufferFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imagePath), 0L);
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        if (effectControl != null) {
            return effectControl.LJIIZILJ(new String[]{key}, new VEFrame[]{vEFrameCreateByteBufferFrame}, z);
        }
        return -108;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LIZIZ(double d, double d2, double d3, double d4) {
        this.LIZ.getEffectControl().LJIILJJIL(new VESensorEvent(VESensorEvent.VESensorEventType.Gravity, d4, new double[]{d, d2, d3}));
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LIZJ(int i, long j, long j2, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        if (effectControl != null) {
            effectControl.LIZJ(i, j, j2, msg);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LIZLLL(double d, double d2, double d3, double d4) {
        this.LIZ.getEffectControl().LJIILJJIL(new VESensorEvent(VESensorEvent.VESensorEventType.Gyroscope, d4, new double[]{d, d2, d3}));
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJFF(double d, double d2, double d3, double d4) {
        this.LIZ.getEffectControl().LJIILJJIL(new VESensorEvent(VESensorEvent.VESensorEventType.Accelerometer, d4, new double[]{d, d2, d3}));
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJ(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ.getEffectControl().LJJLIIIJJIZ(new VESlamAction(VESlamAction.VESlamActionType.DeviceConfig, new boolean[]{z, z2, z3, z4}, null, null));
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIJJ(int i, int i2, String str, String arg3) {
        Intrinsics.checkNotNullParameter(arg3, "arg3");
        if (str != null) {
            this.LIZ.getEffectControl().LJJLIIIJJIZ(new VESlamAction(VESlamAction.VESlamActionType.SetInputText, null, new String[]{str, arg3}, new int[]{i, i2}));
        } else {
            CukaieManifest.LJFF().d("input text null");
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0vr2] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0vqu] */
    public BizApiEffectController(IVERecorderBusiness recBizApi, InterfaceC1764460vuL recorderContext, BizApiRecorderSettingsHolder settingsHolder, BizApiEffectComposer actualComposer) {
        Intrinsics.checkNotNullParameter(recBizApi, "recBizApi");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(settingsHolder, "settingsHolder");
        Intrinsics.checkNotNullParameter(actualComposer, "actualComposer");
        this.LIZ = recBizApi;
        this.LIZIZ = recorderContext;
        this.LIZJ = settingsHolder;
        this.LIZLLL = actualComposer;
        this.LJ = new ArrayList();
        this.LJFF = -1;
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new MessageCenter.Listener() { // from class: X.0vr2
            @Override // com.bef.effectsdk.message.MessageCenter.Listener
            public final void onMessageReceived(int i, int i2, int i3, String str) {
                if (((ArrayList) this.a.LJII).isEmpty()) {
                    return;
                }
                Iterator it = new ArrayList(this.a.LJII).iterator();
                while (it.hasNext()) {
                    MessageCenter.Listener listener = (MessageCenter.Listener) it.next();
                    if (listener != null) {
                        listener.onMessageReceived(i, i2, i3, str);
                    }
                }
            }
        };
        this.LJIIIZ = -1;
        this.LJIIJ = -1;
        this.LJIIJJI = new VEAlgorithmResultCallback() { // from class: X.0vqu
            @Override // com.ss.android.vesdk.listener.VEAlgorithmResultCallback
            public final void onResult(int i, Object obj) {
                C1762980vrx c1762980vrx;
                ASSimpleFaceInfo[] aSSimpleFaceInfoArr;
                ASSimpleFaceDetectInfo[] aSSimpleFaceDetectInfoArrLIZ;
                if (i == VEInfo.TE_INFO_FACE_INFO_RESULT && (obj instanceof C1762980vrx) && (c1762980vrx = (C1762980vrx) obj) != null) {
                    for (InterfaceC698210RKe interfaceC698210RKe : CollectionsKt___CollectionsKt.toList(this.a.LJ)) {
                        VEFaceAttributeInfo vEFaceAttributeInfo = c1762980vrx.LIZ;
                        if (vEFaceAttributeInfo != null) {
                            aSSimpleFaceInfoArr = (ASSimpleFaceInfo[]) u2.LIZIZ(vEFaceAttributeInfo).toArray(new ASSimpleFaceInfo[0]);
                        } else {
                            aSSimpleFaceInfoArr = null;
                        }
                        VEFaceDetectInfo vEFaceDetectInfo = c1762980vrx.LIZIZ;
                        if (vEFaceDetectInfo != null) {
                            aSSimpleFaceDetectInfoArrLIZ = u2.LIZ(vEFaceDetectInfo);
                        } else {
                            aSSimpleFaceDetectInfoArrLIZ = null;
                        }
                        interfaceC698210RKe.LIZ(aSSimpleFaceInfoArr, aSSimpleFaceDetectInfoArrLIZ);
                    }
                }
            }
        };
        this.LJIIL = new LinkedHashMap();
        this.LJIILIIL = new LinkedHashMap();
        this.LJIILL = -1;
        this.LJIIZILJ = new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIILLIIL(float f, float f2, int i, int i2) {
        VEGestureTouchEvent.GestureEventType gestureEventType;
        VEGestureTouchEvent.GestureType gestureType;
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        gestureEventType = VEGestureTouchEvent.GestureEventType.TOUCH_DOWN;
                    } else {
                        gestureEventType = VEGestureTouchEvent.GestureEventType.TOUCH_LONG;
                    }
                } else {
                    gestureEventType = VEGestureTouchEvent.GestureEventType.TOUCH_UP;
                }
            } else {
                gestureEventType = VEGestureTouchEvent.GestureEventType.TOUCH;
            }
        } else {
            gestureEventType = VEGestureTouchEvent.GestureEventType.TOUCH_DOWN;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            gestureType = VEGestureTouchEvent.GestureType.UNKNOWN;
                        } else {
                            gestureType = VEGestureTouchEvent.GestureType.LONG_PRESS;
                        }
                    } else {
                        gestureType = VEGestureTouchEvent.GestureType.SCALE;
                    }
                } else {
                    gestureType = VEGestureTouchEvent.GestureType.ROTATE;
                }
            } else {
                gestureType = VEGestureTouchEvent.GestureType.PAN;
            }
        } else {
            gestureType = VEGestureTouchEvent.GestureType.TAP;
        }
        VEGestureTouchEvent vEGestureTouchEvent = new VEGestureTouchEvent();
        vEGestureTouchEvent.LJ = gestureEventType;
        vEGestureTouchEvent.LJFF = gestureType;
        vEGestureTouchEvent.LIZ = f;
        vEGestureTouchEvent.LIZIZ = f2;
        effectControl.LJIIJJI(vEGestureTouchEvent);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int addVeBlurTrackWithCameraIndex(Integer num, int i, int i2, final Function0<Unit> function0) {
        if (this.LJFF != -1) {
            this.LIZ.getModelControl().removeTrackFilter(this.LJFF);
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" => VEBlur # , remove blur, ratioIndex is ");
            sb.append(this.LJFF);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            this.LJFF = -1;
        }
        VEBlurFilterParam vEBlurFilterParam = new VEBlurFilterParam();
        vEBlurFilterParam.intensity = 3.0f;
        vEBlurFilterParam.height = i2;
        vEBlurFilterParam.width = i;
        if (num != null) {
            vEBlurFilterParam.lastFacing = num.intValue();
        }
        vEBlurFilterParam.callback = new InterfaceC1763570vsu() { // from class: X.0vre
            @Override // X.InterfaceC1763570vsu
            public final void LIZ() {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS866S0100000_35(function0, (Function0<Boolean>) 138));
            }
        };
        int iLJIJ = this.LIZ.getModelControl().LJIJ(0, UserPublishActiveness.INVALID_VALUE, vEBlurFilterParam);
        this.LJFF = iLJIJ;
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" => VEBlur # , add blur, ratioIndex is ");
        sb2.append(this.LJFF);
        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
        return iLJIJ;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIILJJIL(float f, float f2, float f3, float f4, float f5) {
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        VEGestureTouchEvent vEGestureTouchEvent = new VEGestureTouchEvent();
        vEGestureTouchEvent.LJ = VEGestureTouchEvent.GestureEventType.PAN;
        vEGestureTouchEvent.LIZ = f;
        vEGestureTouchEvent.LIZIZ = f2;
        vEGestureTouchEvent.LIZJ = f3;
        vEGestureTouchEvent.LIZLLL = f4;
        vEGestureTouchEvent.LJII = f5;
        effectControl.LJIIJJI(vEGestureTouchEvent);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void setFilter(String str, String str2, float f, float f2, float f3) {
        InterfaceC1761380vpN modelControl = this.LIZ.getModelControl();
        VEColorFilterParam vEColorFilterParam = new VEColorFilterParam();
        vEColorFilterParam.leftFilterPath = str;
        vEColorFilterParam.intensity = f2;
        vEColorFilterParam.position = f;
        vEColorFilterParam.rightFilterPath = str2;
        vEColorFilterParam.rightIntensity = f3;
        modelControl.LJIJ(0, UserPublishActiveness.INVALID_VALUE, vEColorFilterParam);
    }
}
