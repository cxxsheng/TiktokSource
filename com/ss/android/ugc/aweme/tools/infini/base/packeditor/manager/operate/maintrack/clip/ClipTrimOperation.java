package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip;

import X.C766980Tw5;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipTrimOperation extends ClipOperation {
    public final TrackModel LJI;
    public final float LJII;
    public final long LJIIIIZZ;
    public final long LJIIIZ;
    public final long LJIIJ;
    public final long LJIIJJI;
    public final String LJIIL;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation
    public final IClipDecoration LJIIIZ() {
        return new ClipTrimDecoration(this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation
    public final void LJIIIIZZ(NLEModel nleModel) {
        NLETrack next;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        super.LJIIIIZZ(nleModel);
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (C766980Tw5.LIZ(nLETrack, this.LJI)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (nLETrack2 != null) {
            nLETrack2.LJLJJI();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipTrimOperation(NLECanvasClip canvasClip, TrackModel myTrackModel, float f, long j, long j2, long j3, long j4, String str) {
        super(canvasClip, myTrackModel);
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        Intrinsics.checkNotNullParameter(myTrackModel, "myTrackModel");
        this.LJI = myTrackModel;
        this.LJII = f;
        this.LJIIIIZZ = j;
        this.LJIIIZ = j2;
        this.LJIIJ = j3;
        this.LJIIJJI = j4;
        this.LJIIL = str;
    }
}
