package com.ss.android.ugc.asve.editor.nlepro;

import X.AbstractC712450RqK;
import X.C0S09;
import X.C409890FvU;
import X.C712090Rpk;
import X.C712550RqU;
import X.C712660Rqf;
import X.C712680Rqh;
import X.InterfaceC713430Rru;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudioLoudnessBalanceFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudioVolumeFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentFilter;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioAddOperation;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioFilterAddOperation;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioParams;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes10.dex */
public final class NLEMusicManagerImpl implements InterfaceC713430Rru {
    public final NLEEditor LIZ;
    public final INLEMediaSession LIZIZ;
    public final Function1<AbstractC712450RqK, Unit> LIZJ;
    public MusicBgmParams LIZLLL;
    public C712680Rqh LJ;
    public Map<String, AudioParams> LJFF;
    public final HashMap<String, C712550RqU> LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC713430Rru
    public final C712680Rqh LIZIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC713430Rru
    public final MusicBgmParams LJJLI() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC713430Rru
    public final C0S09 LIZ() {
        return (C0S09) this.LJII.getValue();
    }

    @Override // X.InterfaceC713430Rru
    public final List<C712550RqU> LIZLLL() {
        Collection<C712550RqU> collectionValues = this.LJI.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt___CollectionsKt.toList(collectionValues);
    }

