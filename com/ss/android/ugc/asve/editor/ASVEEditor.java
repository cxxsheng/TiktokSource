package com.ss.android.ugc.asve.editor;

import X.AbstractC717190Rxy;
import X.C0S1H;
import X.C1096720eXL;
import X.C1097360eYN;
import X.C1097380eYP;
import X.C1097390eYQ;
import X.C1114550f06;
import X.C1114600f0B;
import X.C1114810f0W;
import X.C1AQA;
import X.C1FH7;
import X.C715340Ruz;
import X.InterfaceC1098280eZr;
import X.InterfaceC1114780f0T;
import X.InterfaceC1114790f0U;
import X.InterfaceC715270Rus;
import X.InterfaceC730850Seu;
import X.InterfaceC730860Sev;
import X.InterfaceC730870Sew;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceView;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ttve.model.MVInfoBean;
import com.ss.android.ugc.asve.editor.ASVEEditor;
import com.ss.android.vesdk.LoudnessDetectResult;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEGestureType;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEMVAudioInfo;
import com.ss.android.vesdk.VERecordData;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VETimelineParams;
import com.ss.android.vesdk.VEUserConfig;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import com.ss.android.vesdk.clipparam.VEClipAlgorithmParam;
import com.ss.android.vesdk.clipparam.VEClipTimelineParam;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;
import com.ss.android.vesdk.runtime.VEEditorResManager;
import com.xiaomi.camera.sdk.BuildConfig;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes19.dex */
public final class ASVEEditor implements C0S1H {
    public final C1114810f0W LIZ;
    public final Rect LIZIZ;
    public boolean LIZJ;
    public final List<InterfaceC1098280eZr> LIZLLL;
    public final Lazy LJ;
    public volatile int LJFF;
    public final CopyOnWriteArrayList<InterfaceC730870Sew> LJI;
    public final C1097360eYN LJII;
    public final CopyOnWriteArrayList<VECommonCallback> LJIIIIZZ;
    public final C1097380eYP LJIIIZ;
    public final CopyOnWriteArrayList<VECommonCallback> LJIIJ;
    public final C1097390eYQ LJIIJJI;
    public boolean LJIIL;
    public final C715340Ruz LJIILIIL;
    public final VEEditor LJIILJJIL;
    public final Lazy LJIILL;

    @Override // X.C0S1H
    public final int LJIJI() {
        return -1;
    }

    @Override // X.C0S1H
    public final void LJJJJL(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
    }

    @Override // X.C0S1H
    public final void LJLJI() {
    }

    @Override // X.C0S1H
    public final NLEModel LJLLLLLL() {
        return null;
    }

    @Override // X.C0S1H
    public final void LLFII(String str) {
    }

    @Override // X.C0S1H
    public final boolean LLIIJLIL() {
        return false;
    }

    @Override // X.C0S1H
    public final void LLILLIZIL(SurfaceView surfaceView) {
    }

    @Override // X.C0S1H
    public final int LLILZIL() {
        return -1;
    }

    @Override // X.C0S1H
    public final SurfaceView getSurfaceView() {
        return null;
    }

    @Override // X.C0S1H
    public final InterfaceC715270Rus LJJL() {
        return this.LIZ;
    }

    @Override // X.C0S1H
    public final List<VECommonCallback> LJJLIIIJJIZ() {
        return this.LJIIJ;
    }

    @Override // X.C0S1H
    public final int LJJIJIIJI() {
        return LLIIIJ().mOriginalSoundTrackType;
    }

    @Override // X.C0S1H
    public final int LJJJJZI() throws Throwable {
        throw new Throwable("ASVEEditor not support this function");
    }

    @Override // X.C0S1H
    public final void LJLLLL() {
        LLJJIII().releaseEngine();
    }

    @Override // X.C0S1H
    public final int LLILII() {
        return LLIIIJ().mOriginalSoundTrackIndex;
    }

    @Override // X.C0S1H
    public final void stop() {
        LLJJIII().stop();
    }

    @Override // X.C0S1H
    public final int LIZJ() {
        return LLJJIII().removeAllVideoSound();
    }

    @Override // X.C0S1H
    public final int LIZLLL() {
        return LLJJIII().genRandomSolve();
    }

    @Override // X.C0S1H
    public final int LJFF() {
        return LLJJIII().restoreAllVideoSound();
    }

    @Override // X.C0S1H
    public final List<VEClipAlgorithmParam> LJI() {
        return LLJJIII().getAllVideoRangeData();
    }

    @Override // X.C0S1H
    public final VESize LJII() {
        VESize videoResolution = LLJJIII().getVideoResolution();
        Intrinsics.checkNotNull(videoResolution);
        return videoResolution;
    }

    @Override // X.C0S1H
    public final int LJIIIIZZ() {
        return LLJJIII().genSmartCutting();
    }

    @Override // X.C0S1H
    public final int LJIIIZ() {
        return LLJJIII().begin2DBrush();
    }

