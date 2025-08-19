package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack;

import X.C766970Tw4;
import X.C766980Tw5;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.MainTrackMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SetTrackModeOperation extends TrackOperation {
    public final MainTrackMode LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIIZZ(TrackModel trackModel) {
        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
        trackModel.updateMode(this.LJ);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIZ(NLEModel nleModel) {
        NLETrack next;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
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
            int iLIZ = C766970Tw4.LIZ(nLETrack2);
            if (iLIZ == this.LJ.getModeValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ignore duplicate update operation, mode=");
                sb.append(this.LJ.getModeValue());
                LJFF(StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update mode from ");
            sb2.append(iLIZ);
            sb2.append(" to ");
            sb2.append(this.LJ.getModeValue());
            LJFF(StringBuilderCache.release(sb2));
            nLETrack2.setExtra("dy_live_photo_mode", String.valueOf(this.LJ.getModeValue()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetTrackModeOperation(MainTrackMode mode, TrackModel mainTrackModel) {
        super(mainTrackModel);
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        this.LJ = mode;
    }
}