    @Override // X.InterfaceC713430Rru
    public final void LJFF(final C712550RqU audioFilter) {
        Intrinsics.checkNotNullParameter(audioFilter, "audioFilter");
        this.LIZJ.invoke(new AbstractC712450RqK(audioFilter) { // from class: X.0Rqe
            public final C712550RqU LIZIZ;

            {
                Intrinsics.checkNotNullParameter(audioFilter, "params");
                this.LIZIZ = audioFilter;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 0.init ");
                sb.append(audioFilter);
                LJFF(StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                NLEFilter nLEFilter;
                long jLongValue;
                float fFloatValue;
                ArrayList<NLEFilter> arrayListLJJLI;
                NLEFilter next;
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                NLETrack nLETrackLJJLIIIJJIZ = nleEditor.LJIIIZ().LJJLIIIJJIZ(this.LIZIZ.LIZIZ);
                String uuid = null;
                if (nLETrackLJJLIIIJJIZ != null && (arrayListLJJLI = nLETrackLJJLIIIJJIZ.LJJLI()) != null) {
                    Iterator<NLEFilter> it = arrayListLJJLI.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(next.getUUID(), this.LIZIZ.LIZJ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    nLEFilter = next;
                } else {
                    nLEFilter = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 1.find theFilter ");
                if (nLEFilter != null) {
                    uuid = nLEFilter.getUUID();
                }
                sb.append(uuid);
                LJFF(StringBuilderCache.release(sb));
                if (nLEFilter == null) {
                    LJFF(" 1.find theFilter null ");
                    return;
                }
                String str = this.LIZIZ.LIZ;
                Intrinsics.checkNotNull(str);
                if (Intrinsics.areEqual(str, NLEEditorJniJNI.NLEFilterName_getAUDIO_LOUDNESS_BALANCE_FILTER())) {
                    NLESegmentAudioLoudnessBalanceFilter nLESegmentAudioLoudnessBalanceFilter = new NLESegmentAudioLoudnessBalanceFilter();
                    nLESegmentAudioLoudnessBalanceFilter.LJIIJ(NLEEditorJniJNI.NLEFilterName_getAUDIO_LOUDNESS_BALANCE_FILTER());
                    Double d = this.LIZIZ.LJII;
                    Intrinsics.checkNotNull(d);
                    nLESegmentAudioLoudnessBalanceFilter.LJIIZILJ(d.doubleValue());
                    Double d2 = this.LIZIZ.LJIIIIZZ;
                    Intrinsics.checkNotNull(d2);
                    nLESegmentAudioLoudnessBalanceFilter.LJIJ(d2.doubleValue());
                    Double d3 = this.LIZIZ.LJIIIZ;
                    Intrinsics.checkNotNull(d3);
                    nLESegmentAudioLoudnessBalanceFilter.LJIJI(d3.doubleValue());
                    nLEFilter.LJJJJI(nLESegmentAudioLoudnessBalanceFilter);
                    return;
                }
                if (Intrinsics.areEqual(str, NLEEditorJniJNI.NLEFilterName_getAUDIO_DSP_FILTER())) {
                    NLESegmentFilter nLESegmentFilter = new NLESegmentFilter();
                    nLESegmentFilter.LJIIJ(NLEEditorJniJNI.NLEFilterName_getAUDIO_DSP_FILTER());
                    NLEResourceNode nLEResourceNode = new NLEResourceNode();
                    nLEResourceNode.LJIJ(NLEResType.FILTER);
                    nLEResourceNode.LJIILJJIL(this.LIZIZ.LJIIJ);
                    nLESegmentFilter.LJIIIZ(nLEResourceNode);
                    nLEFilter.LJJJJI(nLESegmentFilter);
                    return;
                }
                if (Intrinsics.areEqual(str, NLEEditorJniJNI.NLEFilterName_getAUDIO_VOLUME_FILTER())) {
                    NLESegmentAudioVolumeFilter nLESegmentAudioVolumeFilterLJIILIIL = NLESegmentAudioVolumeFilter.LJIILIIL(nLEFilter.LJJJJ());
                    if (nLESegmentAudioVolumeFilterLJIILIIL == null) {
                        nLESegmentAudioVolumeFilterLJIILIIL = new NLESegmentAudioVolumeFilter();
                    }
                    nLESegmentAudioVolumeFilterLJIILIIL.LJIIJ(NLEEditorJniJNI.NLEFilterName_getAUDIO_VOLUME_FILTER());
                    NLEResourceNode nLEResourceNode2 = new NLEResourceNode();
                    nLEResourceNode2.LJIJ(NLEResType.FILTER);
                    nLESegmentAudioVolumeFilterLJIILIIL.LJIIIZ(nLEResourceNode2);
                    Float f = this.LIZIZ.LJI;
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    nLESegmentAudioVolumeFilterLJIILIIL.setVolume(fFloatValue);
                    nLEFilter.LJJJJI(nLESegmentAudioVolumeFilterLJIILIIL);
                    return;
                }
                Long l = this.LIZIZ.LJ;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                nLEFilter.LJJIJLIJ(jLongValue * 1000);
                Long l2 = this.LIZIZ.LJFF;
                long jLongValue2 = -2;
                if (l2 != null && l2.longValue() != -2) {
                    Long l3 = this.LIZIZ.LJFF;
                    Intrinsics.checkNotNull(l3);
                    jLongValue2 = l3.longValue() * 1000;
                }
                nLEFilter.LJJIII(jLongValue2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" 1.update filter  startTime:");
                sb2.append(jLongValue);
                sb2.append(" endTime:");
                sb2.append(jLongValue2);
                sb2.append(' ');
                LJFF(StringBuilderCache.release(sb2));
                if (nLEFilter.LJJJJ() == null) {
                    nLEFilter.LJJJJI(new NLESegmentFilter());
                }
                NLESegmentFilter nLESegmentFilterLJJJJ = nLEFilter.LJJJJ();
                if (nLESegmentFilterLJJJJ.LIZJ() == null) {
                    nLESegmentFilterLJJJJ.LJIIIZ(new NLEResourceNode());
                }
                NLEResourceNode nLEResourceNodeLIZJ = nLESegmentFilterLJJJJ.LIZJ();
                nLEResourceNodeLIZJ.LJIJ(NLEResType.FILTER);
                nLEResourceNodeLIZJ.LJIILJJIL(this.LIZIZ.LIZLLL);
                nLESegmentFilterLJJJJ.LJIIJ(NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER());
            }
        });
    }

    @Override // X.InterfaceC713430Rru
    public final void LJJ(AudioParams audioParams) {
        Intrinsics.checkNotNullParameter(audioParams, "audioParams");
        this.LIZJ.invoke(new C712660Rqf(audioParams));
    }

    @Override // X.InterfaceC713430Rru
    public final C409890FvU LJJIJL(final C409890FvU recordParams) {
        Intrinsics.checkNotNullParameter(recordParams, "recordParams");
        this.LIZJ.invoke(new AbstractC712450RqK(recordParams) { // from class: X.0RmC
            public final C409890FvU LIZIZ;

            {
                Intrinsics.checkNotNullParameter(recordParams, "params");
                this.LIZIZ = recordParams;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 0.init ");
                sb.append(recordParams);
                LJFF(StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
                if (nLEModelLJIIIZ == null) {
                    return;
                }
                ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                ArrayList arrayList = new ArrayList();
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    NLETrack next = it.next();
                    NLETrack nLETrack = next;
                    Intrinsics.checkNotNull(nLETrack);
                    if (Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack), "DUB")) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayListLJJLIIIJLLLLLLLZ);
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    if (NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) next2).LJJLIIIJILLIZJL()) != null) {
                        arrayList3.add(next2);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        NLETrackSlot nLETrackSlot = (NLETrackSlot) it4.next();
                        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                        if (nLESegmentAudioDynamicCast != null) {
                            Intrinsics.checkNotNull(nLETrackSlot);
                            nLESegmentAudioDynamicCast.setVolume(LJII(nLETrackSlot, this.LIZIZ.LIZ));
                        }
                    }
                }
                ArrayList<NLETrack> arrayListLJJLIIIJL2 = nLEModelLJIIIZ.LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
                ArrayList arrayList4 = new ArrayList();
                Iterator<NLETrack> it5 = arrayListLJJLIIIJL2.iterator();
                while (it5.hasNext()) {
                    NLETrack next3 = it5.next();
                    NLETrack nLETrack2 = next3;
                    Intrinsics.checkNotNull(nLETrack2);
                    if (Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack2), "AUDIO_RECORD")) {
                        arrayList4.add(next3);
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it6 = arrayList4.iterator();
                while (it6.hasNext()) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = ((NLETrack) it6.next()).LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList5, arrayListLJJLIIIJLLLLLLLZ2);
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = arrayList5.iterator();
                while (it7.hasNext()) {
                    Object next4 = it7.next();
                    if (NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) next4).LJJLIIIJILLIZJL()) != null) {
                        arrayList6.add(next4);
                    }
                }
                if (!arrayList6.isEmpty()) {
                    Iterator it8 = arrayList6.iterator();
                    while (it8.hasNext()) {
                        NLETrackSlot nLETrackSlot2 = (NLETrackSlot) it8.next();
                        NLESegmentAudio nLESegmentAudioDynamicCast2 = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot2.LJJLIIIJILLIZJL());
                        if (nLESegmentAudioDynamicCast2 != null) {
                            Intrinsics.checkNotNull(nLETrackSlot2);
                            nLESegmentAudioDynamicCast2.setVolume(LJII(nLETrackSlot2, this.LIZIZ.LIZ));
                        }
                    }
                }
            }

            public static float LJII(NLETrackSlot slot, float f) {
                float fFloatValue;
                Intrinsics.checkNotNullParameter(slot, "slot");
                if (slot.hasExtra("multi_record_voice_rate")) {
                    String extra = slot.getExtra("multi_record_voice_rate");
                    Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
                    Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(extra);
                    if (floatOrNull != null) {
                        fFloatValue = floatOrNull.floatValue();
                    } else {
                        fFloatValue = 1.0f;
                    }
                    return f * fFloatValue;
                }
                return f;
            }
        });
        return recordParams;
    }

    @Override // X.InterfaceC713430Rru
    public final AudioParams LJJJJIZL(AudioParams audioParams) {
        Intrinsics.checkNotNullParameter(audioParams, "audioParams");
        LJIL(audioParams, true);
        return audioParams;
    }

    @Override // X.InterfaceC713430Rru
    public final C712550RqU LJJJJLI(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return this.LJI.get(uuid);
    }

    @Override // X.InterfaceC713430Rru
    public final AudioParams get(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return this.LJFF.get(uuid);
    }

    @Override // X.InterfaceC713430Rru
    public final void LJJIJIIJIL(final C712550RqU audioFilter) {
        Intrinsics.checkNotNullParameter(audioFilter, "audioFilter");
        this.LIZJ.invoke(new AbstractC712450RqK(audioFilter) { // from class: X.0RqX
            public final C712550RqU LIZIZ;

            {
                Intrinsics.checkNotNullParameter(audioFilter, "params");
                this.LIZIZ = audioFilter;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 0.init ");
                sb.append(audioFilter);
                LJFF(StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                NLEFilter nLEFilter;
                String uuid;
                ArrayList<NLEFilter> arrayListLJJLI;
                NLEFilter next;
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                NLETrack nLETrackLJJLIIIJJIZ = nleEditor.LJIIIZ().LJJLIIIJJIZ(this.LIZIZ.LIZIZ);
                String uuid2 = null;
                if (nLETrackLJJLIIIJJIZ != null && (arrayListLJJLI = nLETrackLJJLIIIJJIZ.LJJLI()) != null) {
                    Iterator<NLEFilter> it = arrayListLJJLI.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(next.getUUID(), this.LIZIZ.LIZJ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    nLEFilter = next;
                } else {
                    nLEFilter = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("1.find theTrack");
                if (nLETrackLJJLIIIJJIZ != null) {
                    uuid = nLETrackLJJLIIIJJIZ.getUUID();
                } else {
                    uuid = null;
                }
                sb.append(uuid);
                sb.append(" theFilter ");
                if (nLEFilter != null) {
                    uuid2 = nLEFilter.getUUID();
                }
                sb.append(uuid2);
                LJFF(StringBuilderCache.release(sb));
                if (nLEFilter != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" 1.remove theFilter ");
                    sb2.append(nLEFilter.getUUID());
                    LJFF(StringBuilderCache.release(sb2));
                    nLETrackLJJLIIIJJIZ.LJJZZI(nLEFilter);
                }
            }
        });
        String str = audioFilter.LIZJ;
        if (str != null) {
            this.LJI.remove(str);
        }
    }

    @Override // X.InterfaceC713430Rru
    public final void LJJLIIIIJ(final AudioParams audioParams) {
        Intrinsics.checkNotNullParameter(audioParams, "audioParams");
        this.LIZJ.invoke(new AbstractC712450RqK(audioParams) { // from class: X.0RpR
            public final AudioParams LIZIZ;
            public NLEPlayerState LIZJ;

            {
                Intrinsics.checkNotNullParameter(audioParams, "params");
                this.LIZIZ = audioParams;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 0.init ");
                sb.append(audioParams);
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

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                String str = this.LIZIZ.LIZJ;
                Intrinsics.checkNotNull(str);
                Pair<NLETrack, NLETrackSlot> pairLIZIZ = C1146840fqB.LIZIZ(nLEModelLJIIIZ, str);
                if (pairLIZIZ != null) {
                    pairLIZIZ.getFirst().LJL(pairLIZIZ.getSecond());
                    if (pairLIZIZ.getFirst().LJJLIIIJLLLLLLLZ().isEmpty()) {
                        nleEditor.LJIIIZ().LJJLIIIJLLLLLLLZ(pairLIZIZ.getFirst());
                    }
                }
            }
        });
        Map<String, AudioParams> map = this.LJFF;
        String str = audioParams.LIZJ;
        Intrinsics.checkNotNull(str);
        map.remove(str);
    }

    @Override // X.InterfaceC713430Rru
    public final C712680Rqh LJJLIIIJ(C712680Rqh originalParams) {
        Intrinsics.checkNotNullParameter(originalParams, "originalParams");
        this.LIZJ.invoke(new C712090Rpk(originalParams));
        this.LJ = originalParams;
        return originalParams;
    }

    @Override // X.InterfaceC713430Rru
    public final String LJJLIIIJJIZ(AudioParams.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        NLETrack nLETrackLJJJJI = this.LIZ.LJIIIZ().LJJJJI("AudioTrackType", type.name());
        if (nLETrackLJJJJI != null) {
            return nLETrackLJJJJI.getUUID();
        }
        return null;
    }

    @Override // X.InterfaceC713430Rru
    public final AudioParams LIZJ(String audioFilePath) {
        Intrinsics.checkNotNullParameter(audioFilePath, "audioFilePath");
        for (AudioParams audioParams : this.LJFF.values()) {
            if (audioFilePath.equals(audioParams.LIZIZ)) {
                return audioParams;
            }
        }
        return null;
    }

    @Override // X.InterfaceC713430Rru
    public final AudioParams LJIILL(AudioParams.Type type) {
        Object next;
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator<T> it = this.LJFF.values().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((AudioParams) next).LIZ.name(), type.name())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (AudioParams) next;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    @Override // X.InterfaceC713430Rru
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams LJJJJI(com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams r3) {
        /*
            r2 = this;
            com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams r0 = r2.LIZLLL
            if (r0 == 0) goto L32
            if (r3 == 0) goto L32
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.LIZIZ
            java.lang.String r0 = r3.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L32
            com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams r0 = r2.LIZLLL
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.LJIILJJIL
            java.lang.String r0 = r3.LJIILJJIL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L32
            kotlin.jvm.functions.Function1<X.0RqK, kotlin.Unit> r1 = r2.LIZJ
            X.0Rpm r0 = new X.0Rpm
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r0.<init>(r3)
            r1.invoke(r0)
        L2f:
            r2.LIZLLL = r3
            return r3
        L32:
            kotlin.jvm.functions.Function1<X.0RqK, kotlin.Unit> r1 = r2.LIZJ
            com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmOperation r0 = new com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmOperation
            r0.<init>(r3)
            r1.invoke(r0)
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.asve.editor.nlepro.NLEMusicManagerImpl.LJJJJI(com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams):com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams");
    }

    @Override // X.InterfaceC713430Rru
    public final void LJJI(final AudioParams.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZJ.invoke(new AbstractC712450RqK(type) { // from class: X.0RpS
            public final AudioParams.Type LIZIZ;
            public NLEPlayerState LIZJ;

            {
                Intrinsics.checkNotNullParameter(type, "type");
                this.LIZIZ = type;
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

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                NLETrack nLETrackLJJJJI = nleEditor.LJIIIZ().LJJJJI("AudioTrackType", this.LIZIZ.name());
                if (nLETrackLJJJJI != null) {
                    nleEditor.LJIIIZ().LJJLIIIJLLLLLLLZ(nLETrackLJJJJI);
                }
            }
        });
        Map<String, AudioParams> map = this.LJFF;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, AudioParams> entry : map.entrySet()) {
            if (entry.getValue().LIZ != type) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.LJFF = MapsKt__MapsKt.toMutableMap(linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ff  */
    @Override // X.InterfaceC710030RmQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLL(com.bytedance.ies.nle.editor_jni.NLEEditor r14) {
        /*
            Method dump skipped, instructions count: 1250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.asve.editor.nlepro.NLEMusicManagerImpl.LJJJLL(com.bytedance.ies.nle.editor_jni.NLEEditor):void");
    }

    @Override // X.InterfaceC713430Rru
    public final AudioParams LJIL(AudioParams audioParams, boolean z) {
        Intrinsics.checkNotNullParameter(audioParams, "audioParams");
        this.LIZJ.invoke(new AudioAddOperation(audioParams, z));
        Map<String, AudioParams> map = this.LJFF;
        String str = audioParams.LIZJ;
        Intrinsics.checkNotNull(str);
        map.put(str, audioParams);
        return audioParams;
    }

    @Override // X.InterfaceC713430Rru
    public final String LJJJJJL(String trackUuid, C712550RqU audioFilter) {
        Intrinsics.checkNotNullParameter(trackUuid, "trackUuid");
        Intrinsics.checkNotNullParameter(audioFilter, "audioFilter");
        this.LIZJ.invoke(new AudioFilterAddOperation(trackUuid, audioFilter));
        String str = audioFilter.LIZJ;
        if (str != null && str.length() != 0) {
            HashMap<String, C712550RqU> map = this.LJI;
            String str2 = audioFilter.LIZJ;
            Intrinsics.checkNotNull(str2);
            map.put(str2, audioFilter);
            String str3 = audioFilter.LIZJ;
            Intrinsics.checkNotNull(str3);
            return str3;
        }
        return "";
    }

    @Override // X.InterfaceC713430Rru
    public final void LJJIJIL(String toDeleteTrackUuid, String dstTrackUuid) {
        Intrinsics.checkNotNullParameter(toDeleteTrackUuid, "toDeleteTrackUuid");
        Intrinsics.checkNotNullParameter(dstTrackUuid, "dstTrackUuid");
        Collection<C712550RqU> collectionValues = this.LJI.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List list = CollectionsKt___CollectionsKt.toList(collectionValues);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((C712550RqU) obj).LIZIZ, toDeleteTrackUuid)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C712550RqU c712550RqU = (C712550RqU) it.next();
            String str = c712550RqU.LIZJ;
            Intrinsics.checkNotNull(c712550RqU);
            LJJJJJL(dstTrackUuid, c712550RqU);
            TypeIntrinsics.asMutableMap(this.LJI).remove(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NLEMusicManagerImpl(NLEEditor editor, INLEMediaSession nleSession, Function1<? super AbstractC712450RqK, Unit> handleOperation) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        Intrinsics.checkNotNullParameter(handleOperation, "handleOperation");
        this.LIZ = editor;
        this.LIZIZ = nleSession;
        this.LIZJ = handleOperation;
        this.LJFF = new LinkedHashMap();
        this.LJI = new HashMap<>();
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 13));
    }
}
