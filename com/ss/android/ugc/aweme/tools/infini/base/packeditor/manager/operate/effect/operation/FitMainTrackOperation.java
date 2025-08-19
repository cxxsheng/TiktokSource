package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import X.C1098190eZi;
import X.C712020Rpd;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FitMainTrackOperation extends BaseOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLETrack next;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ToolsLogger.LIZ.LIZ(C1098190eZi.LIZIZ, "FitMainTrackOperation execute ");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            Object objValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            NLETrack next2 = it.next();
            NLETrack nLETrack = next2;
            Intrinsics.checkNotNull(nLETrack);
            if (C712020Rpd.LJIILIIL(nLETrack)) {
                if (next2 != null) {
                    ArrayList<NLETrack> arrayListLJJLIIIJL2 = nleModel.LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
                    Iterator<NLETrack> it2 = arrayListLJJLIIIJL2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            NLETrack nLETrack2 = next;
                            Intrinsics.checkNotNull(nLETrack2);
                            if (C712020Rpd.LJIILJJIL(nLETrack2)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    NLETrack nLETrack3 = next;
                    if (nLETrack3 != null && !nLETrack3.LJJLIIIJLLLLLLLZ().isEmpty()) {
                        ArrayList<NLETrack> arrayListLJJLIIIJL3 = nleModel.LJJLIIIJL();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL3, "getTracks(...)");
                        Iterator<NLETrack> it3 = arrayListLJJLIIIJL3.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            NLETrack next3 = it3.next();
                            if (next3.LJJZ()) {
                                objValueOf = next3;
                                break;
                            }
                        }
                        NLETrack nLETrack4 = (NLETrack) objValueOf;
                        if (nLETrack4 == null) {
                            return;
                        }
                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = nLETrack3.LJJLIIIJLLLLLLLZ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                        Iterator<NLETrackSlot> it4 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                        long duration = 0;
                        long duration2 = 0;
                        while (it4.hasNext()) {
                            duration2 += it4.next().getDuration();
                        }
                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ3 = nLETrack4.LJJLIIIJLLLLLLLZ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ3, "getSlots(...)");
                        Iterator<NLETrackSlot> it5 = arrayListLJJLIIIJLLLLLLLZ3.iterator();
                        while (it5.hasNext()) {
                            duration += it5.next().getDuration();
                        }
                        ToolsLogger toolsLogger = ToolsLogger.LIZ;
                        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("FitMainTrackOperation origin:");
                        sb.append(duration2);
                        sb.append(" main:");
                        sb.append(duration);
                        toolsLogger.LIZ(c1098190eZi, StringBuilderCache.release(sb));
                        if (duration2 > duration) {
                            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ4 = nLETrack3.LJJLIIIJLLLLLLLZ();
                            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ4, "getSlots(...)");
                            Iterator<NLETrackSlot> it6 = arrayListLJJLIIIJLLLLLLLZ4.iterator();
                            while (it6.hasNext()) {
                                NLETrackSlot next4 = it6.next();
                                next4.LJJII((next4.getDuration() * duration) / duration2);
                            }
                            return;
                        }
                        return;
                    }
                    ToolsLogger toolsLogger2 = ToolsLogger.LIZ;
                    C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("FitMainTrackOperation origin slot count:");
                    if (nLETrack3 != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack3.LJJLIIIJLLLLLLLZ()) != null) {
                        objValueOf = Integer.valueOf(arrayListLJJLIIIJLLLLLLLZ.size());
                    }
                    sb2.append(objValueOf);
                    toolsLogger2.LIZ(c1098190eZi2, StringBuilderCache.release(sb2));
                    return;
                }
            }
        }
        ToolsLogger.LIZ.LIZ(C1098190eZi.LIZIZ, "FitMainTrackOperation not GenericTemplate");
    }
}
