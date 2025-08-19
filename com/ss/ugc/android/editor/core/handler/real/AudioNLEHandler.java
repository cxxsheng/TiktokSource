package com.ss.ugc.android.editor.core.handler.real;

import X.C0MCY;
import X.C0MCZ;
import X.C0SHL;
import X.C0SHM;
import X.C0SHN;
import X.C0SHZ;
import X.C0SNK;
import X.C721270SAw;
import X.C721520SBv;
import X.C722920SHf;
import X.InterfaceC722990SHm;
import X.InterfaceC723030SHq;
import Y.AComparatorS67S0000000_13;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioNLEHandler extends BaseNLEHandler implements InterfaceC722990SHm {
    @Override // X.InterfaceC722990SHm
    public final boolean LJJJJ() {
        NLESegmentAudio nLESegmentAudioDynamicCast;
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        if (nLETrackSlotLJJLIIIJILLIZJL != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL())) != null) {
            return nLESegmentAudioDynamicCast.getKeepTone();
        }
        return false;
    }

    @Override // X.InterfaceC722990SHm
    public final float LJJJLL() {
        NLESegmentAudio nLESegmentAudioDynamicCast;
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        if (nLETrackSlotLJJLIIIJILLIZJL != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL())) != null) {
            return nLESegmentAudioDynamicCast.getAbsSpeed();
        }
        return 1.0f;
    }

    @Override // X.InterfaceC722990SHm
    public final void LJJJJJ() {
        ArrayList<NLETrack> arrayListLJJLIIIJL = LJJIIJZLJL().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (C721520SBv.LJIIL(nLETrack)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NLENode nLENode = (NLENode) it2.next();
            nLENode.setExtra("AudioTrackType", "EDITOR_MUSIC");
            nLENode.setExtra("first_music_slot", "0");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioNLEHandler(C0SHZ editorContext) {
        super(editorContext);
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
    }

    public static void LJJLIIIJJIZ(NLETrack nLETrack) {
        if (Intrinsics.areEqual(nLETrack.getExtra("AudioTrackType"), "BGM")) {
            nLETrack.setExtra("AudioTrackType", "EDITOR_MUSIC");
        }
        if (!nLETrack.hasExtra("track_extra_is_audio_edit_speed")) {
            nLETrack.setExtra("track_extra_is_audio_edit_speed", "true");
        }
    }

    @Override // X.InterfaceC722990SHm
    public final Pair<Integer, NLETrack> LJJIJLIJ(String str) {
        NLETrackSlot next;
        if (str == null) {
            return null;
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = C722920SHf.LJIIJ(this.a).LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        int i = 0;
        while (it.hasNext()) {
            NLETrack next2 = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NLETrack nLETrack = next2;
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ();
            if (arrayListLJJLIIIJLLLLLLLZ != null) {
                Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        NLETrackSlot nLETrackSlot = next;
                        String extra = nLETrackSlot.getExtra("slot_extra_music_id");
                        if (extra == null) {
                            extra = nLETrackSlot.getExtra("d_bgmId");
                        }
                        if (Intrinsics.areEqual(extra, str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
            } else {
                next = null;
            }
            Intrinsics.checkNotNull(nLETrack);
            if (C722920SHf.LJIILJJIL(nLETrack) == NLETrackType.AUDIO && next != null) {
                return TuplesKt.to(Integer.valueOf(i), nLETrack);
            }
            i = i2;
        }
        return null;
    }

    @Override // X.InterfaceC722990SHm
    public final boolean LJIIIIZZ(CommitLevel commitLevel) {
        NLETrackType nLETrackTypeLJIILJJIL;
        boolean zHasExtra;
        NLETrack nLETrackLJJLIIIJ = LJJLIIIJ();
        if (nLETrackLJJLIIIJ != null) {
            nLETrackTypeLJIILJJIL = C722920SHf.LJIILJJIL(nLETrackLJJLIIIJ);
        } else {
            nLETrackTypeLJIILJJIL = null;
        }
        int i = 0;
        if (nLETrackTypeLJIILJJIL != NLETrackType.AUDIO) {
            C721270SAw.LJFF("selectedNleTrack is not audio track");
            return false;
        }
        NLETrack nLETrackLJJLIIIJ2 = LJJLIIIJ();
        if (nLETrackLJJLIIIJ2 == null) {
            return false;
        }
        nLETrackLJJLIIIJ2.LJL(LJJLIIIJILLIZJL());
        if (Intrinsics.areEqual(nLETrackLJJLIIIJ2.getExtra("AudioTrackType"), "BGM")) {
            nLETrackLJJLIIIJ2.setExtra("AudioTrackType", "EDITOR_MUSIC");
        }
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        if (nLETrackSlotLJJLIIIJILLIZJL != null) {
            zHasExtra = nLETrackSlotLJJLIIIJILLIZJL.hasExtra("audio_stick_points");
        } else {
            zHasExtra = false;
        }
        if (zHasExtra) {
            nLETrackLJJLIIIJ2.setExtra("track_extra_is_user_edit_video", "true");
            C722920SHf.LJIIJ(this.a).setExtra("stick_point_on_off_key", "false");
        }
        if (!LJJIIJZLJL().hasExtra("model_extra_is_audio_deleted")) {
            LJJIIJZLJL().setExtra("model_extra_is_audio_deleted", "true");
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJLIIIJ2.LJJLIIIJLLLLLLLZ();
        if (arrayListLJJLIIIJLLLLLLLZ == null || arrayListLJJLIIIJLLLLLLLZ.isEmpty()) {
            C722920SHf.LJIIJ(this.a).LJJLIIIJLLLLLLLZ(nLETrackLJJLIIIJ2);
            ArrayList<NLETrack> arrayListLJJLIIIJL = C722920SHf.LJIIJ(this.a).LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                next.LJJIIJ(i);
                i = i2;
            }
        }
        LJJL(commitLevel, null);
        return true;
    }

    @Override // X.InterfaceC722990SHm
    public final void LJIIL(NLETrack audioTrack, NLETrackSlot newSlot) {
        Intrinsics.checkNotNullParameter(audioTrack, "audioTrack");
        Intrinsics.checkNotNullParameter(newSlot, "newSlot");
        audioTrack.LJJJJL();
        audioTrack.LJJJJ(newSlot);
    }

    @Override // X.InterfaceC722990SHm
    public final void LJJIJL(C0SHM param, CommitLevel commitLevel) {
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL;
        NLESegmentAudio nLESegmentAudioDynamicCast;
        float absSpeed;
        boolean keepTone;
        Intrinsics.checkNotNullParameter(param, "param");
        NLETrack nLETrackLJJLIIIJ = LJJLIIIJ();
        if (nLETrackLJJLIIIJ != null && (nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL())) != null) {
            if (C721520SBv.LJIIL(nLETrackLJJLIIIJ)) {
                nLETrackSlotLJJLIIIJILLIZJL.LJJIII((nLETrackSlotLJJLIIIJILLIZJL.LJIIJJI() + nLETrackSlotLJJLIIIJILLIZJL.LIZLLL()) - nLETrackSlotLJJLIIIJILLIZJL.LJ());
                nLESegmentAudioDynamicCast.setTimeClipEnd((nLESegmentAudioDynamicCast.getTimeClipStart() + nLETrackSlotLJJLIIIJILLIZJL.LIZLLL()) - nLETrackSlotLJJLIIIJILLIZJL.LJ());
            }
            Float f = param.LIZ;
            if (f != null) {
                absSpeed = f.floatValue();
            } else {
                absSpeed = nLESegmentAudioDynamicCast.getAbsSpeed();
            }
            Boolean bool = param.LIZIZ;
            if (bool != null) {
                keepTone = bool.booleanValue();
            } else {
                keepTone = nLESegmentAudioDynamicCast.getKeepTone();
            }
            if (!param.LIZJ) {
                this.f.pause();
                nLESegmentAudioDynamicCast.setAbsSpeed(0.001f + absSpeed);
                nLETrackSlotLJJLIIIJILLIZJL.LJJIII(nLETrackSlotLJJLIIIJILLIZJL.LJIIJJI() + ((long) ((nLESegmentAudioDynamicCast.getTimeClipEnd() - nLESegmentAudioDynamicCast.getTimeClipStart()) / nLESegmentAudioDynamicCast.getAbsSpeed())));
                nLESegmentAudioDynamicCast.setKeepTone(keepTone);
                NLETrack nLETrackLJJLIIIJJI = C722920SHf.LJIIJ(this.a).LJJLIIIJJI(nLETrackSlotLJJLIIIJILLIZJL);
                if (nLETrackLJJLIIIJJI != null) {
                    LJJLIIIJJIZ(nLETrackLJJLIIIJJI);
                    LJJLIIIJJI(nLETrackLJJLIIIJJI, nLETrackSlotLJJLIIIJILLIZJL);
                }
                LJJL(commitLevel, null);
            }
            C0SHN c0shn = param.LIZLLL;
            if (c0shn != null) {
                c0shn.LIZ(absSpeed, keepTone);
            }
        }
    }

    @Override // X.InterfaceC722990SHm
    public final void LJJJ(C0SHM param, CommitLevel commitLevel) {
        float absSpeed;
        boolean keepTone;
        Intrinsics.checkNotNullParameter(param, "param");
        NLEModel nleModel = C722920SHf.LJIIJ(this.a);
        C0SHZ editorContext = this.a;
        ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(this, 987);
        ALambdaS954S0100000_17 aLambdaS954S0100000_17 = new ALambdaS954S0100000_17(this, 183);
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        for (NLETrack nLETrack : C721520SBv.LJFF(nleModel)) {
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack.LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) next.LJJLIIIJILLIZJL());
                if (nLESegmentAudioDynamicCast != null) {
                    Intrinsics.checkNotNull(next);
                    if (!C721520SBv.LJIIZILJ(next)) {
                        if (C721520SBv.LJIIL(nLETrack)) {
                            next.LJJIII((next.LJIIJJI() + next.LIZLLL()) - next.LJ());
                            nLESegmentAudioDynamicCast.setTimeClipEnd((nLESegmentAudioDynamicCast.getTimeClipStart() + next.LIZLLL()) - next.LJ());
                        }
                        Float f = param.LIZ;
                        if (f != null) {
                            absSpeed = f.floatValue();
                        } else {
                            absSpeed = nLESegmentAudioDynamicCast.getAbsSpeed();
                        }
                        Boolean bool = param.LIZIZ;
                        if (bool != null) {
                            keepTone = bool.booleanValue();
                        } else {
                            keepTone = nLESegmentAudioDynamicCast.getKeepTone();
                        }
                        if (!param.LIZJ) {
                            editorContext.getPlayer().pause();
                            nLESegmentAudioDynamicCast.setAbsSpeed(0.001f + absSpeed);
                            next.LJJIII(next.LJIIJJI() + ((long) ((nLESegmentAudioDynamicCast.getTimeClipEnd() - nLESegmentAudioDynamicCast.getTimeClipStart()) / nLESegmentAudioDynamicCast.getAbsSpeed())));
                            nLESegmentAudioDynamicCast.setKeepTone(keepTone);
                        }
                        C0SHN c0shn = param.LIZLLL;
                        if (c0shn != null) {
                            c0shn.LIZ(absSpeed, keepTone);
                        }
                        aLambdaS954S0100000_17.invoke(nLETrack, next);
                    }
                }
            }
            aLambdaS901S0100000_17.invoke(nLETrack);
        }
        LJJL(commitLevel, null);
    }

    public final NLETrackSlot LJJLIIIJL(C0SHL c0shl, C0MCZ c0mcz) {
        NLEResType nLEResType;
        int i = c0mcz.LIZ;
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentAudio nLESegmentAudio = new NLESegmentAudio();
        NLEResourceAV nLEResourceAV = new NLEResourceAV();
        nLEResourceAV.LJIILLIIL(c0shl.LIZ);
        if (c0shl.LJII) {
            nLEResType = NLEResType.RECORD;
        } else if (c0shl.LJIIIIZZ) {
            nLEResType = NLEResType.SOUND;
        } else {
            nLEResType = NLEResType.AUDIO;
        }
        nLEResourceAV.LJIJ(nLEResType);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j = i;
        nLEResourceAV.LJIIJJI(timeUnit.toMicros(j));
        nLEResourceAV.LJIILJJIL(c0shl.LIZIZ);
        nLESegmentAudio.setAVFile(nLEResourceAV);
        nLESegmentAudio.setTimeClipStart(c0shl.LJIIIZ);
        long micros = c0shl.LJIIJ;
        if (micros == 0) {
            micros = timeUnit.toMicros(j);
        }
        nLESegmentAudio.setTimeClipEnd(micros);
        nLESegmentAudio.setKeepTone(true);
        nLETrackSlot.LJLIIL(nLESegmentAudio);
        nLETrackSlot.LJJIJLIJ(c0shl.LIZLLL);
        if (c0shl.LJ != -2) {
            nLETrackSlot.LJJIII(Math.min(c0shl.LIZLLL + Math.min(c0shl.LJIIJ - c0shl.LJIIIZ, timeUnit.toMicros(j)), C722920SHf.LJIIJ(this.a).getDuration()));
        } else {
            nLETrackSlot.LJJIII(-2L);
        }
        String str = c0shl.LIZJ;
        if (str != null) {
            nLETrackSlot.setExtra("slot_extra_music_id", str);
        }
        return nLETrackSlot;
    }

    public final void LJJLIIIJJI(NLETrack nLETrack, NLETrackSlot nLETrackSlot) {
        NLETrackType nLETrackTypeLJIILJJIL = C722920SHf.LJIILJJIL(nLETrack);
        NLETrackType nLETrackType = NLETrackType.AUDIO;
        if (nLETrackTypeLJIILJJIL == nLETrackType && !Intrinsics.areEqual(nLETrack.getExtra("AudioTrackType"), "ORIGIN")) {
            long j = 1000;
            if (nLETrackSlot.LIZIZ() / j > this.a.getMainTrack().LIZLLL() / j) {
                nLETrackSlot.LJJIIJZLJL(this.a.getMainTrack().LIZLLL());
                nLETrackSlot.LJJIII(this.a.getMainTrack().LIZLLL());
            }
            int size = nLETrack.LJJLIIJ().size();
            int iIndexOf = nLETrack.LJJLIIJ().indexOf(nLETrackSlot);
            if (iIndexOf >= 0 && iIndexOf < size - 1) {
                if (nLETrackSlot.LIZLLL() > nLETrack.LJJLIIJ().get(iIndexOf + 1).LJ()) {
                    int size2 = C722920SHf.LJIIJ(this.a).LJJLIIIJL().size();
                    NLEModel nleModel = C722920SHf.LJIIJ(this.a);
                    Intrinsics.checkNotNullParameter(nleModel, "nleModel");
                    nLETrack.LJL(nLETrackSlot);
                    if (Intrinsics.areEqual(nLETrack.getExtra("AudioTrackType"), "BGM")) {
                        nLETrack.setExtra("AudioTrackType", "EDITOR_MUSIC");
                    }
                    NLETrack nLETrack2 = new NLETrack();
                    nLETrack2.LJLIL(false);
                    C721520SBv.LJIJJLI(nLETrack2, "audio");
                    nLETrack2.LJLIIL(nLETrackType);
                    nLETrack2.LJJIIJ(size2);
                    nLETrack2.setExtra("AudioTrackType", "EDITOR_MUSIC");
                    nLETrack2.LJJJJ(nLETrackSlot);
                    nLETrack2.setExtra("track_layer", String.valueOf(size2));
                    List<NLETrack> listLJFF = C721520SBv.LJFF(nleModel);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLJFF) {
                        if (((NLETimeSpaceNode) obj).LIZJ() >= size2) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) it.next();
                            nLETimeSpaceNode.LJJIIJ(nLETimeSpaceNode.LIZJ() + 1);
                        }
                    }
                    nleModel.LJJJI(nLETrack2);
                    C722920SHf.LJIJI(this.a, "select_slot_event", new C0SNK(nLETrackSlot, 0, null, 14));
                }
            }
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast != null) {
                long j2 = 2;
                if (nLESegmentAudioDynamicCast.getFadeInLength() > nLETrackSlot.getDuration() / j2) {
                    nLESegmentAudioDynamicCast.setFadeInLength(nLETrackSlot.getDuration() / j2);
                }
                if (nLESegmentAudioDynamicCast.getFadeOutLength() > nLETrackSlot.getDuration() / j2) {
                    nLESegmentAudioDynamicCast.setFadeOutLength(nLETrackSlot.getDuration() / j2);
                }
            }
        }
    }

    @Override // X.InterfaceC722990SHm
    public final boolean LJJJJIZL(C0SHL param, int i, CommitLevel commitLevel) {
        NLEResType nLEResType;
        long j;
        Intrinsics.checkNotNullParameter(param, "param");
        C0MCY c0mcy = C0MCY.LIZ;
        C0MCZ c0mczLIZIZ = C0MCY.LIZIZ(param.LIZIZ);
        if (c0mczLIZIZ == null) {
            C721270SAw.LJFF("Invalid audio file path");
            return false;
        }
        int i2 = c0mczLIZIZ.LIZ;
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIL(false);
        nLETrack.LJJIIJ(C721520SBv.LIZLLL(param.LIZLLL, LJJIIJZLJL()));
        C721520SBv.LJIJJLI(nLETrack, "audio");
        nLETrack.LJLIIL(NLETrackType.AUDIO);
        nLETrack.setExtra("music_name", param.LIZ);
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentAudio nLESegmentAudio = new NLESegmentAudio();
        NLEResourceAV nLEResourceAV = new NLEResourceAV();
        nLEResourceAV.LJIILLIIL(param.LIZ);
        if (param.LJII) {
            nLEResType = NLEResType.RECORD;
        } else if (param.LJIIIIZZ) {
            nLEResType = NLEResType.SOUND;
        } else {
            nLEResType = NLEResType.AUDIO;
        }
        nLEResourceAV.LJIJ(nLEResType);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j2 = i2;
        nLEResourceAV.LJIIJJI(timeUnit.toMicros(j2));
        nLEResourceAV.LJIILJJIL(param.LIZIZ);
        nLESegmentAudio.setAVFile(nLEResourceAV);
        nLESegmentAudio.setTimeClipStart(param.LJIIIZ);
        long micros = param.LJIIJ;
        if (micros == 0) {
            micros = timeUnit.toMicros(j2);
        }
        nLESegmentAudio.setTimeClipEnd(micros);
        nLESegmentAudio.setKeepTone(true);
        nLETrackSlot.LJLIIL(nLESegmentAudio);
        nLETrackSlot.LJJIJLIJ(param.LIZLLL);
        String str = param.LIZJ;
        if (str != null) {
            nLETrackSlot.setExtra("slot_extra_music_id", str);
        }
        C722920SHf.LJIJJ(this.a, "selected_audio_track_slot", nLETrackSlot);
        nLETrack.LJJJJ(nLETrackSlot);
        LJJIIJZLJL().LJJJI(nLETrack);
        this.a.getMainTrack().LJLJJI();
        LJJL(commitLevel, null);
        InterfaceC723030SHq interfaceC723030SHq = this.f;
        TimeUnit timeUnit2 = TimeUnit.MICROSECONDS;
        if (i == 0) {
            j = param.LIZLLL;
        } else {
            j = param.LIZLLL + (i2 * 1000);
        }
        interfaceC723030SHq.LIZLLL(timeUnit2.toMillis(j), Boolean.valueOf(param.LJI), null);
        return true;
    }

    @Override // X.InterfaceC722990SHm
    public final boolean LJJJJLI(C0SHL param, int i, CommitLevel commitLevel) {
        long j;
        Intrinsics.checkNotNullParameter(param, "param");
        if (LJJLIIIJ() == null || LJJLIIIJILLIZJL() == null || !C721520SBv.LJIIJJI(LJJLIIIJ())) {
            return false;
        }
        C0MCY c0mcy = C0MCY.LIZ;
        C0MCZ c0mczLIZIZ = C0MCY.LIZIZ(param.LIZIZ);
        if (c0mczLIZIZ == null) {
            C721270SAw.LJFF("Invalid audio file path");
            return false;
        }
        int i2 = c0mczLIZIZ.LIZ;
        NLETrack nLETrackLJJLIIIJ = LJJLIIIJ();
        if (nLETrackLJJLIIIJ != null) {
            nLETrackLJJLIIIJ.setExtra("music_name", param.LIZ);
            nLETrackLJJLIIIJ.setExtra("AudioTrackType", param.LJIIJJI);
        }
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        if (nLETrackSlotLJJLIIIJILLIZJL != null) {
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast != null) {
                nLESegmentAudioDynamicCast.getAVFile().LJIILLIIL(param.LIZ);
                NLEResourceAV aVFile = nLESegmentAudioDynamicCast.getAVFile();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                long j2 = i2;
                aVFile.LJIIJJI(timeUnit.toMicros(j2));
                nLESegmentAudioDynamicCast.getAVFile().LJIILJJIL(param.LIZIZ);
                nLESegmentAudioDynamicCast.setTimeClipStart(param.LJIIIZ);
                long micros = param.LJIIJ;
                if (micros == 0) {
                    micros = timeUnit.toMicros(j2);
                }
                nLESegmentAudioDynamicCast.setTimeClipEnd(micros);
                nLESegmentAudioDynamicCast.setAbsSpeed(1.0f);
                nLESegmentAudioDynamicCast.setKeepTone(true);
                nLESegmentAudioDynamicCast.setVolume(1.0f);
                nLESegmentAudioDynamicCast.setFadeInLength(0L);
                nLESegmentAudioDynamicCast.setFadeOutLength(0L);
            }
            long micros2 = param.LJIIJ;
            if (micros2 == 0) {
                micros2 = TimeUnit.MILLISECONDS.toMicros(i2);
                j = param.LJIIIZ;
            } else {
                j = param.LJIIIZ;
            }
            long j3 = micros2 - j;
            long jLJIIJJI = nLETrackSlotLJJLIIIJILLIZJL.LJIIJJI() + j3;
            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
            long j4 = i2;
            if (j3 > timeUnit2.toMicros(j4)) {
                jLJIIJJI = nLETrackSlotLJJLIIIJILLIZJL.LJIIJJI() + timeUnit2.toMicros(j4);
            }
            long j5 = param.LJFF;
            if (j5 > 0 && j3 > j5) {
                jLJIIJJI = nLETrackSlotLJJLIIIJILLIZJL.LJIIJJI() + param.LJFF;
            }
            nLETrackSlotLJJLIIIJILLIZJL.LJJIII(jLJIIJJI);
            String str = param.LIZJ;
            if (str != null) {
                nLETrackSlotLJJLIIIJILLIZJL.setExtra("slot_extra_music_id", str);
            }
        }
        LJJL(commitLevel, null);
        C722920SHf.LJIJJ(this.a, "selected_audio_track_slot", LJJLIIIJILLIZJL());
        return true;
    }

    @Override // X.InterfaceC722990SHm
    public final boolean LJJJLIIL(C0SHL param, int i, CommitLevel commitLevel) {
        long j;
        Intrinsics.checkNotNullParameter(param, "param");
        int size = C721520SBv.LJFF(C722920SHf.LJIIJ(this.a)).size();
        C0MCY c0mcy = C0MCY.LIZ;
        C0MCZ c0mczLIZIZ = C0MCY.LIZIZ(param.LIZIZ);
        if (c0mczLIZIZ == null) {
            C721270SAw.LJFF("Invalid audio file path");
            return false;
        }
        int i2 = c0mczLIZIZ.LIZ;
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIL(false);
        nLETrack.LJJIIJ(size);
        C721520SBv.LJIJJLI(nLETrack, "audio");
        nLETrack.LJLIIL(NLETrackType.AUDIO);
        nLETrack.setExtra("music_name", param.LIZ);
        nLETrack.setExtra("AudioTrackType", param.LJIIJJI);
        NLETrackSlot nLETrackSlotLJJLIIIJL = LJJLIIIJL(param, c0mczLIZIZ);
        nLETrack.LJJJJ(nLETrackSlotLJJLIIIJL);
        LJJIIJZLJL().LJJJI(nLETrack);
        this.a.getMainTrack().LJLJJI();
        LJJL(commitLevel, null);
        C722920SHf.LJIJJ(this.a, "selected_audio_track_slot", nLETrackSlotLJJLIIIJL);
        InterfaceC723030SHq interfaceC723030SHq = this.f;
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        if (i == 0) {
            j = param.LIZLLL;
        } else {
            j = param.LIZLLL + (i2 * 1000);
        }
        interfaceC723030SHq.seek(timeUnit.toMillis(j));
        return true;
    }

    @Override // X.InterfaceC722990SHm
    public final boolean LJJJJL(C0SHL param, int i, CommitLevel commitLevel) {
        long jLIZIZ;
        Object next;
        long j;
        Intrinsics.checkNotNullParameter(param, "param");
        C0MCY c0mcy = C0MCY.LIZ;
        C0MCZ c0mczLIZIZ = C0MCY.LIZIZ(param.LIZIZ);
        if (c0mczLIZIZ == null) {
            C721270SAw.LJFF("Invalid audio file path");
            return false;
        }
        NLETrackSlot nLETrackSlotLJJLIIIJL = LJJLIIIJL(param, c0mczLIZIZ);
        if (nLETrackSlotLJJLIIIJL.LIZIZ() == -2) {
            jLIZIZ = LJJIIJZLJL().getDuration();
        } else {
            jLIZIZ = nLETrackSlotLJJLIIIJL.LIZIZ();
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = C722920SHf.LJIIJ(this.a).LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next2 = it.next();
            if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"EDITOR_MUSIC", "BGM"}).contains(next2.getExtra("AudioTrackType"))) {
                arrayList.add(next2);
            }
        }
        Iterator it2 = arrayList.iterator();
        loop1: while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) next).LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                for (Object obj : CollectionsKt___CollectionsKt.sortedWith(arrayListLJJLIIIJLLLLLLLZ, new AComparatorS67S0000000_13(23))) {
                    NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) obj;
                    long jLJ = nLETimeSpaceNode.LJ();
                    long jLIZLLL = nLETimeSpaceNode.LIZLLL();
                    long jLJIIJJI = nLETrackSlotLJJLIIIJL.LJIIJJI();
                    if ((jLJ <= jLJIIJJI && jLJIIJJI < jLIZLLL) || ((jLIZIZ > nLETimeSpaceNode.LJ() && jLIZIZ <= nLETimeSpaceNode.LIZLLL()) || (nLETrackSlotLJJLIIIJL.LJIIJJI() <= nLETimeSpaceNode.LJ() && jLIZIZ >= nLETimeSpaceNode.LIZLLL()))) {
                        if (obj == null) {
                            break;
                        }
                    }
                }
                break loop1;
            }
            next = null;
            break;
        }
        NLETrack nLETrack = (NLETrack) next;
        if (nLETrack != null) {
            nLETrackSlotLJJLIIIJL.LJJIII(jLIZIZ);
            nLETrack.setExtra("AudioTrackType", "EDITOR_MUSIC");
        } else {
            nLETrack = new NLETrack();
            nLETrack.LJLIL(false);
            nLETrack.LJJIIJ(C721520SBv.LJFF(C722920SHf.LJIIJ(this.a)).size());
            C721520SBv.LJIJJLI(nLETrack, "audio");
            nLETrack.LJLIIL(NLETrackType.AUDIO);
            nLETrack.setExtra("music_name", param.LIZ);
            nLETrack.setExtra("AudioTrackType", param.LJIIJJI);
            LJJIIJZLJL().LJJJI(nLETrack);
            this.a.getMainTrack().LJLJJI();
        }
        nLETrack.LJJJJ(nLETrackSlotLJJLIIIJL);
        LJJL(commitLevel, null);
        C722920SHf.LJIJJ(this.a, "selected_audio_track_slot", nLETrackSlotLJJLIIIJL);
        int i2 = c0mczLIZIZ.LIZ;
        InterfaceC723030SHq interfaceC723030SHq = this.f;
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        if (i == 0) {
            j = param.LIZLLL;
        } else {
            j = (i2 * 1000) + param.LIZLLL;
        }
        interfaceC723030SHq.seek(timeUnit.toMillis(j));
        return true;
    }
}
