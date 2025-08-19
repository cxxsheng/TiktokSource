package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter;

import X.C712020Rpd;
import X.C712980RrB;
import X.C713020RrF;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentHDRFilter;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public final class HDREnhanceOperation extends BaseOperation {
    public final C713020RrF LIZLLL;

    public HDREnhanceOperation(C713020RrF hdrParams) {
        Intrinsics.checkNotNullParameter(hdrParams, "hdrParams");
        this.LIZLLL = hdrParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, com.bytedance.ies.nle.editor_jni.NLETrackSlot] */
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        boolean z;
        String name;
        String name2;
        NLETrackSlot next;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        NLETrack nLETrackLJJJJI = nleModel.LJJJJI("FilterTrackType", "HDR");
        boolean z2 = true;
        if (nLETrackLJJJJI != null) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJJJI.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
            loop0: while (true) {
                z = false;
                while (it.hasNext()) {
                    next = it.next();
                    NLESegmentHDRFilter nLESegmentHDRFilterLJIILIIL = NLESegmentHDRFilter.LJIILIIL(next.LJJLIIIJILLIZJL());
                    if (nLESegmentHDRFilterLJIILIIL != null) {
                        if (Intrinsics.areEqual(nLESegmentHDRFilterLJIILIIL.LIZLLL(), NLEEditorJniJNI.NLEFilterName_getVIDEO_LENS_HDR())) {
                            objectRef.element = next;
                            z = true;
                        } else if (Intrinsics.areEqual(nLESegmentHDRFilterLJIILIIL.LIZLLL(), NLEEditorJniJNI.NLEFilterName_getLENS_HDR())) {
                            break;
                        }
                    }
                }
                objectRef.element = next;
            }
        } else {
            nLETrackLJJJJI = null;
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.find track ");
        if (nLETrackLJJJJI != null) {
            name = nLETrackLJJJJI.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(" theSlot ");
        NLENode nLENode = (NLENode) objectRef.element;
        if (nLENode != null) {
            name2 = nLENode.getName();
        } else {
            name2 = null;
        }
        sb.append(name2);
        sb.append(" isSingle ");
        sb.append(z);
        LJFF(StringBuilderCache.release(sb));
        if (objectRef.element != 0) {
            if (z != (this.LIZLLL instanceof C712980RrB)) {
                z2 = false;
            } else {
                LJFF(" 1.isTypeMatch yes");
            }
        }
        if (!this.LIZLLL.LIZ || !z2) {
            if (nLETrackLJJJJI != null) {
                objectRef.element = null;
                nleModel.LJJLIIIJLLLLLLLZ(nLETrackLJJJJI);
                LJFF(" 2.close remove track");
            } else {
                LJFF(" 2.close do nothing");
            }
        }
        C713020RrF c713020RrF = this.LIZLLL;
        if (c713020RrF.LIZ) {
            if (TextUtils.isEmpty(c713020RrF.LIZIZ)) {
                LJI(" 2.hdrParams.lens isEmpty");
                return;
            }
            if (nLETrackLJJJJI == null) {
                nLETrackLJJJJI = new NLETrack();
                C712020Rpd.LJIJ(nLETrackLJJJJI, "HDR");
                nleModel.LJJJI(nLETrackLJJJJI);
                LJFF(" 2.open add track");
            } else {
                LJFF(" 2.open track good");
            }
            T t2 = objectRef.element;
            if (t2 != 0) {
                if (this.LIZLLL instanceof C712980RrB) {
                    Intrinsics.checkNotNull(t2);
                    LJIIIIZZ((NLETrackSlot) t2, (C712980RrB) this.LIZLLL);
                    return;
                }
                Intrinsics.checkNotNull(t2);
                C713020RrF c713020RrF2 = this.LIZLLL;
                NLESegmentHDRFilter nLESegmentHDRFilterLJIILIIL2 = NLESegmentHDRFilter.LJIILIIL(((NLETrackSlot) t2).LJJLIIIJILLIZJL());
                if (nLESegmentHDRFilterLJIILIIL2 == null) {
                    return;
                }
                nLESegmentHDRFilterLJIILIIL2.LIZJ().LJIILJJIL(c713020RrF2.LIZIZ);
                return;
            }
            if (this.LIZLLL instanceof C712980RrB) {
                ALambdaS490S0200000_17 aLambdaS490S0200000_17 = new ALambdaS490S0200000_17(objectRef, (Ref.ObjectRef<NLETrackSlot>) this, (HDREnhanceOperation) 164);
                NLETrackSlot nLETrackSlot = new NLETrackSlot();
                NLESegmentHDRFilter nLESegmentHDRFilter = new NLESegmentHDRFilter();
                NLEResourceNode nLEResourceNode = new NLEResourceNode();
                nLEResourceNode.LJIJ(NLEResType.FILTER);
                nLESegmentHDRFilter.LJIIIZ(nLEResourceNode);
                nLESegmentHDRFilter.LJIIJJI(1.0f);
                nLESegmentHDRFilter.LJIIJ(NLEEditorJniJNI.NLEFilterName_getVIDEO_LENS_HDR());
                nLETrackSlot.LJLIIL(nLESegmentHDRFilter);
                nLETrackLJJJJI.LJJJJ(nLETrackSlot);
                aLambdaS490S0200000_17.invoke(nLETrackSlot);
                return;
            }
            ALambdaS490S0200000_17 aLambdaS490S0200000_172 = new ALambdaS490S0200000_17(objectRef, (Ref.ObjectRef<NLETrackSlot>) this, (HDREnhanceOperation) 165);
            NLETrackSlot nLETrackSlot2 = new NLETrackSlot();
            NLESegmentHDRFilter nLESegmentHDRFilter2 = new NLESegmentHDRFilter();
            NLEResourceNode nLEResourceNode2 = new NLEResourceNode();
            nLEResourceNode2.LJIJ(NLEResType.FILTER);
            nLESegmentHDRFilter2.LJIIIZ(nLEResourceNode2);
            nLESegmentHDRFilter2.LJIIJJI(1.0f);
            nLESegmentHDRFilter2.LJIIJ(NLEEditorJniJNI.NLEFilterName_getLENS_HDR());
            nLETrackSlot2.LJLIIL(nLESegmentHDRFilter2);
            nLETrackLJJJJI.LJJJJ(nLETrackSlot2);
            aLambdaS490S0200000_172.invoke(nLETrackSlot2);
        }
    }

    public static void LJIIIIZZ(NLETrackSlot nLETrackSlot, C712980RrB c712980RrB) {
        NLESegmentHDRFilter nLESegmentHDRFilterLJIILIIL = NLESegmentHDRFilter.LJIILIIL(nLETrackSlot.LJJLIIIJILLIZJL());
        if (nLESegmentHDRFilterLJIILIIL != null) {
            nLESegmentHDRFilterLJIILIIL.LIZJ().LJIILJJIL(c712980RrB.LIZIZ);
            nLESegmentHDRFilterLJIILIIL.LJJI(c712980RrB.LIZJ);
            nLESegmentHDRFilterLJIILIIL.LJJ(c712980RrB.LIZLLL);
            nLESegmentHDRFilterLJIILIIL.LJIL(!c712980RrB.LJ);
            Integer num = c712980RrB.LJFF;
            if (num != null) {
                nLESegmentHDRFilterLJIILIIL.LJIJJLI(num.intValue());
            }
            Integer num2 = c712980RrB.LJI;
            if (num2 != null) {
                nLESegmentHDRFilterLJIILIIL.LJJIFFI(num2.intValue());
            }
        }
    }
}
