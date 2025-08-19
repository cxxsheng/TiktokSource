package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import X.C712020Rpd;
import X.C725320SQl;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioDeleteAllOperation extends BaseOperation {
    public final AudioParams.Type LIZLLL;
    public final boolean LJ;
    public NLEPlayerState LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        if (!this.LJ) {
            nleSession.LJIIJ().prepare();
        }
        if (this.LJFF == NLEPlayerState.STARTED) {
            nleSession.LJIIJ().play();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        NLEPlayerState nLEPlayerStateState = nleSession.LJIIJ().state();
        this.LJFF = nLEPlayerStateState;
        if (nLEPlayerStateState == NLEPlayerState.STARTED) {
            nleSession.LJIIJ().pause();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (Intrinsics.areEqual(C712020Rpd.LIZIZ(nLETrack), this.LIZLLL.name())) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            nleModel.LJJLIIIJLLLLLLLZ((NLETrack) it2.next());
        }
    }

    public AudioDeleteAllOperation(AudioParams.Type type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZLLL = type;
        this.LJ = z;
    }
}
