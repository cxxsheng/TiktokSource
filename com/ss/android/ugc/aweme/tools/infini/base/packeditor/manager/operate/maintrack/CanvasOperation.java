package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack;

import X.C766980Tw5;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.INLEDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.canvas.CanvasBackgroundDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.canvas.ICanvasDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class CanvasOperation extends BaseOperation {
    public final NLECanvasClip LIZLLL;
    public final TrackModel LJ;
    public final Lazy LJFF;

    public abstract CanvasBackgroundDecoration LJIIIIZZ();

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLETrack next;
        NLETrackSlot nLETrackSlotLJJJJZ;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLECanvasClip canvasClip = this.LIZLLL;
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        canvasClip.addDecoration((INLEDecoration) this.LJFF.getValue());
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (C766980Tw5.LIZ(nLETrack, this.LJ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (nLETrack2 != null && (nLETrackSlotLJJJJZ = nLETrack2.LJJJJZ(this.LIZLLL.getUuid())) != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlotLJJJJZ.LJJLIIIJILLIZJL())) != null) {
            NLEStyCanvas nLEStyCanvas = new NLEStyCanvas();
            nLEStyCanvas.setExtra("IS_SCENE_CANVAS_DMT", "true");
            ((ICanvasDecoration) this.LJFF.getValue()).applyToCanvas(nLEStyCanvas);
            nLESegmentVideoDynamicCast.setCanvasStyle(nLEStyCanvas);
        }
    }

    public CanvasOperation(NLECanvasClip clip, TrackModel myTrackModel) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        Intrinsics.checkNotNullParameter(myTrackModel, "myTrackModel");
        this.LIZLLL = clip;
        this.LJ = myTrackModel;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 422));
    }
}
