package com.ss.android.ugc.aweme.davinci.stickpoint;

import X.InterfaceC720200S6t;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.nle.editor_jni.INLERhythmPointRuntime;
import com.bytedance.ies.nle.editor_jni.NLEAlgorithmPath;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.davinci.stickpoint.AdvancedStickPointPresenter;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointAlgorithmHandler;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AdvancedStickPointPresenter {
    public final FragmentActivity LIZ;
    public final Lazy LIZIZ;
    public final StickPointAlgorithmHandler LIZJ;
    public AVMusic LIZLLL;

    public final NLEEditorContext LIZ() {
        return (NLEEditorContext) this.LIZIZ.getValue();
    }

    public AdvancedStickPointPresenter(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 66));
        StickPointAlgorithmHandler stickPointAlgorithmHandler = new StickPointAlgorithmHandler();
        this.LIZJ = stickPointAlgorithmHandler;
        stickPointAlgorithmHandler.LIZ = new InterfaceC720200S6t() { // from class: X.0SAY
            @Override // X.InterfaceC720200S6t
            public final Object LIZ(String str, int i, int i2, VEAlgorithmPath vEAlgorithmPath, Continuation<? super Integer> continuation) {
                return Boxing.boxInt(-1);
            }

            @Override // X.InterfaceC720200S6t
            public final int LIZIZ(String audioPath, int i, int i2, VEAlgorithmPath veAlgorithmPath, String str) {
                String str2;
                String str3;
                String musicId;
                String musicId2;
                NLETrackSlot next;
                String str4;
                int iLJLIIL;
                NLETrack next2;
                ArrayList<NLETrackSlot> arrayListLJJLIIJ;
                NLETrackSlot nLETrackSlot;
                NLESegmentAudio nLESegmentAudioDynamicCast;
                Intrinsics.checkNotNullParameter(audioPath, "audioPath");
                Intrinsics.checkNotNullParameter(veAlgorithmPath, "veAlgorithmPath");
                AdvancedStickPointPresenter advancedStickPointPresenter = this.LIZ;
                advancedStickPointPresenter.getClass();
                C0MCY c0mcy = C0MCY.LIZ;
                C0MCZ c0mczLIZIZ = C0MCY.LIZIZ(audioPath);
                if (c0mczLIZIZ == null) {
                    C721270SAw.LJFF("Invalid audio file path");
                } else {
                    int i3 = c0mczLIZIZ.LIZ;
                    NLETrack nLETrack = new NLETrack();
                    nLETrack.LJLIL(false);
                    nLETrack.LJJIIJ(0);
                    C721520SBv.LJIJJLI(nLETrack, "audio");
                    nLETrack.LJLIIL(NLETrackType.AUDIO);
                    AVMusic aVMusic = advancedStickPointPresenter.LIZLLL;
                    if (aVMusic != null) {
                        str2 = aVMusic.musicName;
                    } else {
                        str2 = null;
                    }
                    nLETrack.setExtra("music_name", str2);
                    C712030Rpe.LJIL(nLETrack, "BGM");
                    NLETrackSlot nLETrackSlot2 = new NLETrackSlot();
                    NLESegmentAudio nLESegmentAudio = new NLESegmentAudio();
                    NLEResourceAV nLEResourceAV = new NLEResourceAV();
                    AVMusic aVMusic2 = advancedStickPointPresenter.LIZLLL;
                    if (aVMusic2 != null) {
                        str3 = aVMusic2.musicName;
                    } else {
                        str3 = null;
                    }
                    nLEResourceAV.LJIILLIIL(str3);
                    nLEResourceAV.LJIJ(NLEResType.ALGORITHM_AUDIO);
                    nLEResourceAV.LJIIJJI(TimeUnit.MILLISECONDS.toMicros(i3));
                    nLEResourceAV.LJIILJJIL(audioPath);
                    nLESegmentAudio.setAVFile(nLEResourceAV);
                    nLESegmentAudio.setTimeClipStart(i * 1000);
                    nLESegmentAudio.setTimeClipEnd(i2 * 1000);
                    nLESegmentAudio.setVolume(1.0f);
                    nLESegmentAudio.setKeepTone(true);
                    nLESegmentAudio.setRepeatCount(NLESegmentAudio.getREPEAT_NORMAL());
                    nLESegmentAudio.setSpeed(1.0f);
                    nLETrackSlot2.LJLIIL(nLESegmentAudio);
                    nLETrackSlot2.LJJIJLIJ(0L);
                    nLETrackSlot2.LJJIII(-2L);
                    AVMusic aVMusic3 = advancedStickPointPresenter.LIZLLL;
                    if (aVMusic3 != null) {
                        musicId = aVMusic3.getMusicId();
                    } else {
                        musicId = null;
                    }
                    nLETrackSlot2.setExtra("slot_extra_music_id", musicId);
                    AVMusic aVMusic4 = advancedStickPointPresenter.LIZLLL;
                    if (aVMusic4 != null) {
                        musicId2 = aVMusic4.getMusicId();
                    } else {
                        musicId2 = null;
                    }
                    nLETrackSlot2.setExtra("d_bgmId", musicId2);
                    Pair<Integer, NLETrack> pairLJJIJLIJ = advancedStickPointPresenter.LIZ().getEditor().LJJIJLIJ(str);
                    if (pairLJJIJLIJ != null) {
                        if (pairLJJIJLIJ.getSecond().LJJLIIIJLLLLLLLZ().size() <= 1) {
                            advancedStickPointPresenter.LIZ().getEditor().LJJJJJ();
                            C712030Rpe.LJIL(pairLJJIJLIJ.getSecond(), "BGM");
                            NLETrack second = pairLJJIJLIJ.getSecond();
                            AVMusic aVMusic5 = advancedStickPointPresenter.LIZLLL;
                            if (aVMusic5 != null) {
                                str4 = aVMusic5.musicName;
                            } else {
                                str4 = null;
                            }
                            second.setExtra("music_name", str4);
                            advancedStickPointPresenter.LIZ().getEditor().LJIIL(pairLJJIJLIJ.getSecond(), nLETrackSlot2);
                        } else {
                            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = pairLJJIJLIJ.getSecond().LJJLIIIJLLLLLLLZ();
                            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                            Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    NLETrackSlot nLETrackSlot3 = next;
                                    String extra = nLETrackSlot3.getExtra("slot_extra_music_id");
                                    if (extra == null) {
                                        extra = nLETrackSlot3.getExtra("d_bgmId");
                                    }
                                    if (Intrinsics.areEqual(extra, str)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            pairLJJIJLIJ.getSecond().LJL(next);
                            nLETrack.LJJJJ(nLETrackSlot2);
                            ArrayList<NLETrack> arrayListLJJLIIIJL = C722920SHf.LJIIJ(advancedStickPointPresenter.LIZ()).LJJLIIIJL();
                            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                            Iterator<NLETrack> it2 = arrayListLJJLIIIJL.iterator();
                            while (it2.hasNext()) {
                                NLETrack next3 = it2.next();
                                next3.LJJIIJ(next3.LIZJ() + 1);
                            }
                            C722920SHf.LJIIJ(advancedStickPointPresenter.LIZ()).LJJJI(nLETrack);
                        }
                    } else {
                        nLETrack.LJJJJ(nLETrackSlot2);
                        ArrayList<NLETrack> arrayListLJJLIIIJL2 = C722920SHf.LJIIJ(advancedStickPointPresenter.LIZ()).LJJLIIIJL();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
                        Iterator<NLETrack> it3 = arrayListLJJLIIIJL2.iterator();
                        while (it3.hasNext()) {
                            NLETrack next4 = it3.next();
                            next4.LJJIIJ(next4.LIZJ() + 1);
                        }
                        C722920SHf.LJIIJ(advancedStickPointPresenter.LIZ()).LJJJI(nLETrack);
                    }
                }
                AdvancedStickPointPresenter advancedStickPointPresenter2 = this.LIZ;
                if (!advancedStickPointPresenter2.LIZ().getHasInitialized()) {
                    iLJLIIL = -10008;
                } else {
                    INLERhythmPointRuntime iNLERhythmPointRuntimeLJIIJJI = advancedStickPointPresenter2.LIZ().getNleSession().LJIIJJI();
                    NLEAlgorithmPath nLEAlgorithmPath = new NLEAlgorithmPath();
                    String veBeatsPath = veAlgorithmPath.getVeBeatsPath();
                    String str5 = "";
                    if (veBeatsPath == null) {
                        veBeatsPath = "";
                    }
                    nLEAlgorithmPath.LJIIIIZZ(veBeatsPath);
                    String downBeatsPath = veAlgorithmPath.getDownBeatsPath();
                    if (downBeatsPath == null) {
                        downBeatsPath = "";
                    }
                    nLEAlgorithmPath.LJIIIZ(downBeatsPath);
                    String noStrengthBeatsPath = veAlgorithmPath.getNoStrengthBeatsPath();
                    if (noStrengthBeatsPath == null) {
                        noStrengthBeatsPath = "";
                    }
                    nLEAlgorithmPath.LJIIL(noStrengthBeatsPath);
                    String onlineBeatsPath = veAlgorithmPath.getOnlineBeatsPath();
                    if (onlineBeatsPath == null) {
                        onlineBeatsPath = "";
                    }
                    nLEAlgorithmPath.LJIILIIL(onlineBeatsPath);
                    String manMadePath = veAlgorithmPath.getManMadePath();
                    if (manMadePath != null) {
                        str5 = manMadePath;
                    }
                    nLEAlgorithmPath.LJIIJ(str5);
                    nLEAlgorithmPath.LJIIJJI(veAlgorithmPath.getMode());
                    nLEAlgorithmPath.LJIILJJIL(veAlgorithmPath.getType());
                    iLJLIIL = iNLERhythmPointRuntimeLJIIJJI.LJLIIL(audioPath, i, i2, nLEAlgorithmPath);
                }
                ArrayList<NLETrack> arrayListLJJLIIIJL3 = C722920SHf.LJIIJ(this.LIZ.LIZ()).LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL3, "getTracks(...)");
                Iterator<NLETrack> it4 = arrayListLJJLIIIJL3.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next2 = it4.next();
                        NLETrack nLETrack2 = next2;
                        Intrinsics.checkNotNull(nLETrack2);
                        if (C721520SBv.LJIIL(nLETrack2)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                NLETrack nLETrack3 = next2;
                if (nLETrack3 != null && (arrayListLJJLIIJ = nLETrack3.LJJLIIJ()) != null && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ)) != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL())) != null) {
                    nLESegmentAudioDynamicCast.setTimeClipEnd(nLESegmentAudioDynamicCast.getResource().getDuration());
                }
                C722920SHf.LJ(this.LIZ.LIZ());
                return iLJLIIL;
            }
        };
    }
}
