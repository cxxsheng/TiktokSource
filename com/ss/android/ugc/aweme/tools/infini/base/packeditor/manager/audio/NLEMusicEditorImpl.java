package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio;

import X.C712020Rpd;
import X.C712610Rqa;
import X.C712670Rqg;
import X.C725400SQt;
import android.util.Log;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AdvAudioVolumeUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AdvMusicResourceUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.ApplyMusicStashOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioAddOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioDeleteAllOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioDeleteOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioEnableOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioFilterAddOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioFilterDeleteOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioFilterUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MuteWithoutAudioTypeOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.OriginalOperation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class NLEMusicEditorImpl implements INLEMusicEditor {
    public final NLEModel LIZ;
    public Function1<? super BaseOperation, Unit> LIZIZ;
    public MusicParams LIZJ;
    public C712670Rqg LIZLLL;
    public Map<String, AudioParams> LJ;
    public final HashMap<String, C712610Rqa> LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final MusicParams getMusic() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final List<C712610Rqa> LIZLLL() {
        Collection<C712610Rqa> collectionValues = this.LJFF.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt___CollectionsKt.toList(collectionValues);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final void LJJLIIIJ() {
        LLJILJIL().invoke(new AudioEnableOperation());
    }

    public final Function1<BaseOperation, Unit> LLJILJIL() {
        Function1 function1 = this.LIZIZ;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("handleOperation");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final List<AudioParams> LJJLIIIJLLLLLLLZ() {
        List<AudioParams> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LJ.values());
        MusicParams musicParams = this.LIZJ;
        if (musicParams != null) {
            Intrinsics.checkNotNull(musicParams);
            mutableList.add(musicParams);
        }
        return mutableList;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final C712670Rqg LIZIZ() {
        Float fValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NLEMusicEditorImpl getOriginal volume:");
        C712670Rqg c712670Rqg = this.LIZLLL;
        if (c712670Rqg != null) {
            fValueOf = Float.valueOf(c712670Rqg.LIZ);
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        LLJILJILJ(StringBuilderCache.release(sb));
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final void LJJJJIZL(int i) {
        LLJILJIL().invoke(new MuteWithoutAudioTypeOperation(i));
    }

    public final void LLJILJILJ(String debug) {
        Intrinsics.checkNotNullParameter(debug, "debug");
        C725400SQt.LIZ(this, debug);
    }

    public NLEMusicEditorImpl(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        this.LIZ = nleModel;
        this.LJ = new LinkedHashMap();
        this.LJFF = new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final void LJJIJLIJ(C712610Rqa audioFilter) {
        Intrinsics.checkNotNullParameter(audioFilter, "audioFilter");
        LLJILJIL().invoke(new AudioFilterDeleteOperation(audioFilter));
        String str = audioFilter.LIZJ;
        if (str != null) {
            this.LJFF.remove(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final NLEModel LJJJI(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        if (json.length() == 0) {
            return new NLEModel();
        }
        NLEModel nLEModelLJJJJIZL = NLEModel.LJJJJIZL(json);
        Intrinsics.checkNotNullExpressionValue(nLEModelLJJJJIZL, "fromNLEJson(...)");
        return nLEModelLJJJJIZL;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final void LLIIIL(C712610Rqa audioFilter) {
        Intrinsics.checkNotNullParameter(audioFilter, "audioFilter");
        LLJILJIL().invoke(new AudioFilterUpdateOperation(audioFilter));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final String LLIIZ(AudioParams.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        NLETrack nLETrackLJJJJI = this.LIZ.LJJJJI("AudioTrackType", type.name());
        if (nLETrackLJJJJI != null) {
            return nLETrackLJJJJI.getUUID();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final void LLIZLLLIL(AudioParams audioParams) {
        Intrinsics.checkNotNullParameter(audioParams, "audioParams");
        LLJILJIL().invoke(new AdvAudioVolumeUpdateOperation(audioParams));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final AudioParams LIZJ(String audioFilePath) {
        Intrinsics.checkNotNullParameter(audioFilePath, "audioFilePath");
        for (AudioParams audioParams : this.LJ.values()) {
            if (audioFilePath.equals(audioParams.LIZJ)) {
                return audioParams;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final C712670Rqg LJJII(C712670Rqg originalParams) {
        Intrinsics.checkNotNullParameter(originalParams, "originalParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NLEMusicEditorImpl volume:");
        sb.append(originalParams.LIZ);
        sb.append(' ');
        sb.append(Log.getStackTraceString(new Throwable()));
        LLJILJILJ(StringBuilderCache.release(sb));
        LLJILJIL().invoke(new OriginalOperation(originalParams));
        this.LIZLLL = originalParams;
        return originalParams;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final AudioParams LLIL(String businessId) {
        boolean z;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (businessId.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Object obj = null;
        if (z) {
            return null;
        }
        Iterator<T> it = this.LJ.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((AudioParams) next).LIZLLL, businessId)) {
                obj = next;
                break;
            }
        }
        return (AudioParams) obj;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final AudioParams get(String uuid) {
        Float fValueOf;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NLEMusicEditorImpl get uuid:");
        sb.append(uuid);
        sb.append(" volume:");
        AudioParams audioParams = this.LJ.get(uuid);
        if (audioParams != null) {
            fValueOf = Float.valueOf(audioParams.LJIIIZ);
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        LLJILJILJ(StringBuilderCache.release(sb));
        return this.LJ.get(uuid);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final void LJJJLIIL(NLEModel nleModel) {
        NLETrack next;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLENode nLENode;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (C712020Rpd.LJIILLIIL(nLETrack) == NLETrackType.AUDIO && Intrinsics.areEqual(C712020Rpd.LIZIZ(nLETrack), "BGM")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (nLETrack2 != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ()) != null && (nLENode = (NLENode) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ)) != null) {
            String extra = nLENode.getExtra("slot_extra_music_id");
            if ((extra == null && (extra = nLENode.getExtra("d_bgmId")) == null) || extra.length() == 0) {
                C712020Rpd.LJIIZILJ(nLETrack2, "EDITOR_MUSIC");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final void LJJJLZIJ(AudioParams audioParams) {
        Intrinsics.checkNotNullParameter(audioParams, "audioParams");
        LLJILJIL().invoke(new AudioDeleteOperation(audioParams));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NLEMusicEditorImpl delete volume:");
        sb.append(audioParams.LJIIIZ);
        sb.append(' ');
        sb.append(Log.getStackTraceString(new Throwable()));
        LLJILJILJ(StringBuilderCache.release(sb));
        Map<String, AudioParams> map = this.LJ;
        String str = audioParams.LJ;
        Intrinsics.checkNotNull(str);
        map.remove(str);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final void LJLLLL(AudioParams audioParams) {
        Intrinsics.checkNotNullParameter(audioParams, "audioParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NLEMusicEditorImpl update ");
        sb.append(audioParams.LJ);
        sb.append(" volume:");
        sb.append(audioParams.LJIIIZ);
        sb.append(' ');
        sb.append(Log.getStackTraceString(new Throwable()));
        LLJILJILJ(StringBuilderCache.release(sb));
        LLJILJIL().invoke(new AudioUpdateOperation(audioParams));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final AudioParams LLILII(AudioParams.Type type) {
        Object obj;
        Object next;
        Float fValueOf;
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = new StringBuilder("NLEMusicEditorImpl get type:");
        sb.append(type);
        sb.append(" volume:");
        Iterator<T> it = this.LJ.values().iterator();
        while (true) {
            obj = null;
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
        AudioParams audioParams = (AudioParams) next;
        if (audioParams != null) {
            fValueOf = Float.valueOf(audioParams.LJIIIZ);
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        LLJILJILJ(sb.toString());
        Iterator<T> it2 = this.LJ.values().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (Intrinsics.areEqual(((AudioParams) next2).LIZ.name(), type.name())) {
                obj = next2;
                break;
            }
        }
        return (AudioParams) obj;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final String LJJIIZ(NLEModel nleModel) {
        NLETrackSlot next;
        NLEResType nLEResTypeLJIIIIZZ;
        NLEResType nLEResTypeLJIIIIZZ2;
        String extra;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (EnableEditKitAudio.LIZ()) {
            ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next2 = it.next();
                NLETrack nLETrack = next2;
                Intrinsics.checkNotNull(nLETrack);
                if (C712020Rpd.LJIILLIIL(nLETrack) == NLETrackType.AUDIO && (Intrinsics.areEqual(C712020Rpd.LIZIZ(nLETrack), "BGM") || Intrinsics.areEqual(C712020Rpd.LIZIZ(nLETrack), "EDITOR_MUSIC"))) {
                    arrayList.add(next2);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
                if (arrayListLJJLIIIJLLLLLLLZ != null) {
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it3.hasNext()) {
                        NLETrackSlot next3 = it3.next();
                        NLEResourceNode resource = next3.LJJLIIIJILLIZJL().getResource();
                        if (resource != null) {
                            nLEResTypeLJIIIIZZ2 = resource.LJIIIIZZ();
                        } else {
                            nLEResTypeLJIIIIZZ2 = null;
                        }
                        if (nLEResTypeLJIIIIZZ2 != NLEResType.SOUND && ((extra = next3.getExtra("slot_extra_music_id")) != null || (extra = next3.getExtra("d_bgmId")) != null)) {
                            if (extra.length() != 0) {
                                return extra;
                            }
                        }
                    }
                }
            }
            return null;
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL2 = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
        Iterator<NLETrack> it4 = arrayListLJJLIIIJL2.iterator();
        while (it4.hasNext()) {
            NLETrack next4 = it4.next();
            Intrinsics.checkNotNull(next4);
            if (C712020Rpd.LJIILLIIL(next4) == NLETrackType.AUDIO && (Intrinsics.areEqual(C712020Rpd.LIZIZ(next4), "BGM") || Intrinsics.areEqual(C712020Rpd.LIZIZ(next4), "EDITOR_MUSIC"))) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = next4.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                Iterator<NLETrackSlot> it5 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        next = it5.next();
                        NLEResourceNode resource2 = next.LJJLIIIJILLIZJL().getResource();
                        if (resource2 != null) {
                            nLEResTypeLJIIIIZZ = resource2.LJIIIIZZ();
                        } else {
                            nLEResTypeLJIIIIZZ = null;
                        }
                        if (nLEResTypeLJIIIIZZ != NLEResType.SOUND) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                NLETrackSlot nLETrackSlot = next;
                if (nLETrackSlot != null) {
                    String extra2 = nLETrackSlot.getExtra("slot_extra_music_id");
                    if (extra2 == null) {
                        return nLETrackSlot.getExtra("d_bgmId");
                    }
                    return extra2;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0115  */
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.ies.nle.editor_jni.NLEModel r14) {
        /*
            Method dump skipped, instructions count: 1425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.NLEMusicEditorImpl.LJFF(com.bytedance.ies.nle.editor_jni.NLEModel):void");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final void LJJLJLI(String str, List types) {
        Intrinsics.checkNotNullParameter(types, "types");
        if (str != null && str.length() != 0) {
            LLJILJIL().invoke(new ApplyMusicStashOperation(types, str));
            LJFF(this.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final String LJJJJJ(String trackUuid, C712610Rqa audioFilter) {
        Intrinsics.checkNotNullParameter(trackUuid, "trackUuid");
        Intrinsics.checkNotNullParameter(audioFilter, "audioFilter");
        LLJILJIL().invoke(new AudioFilterAddOperation(trackUuid, audioFilter));
        String str = audioFilter.LIZJ;
        if (str != null && str.length() != 0) {
            HashMap<String, C712610Rqa> map = this.LJFF;
            String str2 = audioFilter.LIZJ;
            Intrinsics.checkNotNull(str2);
            map.put(str2, audioFilter);
            String str3 = audioFilter.LIZJ;
            Intrinsics.checkNotNull(str3);
            return str3;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final void LJJJJJL(AudioParams.Type type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        LLJILJIL().invoke(new AudioDeleteAllOperation(type, z));
        Map<String, AudioParams> map = this.LJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, AudioParams> entry : map.entrySet()) {
            if (entry.getValue().LIZ != type) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.LJ = MapsKt__MapsKt.toMutableMap(linkedHashMap);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final boolean LJJLL(NLETrackSlot pre, NLETrackSlot nLETrackSlot) {
        NLESegmentAudio nLESegmentAudioDynamicCast;
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(nLETrackSlot, "new");
        NLESegmentAudio nLESegmentAudioDynamicCast2 = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
        boolean z = false;
        if (nLESegmentAudioDynamicCast2 != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) pre.LJJLIIIJILLIZJL())) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" 1.hasOriginalDiff ");
            sb.append(nLESegmentAudioDynamicCast.getVolume());
            sb.append(" -> ");
            sb.append(nLESegmentAudioDynamicCast2.getVolume());
            LLJILJILJ(StringBuilderCache.release(sb));
            if (nLESegmentAudioDynamicCast2.getVolume() == nLESegmentAudioDynamicCast.getVolume()) {
                z = true;
            }
            return !z;
        }
        C725400SQt.LIZ(this, " 2.hasOriginalDiff cast failed");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams LJLJL(com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams r3, boolean r4) {
        /*
            r2 = this;
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams r0 = r2.LIZJ
            if (r0 == 0) goto L36
            if (r3 == 0) goto L36
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.LJIJJLI
            java.lang.String r0 = r3.LJIJJLI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L36
            if (r4 != 0) goto L24
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams r0 = r2.LIZJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.LIZJ
            java.lang.String r0 = r3.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L36
        L24:
            kotlin.jvm.functions.Function1 r1 = r2.LLJILJIL()
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicBgmUpdateOperation r0 = new com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicBgmUpdateOperation
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r0.<init>(r3)
            r1.invoke(r0)
        L33:
            r2.LIZJ = r3
            return r3
        L36:
            kotlin.jvm.functions.Function1 r1 = r2.LLJILJIL()
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicBgmOperation r0 = new com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicBgmOperation
            r0.<init>(r3)
            r1.invoke(r0)
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.NLEMusicEditorImpl.LJLJL(com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams, boolean):com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final String LLIIIJ(NLEModel nLEModel, List types) {
        Intrinsics.checkNotNullParameter(types, "types");
        if (nLEModel == null) {
            nLEModel = this.LIZ;
        }
        NLEModel nLEModel2 = new NLEModel();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (C712020Rpd.LJIILLIIL(nLETrack) == NLETrackType.AUDIO) {
                Iterator it2 = types.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (Intrinsics.areEqual(((AudioParams.Type) next2).name(), C712020Rpd.LIZIZ(nLETrack))) {
                            if (next2 != null) {
                                arrayList.add(next);
                            }
                        }
                    }
                }
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            nLEModel2.LJJJI((NLETrack) it3.next());
        }
        return nLEModel2.LJJZ();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final void LJLJLJ(NLEModel nLEModel, List<Pair<String, String>> list, List<? extends AudioParams.Type> types) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(types, "types");
        LLJILJIL().invoke(new AdvMusicResourceUpdateOperation(nLEModel, list, types));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor
    public final AudioParams LLILLJJLI(AudioParams audioParams, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(audioParams, "audioParams");
        LLJILJIL().invoke(new AudioAddOperation(audioParams, z, z2));
        Map<String, AudioParams> map = this.LJ;
        String str = audioParams.LJ;
        Intrinsics.checkNotNull(str);
        map.put(str, audioParams);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NLEMusicEditorImpl add ");
        sb.append(audioParams.LJ);
        sb.append(" volume:");
        sb.append(audioParams.LJIIIZ);
        sb.append(' ');
        sb.append(Log.getStackTraceString(new Throwable()));
        LLJILJILJ(StringBuilderCache.release(sb));
        return audioParams;
    }
}
