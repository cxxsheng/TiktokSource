package com.ss.android.ugc.aweme.davinci.stickpoint;

import X.C0SL0;
import X.C0SNK;
import X.C721120SAh;
import X.C721520SBv;
import X.C722920SHf;
import X.InterfaceC546680LPj;
import Y.ACallableS26S0110000_17;
import Y.AContinuationS664S0100000_13;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.ies.nle.editor_jni.NLEClipAlgorithmParam;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.davinci.stickpoint.AdvancedStickPointNLEHandler;
import com.ss.android.ugc.aweme.davinci.stickpoint.AdvancedStickPointPresenter;
import com.ss.android.ugc.aweme.davinci.stickpoint.AdvancedStickPointPresenter$startDefaultStickPoint$1;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointAlgorithmHandler;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes10.dex */
public final class AdvancedStickPointNLEHandler {
    public final FragmentActivity LIZ;
    public final Lazy LIZIZ;
    public final CompositeDisposable LIZJ;
    public final Lazy LIZLLL;

    public final NLEEditorContext LIZJ() {
        return (NLEEditorContext) this.LIZIZ.getValue();
    }

    public final void LIZIZ() {
        LIZLLL(C722920SHf.LJIIJ(LIZJ()));
        ArrayList<NLETrackSlot> arrayListLJJLIIJ = LIZJ().getMainTrack().LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
        C722920SHf.LJIJI(LIZJ(), "select_slot_and_seek_to_start", new C0SNK((NLETrackSlot) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIJ), 1, null, 10));
    }

    public final void LIZ() {
        NLETrack next;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        NLEModel nLEModelLJIIJ = C722920SHf.LJIIJ(LIZJ());
        C721120SAh.LJ(false, C722920SHf.LJIIJ(LIZJ()));
        LIZLLL(nLEModelLJIIJ);
        if (!EnableEditKitAudio.LIZ() || !((Boolean) C722920SHf.LJIIL(LIZJ(), "click_audio_mute_by_user_event", Boolean.FALSE)).booleanValue()) {
            LIZJ().getEditor().LJJIII(false, CommitLevel.COMMIT);
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJIIJ.LJJLIIIJL();
        if (arrayListLJJLIIIJL != null) {
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    NLETrack nLETrack = next;
                    Intrinsics.checkNotNull(nLETrack);
                    if (C721520SBv.LJIIL(nLETrack)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NLETrack nLETrack2 = next;
            if (nLETrack2 != null && (arrayListLJJLIIJ = nLETrack2.LJJLIIJ()) != null && CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ) != null) {
                if (EnableEditKitAudio.LIZ()) {
                    C721120SAh.LJIIIZ(nLEModelLJIIJ);
                } else {
                    C721120SAh.LJII(nLEModelLJIIJ);
                }
                C721120SAh.LIZLLL(nLEModelLJIIJ);
            }
        }
        Iterator<T> it2 = C721520SBv.LJFF(nLEModelLJIIJ).iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it3.hasNext()) {
                NLETrackSlot next2 = it3.next();
                if (next2.hasExtra("audio_stick_points")) {
                    next2.removeExtraWithKey("audio_stick_points");
                }
            }
        }
        C721120SAh.LJFF(nLEModelLJIIJ);
        ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = LIZJ().getMainTrack().LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "getSortedSlots(...)");
        C722920SHf.LJIJI(LIZJ(), "select_slot_and_seek_to_start", new C0SNK((NLETrackSlot) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIJ2), 1, null, 10));
    }

    public AdvancedStickPointNLEHandler(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 65));
        this.LIZJ = new CompositeDisposable();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 64));
    }

    public static void LIZLLL(NLEModel nLEModel) {
        int i;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLEModel.LJJJLL().LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            NLETrackSlot next = it.next();
            if (nLEModel.LJJJLL().LJJLIIJ().contains(next) && next.hasExtra("split_ref_name")) {
                String extra = next.getExtra("split_ref_name");
                ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nLEModel.LJJJLL().LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "getSortedSlots(...)");
                ArrayList arrayList = new ArrayList();
                Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ2.iterator();
                while (it2.hasNext()) {
                    NLETrackSlot next2 = it2.next();
                    if (nLEModel.LJJJLL().LJJLIIJ().indexOf(next2) > nLEModel.LJJJLL().LJJLIIJ().indexOf(next)) {
                        arrayList.add(next2);
                    }
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    NLETrackSlot nLETrackSlot = (NLETrackSlot) it3.next();
                    if (nLETrackSlot.hasExtra("split_ref_name") && Intrinsics.areEqual(nLETrackSlot.getExtra("split_ref_name"), extra)) {
                        nLEModel.LJJJLL().LJL(nLETrackSlot);
                    }
                }
            }
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIJ3 = nLEModel.LJJJLL().LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ3, "getSortedSlots(...)");
        Iterator<NLETrackSlot> it4 = arrayListLJJLIIJ3.iterator();
        while (it4.hasNext()) {
            NLETrackSlot next3 = it4.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NLETrackSlot nLETrackSlot2 = next3;
            NLETrackSlot nLETrackSlot3 = new NLETrackSlot();
            NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
            NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot2.LJJLIIIJILLIZJL());
            nLESegmentVideo.setCanvasStyle(nLESegmentVideoDynamicCast.getCanvasStyle());
            nLESegmentVideo.setAVFile(NLEResourceAV.LJIJJ(nLESegmentVideoDynamicCast.getResource().deepClone()));
            nLESegmentVideo.setTimeClipStart(0L);
            nLESegmentVideo.setTimeClipEnd(nLESegmentVideo.getTimeClipStart() + nLESegmentVideoDynamicCast.getResource().getDuration());
            nLETrackSlot3.LJLIIL(nLESegmentVideo);
            ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJLLLLLLLZ = nLETrackSlot2.LJJLIIIJLLLLLLLZ();
            if (arrayListLJJLIIIJLLLLLLLZ != null) {
                Iterator<NLERefactoredComposerFilter> it5 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it5.hasNext()) {
                    NLERefactoredComposerFilter nLERefactoredComposerFilterLJJJI = NLERefactoredComposerFilter.LJJJI(it5.next().deepClone(true));
                    if (nLERefactoredComposerFilterLJJJI != null) {
                        nLETrackSlot3.LJJJJ(nLERefactoredComposerFilterLJJJI);
                    }
                }
            }
            ArrayList<String> extraKeys = nLETrackSlot2.getExtraKeys();
            Intrinsics.checkNotNullExpressionValue(extraKeys, "getExtraKeys(...)");
            Iterator<String> it6 = extraKeys.iterator();
            while (it6.hasNext()) {
                String next4 = it6.next();
                nLETrackSlot3.setExtra(next4, nLETrackSlot2.getExtra(next4));
            }
            nLEModel.LJJJLL().LJL(nLETrackSlot2);
            nLEModel.LJJJLL().LJJJJJ(nLETrackSlot3, i);
            i = i2;
        }
    }

    public static void LJ(final AdvancedStickPointNLEHandler advancedStickPointNLEHandler, final AVMusic aVMusic, final C0SL0 c0sl0, int i) {
        if ((i & 4) != 0) {
            c0sl0 = null;
        }
        advancedStickPointNLEHandler.getClass();
        if (aVMusic != null) {
            final int i2 = 0;
            Task.call(new ACallableS26S0110000_17(advancedStickPointNLEHandler, 0)).continueWith(new AContinuationS664S0100000_13(new InterfaceC546680LPj(advancedStickPointNLEHandler, i2, c0sl0) { // from class: X.0S6p
                public final /* synthetic */ AdvancedStickPointNLEHandler LIZIZ;
                public final /* synthetic */ InterfaceC546680LPj LIZJ;

                @Override // X.InterfaceC546680LPj
                public final void onFailed() {
                    String musicId = this.LIZ.getMusicId();
                    Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                    AdvancedEditMobHelperKt.LJJJJJL(2, 0, musicId);
                }

                @Override // X.InterfaceC546680LPj
                public final void LIZ(int i3) {
                    final AdvancedStickPointNLEHandler advancedStickPointNLEHandler2 = this.LIZIZ;
                    AVMusic aVMusic2 = this.LIZ;
                    final InterfaceC546680LPj interfaceC546680LPj = this.LIZJ;
                    advancedStickPointNLEHandler2.getClass();
                    CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
                    Disposable disposableLIZJ = C1879590yu2.LIZJ(advancedStickPointNLEHandler2.LIZ, aVMusic2, new InterfaceC1879520ytv() { // from class: X.0S6o
                        @Override // X.InterfaceC1879520ytv
                        public final void LIZIZ(AVMusic aVMusic3, boolean z) {
                            String musicId;
                            if (!z) {
                                if (aVMusic3 == null || (musicId = aVMusic3.getMusicId()) == null) {
                                    musicId = "";
                                }
                                AdvancedEditMobHelperKt.LJJJJJL(1, 0, musicId);
                            }
                        }

                        @Override // X.InterfaceC1879520ytv
                        public final void LIZ(final AVMusic aVMusic3, boolean z) {
                            String musicId;
                            String str = "";
                            if (z) {
                                final AdvancedStickPointPresenter advancedStickPointPresenter = (AdvancedStickPointPresenter) advancedStickPointNLEHandler2.LIZLLL.getValue();
                                final InterfaceC546680LPj interfaceC546680LPj2 = interfaceC546680LPj;
                                advancedStickPointPresenter.LIZLLL = aVMusic3;
                                advancedStickPointPresenter.LIZJ.LIZIZ = aVMusic3;
                                if (aVMusic3 != null) {
                                    if (aVMusic3.getStickPointMusicAlg() == null) {
                                        String musicId2 = aVMusic3.getMusicId();
                                        if (musicId2 != null) {
                                            str = musicId2;
                                        }
                                    } else {
                                        String strLJFF = C1900810zSG.LJFF(aVMusic3);
                                        if (!C720120S6l.LIZ(strLJFF) && !FileUtils.LIZJ(strLJFF)) {
                                            String musicId3 = aVMusic3.getMusicId();
                                            Intrinsics.checkNotNullExpressionValue(musicId3, "<get-musicId>(...)");
                                            AdvancedEditMobHelperKt.LJJJJJL(5, 0, musicId3);
                                            return;
                                        } else {
                                            advancedStickPointPresenter.LIZJ.getClass();
                                            VEAlgorithmPath vEAlgorithmPathLIZIZ = StickPointAlgorithmHandler.LIZIZ(aVMusic3);
                                            String musicId4 = aVMusic3.getMusicId();
                                            Intrinsics.checkNotNullExpressionValue(musicId4, "<get-musicId>(...)");
                                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AdvancedStickPointPresenter$startDefaultStickPoint$1(advancedStickPointPresenter, aVMusic3, vEAlgorithmPathLIZIZ, 0, 0, musicId4, new InterfaceC546680LPj() { // from class: X.0SAg
                                                public final /* synthetic */ int LIZJ = 0;

                                                @Override // X.InterfaceC546680LPj
                                                public final void onFailed() {
                                                    InterfaceC546680LPj interfaceC546680LPj3 = interfaceC546680LPj2;
                                                    if (interfaceC546680LPj3 != null) {
                                                        interfaceC546680LPj3.onFailed();
                                                    }
                                                }

                                                @Override // X.InterfaceC546680LPj
                                                public final void LIZ(int i4) {
                                                    NLETrack next;
                                                    ArrayList<NLETrackSlot> arrayListLJJLIIJ;
                                                    NLETrack next2;
                                                    NLESegmentVideo nLESegmentVideoDynamicCast;
                                                    AdvancedStickPointPresenter advancedStickPointPresenter2 = advancedStickPointPresenter;
                                                    int i5 = this.LIZJ;
                                                    ArrayList<NLEClipAlgorithmParam> arrayListLJI = advancedStickPointPresenter2.LIZ().getNleSession().LJIIJJI().LJI();
                                                    Intrinsics.checkNotNullExpressionValue(arrayListLJI, "getAllVideoRangeData(...)");
                                                    if (C676810QZw.LIZ(arrayListLJI)) {
                                                        advancedStickPointPresenter2.LIZ().getPlayer().seek(0L);
                                                    } else {
                                                        Iterator<NLEClipAlgorithmParam> it = arrayListLJI.iterator();
                                                        while (it.hasNext()) {
                                                            it.next();
                                                        }
                                                        ArrayList<NLETrack> arrayListLJJLIIIJL = C722920SHf.LJIIJ(advancedStickPointPresenter2.LIZ()).LJJLIIIJL();
                                                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                                                        Iterator<NLETrack> it2 = arrayListLJJLIIIJL.iterator();
                                                        while (true) {
                                                            if (it2.hasNext()) {
                                                                next = it2.next();
                                                                if (next.LJJLIIIJ()) {
                                                                    break;
                                                                }
                                                            } else {
                                                                next = null;
                                                                break;
                                                            }
                                                        }
                                                        NLETrack nLETrack = next;
                                                        if (nLETrack != null) {
                                                            arrayListLJJLIIJ = nLETrack.LJJLIIJ();
                                                        } else {
                                                            arrayListLJJLIIJ = null;
                                                        }
                                                        if (arrayListLJJLIIJ != null) {
                                                            Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ.iterator();
                                                            long jLIZIZ = 0;
                                                            int i6 = 0;
                                                            while (it3.hasNext()) {
                                                                NLETrackSlot next3 = it3.next();
                                                                int i7 = i6 + 1;
                                                                if (i6 < 0) {
                                                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                                }
                                                                NLETrackSlot nLETrackSlot = next3;
                                                                Iterator<NLEClipAlgorithmParam> it4 = arrayListLJI.iterator();
                                                                while (it4.hasNext()) {
                                                                    NLEClipAlgorithmParam next4 = it4.next();
                                                                    if (next4.LIZIZ() == i6) {
                                                                        NLEResType nLEResTypeLJIIIIZZ = nLETrackSlot.LJJLIIIJILLIZJL().getResource().LJIIIIZZ();
                                                                        NLEResType nLEResType = NLEResType.IMAGE;
                                                                        if (nLEResTypeLJIIIIZZ == nLEResType) {
                                                                            nLETrackSlot.LJJII(Math.max(nLETrackSlot.getDuration(), 1000 * next4.LIZJ()));
                                                                            nLETrackSlot.LJJLIIIJILLIZJL().getResource().LJIIJJI(nLETrackSlot.getDuration());
                                                                        }
                                                                        if (i5 != 0) {
                                                                            if (i5 == 1 && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL())) != null) {
                                                                                long j = 1000;
                                                                                nLESegmentVideoDynamicCast.setTimeClipStart(next4.LJ() * j);
                                                                                nLESegmentVideoDynamicCast.setTimeClipEnd(next4.LJFF() * j);
                                                                                nLESegmentVideoDynamicCast.setAbsSpeed(1.0f);
                                                                                nLETrackSlot.LJJIJIL(0.0f);
                                                                                nLETrackSlot.setEnable(true);
                                                                                nLETrackSlot.LJJIJLIJ(jLIZIZ);
                                                                                nLETrackSlot.LJJIII(nLETrackSlot.LJIIJJI() + (nLESegmentVideoDynamicCast.getTimeClipEnd() - nLESegmentVideoDynamicCast.getTimeClipStart()));
                                                                                jLIZIZ = nLETrackSlot.LIZIZ();
                                                                            }
                                                                        } else {
                                                                            NLESegmentVideo nLESegmentVideoDynamicCast2 = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                                                                            if (nLESegmentVideoDynamicCast2 != null) {
                                                                                long jLIZJ = next4.LIZJ();
                                                                                if (jLIZJ > 0 && nLESegmentVideoDynamicCast2.getDuration() > 0) {
                                                                                    long j2 = 2;
                                                                                    long j3 = jLIZJ * 1000;
                                                                                    long timeClipEnd = (nLESegmentVideoDynamicCast2.getTimeClipEnd() / j2) - (j3 / j2);
                                                                                    if (timeClipEnd <= 0) {
                                                                                        timeClipEnd = 0;
                                                                                    }
                                                                                    nLESegmentVideoDynamicCast2.setTimeClipStart(timeClipEnd);
                                                                                    nLESegmentVideoDynamicCast2.setTimeClipEnd(nLESegmentVideoDynamicCast2.getTimeClipStart() + j3);
                                                                                }
                                                                                nLESegmentVideoDynamicCast2.setAbsSpeed(1.0f);
                                                                                nLETrackSlot.LJJIJIL(0.0f);
                                                                                nLETrackSlot.setEnable(true);
                                                                                nLETrackSlot.LJJIJLIJ(jLIZIZ);
                                                                                nLETrackSlot.LJJIII(nLETrackSlot.LJIIJJI() + (nLESegmentVideoDynamicCast2.getTimeClipEnd() - nLESegmentVideoDynamicCast2.getTimeClipStart()));
                                                                                jLIZIZ = nLETrackSlot.LIZIZ();
                                                                                if (nLETrackSlot.LJJLIIIJILLIZJL().getResource().LJIIIIZZ() == nLEResType) {
                                                                                    nLETrackSlot.LJJII(nLESegmentVideoDynamicCast2.getTimeClipEnd() - nLESegmentVideoDynamicCast2.getTimeClipStart());
                                                                                    nLETrackSlot.LJJLIIIJILLIZJL().getResource().LJIIJJI(nLETrackSlot.getDuration());
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                i6 = i7;
                                                            }
                                                            C722920SHf.LJ(advancedStickPointPresenter2.LIZ());
                                                        }
                                                        if (i5 == 0) {
                                                            ArrayList<NLETrack> arrayListLJJLIIIJL2 = C722920SHf.LJIIJ(advancedStickPointPresenter2.LIZ()).LJJLIIIJL();
                                                            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
                                                            Iterator<NLETrack> it5 = arrayListLJJLIIIJL2.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    next2 = it5.next();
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
                                                            if (nLETrack3 != null) {
                                                                long j4 = 1000;
                                                                if (nLETrack3.LIZLLL() / j4 > advancedStickPointPresenter2.LIZ().getMainTrack().LIZLLL() / j4) {
                                                                    ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nLETrack3.LJJLIIJ();
                                                                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "getSortedSlots(...)");
                                                                    NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) CollectionsKt___CollectionsKt.lastOrNull((List) arrayListLJJLIIJ2);
                                                                    if (nLETimeSpaceNode != null) {
                                                                        nLETimeSpaceNode.LJJIIJZLJL(advancedStickPointPresenter2.LIZ().getMainTrack().LIZLLL());
                                                                        nLETimeSpaceNode.LJJIII(advancedStickPointPresenter2.LIZ().getMainTrack().LIZLLL());
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (!EnableEditKitAudio.LIZ() || !((Boolean) C722920SHf.LJIIL(advancedStickPointPresenter2.LIZ(), "click_audio_mute_by_user_event", Boolean.FALSE)).booleanValue()) {
                                                            advancedStickPointPresenter2.LIZ().getEditor().LJJIII(true, CommitLevel.COMMIT);
                                                        }
                                                        C721120SAh.LJIIJ(C722920SHf.LJIIJ(advancedStickPointPresenter2.LIZ()));
                                                        C721120SAh.LJFF(C722920SHf.LJIIJ(advancedStickPointPresenter2.LIZ()));
                                                        advancedStickPointPresenter2.LIZ().getPlayer().LIZLLL(0L, Boolean.TRUE, new ALambdaS848S0100000_17(advancedStickPointPresenter2, 68));
                                                    }
                                                    InterfaceC546680LPj interfaceC546680LPj3 = interfaceC546680LPj2;
                                                    if (interfaceC546680LPj3 != null) {
                                                        interfaceC546680LPj3.LIZ(i4);
                                                    }
                                                    String musicId5 = aVMusic3.getMusicId();
                                                    Intrinsics.checkNotNullExpressionValue(musicId5, "<get-musicId>(...)");
                                                    AdvancedEditMobHelperKt.LJJJJJL(0, 0, musicId5);
                                                }
                                            }, null), 2, null);
                                            return;
                                        }
                                    }
                                }
                                AdvancedEditMobHelperKt.LJJJJJL(3, 0, str);
                                return;
                            }
                            if (aVMusic3 != null && (musicId = aVMusic3.getMusicId()) != null) {
                                str = musicId;
                            }
                            AdvancedEditMobHelperKt.LJJJJJL(3, 0, str);
                        }
                    });
                    if (disposableLIZJ != null) {
                        CompositeDisposable compositeDisposable2 = advancedStickPointNLEHandler2.LIZJ;
                        if (!compositeDisposable2.isDisposed()) {
                            compositeDisposable2.add(disposableLIZJ);
                        }
                    }
                }

                {
                    this.LIZJ = c0sl0;
                }
            }, 0), Task.UI_THREAD_EXECUTOR);
        }
    }
}
