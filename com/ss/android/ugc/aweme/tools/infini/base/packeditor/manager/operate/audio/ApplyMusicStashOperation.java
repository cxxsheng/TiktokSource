package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import X.C709930RmG;
import X.C712020Rpd;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ApplyMusicStashOperation extends BaseOperation {
    public final List<AudioParams.Type> LIZLLL;
    public final String LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLEModel nLEModelLJJJJIZL = NLEModel.LJJJJIZL(this.LJ);
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (C709930RmG.LIZ(nLETrack) == NLETrackType.AUDIO) {
                Iterator<T> it2 = this.LIZLLL.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (Intrinsics.areEqual(((AudioParams.Type) next2).name(), C712020Rpd.LIZIZ(nLETrack))) {
                            if (next2 != null) {
                                arrayList.add(next);
                            }
                        }
                    }
                }
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            nleModel.LJJLIIIJLLLLLLLZ((NLETrack) it3.next());
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL2 = nLEModelLJJJJIZL.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLETrack> it4 = arrayListLJJLIIIJL2.iterator();
        while (it4.hasNext()) {
            NLETrack next3 = it4.next();
            NLETrack nLETrack2 = next3;
            Intrinsics.checkNotNull(nLETrack2);
            if (C709930RmG.LIZ(nLETrack2) == NLETrackType.AUDIO) {
                Iterator<T> it5 = this.LIZLLL.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        Object next4 = it5.next();
                        if (Intrinsics.areEqual(((AudioParams.Type) next4).name(), C712020Rpd.LIZIZ(nLETrack2))) {
                            if (next4 != null) {
                                arrayList2.add(next3);
                            }
                        }
                    }
                }
            }
        }
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            nleModel.LJJJI((NLETrack) it6.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApplyMusicStashOperation(List<? extends AudioParams.Type> types, String stashString) {
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(stashString, "stashString");
        this.LIZLLL = types;
        this.LJ = stashString;
    }
}