    @Override // X.C0S1H
    public final int LJIIJJI() {
        return LLJJIII().updateAlgorithmFromNormal();
    }

    @Override // X.C0S1H
    public final boolean LJIILJJIL() {
        return LLJJIII().is2DBrushEmpty();
    }

    @Override // X.C0S1H
    public final int LJIILL() {
        this.LIZJ = false;
        return LLJJIII().cancelGetVideoFrames();
    }

    @Override // X.C0S1H
    public final int LJIILLIIL() {
        return LLJJIII().addInfoStickerWithBuffer();
    }

    @Override // X.C0S1H
    public final int LJIIZILJ() {
        return LLJJIII().initBingoAlgorithm();
    }

    @Override // X.C0S1H
    public final int LJIJJ() {
        return LLJJIII().undo2DBrush();
    }

    @Override // X.C0S1H
    public final VESize LJJ() {
        VESize initSize = LLJJIII().getInitSize();
        Intrinsics.checkNotNullExpressionValue(initSize, "getInitSize(...)");
        return initSize;
    }

    @Override // X.C0S1H
    public final Bitmap LJJI() {
        return LLJJIII().getCurrDisplayImage();
    }

    @Override // X.C0S1H
    public final boolean LJJIII() {
        return LLJJIII().isUseFilterProcess();
    }

    @Override // X.C0S1H
    public final int LJJIIJZLJL() {
        VEEditor vEEditorLLJJIII = LLJJIII();
        Intrinsics.checkNotNullParameter(vEEditorLLJJIII, "<this>");
        return vEEditorLLJJIII.enableImageEditor(true);
    }

    @Override // X.C0S1H
    public final int LJJJJJL() {
        return LLJJIII().doLensOneKeyHdrDetect();
    }

    @Override // X.C0S1H
    public final VEMVAudioInfo LJJJLL() {
        return LLJJIII().getMVOriginalBackgroundAudio();
    }

    @Override // X.C0S1H
    public final void LJJZZI() {
        LLJJIII().setDldEnabled(true);
    }

    @Override // X.C0S1H
    public final float LJL() {
        return LLJJIII().getPlayFps();
    }

    @Override // X.C0S1H
    public final void LJLI() {
        LLJJIII().enableWatermarkMetadata(true);
    }

    @Override // X.C0S1H
    public final int LJLJJI() {
        return LLJJIII().get2DBrushStrokeCount();
    }

    @Override // X.C0S1H
    public final void LJLL() {
        LLJJIII().setForceDetectForFirstFrameByClip(true);
    }

    @Override // X.C0S1H
    public final int LLIIII() {
        return LLJJIII().setDestroyVersion(true);
    }

    @Override // X.C0S1H
    public final VEEditorResManager LLIIIJ() {
        VEEditorResManager resManager = LLJJIII().getResManager();
        Intrinsics.checkNotNullExpressionValue(resManager, "getResManager(...)");
        return resManager;
    }

    @Override // X.C0S1H
    public final void LLIILZL() {
        LLJJIII().enableHighSpeedForSingle(true);
    }

    @Override // X.C0S1H
    public final int LLIL() {
        return LLJJIII().refreshCurrentFrame();
    }

    public final VEEditor LLJJIII() {
        C715340Ruz c715340Ruz = this.LJIILIIL;
        if (c715340Ruz != null) {
            VEEditor vEEditor = c715340Ruz.LIZ;
            if (vEEditor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
            } else {
                return vEEditor;
            }
        }
        return this.LJIILJJIL;
    }

    public final Handler LLJJIJI() {
        return (Handler) this.LJ.getValue();
    }

    @Override // X.C0S1H
    public final int getCurPosition() {
        return LLJJIII().getCurPosition();
    }

    @Override // X.C0S1H
    public final int getDuration() {
        return LLJJIII().getDuration();
    }

    @Override // X.C0S1H
    public final MVInfoBean getMvInfo() {
        MVInfoBean mVInfo = LLJJIII().getMVInfo();
        Intrinsics.checkNotNullExpressionValue(mVInfo, "getMVInfo(...)");
        return mVInfo;
    }

    @Override // X.C0S1H
    public final VEEditor.VEState getState() {
        return LLJJIII().getState();
    }

    @Override // X.C0S1H
    public final String[] getVideoPaths() {
        return LLJJIII().getVideoPaths();
    }

    @Override // X.C0S1H
    public final String getWorkspace() {
        String workspace = LLIIIJ().getWorkspace();
        Intrinsics.checkNotNullExpressionValue(workspace, "getWorkspace(...)");
        return workspace;
    }

    @Override // X.C0S1H
    public final int pause() {
        return LLJJIII().pause();
    }

    @Override // X.C0S1H
    public final int prepare() {
        return LLJJIII().prepare();
    }

