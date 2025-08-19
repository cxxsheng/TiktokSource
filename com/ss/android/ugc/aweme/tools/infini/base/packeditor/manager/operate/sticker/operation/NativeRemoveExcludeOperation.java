package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C712020Rpd;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NativeRemoveExcludeOperation extends BaseOperation {
    public final HashSet<String> LIZLLL;

    public NativeRemoveExcludeOperation(HashSet<String> excludeUuids) {
        Intrinsics.checkNotNullParameter(excludeUuids, "excludeUuids");
        this.LIZLLL = excludeUuids;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        LJFF(" 1.executeNLE");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (Intrinsics.areEqual(C712020Rpd.LJIIJ(nLETrack), "NATIVE_COMPILE")) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) next2).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            if ((arrayListLJJLIIIJLLLLLLLZ instanceof Collection) && arrayListLJJLIIIJLLLLLLLZ.isEmpty()) {
                z = false;
            } else {
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it3.hasNext()) {
                    if (this.LIZLLL.contains(it3.next().getUUID())) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            LJFF("excluded: " + z);
            if (!z) {
                arrayList2.add(next2);
            }
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            NLETrack nLETrack2 = (NLETrack) it4.next();
            Intrinsics.checkNotNull(nLETrack2);
            AFLambdaS315S0000000_17 aFLambdaS315S0000000_17 = AFLambdaS315S0000000_17.get$arr$(276);
            nleModel.LJJLIIIJLLLLLLLZ(nLETrack2);
            aFLambdaS315S0000000_17.invoke();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" 2.delete track ");
            sb.append(nLETrack2.getName());
            sb.append(' ');
            LJFF(StringBuilderCache.release(sb));
        }
    }
}
