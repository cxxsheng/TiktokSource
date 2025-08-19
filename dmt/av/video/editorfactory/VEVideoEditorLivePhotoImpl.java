package dmt.av.video.editorfactory;

import X.C0L96;
import X.C0SRG;
import X.C0TWZ;
import X.C694510R5y;
import X.C711440Roh;
import X.C712030Rpe;
import X.C715310Ruw;
import X.InterfaceC714950RuM;
import androidx.core.view.ViewCompat;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.familiar.canvas.PhotoCanvasBackground;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.VEPreviewParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VEVideoEditorLivePhotoImpl extends VEVideoEditorCanvasImpl {
    public LivePhotoDraftModel LJJIJIIJI;
    public final C694510R5y<Unit> LJJIJIIJIL;
    public final int LJJIJIL;
    public final int LJJIJL;
    public final int LJJIJLIJ;
    public final int LJJIL;
    public final Lazy LJJIZ;

    public VEVideoEditorLivePhotoImpl(VideoEditorConfigure videoEditorConfigure) {
        super(videoEditorConfigure);
        this.LJJIJIIJIL = new C694510R5y<>();
        this.LJJIJIL = LivePhotoEditExperiments.getValue();
        this.LJJIJL = AVExternalServiceImpl.LIZ().abTestService().getLivePhotoImageShowDuration();
        this.LJJIJLIJ = 5000;
        this.LJJIL = 30000;
        this.LJJIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1416));
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditorCanvasImpl, dmt.av.video.editorfactory.VEVideoEditor
    public final NLEEditor LJFF(InterfaceC714950RuM params) {
        Intrinsics.checkNotNullParameter(params, "params");
        VEPreviewParams vEPreviewParams = (VEPreviewParams) params;
        LivePhotoDraftModel livePhotoDraftModel = vEPreviewParams.mLivePhotoModel;
        boolean z = vEPreviewParams.mUseStaticAsLivePhotoHolder;
        if (C0TWZ.LIZJ(livePhotoDraftModel)) {
            int mode = livePhotoDraftModel.getMode();
            if (z) {
                livePhotoDraftModel.setMode(3);
            }
            NLEEditor nLEEditorLIZ = C0SRG.LIZ();
            Intrinsics.checkNotNull(livePhotoDraftModel);
            nLEEditorLIZ.LJIIIZ().LJJJI(LJJJJ(livePhotoDraftModel, null));
            livePhotoDraftModel.setMode(mode);
            return nLEEditorLIZ;
        }
        return super.LJFF(params);
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final boolean LJIIJ(VEPreviewMusicParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C0TWZ.LIZJ(this.LJJIJIIJI)) {
            super.LJIIJ(params);
            return false;
        }
        ThreadUtils.LIZ((Runnable) this.LJJIZ.getValue());
        params.c = Math.min(params.c, this.LJJIL);
        super.LJIIJ(params);
        C715310Ruw.LIZIZ(this, "veEditor#changeMusic", LJIJI(), new ALambdaS490S0200000_17(this, params, 479));
        return false;
    }

    public final void LJJJJI(int i, boolean z) {
        LivePhotoDraftModel livePhotoDraftModel = this.LJJIJIIJI;
        if (livePhotoDraftModel == null) {
            return;
        }
        Intrinsics.checkNotNull(livePhotoDraftModel);
        if (livePhotoDraftModel.getMode() == i && !z) {
            return;
        }
        C715310Ruw.LIZIZ(this, "veEditor#changeType", LJIJI(), new ALambdaS121S0101000_17(this, i, 29));
        this.LJJIJIIJIL.LJI(Unit.INSTANCE);
    }

    public final NLETrack LJJJJ(LivePhotoDraftModel livePhotoDraftModel, Integer num) {
        int iIntValue;
        NLETrack nLETrack = new NLETrack();
        C711440Roh.LIZJ(nLETrack);
        nLETrack.LJLIL(true);
        VEUtils.VEVideoFileInfo vEVideoFileInfo = VEUtils.getVEVideoFileInfo(livePhotoDraftModel.getVideoSource());
        Intrinsics.checkNotNull(vEVideoFileInfo);
        int i = vEVideoFileInfo.duration;
        int mode = livePhotoDraftModel.getMode();
        if (mode != 1) {
            if (mode != 2) {
                if (mode == 3) {
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = this.LJJIJLIJ;
                    }
                    NLEStyCanvas nLEStyCanvas = new NLEStyCanvas();
                    C712030Rpe.LJJIIJ(nLEStyCanvas, true);
                    PhotoCanvasBackground.Companion.getClass();
                    VEVideoEditorCanvasImpl.LJJIZ(C0L96.LIZ(ViewCompat.MEASURED_STATE_MASK), nLEStyCanvas);
                    NLETrackSlot nLETrackSlot = new NLETrackSlot();
                    C712030Rpe.LJJIII(nLETrackSlot);
                    NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
                    NLEResourceAV nLEResourceAV = new NLEResourceAV();
                    nLEResourceAV.LJIILJJIL(livePhotoDraftModel.getImageSource());
                    nLESegmentVideo.setTimeClipStart(0L);
                    long j = iIntValue * 1000;
                    nLESegmentVideo.setTimeClipEnd(j);
                    nLEResourceAV.LJIJ(NLEResType.IMAGE);
                    nLESegmentVideo.setAVFile(nLEResourceAV);
                    nLESegmentVideo.setAbsSpeed(1.0f);
                    nLESegmentVideo.setCanvasStyle(nLEStyCanvas);
                    nLETrackSlot.LJLIIL(nLESegmentVideo);
                    nLETrackSlot.LJJIJLIJ(0L);
                    nLETrackSlot.LJJIII(j);
                    nLETrack.LJJJJ(nLETrackSlot);
                }
                return nLETrack;
            }
            if (num == null) {
                LJJJIL(nLETrack, livePhotoDraftModel, i);
                nLETrack.LJJLIIIJL(nLETrack.LJJLIIIJLLLLLLLZ().size() - 1).LJJZZIII(null);
                return nLETrack;
            }
            while (nLETrack.LIZLLL() < num.intValue() * 1000) {
                LJJJIL(nLETrack, livePhotoDraftModel, i);
            }
            if (nLETrack.LJJLIIIJLLLLLLLZ().size() == 0) {
                LJJJIL(nLETrack, livePhotoDraftModel, i);
            }
            nLETrack.LJJLIIIJL(nLETrack.LJJLIIIJLLLLLLLZ().size() - 1).LJJZZIII(null);
            return nLETrack;
        }
        if (num == null) {
            LJJJI(nLETrack, livePhotoDraftModel, i);
            nLETrack.LJJLIIIJL(nLETrack.LJJLIIIJLLLLLLLZ().size() - 1).LJJZZIII(null);
            return nLETrack;
        }
        while (nLETrack.LIZLLL() < num.intValue() * 1000) {
            LJJJI(nLETrack, livePhotoDraftModel, i);
        }
        if (nLETrack.LJJLIIIJLLLLLLLZ().size() == 0) {
            LJJJI(nLETrack, livePhotoDraftModel, i);
        }
        nLETrack.LJJLIIIJL(nLETrack.LJJLIIIJLLLLLLLZ().size() - 1).LJJZZIII(null);
        return nLETrack;
    }

    public final void LJJJIL(NLETrack nLETrack, LivePhotoDraftModel livePhotoDraftModel, int i) {
        int iMin = Math.min(this.LJJIJIL, i / 3);
        NLEStyCanvas nLEStyCanvas = new NLEStyCanvas();
        C712030Rpe.LJJIIJ(nLEStyCanvas, true);
        PhotoCanvasBackground.Companion.getClass();
        VEVideoEditorCanvasImpl.LJJIZ(C0L96.LIZ(ViewCompat.MEASURED_STATE_MASK), nLEStyCanvas);
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        C712030Rpe.LJJIII(nLETrackSlot);
        NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
        NLEResourceAV nLEResourceAV = new NLEResourceAV();
        nLEResourceAV.LJIILJJIL(livePhotoDraftModel.getVideoSource());
        long j = 0;
        nLESegmentVideo.setTimeClipStart(0L);
        long j2 = i * 1000;
        nLESegmentVideo.setTimeClipEnd(j2);
        nLEResourceAV.LJIJ(NLEResType.VIDEO);
        nLESegmentVideo.setAVFile(nLEResourceAV);
        nLESegmentVideo.setAbsSpeed(1.0f);
        nLESegmentVideo.setCanvasStyle(nLEStyCanvas);
        nLETrackSlot.LJLIIL(nLESegmentVideo);
        long jLIZLLL = nLETrack.LIZLLL();
        if (jLIZLLL != -1) {
            j = jLIZLLL;
        }
        nLETrackSlot.LJJIJLIJ(j);
        nLETrackSlot.LJJIII(nLETrackSlot.LJIIJJI() + j2);
        NLESegmentTransition nLESegmentTransition = new NLESegmentTransition();
        nLESegmentTransition.LJI(iMin * 1000);
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIILJJIL(livePhotoDraftModel.getEffectPath());
        nLESegmentTransition.LJ(nLEResourceNode);
        nLESegmentTransition.LJFF(true);
        nLETrackSlot.LJJZZIII(nLESegmentTransition);
        nLETrack.LJJJJ(nLETrackSlot);
    }

    public final void LJJJI(NLETrack nLETrack, LivePhotoDraftModel livePhotoDraftModel, int i) {
        int iMin = Math.min(this.LJJIJIL, i / 3);
        NLEStyCanvas nLEStyCanvas = new NLEStyCanvas();
        C712030Rpe.LJJIIJ(nLEStyCanvas, true);
        PhotoCanvasBackground.Companion.getClass();
        VEVideoEditorCanvasImpl.LJJIZ(C0L96.LIZ(ViewCompat.MEASURED_STATE_MASK), nLEStyCanvas);
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        C712030Rpe.LJJIII(nLETrackSlot);
        NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
        NLEResourceAV nLEResourceAV = new NLEResourceAV();
        nLEResourceAV.LJIILJJIL(livePhotoDraftModel.getVideoSource());
        nLESegmentVideo.setTimeClipStart(0L);
        long j = i * 1000;
        nLESegmentVideo.setTimeClipEnd(j);
        nLEResourceAV.LJIJ(NLEResType.VIDEO);
        nLESegmentVideo.setAVFile(nLEResourceAV);
        nLESegmentVideo.setAbsSpeed(1.0f);
        nLESegmentVideo.setCanvasStyle(nLEStyCanvas);
        nLETrackSlot.LJLIIL(nLESegmentVideo);
        long jLIZLLL = nLETrack.LIZLLL();
        if (jLIZLLL == -1) {
            jLIZLLL = 0;
        }
        nLETrackSlot.LJJIJLIJ(jLIZLLL);
        nLETrackSlot.LJJIII(nLETrackSlot.LJIIJJI() + j);
        NLESegmentTransition nLESegmentTransition = new NLESegmentTransition();
        long j2 = iMin * 1000;
        nLESegmentTransition.LJI(j2);
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIILJJIL(livePhotoDraftModel.getEffectPath());
        nLESegmentTransition.LJ(nLEResourceNode);
        nLESegmentTransition.LJFF(true);
        nLETrackSlot.LJJZZIII(nLESegmentTransition);
        nLETrack.LJJJJ(nLETrackSlot);
        NLETrackSlot nLETrackSlot2 = new NLETrackSlot();
        C712030Rpe.LJJIII(nLETrackSlot2);
        NLESegmentVideo nLESegmentVideo2 = new NLESegmentVideo();
        NLEResourceAV nLEResourceAV2 = new NLEResourceAV();
        nLEResourceAV2.LJIILJJIL(livePhotoDraftModel.getImageSource());
        nLESegmentVideo2.setTimeClipStart(0L);
        nLESegmentVideo2.setTimeClipEnd(this.LJJIJL * 1000);
        nLEResourceAV2.LJIJ(NLEResType.IMAGE);
        nLESegmentVideo2.setAVFile(nLEResourceAV2);
        nLESegmentVideo2.setAbsSpeed(1.0f);
        nLESegmentVideo2.setCanvasStyle(nLEStyCanvas);
        nLETrackSlot2.LJLIIL(nLESegmentVideo2);
        nLETrackSlot2.LJJIJLIJ(nLETrack.LIZLLL());
        nLETrackSlot2.LJJIII(nLETrackSlot2.LJIIJJI() + (this.LJJIJL * 1000));
        NLESegmentTransition nLESegmentTransition2 = new NLESegmentTransition();
        nLESegmentTransition2.LJI(j2);
        NLEResourceNode nLEResourceNode2 = new NLEResourceNode();
        nLEResourceNode2.LJIILJJIL(livePhotoDraftModel.getEffectPath());
        nLESegmentTransition2.LJ(nLEResourceNode2);
        nLESegmentTransition2.LJFF(true);
        nLETrackSlot2.LJJZZIII(nLESegmentTransition2);
        nLETrack.LJJJJ(nLETrackSlot2);
    }
}