    @Override // X.C0S1H
    public final int LJJJJI() {
        return LLJJIII().mapTimeEffectDurationToOriginalDuration(LLJJIII().getDuration());
    }

    @Override // X.C0S1H
    public final String LJJLIIIJJI() {
        VEEditor vEEditorLLJJIII = LLJJIII();
        Intrinsics.checkNotNullParameter(vEEditorLLJJIII, "<this>");
        String sequenceUniqueKey = vEEditorLLJJIII.getSequenceUniqueKey();
        Intrinsics.checkNotNullExpressionValue(sequenceUniqueKey, "getSequenceUniqueKey(...)");
        return sequenceUniqueKey;
    }

    @Override // X.C0S1H
    public final int LJLILLLLZI() {
        if (LLJJIII() == null) {
            return -1;
        }
        if (LLJJIII().getState() == VEEditor.VEState.SEEKING) {
            return this.LJFF;
        }
        return LLJJIII().getCurPosition();
    }

    @Override // X.C0S1H
    public final void destroy() {
        if (this.LIZJ) {
            LJIILL();
        }
        QmiHandler.removeMessages2(LLJJIJI(), 100);
        LLJJIII().destroy();
    }

    @Override // X.C0S1H
    public final int play() {
        QmiHandler.removeMessages2(LLJJIJI(), 100);
        LLJJIJI().sendEmptyMessageDelayed(100, 100L);
        return LLJJIII().play();
    }

    @Override // X.C0S1H
    public final void LJIIL(boolean z) {
        LLJJIII().setLoopPlay(z);
    }

    @Override // X.C0S1H
    public final void LJIJJLI(int i) {
        LLJJIII().setPageMode(i);
    }

    @Override // X.C0S1H
    public final void LJJJLIIL(int i) {
        LLJJIII().setDldThrVal(i);
    }

    @Override // X.C0S1H
    public final void LJJJLZIJ(InterfaceC1114790f0U interfaceC1114790f0U) {
        LLJJIII().setVEEncoderListener(interfaceC1114790f0U);
    }

    @Override // X.C0S1H
    public final void LJJLJ(float f) {
        LLJJIII().setHeightWidthRatio(f);
    }

    @Override // X.C0S1H
    public final void LLFZ(boolean z) {
        LLJJIII().enableSimpleProcessor(z);
    }

    @Override // X.C0S1H
    public final void setAutoPrepare(boolean z) {
        LLJJIII().setAutoPrepare(z);
    }

    @Override // X.C0S1H
    public final void setBackgroundColor(int i) {
        LLJJIII().setBackgroundColor(i);
    }

    @Override // X.C0S1H
    public final float LIZ(String filterPath) {
        Intrinsics.checkNotNullParameter(filterPath, "filterPath");
        return LLJJIII().getColorFilterIntensity(filterPath);
    }

    @Override // X.C0S1H
    public final int LJIILIIL(int i) {
        return LLJJIII().setPreviewFps(i);
    }

    @Override // X.C0S1H
    public final Bitmap LJJIFFI(int i) {
        return LLJJIII().getCurrDisplayImage(i);
    }

    @Override // X.C0S1H
    public final int LJJII(int i) {
        return LLJJIII().setInfoStickerRestoreMode(i);
    }

    @Override // X.C0S1H
    public final int LJJIJL(int i) {
        return LLJJIII().mapOriginalPositionToTimeEffectPosition(i);
    }

    @Override // X.C0S1H
    public final int LJJIZ(int i) {
        return LLJJIII().deleteTimeEffect(i);
    }

    @Override // X.C0S1H
    public final int LJJJJJ(VEVideoEncodeSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        return LLJJIII().getRemuxErrorCode(settings);
    }

    @Override // X.C0S1H
    public final int LJJJJLI(int i) {
        return LLJJIII().mapTimeEffectPositionToOriginalPosition(i);
    }

    @Override // X.C0S1H
    public final int LJJLIIIJLJLI(String brushImagePath) {
        Intrinsics.checkNotNullParameter(brushImagePath, "brushImagePath");
        return LLJJIII().end2DBrush(brushImagePath);
    }

    @Override // X.C0S1H
    public final boolean LJJLL(VEVideoEncodeSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        return LLJJIII().isEnableRemuxVideo(settings);
    }

    @Override // X.C0S1H
    public final int LJLIIIL(int i) {
        return LLJJIII().cancelGenVideoFrame(i);
    }

    @Override // X.C0S1H
    public final int LJLIL(int[] filterIndexes) {
        Intrinsics.checkNotNullParameter(filterIndexes, "filterIndexes");
        return LLJJIII().deleteFilterEffects(filterIndexes);
    }

    @Override // X.C0S1H
    public final int LJLJJLL(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return LLJJIII().checkScoresFile(filePath);
    }

    @Override // X.C0S1H
    public final void LJLJL(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        LLJJIII().setPreviewSurfaceBitmap(bitmap);
    }

