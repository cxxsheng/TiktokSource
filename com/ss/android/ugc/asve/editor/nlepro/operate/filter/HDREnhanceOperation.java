package com.ss.android.ugc.asve.editor.nlepro.operate.filter;

import X.AbstractC712450RqK;
import X.C712030Rpe;
import X.C712970RrA;
import X.C712990RrC;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentHDRFilter;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public final class HDREnhanceOperation extends AbstractC712450RqK {
    public final C712990RrC LIZIZ;

    public HDREnhanceOperation(C712990RrC hdrParams) {
        Intrinsics.checkNotNullParameter(hdrParams, "hdrParams");
        this.LIZIZ = hdrParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, com.bytedance.ies.nle.editor_jni.NLETrackSlot] */
    @Override // X.AbstractC712450RqK
    public final void LIZJ(NLEEditor nleEditor) {
        boolean z;
        String name;
        String name2;
        NLETrackSlot next;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        NLETrack nLETrackLJJJJI = nleEditor.LJIIIZ().LJJJJI("FilterTrackType", "HDR");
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
            if (z != (this.LIZIZ instanceof C712970RrA)) {
                z2 = false;
            } else {
                LJFF(" 1.isTypeMatch yes");
            }
        }
        if (!this.LIZIZ.LIZ || !z2) {
            if (nLETrackLJJJJI != null) {
                objectRef.element = null;
                NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
                if (nLEModelLJIIIZ != null) {
                    nLEModelLJIIIZ.LJJLIIIJLLLLLLLZ(nLETrackLJJJJI);
                }
                LJFF(" 2.close remove track");
            } else {
                LJFF(" 2.close do nothing");
            }
        }
        C712990RrC c712990RrC = this.LIZIZ;
        if (c712990RrC.LIZ) {
            if (TextUtils.isEmpty(c712990RrC.LIZIZ)) {
                LJI(" 2.hdrParams.lens isEmpty");
                return;
            }
            if (nLETrackLJJJJI == null) {
                nLETrackLJJJJI = new NLETrack();
                C712030Rpe.LJJII(nLETrackLJJJJI, "HDR");
                NLEModel nLEModelLJIIIZ2 = nleEditor.LJIIIZ();
                if (nLEModelLJIIIZ2 != null) {
                    nLEModelLJIIIZ2.LJJJI(nLETrackLJJJJI);
                }
                LJFF(" 2.open add track");
            } else {
                LJFF(" 2.open track good");
            }
            T t2 = objectRef.element;
            if (t2 != 0) {
                if (this.LIZIZ instanceof C712970RrA) {
                    Intrinsics.checkNotNull(t2);
                    LJII((NLETrackSlot) t2, (C712970RrA) this.LIZIZ);
                    return;
                }
                Intrinsics.checkNotNull(t2);
                C712990RrC c712990RrC2 = this.LIZIZ;
                NLESegmentHDRFilter nLESegmentHDRFilterLJIILIIL2 = NLESegmentHDRFilter.LJIILIIL(((NLETrackSlot) t2).LJJLIIIJILLIZJL());
                if (nLESegmentHDRFilterLJIILIIL2 == null) {
                    return;
                }
                nLESegmentHDRFilterLJIILIIL2.LIZJ().LJIILJJIL(c712990RrC2.LIZIZ);
                return;
            }
            if (this.LIZIZ instanceof C712970RrA) {
                ALambdaS490S0200000_17 aLambdaS490S0200000_17 = new ALambdaS490S0200000_17(objectRef, (Ref.ObjectRef<NLETrackSlot>) this, (HDREnhanceOperation) 3);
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
            ALambdaS490S0200000_17 aLambdaS490S0200000_172 = new ALambdaS490S0200000_17(objectRef, (Ref.ObjectRef<NLETrackSlot>) this, (HDREnhanceOperation) 4);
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

    public static void LJII(NLETrackSlot nLETrackSlot, C712970RrA c712970RrA) {
        NLESegmentHDRFilter nLESegmentHDRFilterLJIILIIL = NLESegmentHDRFilter.LJIILIIL(nLETrackSlot.LJJLIIIJILLIZJL());
        if (nLESegmentHDRFilterLJIILIIL != null) {
            nLESegmentHDRFilterLJIILIIL.LIZJ().LJIILJJIL(c712970RrA.LIZIZ);
            nLESegmentHDRFilterLJIILIIL.LJJI(c712970RrA.LIZJ);
            nLESegmentHDRFilterLJIILIIL.LJJ(c712970RrA.LIZLLL);
            nLESegmentHDRFilterLJIILIIL.LJIL(!c712970RrA.LJ);
            Integer num = c712970RrA.LJFF;
            if (num != null) {
                nLESegmentHDRFilterLJIILIIL.LJIJJLI(num.intValue());
            }
            Integer num2 = c712970RrA.LJI;
            if (num2 != null) {
                nLESegmentHDRFilterLJIILIIL.LJJIFFI(num2.intValue());
            }
        }
    }
}
