package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import X.C712020Rpd;
import X.C725320SQl;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS336S0300000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public final class MusicBgmOperation extends BaseOperation {
    public final MusicParams LIZLLL;
    public NLEPlayerState LJ;

    public MusicBgmOperation(MusicParams musicParams) {
        this.LIZLLL = musicParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(musicParams);
        LJFF(StringBuilderCache.release(sb));
    }

    public static NLETrackType LJIIJJI(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        NLETrackType nLETrackTypeLJJLJ = nLETrack.LJJLJ();
        NLETrackType nLETrackTypeLJJJZ = nLETrack.LJJJZ();
        NLETrackType nLETrackType = NLETrackType.NONE;
        if (nLETrackTypeLJJLJ != nLETrackType) {
            Intrinsics.checkNotNull(nLETrackTypeLJJLJ);
            return nLETrackTypeLJJLJ;
        }
        if (nLETrackTypeLJJJZ != nLETrackType) {
            Intrinsics.checkNotNull(nLETrackTypeLJJJZ);
            return nLETrackTypeLJJJZ;
        }
        return nLETrackType;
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

    public static List LJIIJ(NLEModel nLEModel) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            if (nLETrack.getEnable()) {
                Intrinsics.checkNotNull(nLETrack);
                if (LJIIJJI(nLETrack) == NLETrackType.AUDIO && !Intrinsics.areEqual(C712020Rpd.LIZIZ(nLETrack), "ORIGIN") && !Intrinsics.areEqual(C712020Rpd.LIZIZ(nLETrack), "TEXT_SPEAK") && !Intrinsics.areEqual(C712020Rpd.LIZIZ(nLETrack), "REVERSE_AUDIO")) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, com.bytedance.ies.nle.editor_jni.NLETrack] */
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        String name;
        NLETrack next;
        String name2;
        String name3;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        String name4;
        String strLJ;
        String name5;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            name = null;
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (Intrinsics.areEqual(C712020Rpd.LIZIZ(nLETrack), "BGM")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (nLETrack2 != 0) {
            objectRef.element = nLETrack2;
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                ?? next2 = it2.next();
                if (NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) next2).LJJLIIIJILLIZJL()) != null) {
                    if (next2 != 0) {
                        objectRef2.element = next2;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder(" 1.find track ");
        NLENode nLENode = (NLENode) objectRef.element;
        if (nLENode != null) {
            name2 = nLENode.getName();
        } else {
            name2 = null;
        }
        sb.append(name2);
        sb.append(" slot ");
        NLENode nLENode2 = (NLENode) objectRef2.element;
        if (nLENode2 != null) {
            name3 = nLENode2.getName();
        } else {
            name3 = null;
        }
        sb.append(name3);
        LJFF(sb.toString());
        if (this.LIZLLL == null) {
            if (objectRef.element != 0) {
                StringBuilder sb2 = new StringBuilder(" 2.delete track ");
                NLENode nLENode3 = (NLENode) objectRef.element;
                if (nLENode3 != null) {
                    name = nLENode3.getName();
                }
                sb2.append(name);
                sb2.append(' ');
                LJFF(sb2.toString());
                T t2 = objectRef.element;
                Intrinsics.checkNotNull(t2);
                LJIIIZ(nleModel, (NLETrack) t2, new ALambdaS542S0200000_17(objectRef, (Ref.ObjectRef<NLETrack>) objectRef2, (Ref.ObjectRef<NLETrackSlot>) 61));
                return;
            }
            LJFF(" 2.delete but noting");
            return;
        }
        if (objectRef.element == 0) {
            LJFF(" 2.add track start ");
            LJIIIIZZ(nleModel, this.LIZLLL, new ALambdaS336S0300000_17(objectRef, (Ref.ObjectRef<NLETrack>) objectRef2, (Ref.ObjectRef<NLETrackSlot>) this, (MusicBgmOperation) 2));
            return;
        }
        NLETrackSlot nLETrackSlot = (NLETrackSlot) objectRef2.element;
        if (nLETrackSlot != null) {
            nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL();
        } else {
            nLESegmentLJJLIIIJILLIZJL = null;
        }
        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL);
        if (nLESegmentAudioDynamicCast != null) {
            NLEResourceAV aVFile = nLESegmentAudioDynamicCast.getAVFile();
            if (aVFile != null) {
                strLJ = aVFile.LJ();
            } else {
                strLJ = null;
            }
            if (Intrinsics.areEqual(strLJ, this.LIZLLL.LIZJ)) {
                StringBuilder sb3 = new StringBuilder(" 2.update ");
                NLENode nLENode4 = (NLENode) objectRef.element;
                if (nLENode4 != null) {
                    name5 = nLENode4.getName();
                } else {
                    name5 = null;
                }
                sb3.append(name5);
                sb3.append(" slot ");
                NLENode nLENode5 = (NLENode) objectRef2.element;
                if (nLENode5 != null) {
                    name = nLENode5.getName();
                }
                sb3.append(name);
                sb3.append("  tips: only update ");
                sb3.append(MusicBgmUpdateOperation.class.getName());
                sb3.append(" get better performance");
                LJFF(sb3.toString());
                MusicBgmUpdateOperation musicBgmUpdateOperation = new MusicBgmUpdateOperation(this.LIZLLL);
                T t3 = objectRef2.element;
                Intrinsics.checkNotNull(t3);
                musicBgmUpdateOperation.LJIIIIZZ((NLETrackSlot) t3);
                return;
            }
        }
        StringBuilder sb4 = new StringBuilder(" 2.delete and re-add ");
        NLENode nLENode6 = (NLENode) objectRef.element;
        if (nLENode6 != null) {
            name4 = nLENode6.getName();
        } else {
            name4 = null;
        }
        sb4.append(name4);
        sb4.append(" slot ");
        NLENode nLENode7 = (NLENode) objectRef2.element;
        if (nLENode7 != null) {
            name = nLENode7.getName();
        }
        sb4.append(name);
        sb4.append(' ');
        LJFF(sb4.toString());
        T t4 = objectRef.element;
        Intrinsics.checkNotNull(t4);
        LJIIIZ(nleModel, (NLETrack) t4, new ALambdaS542S0200000_17(objectRef, (Ref.ObjectRef<NLETrack>) objectRef2, (Ref.ObjectRef<NLETrackSlot>) 62));
        LJIIIIZZ(nleModel, this.LIZLLL, new ALambdaS336S0300000_17(objectRef, (Ref.ObjectRef<NLETrack>) objectRef2, (Ref.ObjectRef<NLETrackSlot>) this, (MusicBgmOperation) 3));
    }

    public static void LJIIIIZZ(NLEModel nLEModel, MusicParams musicParams, Function2 function2) {
        int iIntValue;
        NLETrack nLETrack = new NLETrack();
        C712020Rpd.LJIIZILJ(nLETrack, musicParams.LIZ.name());
        List listLJIIJ = LJIIJ(nLEModel);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIJ, 10));
        Iterator it = ((ArrayList) listLJIIJ).iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((NLETimeSpaceNode) it.next()).LIZJ()));
        }
        if (arrayList.isEmpty()) {
            iIntValue = 0;
        } else {
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                Integer numValueOf = Integer.valueOf(((Number) it2.next()).intValue());
                while (it2.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((Number) it2.next()).intValue());
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
                iIntValue = numValueOf.intValue() + 1;
            } else {
                throw new NoSuchElementException();
            }
        }
        nLETrack.LJJIIJ(iIntValue);
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentAudio nLESegmentAudio = new NLESegmentAudio();
        String str = musicParams.LIZJ;
        if (str != null) {
            NLEResourceAV nLEResourceAV = new NLEResourceAV();
            nLEResourceAV.LJIILJJIL(str);
            nLEResourceAV.LJIIJJI((musicParams.LJI - musicParams.LJFF) * 1000);
            nLESegmentAudio.setAVFile(nLEResourceAV);
        }
        nLETrackSlot.LJLIIL(nLESegmentAudio);
        new MusicBgmUpdateOperation(musicParams).LJIIIIZZ(nLETrackSlot);
        nLETrack.LJJJJ(nLETrackSlot);
        nLEModel.LJJJI(nLETrack);
        function2.invoke(nLETrack, nLETrackSlot);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r3 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        r4 = r8.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        if (r4.hasNext() == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
    
        r3 = r4.next();
        r2 = (com.bytedance.ies.nle.editor_jni.NLETrack) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
    
        if (r2.LIZJ() != (r8.size() - 1)) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if (r2.LJJLIIIJLLLLLLLZ().isEmpty() == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        r6 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.bytedance.ies.nle.editor_jni.NLEModel r10, com.bytedance.ies.nle.editor_jni.NLETrack r11, kotlin.jvm.functions.Function0<kotlin.Unit> r12) {
        /*
            r9 = this;
            r10.LJJLIIIJLLLLLLLZ(r11)
            int r5 = r11.LIZJ()
            java.util.List r8 = LJIIJ(r10)
        Lb:
            java.util.Iterator r4 = r8.iterator()
        Lf:
            boolean r0 = r4.hasNext()
            r6 = 0
            r7 = 1
            if (r0 == 0) goto L66
            java.lang.Object r3 = r4.next()
            r2 = r3
            com.bytedance.ies.nle.editor_jni.NLETrack r2 = (com.bytedance.ies.nle.editor_jni.NLETrack) r2
            int r1 = r2.LIZJ()
            int r0 = r8.size()
            int r0 = r0 - r7
            if (r1 != r0) goto Lf
            java.util.ArrayList r0 = r2.LJJLIIIJLLLLLLLZ()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lf
            if (r3 == 0) goto L66
            java.util.Iterator r4 = r8.iterator()
        L39:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L5c
            java.lang.Object r3 = r4.next()
            r2 = r3
            com.bytedance.ies.nle.editor_jni.NLETrack r2 = (com.bytedance.ies.nle.editor_jni.NLETrack) r2
            int r1 = r2.LIZJ()
            int r0 = r8.size()
            int r0 = r0 - r7
            if (r1 != r0) goto L39
            java.util.ArrayList r0 = r2.LJJLIIIJLLLLLLLZ()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L39
            r6 = r3
        L5c:
            com.bytedance.ies.nle.editor_jni.NLETrack r6 = (com.bytedance.ies.nle.editor_jni.NLETrack) r6
            r10.LJJLIIIJLLLLLLLZ(r6)
            java.util.List r8 = LJIIJ(r10)
            goto Lb
        L66:
            java.util.ArrayList r0 = r10.LJJLIIIJL()
            if (r0 == 0) goto Lce
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r4 = r0.iterator()
        L75:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lb5
            java.lang.Object r3 = r4.next()
            r2 = r3
            com.bytedance.ies.nle.editor_jni.NLETrack r2 = (com.bytedance.ies.nle.editor_jni.NLETrack) r2
            boolean r0 = r2.getEnable()
            if (r0 == 0) goto L75
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.bytedance.ies.nle.editor_jni.NLETrackType r1 = LJIIJJI(r2)
            com.bytedance.ies.nle.editor_jni.NLETrackType r0 = com.bytedance.ies.nle.editor_jni.NLETrackType.AUDIO
            if (r1 != r0) goto L75
            java.lang.String r1 = X.C712020Rpd.LIZIZ(r2)
            java.lang.String r0 = "ORIGIN"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L75
            java.lang.String r1 = X.C712020Rpd.LIZIZ(r2)
            java.lang.String r0 = "TEXT_SPEAK"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L75
            int r0 = r2.LIZJ()
            if (r0 <= r5) goto L75
            r6.add(r3)
            goto L75
        Lb5:
            java.util.Iterator r2 = r6.iterator()
        Lb9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lce
            java.lang.Object r1 = r2.next()
            com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode r1 = (com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode) r1
            int r0 = r1.LIZJ()
            int r0 = r0 - r7
            r1.LJJIIJ(r0)
            goto Lb9
        Lce:
            r12.invoke()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicBgmOperation.LJIIIZ(com.bytedance.ies.nle.editor_jni.NLEModel, com.bytedance.ies.nle.editor_jni.NLETrack, kotlin.jvm.functions.Function0):void");
    }
}