    @Override // X.C0S1H
    public final int LJLJLJ(float f) {
        return LLJJIII().set2DBrushCanvasAlpha(f);
    }

    @Override // X.C0S1H
    public final void LJLJLLL(C1096720eXL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LLJJIII().setVideoOutputListener(listener);
    }

    @Override // X.C0S1H
    public final int LLFF(VETimelineParams sceneTime) {
        Intrinsics.checkNotNullParameter(sceneTime, "sceneTime");
        return LLJJIII().updateSceneTime(sceneTime);
    }

    @Override // X.C0S1H
    public final int LLFFF(VEBaseFilterParam vEBaseFilterParam) {
        return LLJJIII().addTimeEffect(0, 0, vEBaseFilterParam);
    }

    @Override // X.C0S1H
    public final int LLI(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return LLJJIII().setInterimScoresToFile(filePath);
    }

    @Override // X.C0S1H
    public final int LLIFFJFJJ(VEEditor.SCALE_MODE mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return LLJJIII().setScaleMode(mode);
    }

    @Override // X.C0S1H
    public final int LLIIIILZ(boolean z) {
        return LLJJIII().enableReversePlay(z);
    }

    @Override // X.C0S1H
    public final void LLIIIZ(VECommonCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIIJ.remove(callback);
    }

    @Override // X.C0S1H
    public final int LLIIL(int i) {
        return LLJJIII().refreshCurrentFrameWithMode(i);
    }

    @Override // X.C0S1H
    public final int LLILZLL(int i) {
        return LLJJIII().set2DBrushColor(i);
    }

    @Override // X.C0S1H
    public final int LLIZ(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return LLJJIII().addTextSticker(json);
    }

    @Override // X.C0S1H
    public final int LLJI(int[] filterIndexes) {
        Intrinsics.checkNotNullParameter(filterIndexes, "filterIndexes");
        return LLJJIII().deleteFilters(filterIndexes);
    }

    @Override // X.C0S1H
    public final int LLJILJIL(int i) {
        return LLJJIII().removeMusic(i);
    }

    @Override // X.C0S1H
    public final int LLJILLL(float f) {
        return LLJJIII().set2DBrushSize(f);
    }

    public final int LLJJ(VEBaseFilterParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return LLJJIII().addTrackFilter(0, 0, param);
    }

