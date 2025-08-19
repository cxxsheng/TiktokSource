package com.ss.android.ugc.asve.editor.nlepro.operate.audio;

import X.AbstractC712450RqK;
import X.C710490RnA;
import X.C712030Rpe;
import X.C712110Rpm;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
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
public final class MusicBgmOperation extends AbstractC712450RqK {
    public final MusicBgmParams LIZIZ;
    public NLEPlayerState LIZJ;

    public MusicBgmOperation(MusicBgmParams musicBgmParams) {
        this.LIZIZ = musicBgmParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(musicBgmParams);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC712450RqK
    public final void LIZ(INLEMediaSession nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        nleSession.LJIIIIZZ().prepare();
        if (this.LIZJ == NLEPlayerState.STARTED) {
            nleSession.LJIIIIZZ().play();
        }
    }

    @Override // X.AbstractC712450RqK
    public final void LIZIZ(INLEMediaSession nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        NLEPlayerState nLEPlayerStateState = nleSession.LJIIIIZZ().state();
        this.LIZJ = nLEPlayerStateState;
        if (nLEPlayerStateState == NLEPlayerState.STARTED) {
            nleSession.LJIIIIZZ().pause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.bytedance.ies.nle.editor_jni.NLETrack] */
    /* JADX WARN: Type inference failed for: r1v14, types: [T, java.lang.Object] */
    @Override // X.AbstractC712450RqK
    public final void LIZJ(NLEEditor nleEditor) {
        String name;
        String name2;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        String name3;
        String strLJ;
        String name4;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ?? LJJJJI = nleEditor.LJIIIZ().LJJJJI("AudioTrackType", "BGM");
        String name5 = null;
        if (LJJJJI != 0) {
            objectRef.element = LJJJJI;
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = LJJJJI.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ?? next = it.next();
                if (NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) next).LJJLIIIJILLIZJL()) != null) {
                    if (next != 0) {
                        objectRef2.element = next;
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.find track ");
        NLENode nLENode = (NLENode) objectRef.element;
        if (nLENode != null) {
            name = nLENode.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(" slot ");
        NLENode nLENode2 = (NLENode) objectRef2.element;
        if (nLENode2 != null) {
            name2 = nLENode2.getName();
        } else {
            name2 = null;
        }
        sb.append(name2);
        LJFF(StringBuilderCache.release(sb));
        if (this.LIZIZ == null) {
            if (objectRef.element != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" 2.delete track ");
                NLENode nLENode3 = (NLENode) objectRef.element;
                if (nLENode3 != null) {
                    name5 = nLENode3.getName();
                }
                sb2.append(name5);
                sb2.append(' ');
                LJFF(StringBuilderCache.release(sb2));
                T t2 = objectRef.element;
                Intrinsics.checkNotNull(t2);
                LJIIIIZZ(nleEditor, (NLETrack) t2, new ALambdaS542S0200000_17(objectRef, (Ref.ObjectRef<NLETrack>) objectRef2, (Ref.ObjectRef<NLETrackSlot>) 0));
                return;
            }
            LJFF(" 2.delete but noting");
            return;
        }
        if (objectRef.element == 0) {
            LJFF(" 2.add track start ");
            LJII(nleEditor, this.LIZIZ, new ALambdaS336S0300000_17(objectRef, (Ref.ObjectRef<NLETrack>) objectRef2, (Ref.ObjectRef<NLETrackSlot>) this, (MusicBgmOperation) 0));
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
            if (Intrinsics.areEqual(strLJ, this.LIZIZ.LIZIZ)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" 2.update ");
                NLENode nLENode4 = (NLENode) objectRef.element;
                if (nLENode4 != null) {
                    name4 = nLENode4.getName();
                } else {
                    name4 = null;
                }
                sb3.append(name4);
                sb3.append(" slot ");
                NLENode nLENode5 = (NLENode) objectRef2.element;
                if (nLENode5 != null) {
                    name5 = nLENode5.getName();
                }
                sb3.append(name5);
                sb3.append("  tips: only update ");
                sb3.append(C712110Rpm.class.getName());
                sb3.append(" get better performance");
                LJFF(StringBuilderCache.release(sb3));
                C712110Rpm c712110Rpm = new C712110Rpm(this.LIZIZ);
                T t3 = objectRef2.element;
                Intrinsics.checkNotNull(t3);
                c712110Rpm.LJII((NLETrackSlot) t3);
                return;
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(" 2.delete and re-add ");
        NLENode nLENode6 = (NLENode) objectRef.element;
        if (nLENode6 != null) {
            name3 = nLENode6.getName();
        } else {
            name3 = null;
        }
        sb4.append(name3);
        sb4.append(" slot ");
        NLENode nLENode7 = (NLENode) objectRef2.element;
        if (nLENode7 != null) {
            name5 = nLENode7.getName();
        }
        sb4.append(name5);
        sb4.append(' ');
        LJFF(StringBuilderCache.release(sb4));
        T t4 = objectRef.element;
        Intrinsics.checkNotNull(t4);
        LJIIIIZZ(nleEditor, (NLETrack) t4, new ALambdaS542S0200000_17(objectRef, (Ref.ObjectRef<NLETrack>) objectRef2, (Ref.ObjectRef<NLETrackSlot>) 1));
        LJII(nleEditor, this.LIZIZ, new ALambdaS336S0300000_17(objectRef, (Ref.ObjectRef<NLETrack>) objectRef2, (Ref.ObjectRef<NLETrackSlot>) this, (MusicBgmOperation) 1));
    }

    public static void LJII(NLEEditor nLEEditor, MusicBgmParams musicBgmParams, Function2 function2) {
        int iIntValue;
        NLETrack nLETrack = new NLETrack();
        C712030Rpe.LJIL(nLETrack, musicBgmParams.LIZ.name());
        NLEModel nLEModelLJIIIZ = nLEEditor.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        List<NLETrack> listLIZ = C710490RnA.LIZ(nLEModelLJIIIZ);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator it = ((ArrayList) listLIZ).iterator();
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
        String str = musicBgmParams.LIZIZ;
        if (str != null) {
            NLEResourceAV nLEResourceAV = new NLEResourceAV();
            nLEResourceAV.LJIILJJIL(str);
            nLEResourceAV.LJIIJJI((musicBgmParams.LJ - musicBgmParams.LIZLLL) * 1000);
            nLESegmentAudio.setAVFile(nLEResourceAV);
        }
        nLETrackSlot.LJLIIL(nLESegmentAudio);
        new C712110Rpm(musicBgmParams).LJII(nLETrackSlot);
        nLETrack.LJJJJ(nLETrackSlot);
        nLEEditor.LJIIIZ().LJJJI(nLETrack);
        function2.invoke(nLETrack, nLETrackSlot);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (r3 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        r4 = r8.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
    
        if (r4.hasNext() == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        r3 = r4.next();
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        if (r2.LIZJ() != (r8.size() - 1)) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        if (r2.LJJLIIIJLLLLLLLZ().isEmpty() == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        r5 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        r5 = r5;
        r0 = r10.LJIIIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006e, code lost:
    
        if (r0 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        r0.LJJLIIIJLLLLLLLZ(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(com.bytedance.ies.nle.editor_jni.NLEEditor r10, com.bytedance.ies.nle.editor_jni.NLETrack r11, kotlin.jvm.functions.Function0 r12) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmOperation.LJIIIIZZ(com.bytedance.ies.nle.editor_jni.NLEEditor, com.bytedance.ies.nle.editor_jni.NLETrack, kotlin.jvm.functions.Function0):void");
    }
}
