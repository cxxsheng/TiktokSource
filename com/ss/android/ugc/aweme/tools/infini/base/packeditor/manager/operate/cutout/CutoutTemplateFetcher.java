package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.cutout;

import X.C713950Rsk;
import X.C713980Rsn;
import com.bytedance.creationkit.jni.NPNLEExtraKeyDefinition;
import com.bytedance.ies.nle.editor_jni.NLEAIMatting;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegmentAIMatting;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseFetcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes10.dex */
public final class CutoutTemplateFetcher extends BaseFetcher<LinkedList<C713980Rsn>> {
    public final Function1<NLETrack, Boolean> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public CutoutTemplateFetcher(Function1<? super NLETrack, Boolean> fetchFilter) {
        Intrinsics.checkNotNullParameter(fetchFilter, "fetchFilter");
        this.LIZ = fetchFilter;
    }

    public final LinkedList<C713980Rsn> LIZIZ(NLEModel nleModel) {
        NLESegmentAIMatting nLESegmentAIMattingLJJJIL;
        Float floatOrNull;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        LinkedList<C713980Rsn> linkedList = new LinkedList<>();
        ArrayList<NLETrack> arrayListLJJLIIIJ = nleModel.LJJLIIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJ, "getSortedTracks(...)");
        Function1<NLETrack, Boolean> function1 = this.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJ.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (function1.invoke(next).booleanValue()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NLETrack nLETrack = (NLETrack) it2.next();
            if (nLETrack.LJJLJ() == NLETrackType.VIDEO) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it3.hasNext()) {
                    NLETrackSlot next2 = it3.next();
                    ArrayList<NLETrackSlot> arrayListLJJL = next2.LJJL();
                    if (arrayListLJJL == null || arrayListLJJL.isEmpty()) {
                        ArrayList<String> arrayListLJJLI = next2.LJJLI();
                        if (arrayListLJJLI == null || arrayListLJJLI.isEmpty()) {
                            NLEAIMatting nLEAIMattingLJJJJLI = next2.LJJJJLI();
                            if (nLEAIMattingLJJJJLI != null && (nLESegmentAIMattingLJJJIL = nLEAIMattingLJJJJLI.LJJJIL()) != null && nLESegmentAIMattingLJJJIL.LIZLLL() != null) {
                                Intrinsics.checkNotNull(next2);
                                String extra = next2.getExtra(NPNLEExtraKeyDefinition.TEMPLATE_RELATIVE_WIDTH());
                                if (extra != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(extra)) != null) {
                                    float fFloatValue = floatOrNull.floatValue();
                                    String extra2 = next2.getExtra(NPNLEExtraKeyDefinition.TEMPLATE_RELATIVE_HEIGHT());
                                    Intrinsics.checkNotNullExpressionValue(extra2, "getExtra(...)");
                                    Float floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(extra2);
                                    if (floatOrNull2 != null) {
                                        float fFloatValue2 = floatOrNull2.floatValue();
                                        C713980Rsn c713980Rsn = new C713980Rsn();
                                        c713980Rsn.setLayer(next2.LIZJ());
                                        long j = 1000;
                                        c713980Rsn.setStartTime(next2.LJIIJJI() / j);
                                        long jLIZIZ = -2;
                                        if (next2.LIZIZ() != -2) {
                                            jLIZIZ = next2.LIZIZ() / j;
                                        }
                                        c713980Rsn.setEndTime(jLIZIZ);
                                        c713980Rsn.a = C713950Rsk.LIZJ(next2.LJIIL() * 2.0f);
                                        c713980Rsn.b = C713950Rsk.LIZLLL(-(next2.LJIILIIL() * 2.0f));
                                        c713980Rsn.setRotation(next2.LJIIIZ());
                                        c713980Rsn.setScale(next2.LJIIJ());
                                        c713980Rsn.setX(fFloatValue);
                                        c713980Rsn.setY(fFloatValue2);
                                        c713980Rsn.setLayer(next2.LJIILJJIL());
                                        c713980Rsn.setMirrorX(next2.LJFF());
                                        c713980Rsn.setMirrorY(next2.LJI());
                                        c713980Rsn.setUuid(next2.getUUID());
                                        c713980Rsn.setSlot(next2);
                                        linkedList.add(c713980Rsn);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return linkedList;
    }
}
