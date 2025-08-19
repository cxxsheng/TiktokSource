package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import X.C711440Roh;
import X.C725320SQl;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioDeleteOperation extends BaseOperation {
    public final AudioParams LIZLLL;
    public NLEPlayerState LJ;

    public AudioDeleteOperation(AudioParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        nleSession.LJIIJ().prepare();
        if (this.LJ == NLEPlayerState.STARTED) {
            nleSession.LJIIJ().play();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        NLEPlayerState nLEPlayerStateState = nleSession.LJIIJ().state();
        this.LJ = nLEPlayerStateState;
        if (nLEPlayerStateState == NLEPlayerState.STARTED) {
            nleSession.LJIIJ().pause();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        String str = this.LIZLLL.LJ;
        Intrinsics.checkNotNull(str);
        Pair<NLETrack, NLETrackSlot> pairLIZIZ = C711440Roh.LIZIZ(nleModel, str);
        if (pairLIZIZ != null) {
            pairLIZIZ.getFirst().LJL(pairLIZIZ.getSecond());
            if (pairLIZIZ.getFirst().LJJLIIIJLLLLLLLZ().isEmpty()) {
                nleModel.LJJLIIIJLLLLLLLZ(pairLIZIZ.getFirst());
                ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                int i = 0;
                while (it.hasNext()) {
                    NLETrack next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    next.LJJIIJ(i);
                    i = i2;
                }
            }
        }
    }
}
