package com.ss.android.ugc.aweme.tools.infini.music.soundeffect;

import X.C0SPE;
import X.C1146840fqB;
import X.C680150QfK;
import X.C680170QfM;
import X.C712020Rpd;
import X.C721520SBv;
import X.C722920SHf;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC724840SOp;
import Y.AComparatorS67S0000000_13;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.android.editor.core.listener.ActionType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorSoundEffectLogicComponent extends LogicComponent<InterfaceC724840SOp> implements InterfaceC724840SOp, InterfaceC1882870yzK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final Lazy e;
    public final ADVEditorSoundEffectLogicComponent f;
    public final String g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, h[0]);
    }

    public final ADVEditorLegacyApi t0() {
        return (ADVEditorLegacyApi) this.c.getValue(this, h[1]);
    }

    public final INLEMusicEditorRuntime u0() {
        return (INLEMusicEditorRuntime) this.e.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorSoundEffectLogicComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorSoundEffectLogicComponent.class, "legacyLogicApi", "getLegacyLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorLegacyApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorSoundEffectLogicComponent.class, "trackPanelApi", "getTrackPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorTrackPanelAPI;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC724840SOp
    public final void s10() {
        Object next;
        ArrayList arrayList = new ArrayList();
        ArrayList<NLETrack> arrayListLJJLIIIJL = ik().r5().getEditor().LIZ.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next2 = it.next();
            NLETrack nLETrack = next2;
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"EDITOR_MUSIC", "BGM"});
            Intrinsics.checkNotNull(nLETrack);
            if (CollectionsKt___CollectionsKt.contains(listListOf, C712020Rpd.LIZIZ(nLETrack))) {
                arrayList2.add(next2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            NLETrack nLETrack2 = (NLETrack) it2.next();
            ArrayList arrayList3 = new ArrayList();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayListLJJLIIIJLLLLLLLZ, new AComparatorS67S0000000_13(20));
            for (int size = listSortedWith.size() - 1; size > 0; size--) {
                List listSubList = listSortedWith.subList(0, size);
                if (!(listSubList instanceof Collection) || !listSubList.isEmpty()) {
                    Iterator it3 = listSubList.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            NLETrackSlot nLETrackSlot = (NLETrackSlot) it3.next();
                            Intrinsics.checkNotNull(nLETrackSlot);
                            Object obj = listSortedWith.get(size);
                            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                            if (x0(nLETrackSlot, (NLETrackSlot) obj)) {
                                Object obj2 = listSortedWith.get(size);
                                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                                arrayList3.add(0, obj2);
                                break;
                            }
                        }
                    }
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                NLETrackSlot nLETrackSlot2 = (NLETrackSlot) it4.next();
                arrayList.add(nLETrackSlot2);
                nLETrack2.LJL(nLETrackSlot2);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            NLETrackSlot nLETrackSlot3 = (NLETrackSlot) it5.next();
            Iterator it6 = arrayList2.iterator();
            while (true) {
                if (it6.hasNext()) {
                    next = it6.next();
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = ((NLETrack) next).LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                    if (!(arrayListLJJLIIIJLLLLLLLZ2 instanceof Collection) || !arrayListLJJLIIIJLLLLLLLZ2.isEmpty()) {
                        Iterator<NLETrackSlot> it7 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                        while (it7.hasNext()) {
                            NLETrackSlot next3 = it7.next();
                            Intrinsics.checkNotNull(next3);
                            if (x0(next3, nLETrackSlot3)) {
                                break;
                            }
                        }
                        break;
                    }
                    break;
                }
                next = null;
                break;
            }
            NLETrack nLETrack3 = (NLETrack) next;
            if (nLETrack3 == null) {
                nLETrack3 = new NLETrack();
                C712020Rpd.LJIIZILJ(nLETrack3, "EDITOR_MUSIC");
                nLETrack3.LJJIIJ(ik().r5().getEditor().LIZ.LJIIIZ().LJJLIIIJL().size());
                ik().r5().getEditor().LIZ.LJIIIZ().LJJJI(nLETrack3);
            }
            nLETrack3.LJJJJ(nLETrackSlot3);
        }
    }

    @Override // X.InterfaceC724840SOp
    public final void an0(String slotUuid) {
        Intrinsics.checkNotNullParameter(slotUuid, "slotUuid");
        INLEMusicEditorRuntime iNLEMusicEditorRuntimeU0 = u0();
        AudioParams audioParams = new AudioParams(AudioParams.Type.EDITOR_MUSIC);
        audioParams.LJ = slotUuid;
        iNLEMusicEditorRuntimeU0.LJJJLZIJ(audioParams);
    }

    public ADVEditorSoundEffectLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, ADVEditorLegacyApi.class);
        this.d = C680170QfM.LIZ(diContainer, C0SPE.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 652));
        this.f = this;
        this.g = "ADVEditorSoundEffectLogicComponent";
    }

    @Override // X.InterfaceC724840SOp
    public final void sj(NLETrackSlot slot) {
        long timeClipStart;
        Intrinsics.checkNotNullParameter(slot, "slot");
        AudioParams audioParams = new AudioParams(AudioParams.Type.EDITOR_MUSIC);
        String strLJI = slot.LJJLIIIJILLIZJL().getResource().LJI();
        Intrinsics.checkNotNullExpressionValue(strLJI, "getResourceName(...)");
        audioParams.LIZIZ = strLJI;
        audioParams.LIZJ = slot.LJJLIIIJILLIZJL().getResource().LJ();
        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL());
        long timeClipEnd = 0;
        if (nLESegmentAudioDynamicCast != null) {
            timeClipStart = nLESegmentAudioDynamicCast.getTimeClipStart();
        } else {
            timeClipStart = 0;
        }
        long j = 1000;
        audioParams.LJFF = timeClipStart / j;
        NLESegmentAudio nLESegmentAudioDynamicCast2 = NLESegmentAudio.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL());
        if (nLESegmentAudioDynamicCast2 != null) {
            timeClipEnd = nLESegmentAudioDynamicCast2.getTimeClipEnd();
        }
        audioParams.LJI = timeClipEnd / j;
        audioParams.LJII = slot.LJIIJJI() / j;
        audioParams.LJIIIIZZ = slot.LIZIZ() / j;
        NLEResType nLEResType = NLEResType.SOUND;
        Intrinsics.checkNotNullParameter(nLEResType, "<set-?>");
        audioParams.LJIIZILJ = nLEResType;
        audioParams.LJIIIZ = NLESegmentAudio.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL()).getVolume();
        u0().LLILLJJLI(audioParams, false, true);
        String str = audioParams.LJ;
        if (str != null) {
            NLEModel nLEModelLJIIIZ = ik().r5().getEditor().LIZ.LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
            NLETrackSlot nLETrackSlotLJIIIIZZ = C721520SBv.LJIIIIZZ(nLEModelLJIIIZ, str);
            if (nLETrackSlotLJIIIIZZ != null) {
                C722920SHf.LJIJJ(t0().f40(), "selected_audio_track_slot", nLETrackSlotLJIIIIZZ);
                String extra = slot.getExtra("slot_extra_music_id");
                Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
                String extra2 = slot.getExtra("slot_extra_sound_category_id");
                Intrinsics.checkNotNullExpressionValue(extra2, "getExtra(...)");
                nLETrackSlotLJIIIIZZ.setExtra("slot_extra_music_id", extra);
                nLETrackSlotLJIIIIZZ.setExtra("slot_extra_sound_category_id", extra2);
            }
        }
        C722920SHf.LJI(t0().f40(), ActionType.COPY_SOUND_EFFECT.getNameId());
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b2  */
    @Override // X.InterfaceC724840SOp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cX(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r13) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.soundeffect.ADVEditorSoundEffectLogicComponent.cX(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel):void");
    }

    public static boolean x0(NLETrackSlot nLETrackSlot, NLETrackSlot nLETrackSlot2) {
        long jLJIIJJI = nLETrackSlot2.LJIIJJI();
        long jLIZLLL = nLETrackSlot2.LIZLLL();
        long jLJIIJJI2 = nLETrackSlot.LJIIJJI();
        if ((jLJIIJJI <= jLJIIJJI2 && jLJIIJJI2 < jLIZLLL) || (nLETrackSlot.LIZLLL() > nLETrackSlot2.LJIIJJI() && nLETrackSlot.LIZLLL() <= nLETrackSlot2.LIZLLL())) {
            return true;
        }
        if (nLETrackSlot.LJIIJJI() <= nLETrackSlot2.LJIIJJI() && nLETrackSlot.LIZLLL() >= nLETrackSlot2.LIZLLL()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC724840SOp
    public final void hL0(MusicBuzModel musicBuzModel, long j) {
        int duration;
        Intrinsics.checkNotNullParameter(musicBuzModel, "musicBuzModel");
        long jOp0 = (ik().Op0() / 1000) - j;
        String localPath = musicBuzModel.getLocalPath();
        String str = "";
        if (localPath == null) {
            localPath = "";
        }
        VEUtils.VEAudioFileInfo audioFileInfo = VEUtils.getAudioFileInfo(localPath);
        if (audioFileInfo != null) {
            duration = audioFileInfo.duration;
        } else {
            duration = musicBuzModel.getDuration();
        }
        long jMin = Math.min(jOp0, duration);
        AudioParams audioParams = new AudioParams(AudioParams.Type.EDITOR_MUSIC);
        String musicName = musicBuzModel.getMusic().getMusicName();
        if (musicName == null) {
            musicName = "";
        }
        audioParams.LIZIZ = musicName;
        String localPath2 = musicBuzModel.getLocalPath();
        if (localPath2 == null) {
            localPath2 = "";
        }
        audioParams.LIZJ = localPath2;
        audioParams.LJFF = 0L;
        audioParams.LJI = jMin;
        audioParams.LJII = j;
        audioParams.LJIIIIZZ = j + jMin;
        NLEResType nLEResType = NLEResType.SOUND;
        Intrinsics.checkNotNullParameter(nLEResType, "<set-?>");
        audioParams.LJIIZILJ = nLEResType;
        u0().LLILLJJLI(audioParams, false, true);
        String str2 = audioParams.LJ;
        if (str2 != null) {
            NLEModel nLEModelLJIIIZ = ik().r5().getEditor().LIZ.LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
            NLETrackSlot nLETrackSlotLJIIIIZZ = C721520SBv.LJIIIIZZ(nLEModelLJIIIZ, str2);
            if (nLETrackSlotLJIIIIZZ != null) {
                C722920SHf.LJIJJ(t0().f40(), "selected_audio_track_slot", nLETrackSlotLJIIIIZZ);
                String mid = musicBuzModel.getMusic().getMid();
                if (mid != null) {
                    str = mid;
                }
                String categoryID = musicBuzModel.getCategoryID();
                nLETrackSlotLJIIIIZZ.setExtra("slot_extra_music_id", str);
                nLETrackSlotLJIIIIZZ.setExtra("slot_extra_sound_category_id", categoryID);
            }
        }
        C722920SHf.LJI(t0().f40(), ActionType.ADD_SOUND_EFFECT.getNameId());
    }

    @Override // X.InterfaceC724840SOp
    public final String LY(NLETrackSlot slot, long j, long j2) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL());
        String uuid = slot.getUUID();
        Intrinsics.checkNotNull(nLESegmentAudioDynamicCast);
        Intrinsics.checkNotNull(uuid);
        u0().LJLLLL(s0(nLESegmentAudioDynamicCast, uuid, j, j2, false));
        return uuid;
    }

    @Override // X.InterfaceC724840SOp
    public final String sX0(NLETrackSlot slot, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL());
        String uuid = slot.getUUID();
        Intrinsics.checkNotNull(nLESegmentAudioDynamicCast);
        Intrinsics.checkNotNull(uuid);
        AudioParams audioParamsS0 = s0(nLESegmentAudioDynamicCast, uuid, j, j2, z);
        NLEModel nLEModelLJIIIZ = ik().r5().getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        Pair<NLETrack, NLETrackSlot> pairLIZIZ = C1146840fqB.LIZIZ(nLEModelLJIIIZ, uuid);
        if (pairLIZIZ == null) {
            return "";
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = pairLIZIZ.getFirst().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            if (!Intrinsics.areEqual(next.getUUID(), uuid)) {
                long j3 = 1000;
                long jLJIIJJI = next.LJIIJJI() / j3;
                if (j >= next.LIZIZ() / j3 || jLJIIJJI > j) {
                    long jLJIIJJI2 = next.LJIIJJI() / j3;
                    if (j2 >= next.LIZIZ() / j3 || jLJIIJJI2 > j2) {
                    }
                }
                an0(uuid);
                u0().LLILLJJLI(audioParamsS0, true, false);
                String str = audioParamsS0.LJ;
                if (str == null) {
                    return "";
                }
                return str;
            }
        }
        u0().LJLLLL(audioParamsS0);
        return uuid;
    }

    public final AudioParams s0(NLESegmentAudio nLESegmentAudio, String str, long j, long j2, boolean z) {
        long jMin;
        if (z) {
            jMin = Math.min(j2, ((long) ((nLESegmentAudio.getDuration() / 1000) / nLESegmentAudio.getSpeed())) + j);
        } else {
            jMin = Math.min(j2, ((long) ((nLESegmentAudio.getResource().getDuration() / 1000) / nLESegmentAudio.getSpeed())) + j);
        }
        AudioParams audioParams = u0().get(str);
        if (audioParams != null) {
            audioParams.LJII = j;
            audioParams.LJIIIIZZ = jMin;
            long j3 = 1000;
            audioParams.LJFF = nLESegmentAudio.getTimeClipStart() / j3;
            audioParams.LJI = (nLESegmentAudio.getTimeClipStart() / j3) + ((long) ((jMin - j) * nLESegmentAudio.getSpeed()));
            return audioParams;
        }
        AudioParams audioParams2 = new AudioParams(AudioParams.Type.EDITOR_MUSIC);
        String strLJI = nLESegmentAudio.getResource().LJI();
        Intrinsics.checkNotNullExpressionValue(strLJI, "getResourceName(...)");
        audioParams2.LIZIZ = strLJI;
        audioParams2.LIZJ = nLESegmentAudio.getResource().LJ();
        audioParams2.LJ = str;
        long j4 = 1000;
        audioParams2.LJFF = nLESegmentAudio.getTimeClipStart() / j4;
        audioParams2.LJI = (nLESegmentAudio.getTimeClipStart() / j4) + ((long) ((jMin - j) * nLESegmentAudio.getSpeed()));
        audioParams2.LJII = j;
        audioParams2.LJIIIIZZ = jMin;
        audioParams2.LJIIIZ = nLESegmentAudio.getVolume();
        audioParams2.LJIIJJI = nLESegmentAudio.getSpeed();
        NLEResType nLEResType = NLEResType.SOUND;
        Intrinsics.checkNotNullParameter(nLEResType, "<set-?>");
        audioParams2.LJIIZILJ = nLEResType;
        return audioParams2;
    }
}
