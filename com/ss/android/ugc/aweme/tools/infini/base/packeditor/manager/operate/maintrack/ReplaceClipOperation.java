package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack;

import X.C712020Rpd;
import X.C761400Tn5;
import X.C761410Tn6;
import X.C762070ToA;
import X.C766890Tvw;
import X.C766980Tw5;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.INLEDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.factory.RefactorImageQualityEventAB;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ReplaceClipOperation extends TrackOperation {
    public final CanvasClip LJ;
    public final int LJFF;
    public final RenderBuz LJI;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIIZZ(TrackModel trackModel) {
        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
        trackModel.getTrack().removeClip(trackModel.getTrack().mo982getClipList().get(this.LJFF).getUuid());
        trackModel.getTrack().addClip(this.LJFF, this.LJ);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIZ(NLEModel nleModel) {
        Boolean bool;
        NLETrack next;
        NLETrackSlot nLETrackSlot;
        NLEResourceAV aVFile;
        String strLJ;
        IClipDecoration iClipDecoration;
        boolean zBooleanValue;
        NLEStyCanvas canvasStyle;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            bool = null;
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (C766980Tw5.LIZ(nLETrack, this.LIZLLL)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (nLETrack2 != null) {
            NLETrackSlot nLETrackSlot2 = nLETrack2.LJJLIIJ().get(this.LJFF);
            boolean z = true;
            if (((Boolean) AIGCSceneCanvasDMTFixAB.LIZ.getValue()).booleanValue() && this.LJI == RenderBuz.AIGC) {
                NLESegmentVideo nLESegmentVideoLIZ = C712020Rpd.LIZ(nLETrackSlot2);
                if (nLESegmentVideoLIZ != null && (canvasStyle = nLESegmentVideoLIZ.getCanvasStyle()) != null && canvasStyle.hasExtra("IS_SCENE_CANVAS_DMT")) {
                    try {
                        String extra = canvasStyle.getExtra("IS_SCENE_CANVAS_DMT");
                        if (extra != null) {
                            objCreateFailure = Boolean.valueOf(Boolean.parseBoolean(extra));
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.NLEExtensionsKt", "gisscecan2dmt", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    bool = (Boolean) objCreateFailure;
                }
                nLETrackSlot = new NLETrackSlot();
                CanvasClip canvasClip = this.LJ;
                Intrinsics.checkNotNull(canvasClip, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip");
                NLECanvasClip nLECanvasClip = (NLECanvasClip) canvasClip;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                C766890Tvw.LIZJ(nLETrackSlot, nLECanvasClip, zBooleanValue);
            } else {
                nLETrackSlot = new NLETrackSlot();
                CanvasClip canvasClip2 = this.LJ;
                Intrinsics.checkNotNull(canvasClip2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip");
                C766890Tvw.LIZIZ(nLETrackSlot, (NLECanvasClip) canvasClip2);
            }
            nLETrack2.LJJJJJ(nLETrackSlot, this.LJFF);
            nLETrack2.LJL(nLETrackSlot2);
            Iterator<Map.Entry<String, INLEDecoration>> it2 = this.LJ.getDecorationMap().entrySet().iterator();
            while (it2.hasNext()) {
                INLEDecoration value = it2.next().getValue();
                if ((value instanceof IClipDecoration) && (iClipDecoration = (IClipDecoration) value) != null) {
                    iClipDecoration.applyToClip(nLETrackSlot);
                }
            }
            nLETrack2.LJLJJI();
            NLESegmentVideo nLESegmentVideoLIZ2 = C712020Rpd.LIZ(nLETrackSlot2);
            if (nLESegmentVideoLIZ2 != null && (aVFile = nLESegmentVideoLIZ2.getAVFile()) != null && (strLJ = aVFile.LJ()) != null && !RefactorImageQualityEventAB.LIZ()) {
                C762070ToA c762070ToA = C761400Tn5.LIZLLL;
                String originalPath = this.LJ.getOriginalPath();
                String resourcePath = this.LJ.getResourcePath();
                int resourceWidth = this.LJ.getResourceWidth();
                int resourceHeight = this.LJ.getResourceHeight();
                if (this.LJ.getResourceType() != 1) {
                    z = false;
                }
                c762070ToA.LIZ(new C761410Tn6(strLJ, originalPath, new RenderChangeFrom(this.LJI, RenderOp.REPLACE_TRACK), resourcePath, resourceWidth, resourceHeight, z));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplaceClipOperation(TrackModel trackModel, CanvasClip canvasClip, int i, RenderBuz buz) {
        super(trackModel);
        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        Intrinsics.checkNotNullParameter(buz, "buz");
        this.LJ = canvasClip;
        this.LJFF = i;
        this.LJI = buz;
    }
}
