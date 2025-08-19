package com.ss.ugc.android.editor.preview.material.gesture;

import X.InterfaceC728950Sbq;
import X.InterfaceC730200Sdr;
import X.InterfaceC730330Se4;
import Y.AComparatorS70S0000000_17;
import android.view.MotionEvent;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nle.editor_jni.NLEVideoFrameModel;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import com.ss.ugc.android.editor.preview.gesture.CommonGestureLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class GestureDispatcher {
    public final CommonGestureLayout LIZ;
    public final PreviewPanelViewModel LIZIZ;
    public final ArrayList<InterfaceC730200Sdr> LIZJ;
    public InterfaceC730330Se4 LIZLLL;
    public InterfaceC730200Sdr LJ;
    public final Lazy LJFF;

    public final List<InterfaceC730200Sdr> LIZJ() {
        InterfaceC730200Sdr interfaceC730200Sdr = this.LJ;
        if (interfaceC730200Sdr != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(interfaceC730200Sdr);
        }
        return this.LIZJ;
    }

    public final InterfaceC728950Sbq LIZLLL() {
        return (InterfaceC728950Sbq) this.LJFF.getValue();
    }

    public GestureDispatcher(CommonGestureLayout gestureLayout, PreviewPanelViewModel viewModel) {
        Intrinsics.checkNotNullParameter(gestureLayout, "gestureLayout");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = gestureLayout;
        this.LIZIZ = viewModel;
        this.LIZJ = new ArrayList<>();
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1389));
        gestureLayout.setOnGestureListener(LIZLLL());
    }

    public final InterfaceC730200Sdr LIZ(MotionEvent motionEvent, boolean z) {
        long jLongValue;
        NLEVideoFrameModel nLEVideoFrameModelLJJJJLL;
        NLEModel value = this.LIZIZ.a.getValue();
        if (value == null) {
            return null;
        }
        Long value2 = this.LIZIZ.b.getValue();
        if (value2 != null) {
            jLongValue = value2.longValue();
        } else {
            jLongValue = 0;
        }
        NLEModel value3 = this.LIZIZ.a.getValue();
        if (value3 != null) {
            Float fValueOf = Float.valueOf(value3.LJJJJLI());
            if (fValueOf.floatValue() != 0.0f) {
                fValueOf.floatValue();
                ArrayList<NLETrack> arrayListLJJLIIIJL = value.LJJLIIIJL();
                NLEModel value4 = this.LIZIZ.a.getValue();
                if (value4 != null && (nLEVideoFrameModelLJJJJLL = value4.LJJJJLL()) != null && nLEVideoFrameModelLJJJJLL.getEnable()) {
                    arrayListLJJLIIIJL = value.LJJJJLL().LJJJJ();
                }
                HashMap map = new HashMap();
                Intrinsics.checkNotNull(arrayListLJJLIIIJL);
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    NLETrack next = it.next();
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    ArrayList arrayList = new ArrayList();
                    Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it2.hasNext()) {
                        NLETrackSlot next2 = it2.next();
                        NLETrackSlot nLETrackSlot = next2;
                        long jLIZIZ = Long.MAX_VALUE;
                        if (nLETrackSlot.LIZIZ() != Long.MAX_VALUE) {
                            jLIZIZ = nLETrackSlot.LIZIZ() + 1;
                        }
                        if (nLETrackSlot.LJIIJJI() <= jLongValue && jLongValue < jLIZIZ) {
                            arrayList.add(next2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        map.put(next, arrayList);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (((NLETrack) entry.getKey()).LJJLJ() == NLETrackType.STICKER) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                for (NLETrack nLETrack : CollectionsKt___CollectionsKt.sortedWith(linkedHashMap.keySet(), new AComparatorS70S0000000_17(40))) {
                    List list = (List) map.get(nLETrack);
                    if (list != null) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            InterfaceC730200Sdr interfaceC730200SdrLIZIZ = LIZIZ(nLETrack, (NLETrackSlot) it3.next(), motionEvent, z);
                            if (interfaceC730200SdrLIZIZ != null) {
                                return interfaceC730200SdrLIZIZ;
                            }
                        }
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : map.entrySet()) {
                    if (((NLETrack) entry2.getKey()).LJJLJ() != NLETrackType.STICKER) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                for (NLETrack nLETrack2 : CollectionsKt___CollectionsKt.sortedWith(linkedHashMap2.keySet(), new AComparatorS70S0000000_17(41))) {
                    List list2 = (List) map.get(nLETrack2);
                    if (list2 != null) {
                        Iterator it4 = list2.iterator();
                        while (it4.hasNext()) {
                            InterfaceC730200Sdr interfaceC730200SdrLIZIZ2 = LIZIZ(nLETrack2, (NLETrackSlot) it4.next(), motionEvent, z);
                            if (interfaceC730200SdrLIZIZ2 != null) {
                                return interfaceC730200SdrLIZIZ2;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x009e A[EDGE_INSN: B:52:0x009e->B:31:0x009e BREAK  A[LOOP:1: B:9:0x0028->B:54:0x0028], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0028 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC730200Sdr LIZIZ(com.bytedance.ies.nle.editor_jni.NLETrack r11, com.bytedance.ies.nle.editor_jni.NLETrackSlot r12, android.view.MotionEvent r13, boolean r14) {
        /*
            r10 = this;
            java.util.List r0 = r10.LIZJ()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        Ld:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L24
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0Sdr r0 = (X.InterfaceC730200Sdr) r0
            boolean r0 = r0.LJIIIIZZ(r11, r12)
            if (r0 == 0) goto Ld
            r3.add(r1)
            goto Ld
        L24:
            java.util.Iterator r9 = r3.iterator()
        L28:
            boolean r0 = r9.hasNext()
            r2 = 0
            if (r0 == 0) goto Lb5
            java.lang.Object r1 = r9.next()
            X.0Sdr r1 = (X.InterfaceC730200Sdr) r1
            com.ss.ugc.android.editor.preview.PreviewPanelViewModel r3 = r10.LIZIZ
            com.ss.ugc.android.editor.preview.gesture.CommonGestureLayout r0 = r10.LIZ
            X.0Sds r3 = r3.dl1(r1, r0, r12)
            if (r3 == 0) goto L28
            float r8 = r13.getX()
            float r6 = r13.getY()
            r7 = 1
            r5 = 0
            if (r12 == 0) goto L28
            float r0 = r3.LIZJ
            float r8 = r8 - r0
            float r0 = r3.LIZLLL
            float r6 = r6 - r0
            android.graphics.Matrix r4 = new android.graphics.Matrix
            r4.<init>()
            int r0 = r3.LJ
            float r0 = (float) r0
            float r0 = -r0
            r4.setRotate(r0)
            r0 = 2
            float[] r0 = new float[r0]
            r0[r5] = r8
            r0[r7] = r6
            r4.mapPoints(r0)
            r6 = r0[r5]
            r5 = r0[r7]
            float r4 = r3.LIZ
            r0 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r0
            float r3 = r3.LIZIZ
            float r3 = r3 / r0
            float r0 = -r4
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 > 0) goto L28
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 > 0) goto L28
            float r0 = -r3
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 > 0) goto L28
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 > 0) goto L28
            if (r14 == 0) goto L9f
            X.0Se4 r0 = r10.LIZLLL
            if (r0 == 0) goto L90
            r0.LIZIZ(r1, r11, r12, r13)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
        L90:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L9e
            boolean r0 = r1.LJIIJJI(r11, r12, r13)
        L9c:
            if (r0 == 0) goto L28
        L9e:
            return r1
        L9f:
            X.0Se4 r0 = r10.LIZLLL
            if (r0 == 0) goto La8
            r0.LJIIJ(r1, r11, r12, r13)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
        La8:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L9e
            boolean r0 = r1.LJIJI(r11, r12, r13)
            goto L9c
        Lb5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.preview.material.gesture.GestureDispatcher.LIZIZ(com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETrackSlot, android.view.MotionEvent, boolean):X.0Sdr");
    }
}