    @Override // X.C0S1H
    public final String LJIIJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String metadata = LLJJIII().getMetadata(key);
        Intrinsics.checkNotNullExpressionValue(metadata, "getMetadata(...)");
        return metadata;
    }

    @Override // X.C0S1H
    public final int LJZL(AbstractC717190Rxy param) {
        Intrinsics.checkNotNullParameter(param, "param");
        int iLIZ = param.LIZ(LLJJIII(), this.LJIIL);
        this.LJIIL = true;
        return iLIZ;
    }

    @Override // X.C0S1H
    public final void LLILL(C1FH7 c1fh7) {
        if (c1fh7 == null) {
            return;
        }
        ((ArrayList) this.LIZLLL).remove(c1fh7);
        if (((ArrayList) this.LIZLLL).isEmpty()) {
            QmiHandler.removeMessages2(LLJJIJI(), 100);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ASVEEditor(String workSpace) {
        this(new VEEditor(workSpace), new C715340Ruz(workSpace, null));
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
    }

    @Override // X.C0S1H
    public final void LJJIL(InterfaceC730870Sew firstFrameListener) {
        Intrinsics.checkNotNullParameter(firstFrameListener, "firstFrameListener");
        if (this.LJI.isEmpty()) {
            LLJJIII().setFirstFrameListener(this.LJII);
            C715340Ruz c715340Ruz = this.LJIILIIL;
            if (c715340Ruz != null) {
                C1097360eYN listener = this.LJII;
                Intrinsics.checkNotNullParameter(listener, "listener");
                c715340Ruz.LIZJ = listener;
            }
        }
        if (!LLJJI(this.LJI, firstFrameListener)) {
            this.LJI.add(firstFrameListener);
        }
    }

    @Override // X.C0S1H
    public final void LJJJI(VECommonCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LJIIJ.isEmpty()) {
            LLJJIII().setOnInfoListener(this.LJIIJJI);
            C715340Ruz c715340Ruz = this.LJIILIIL;
            if (c715340Ruz != null) {
                C1097390eYQ callback2 = this.LJIIJJI;
                Intrinsics.checkNotNullParameter(callback2, "callback");
                c715340Ruz.LIZLLL = callback2;
                VEEditor vEEditor = c715340Ruz.LIZ;
                if (vEEditor != null) {
                    vEEditor.setOnInfoListener(callback2);
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                }
            }
        }
        if (!LLJJI(this.LJIIJ, callback)) {
            this.LJIIJ.add(callback);
        }
    }

    @Override // X.C0S1H
    public final void LJJLIIIJ(C1FH7 c1fh7) {
        if (c1fh7 == null || ((ArrayList) this.LIZLLL).contains(c1fh7)) {
            return;
        }
        ((ArrayList) this.LIZLLL).add(c1fh7);
        QmiHandler.removeMessages2(LLJJIJI(), 100);
        LLJJIJI().sendEmptyMessageDelayed(100, 100L);
    }

    @Override // X.C0S1H
    public final int LJJLJLI(C1114550f06 paramData) {
        Intrinsics.checkNotNullParameter(paramData, "paramData");
        return LLJJIII().changeResWithEffect(paramData.LIZ, paramData.LIZIZ, paramData.LIZJ, paramData.LIZLLL, paramData.LJ, paramData.LJFF, paramData.LJI, paramData.LJII, paramData.LJIIIIZZ, paramData.LJIIIZ, paramData.LJIIJ);
    }

    @Override // X.C0S1H
    public final void LL(VECommonCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LJIIIIZZ.isEmpty()) {
            LLJJIII().setOnErrorListener(this.LJIIIZ);
            C715340Ruz c715340Ruz = this.LJIILIIL;
            if (c715340Ruz != null) {
                C1097380eYP callback2 = this.LJIIIZ;
                Intrinsics.checkNotNullParameter(callback2, "callback");
                c715340Ruz.LJ = callback2;
                VEEditor vEEditor = c715340Ruz.LIZ;
                if (vEEditor != null) {
                    vEEditor.setOnErrorListener(callback2);
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                }
            }
        }
        if (!LLJJI(this.LJIIIIZZ, callback)) {
            this.LJIIIIZZ.add(callback);
        }
    }

    @Override // X.C0S1H
    public final void LLIIIL(Function1<? super Surface, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1114600f0B c1114600f0B = (C1114600f0B) this.LJIILL.getValue();
        c1114600f0B.getClass();
        if (c1114600f0B.LIZIZ.isEmpty()) {
            c1114600f0B.LIZ.setSurfaceCreatedDoneLister(c1114600f0B.LIZJ);
        }
        if (!c1114600f0B.LIZIZ.contains(listener)) {
            c1114600f0B.LIZIZ.add(listener);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0f0W] */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0eYP] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0eYQ] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0eYN] */
    public ASVEEditor(VEEditor editor) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.LIZ = new InterfaceC715270Rus() { // from class: X.0f0W
        };
        this.LIZIZ = new Rect();
        this.LIZLLL = new ArrayList();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 120));
        this.LJFF = -1;
        this.LJI = new CopyOnWriteArrayList<>();
        this.LJII = new InterfaceC730870Sew() { // from class: X.0eYN
            @Override // X.InterfaceC730870Sew
            public final void LJIILLIIL() {
                Iterator<InterfaceC730870Sew> it = this.LIZ.LJI.iterator();
                while (it.hasNext()) {
                    it.next().LJIILLIIL();
                }
            }
        };
        this.LJIIIIZZ = new CopyOnWriteArrayList<>();
        this.LJIIIZ = new VECommonCallback() { // from class: X.0eYP
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                Iterator<VECommonCallback> it = this.LIZ.LJIIIIZZ.iterator();
                while (it.hasNext()) {
                    it.next().onCallback(i, i2, f, str);
                }
            }
        };
        this.LJIIJ = new CopyOnWriteArrayList<>();
        this.LJIIJJI = new VECommonCallback() { // from class: X.0eYQ
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                Iterator<VECommonCallback> it = this.LIZ.LJIIJ.iterator();
                while (it.hasNext()) {
                    it.next().onCallback(i, i2, f, str);
                }
            }
        };
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, BuildConfig.VERSION_CODE));
        this.LJIILJJIL = editor;
    }

    @Override // X.C0S1H
    public final void LLILIL(int i, int i2) {
        LLJJIII().setMaxWidthHeight(i, i2);
    }

    @Override // X.C0S1H
    public final void LLILLL(int i, int i2) {
        LLJJIII().setWidthHeight(i, i2);
    }

    @Override // X.C0S1H
    public final int LIZIZ(int i, int i2) {
        return LLJJIII().setInfoStickerLayer(i, i2);
    }

    @Override // X.C0S1H
    public final int LJ(int i, float f) {
        return LLJJIII().setInfoStickerRotation(i, f);
    }

    @Override // X.C0S1H
    public final int LJJIIJ(int i, float f) {
        return LLJJIII().setInfoStickerScale(i, f);
    }

    @Override // X.C0S1H
    public final int LJJIIZI(int i, int i2) {
        return LLJJIII().moveClip(0, i, i2);
    }

    @Override // X.C0S1H
    public final int LJJJJ(int i, ROTATE_DEGREE rotate) {
        Intrinsics.checkNotNullParameter(rotate, "rotate");
        return LLJJIII().setAIRotation(i, rotate);
    }

    @Override // X.C0S1H
    public final VESize LJJJJLL(int i, int i2) {
        VESize initSize = LLJJIII().getInitSize(i, i2);
        Intrinsics.checkNotNullExpressionValue(initSize, "getInitSize(...)");
        return initSize;
    }

    @Override // X.C0S1H
    public final int LJJJZ(int i, int i2) {
        return LLJJIII().setInOut(i, i2);
    }

    @Override // X.C0S1H
    public final int LJJLIIIIJ(int i, int i2) {
        return LLJJIII().setSrtColor(i, i2);
    }

    @Override // X.C0S1H
    public final int LJJLIIIJILLIZJL(int i, String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return LLJJIII().setInfoStickerTemplateParams(i, json);
    }

    @Override // X.C0S1H
    public final boolean LJJLIIJ(String str, VEVideoEncodeSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        return LLJJIII().compile(str, null, settings);
    }

    @Override // X.C0S1H
    public final int LJJLIL(int i, InterfaceC1114780f0T interfaceC1114780f0T) {
        return LLJJIII().beginGenVideoFrames(i, 1, true, interfaceC1114780f0T);
    }

    @Override // X.C0S1H
    public final int LJJZZIII(int i, ROTATE_DEGREE degree) {
        Intrinsics.checkNotNullParameter(degree, "degree");
        return LLJJIII().setFileRotate(0, i, degree);
    }

    @Override // X.C0S1H
    public final int LJLZ(int i, ByteBuffer byteBuffer) {
        return LLJJIII().restoreInfoStickerPinWithData(i, byteBuffer);
    }

    @Override // X.C0S1H
    public final int LJZ(VERecordData vERecordData, boolean z) {
        return LLJJIII().init(vERecordData, false, z);
    }

    @Override // X.C0S1H
    public final int LLF(int i, String fontPath) {
        Intrinsics.checkNotNullParameter(fontPath, "fontPath");
        return LLJJIII().setSrtFont(i, fontPath);
    }

    @Override // X.C0S1H
    public final int LLIIZ(String file, int i) {
        Intrinsics.checkNotNullParameter(file, "file");
        return LLJJIII().addAudioTrack(file, 0, i, true);
    }

    @Override // X.C0S1H
    public final int LLJIJIL(int i, String srt) {
        Intrinsics.checkNotNullParameter(srt, "srt");
        return LLJJIII().setSrtInfo(i, 0, srt);
    }

    @Override // X.C0S1H
    public final int[] checkComposerNodeExclusion(String str, String str2) {
        return LLJJIII().checkComposerNodeExclusion(str, null, str2);
    }

    @Override // X.C0S1H
    public final int updateTrackFilterParam(int i, VEBaseFilterParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return LLJJIII().updateTrackFilterParam(i, param);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ASVEEditor(String workSpace, VEUserConfig config) {
        this(new VEEditor(workSpace, config), new C715340Ruz(workSpace, null));
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.C0S1H
    public final int LJIJ(String path, String params) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(params, "params");
        return LLJJIII().addInfoStickerTemplate(path, params);
    }

    @Override // X.C0S1H
    public final int LJJJIL(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return LLJJIII().addMetadata(key, value);
    }

    @Override // X.C0S1H
    public final int LJJJJZ(int i, VEEditor.SEEK_MODE flags) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        QmiHandler.removeMessages2(LLJJIJI(), 100);
        LLJJIJI().sendEmptyMessage(100);
        this.LJFF = i;
        return LLJJIII().seek(i, flags);
    }

    @Override // X.C0S1H
    public final int LLD(String path, String[] strArr) {
        Intrinsics.checkNotNullParameter(path, "path");
        int iAddInfoSticker = LLJJIII().addInfoSticker(path, strArr);
        for (int i = 0; i < strArr.length; i++) {
        }
        return iAddInfoSticker;
    }

    @Override // X.C0S1H
    public final int LLII(String json, String initInfo) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(initInfo, "initInfo");
        return LLJJIII().addTextStickerWithInitInfo(json, initInfo);
    }

    public final boolean LLJJI(CopyOnWriteArrayList<?> copyOnWriteArrayList, Object obj) {
        Iterator<?> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (it.next() == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C0S1H
    public final int LJZI(boolean[] enables, C1114550f06 paramData) {
        Intrinsics.checkNotNullParameter(enables, "enables");
        Intrinsics.checkNotNullParameter(paramData, "paramData");
        return LLJJIII().changeResWithEffect(enables, paramData.LIZ, paramData.LIZIZ, paramData.LIZJ, paramData.LIZLLL, paramData.LJ, paramData.LJFF, paramData.LJI, paramData.LJII, paramData.LJIIIIZZ, paramData.LJIIIZ, paramData.LJIIJ);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0eYP] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0eYQ] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0f0W] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0eYN] */
    public ASVEEditor(VEEditor editor, C715340Ruz veEditorLifeCycle) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(veEditorLifeCycle, "veEditorLifeCycle");
        this.LIZ = new InterfaceC715270Rus() { // from class: X.0f0W
        };
        this.LIZIZ = new Rect();
        this.LIZLLL = new ArrayList();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 120));
        this.LJFF = -1;
        this.LJI = new CopyOnWriteArrayList<>();
        this.LJII = new InterfaceC730870Sew() { // from class: X.0eYN
            @Override // X.InterfaceC730870Sew
            public final void LJIILLIIL() {
                Iterator<InterfaceC730870Sew> it = this.LIZ.LJI.iterator();
                while (it.hasNext()) {
                    it.next().LJIILLIIL();
                }
            }
        };
        this.LJIIIIZZ = new CopyOnWriteArrayList<>();
        this.LJIIIZ = new VECommonCallback() { // from class: X.0eYP
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                Iterator<VECommonCallback> it = this.LIZ.LJIIIIZZ.iterator();
                while (it.hasNext()) {
                    it.next().onCallback(i, i2, f, str);
                }
            }
        };
        this.LJIIJ = new CopyOnWriteArrayList<>();
        this.LJIIJJI = new VECommonCallback() { // from class: X.0eYQ
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                Iterator<VECommonCallback> it = this.LIZ.LJIIJ.iterator();
                while (it.hasNext()) {
                    it.next().onCallback(i, i2, f, str);
                }
            }
        };
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, BuildConfig.VERSION_CODE));
        this.LJIILJJIL = editor;
        this.LJIILIIL = veEditorLifeCycle;
        veEditorLifeCycle.LIZ = editor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ASVEEditor(String workSpace, SurfaceView surfaceView) {
        this(new VEEditor(workSpace, surfaceView), new C715340Ruz(workSpace, surfaceView));
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
    }

    @Override // X.C0S1H
    public final LoudnessDetectResult[] LJJIJLIJ(String[] strArr, int[] iArr, int[] iArr2) {
        return VEEditor.detectAudioLoudness(strArr, iArr, iArr2);
    }

    @Override // X.C0S1H
    public final int LJIL(int i, float f, float f2) {
        return LLJJIII().setInfoStickerPosition(i, f, f2);
    }

    @Override // X.C0S1H
    public final int LJJIJ(int i, int i2, int i3) {
        return LLJJIII().setInfoStickerTime(i, i2, i3);
    }

    @Override // X.C0S1H
    public final int LJJIJIIJIL(int i, String str, String str2) {
        return LLJJIII().enableFilterEffectWithTag(i, str, 0, 0, str2);
    }

    @Override // X.C0S1H
    public final int LJJJ(VETimelineParams sceneTime, int i, int i2) {
        Intrinsics.checkNotNullParameter(sceneTime, "sceneTime");
        return LLJJIII().updateSceneTime(sceneTime, i, i2);
    }

    @Override // X.C0S1H
    public final int LJJJJIZL(int i, int i2, C1AQA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJFF = i;
        return LLJJIII().seekWithResult(i, i2, listener);
    }

    @Override // X.C0S1H
    public final int LJJZ(float f, float f2, VEGestureType gestureType) {
        Intrinsics.checkNotNullParameter(gestureType, "gestureType");
        return LLJJIII().processTouchDownEvent(f, f2, gestureType);
    }

    @Override // X.C0S1H
    public final boolean LLIILII(int i, int i2, float f) {
        return LLJJIII().setVolume(i, i2, f);
    }

    @Override // X.C0S1H
    public final int LLIZLLLIL(int i, VEEditor.SEEK_MODE flags, InterfaceC730860Sev interfaceC730860Sev) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        this.LJFF = i;
        return LLJJIII().seek(i, flags, interfaceC730860Sev);
    }

    @Override // X.C0S1H
    public final int LLJ(float f, float f2, VEGestureType gestureType) {
        Intrinsics.checkNotNullParameter(gestureType, "gestureType");
        return LLJJIII().processTouchUpEvent(f, f2, gestureType);
    }

    @Override // X.C0S1H
    public final int updateTrackFilterTime(int i, int i2, int i3) {
        return LLJJIII().updateTrackFilterTime(i, i2, i3);
    }

    @Override // X.C0S1H
    public final int LJJIJIL(String audioFilePath, int i, VEAlgorithmPath veAlgorithmPath) {
        Intrinsics.checkNotNullParameter(audioFilePath, "audioFilePath");
        Intrinsics.checkNotNullParameter(veAlgorithmPath, "veAlgorithmPath");
        return LLJJIII().setMusicAndResult(audioFilePath, 0, i, veAlgorithmPath);
    }

    @Override // X.C0S1H
    public final int LJLIIL(int i, ArrayList clipSourceParams, ArrayList clipTimelineParams) {
        Intrinsics.checkNotNullParameter(clipSourceParams, "clipSourceParams");
        Intrinsics.checkNotNullParameter(clipTimelineParams, "clipTimelineParams");
        return LLJJIII().insertClips(0, i, clipSourceParams, clipTimelineParams);
    }

    @Override // X.C0S1H
    public final int LJLLI(int i, int[] clipIndexes, VEClipTimelineParam[] clipTimelineParams) {
        Intrinsics.checkNotNullParameter(clipIndexes, "clipIndexes");
        Intrinsics.checkNotNullParameter(clipTimelineParams, "clipTimelineParams");
        return LLJJIII().updateClipsTimelineParam(i, clipIndexes, clipTimelineParams);
    }

    @Override // X.C0S1H
    public final int LLIIJI(String path, float f, float f2) {
        Intrinsics.checkNotNullParameter(path, "path");
        return LLJJIII().addImageStickerWithRatio(path, 0.0f, 0.0f, f, f2);
    }

    @Override // X.C0S1H
    public final int LLILZ(VEBaseFilterParam param, int i, int i2) {
        Intrinsics.checkNotNullParameter(param, "param");
        return LLJJIII().addTrackFilter(0, 0, param, i, i2);
    }

    @Override // X.C0S1H
    public final void LJJLIIIJL(int i, int i2, int i3, int i4) {
        LLJJIII().setImageResizeInfo(i, i2, i3, i4);
    }

    @Override // X.C0S1H
    public final boolean LJLLILLLL(String str, String str2, VEVideoEncodeSettings settings, VEListener.VEEditorCompileListener vEEditorCompileListener) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        return LLJJIII().compile(str, str2, settings, vEEditorCompileListener);
    }

    @Override // X.C0S1H
    public final void LJLLJ(int i, int i2, int i3, int i4) throws JSONException {
        this.LIZIZ.set(i, i2, i3, i4);
        LLJJIII().setDisplayPos(i, i2, i3, i4);
    }

    @Override // X.C0S1H
    public final int LJLLL(float f, float f2, float f3, float f4) {
        return LLJJIII().processPanEvent(f, f2, f3, f4, 1.0f);
    }

    @Override // X.C0S1H
    public final int LJJLI(int i, boolean z, String inPath, int i2) {
        Intrinsics.checkNotNullParameter(inPath, "inPath");
        return LLJJIII().setStickerAnimation(i, z, inPath, i2, "", 0);
    }

    @Override // X.C0S1H
    public final int LJJLIIIJLLLLLLLZ(String file, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(file, "file");
        return LLJJIII().addAudioTrack(file, 0, i, i2, i3, false);
    }

    @Override // X.C0S1H
    public final void LJJIIZ(float f, float f2, float f3, int i, int i2) throws JSONException {
        LLJJIII().setDisplayState(f, f2, f3, i, i2);
    }

    @Override // X.C0S1H
    public final int LLJILJILJ(int i, int i2, int i3, int i4, boolean z) {
        return LLJJIII().setSrtAudioInfo(i, -1, i2, i3, i4, z);
    }

    @Override // X.C0S1H
    public final int addImageSticker(String path, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(path, "path");
        return LLJJIII().addImageSticker(path, f, f2, f3, f4);
    }

    @Override // X.C0S1H
    public final int LJLJJL(int[] timeStamps, int i, int i2, VEEditor.GET_FRAMES_FLAGS flags, final InterfaceC730850Seu listener) {
        Intrinsics.checkNotNullParameter(timeStamps, "timeStamps");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = true;
        return LLJJIII().getImages(timeStamps, i, i2, flags, new InterfaceC730850Seu() { // from class: X.0f0F
            @Override // X.InterfaceC730850Seu
            public final int LIZ(byte[] bArr, int i3, int i4, int i5, float f) {
                if (bArr == null) {
                    ASVEEditor aSVEEditor = this.LIZ;
                    if (aSVEEditor.LIZJ) {
                        aSVEEditor.LJIILL();
                    }
                }
                return listener.LIZ(bArr, i3, i4, i5, f);
            }
        });
    }

    @Override // X.C0S1H
    public final int[] LLILLJJLI(int[] seqIns, int[] seqOuts, String[] effectPaths, int[] stickerIds, int[] reqIds, String[] effectTags) {
        Intrinsics.checkNotNullParameter(seqIns, "seqIns");
        Intrinsics.checkNotNullParameter(seqOuts, "seqOuts");
        Intrinsics.checkNotNullParameter(effectPaths, "effectPaths");
        Intrinsics.checkNotNullParameter(stickerIds, "stickerIds");
        Intrinsics.checkNotNullParameter(reqIds, "reqIds");
        Intrinsics.checkNotNullParameter(effectTags, "effectTags");
        int[] iArrAddFilterEffectsWithTag = LLJJIII().addFilterEffectsWithTag(seqIns, seqOuts, effectPaths, stickerIds, reqIds, effectTags);
        Intrinsics.checkNotNullExpressionValue(iArrAddFilterEffectsWithTag, "addFilterEffectsWithTag(...)");
        return iArrAddFilterEffectsWithTag;
    }
}
