package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import X.C712020Rpd;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AdvMusicResourceUpdateOperation extends BaseOperation {
    public final NLEModel LIZLLL;
    public final List<Pair<String, String>> LJ;
    public final List<AudioParams.Type> LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Object next;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLEModel nLEModel = this.LIZLLL;
        if (nLEModel != null) {
            nleModel = nLEModel;
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next2 = it.next();
            NLETrack nLETrack = next2;
            Intrinsics.checkNotNull(nLETrack);
            if (C712020Rpd.LJIILLIIL(nLETrack) == NLETrackType.AUDIO) {
                Iterator<T> it2 = this.LJFF.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next3 = it2.next();
                        if (Intrinsics.areEqual(((AudioParams.Type) next3).name(), C712020Rpd.LIZIZ(nLETrack))) {
                            if (next3 != null) {
                                arrayList.add(next2);
                            }
                        }
                    }
                }
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it3.next()).LJJLIIIJLLLLLLLZ();
            if (arrayListLJJLIIIJLLLLLLLZ != null) {
                Iterator<NLETrackSlot> it4 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it4.hasNext()) {
                    NLETrackSlot next4 = it4.next();
                    Iterator<T> it5 = this.LJ.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            next = it5.next();
                            if (Intrinsics.areEqual(((Pair) next).getFirst(), next4.getExtra("slot_extra_music_id"))) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Pair pair = (Pair) next;
                    if (pair != null) {
                        next4.LJJLIIIJILLIZJL().getResource().LJIILJJIL((String) pair.getSecond());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdvMusicResourceUpdateOperation(NLEModel nLEModel, List<Pair<String, String>> list, List<? extends AudioParams.Type> types) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(types, "types");
        this.LIZLLL = nLEModel;
        this.LJ = list;
        this.LJFF = types;
    }
}
