package com.ss.android.ugc.aweme.tools.infini.music.beat;

import X.AbstractC1881540yxB;
import X.C0RDX;
import X.C1881520yx9;
import X.C1881530yxA;
import X.C1881560yxD;
import X.C1881740yxV;
import X.C1900250zRM;
import X.C1G59;
import X.C432510Gqs;
import X.C512920JxH;
import X.C696380RDd;
import X.C696390RDe;
import X.C705340Rer;
import X.C723090SHw;
import X.C725690SRw;
import X.InterfaceC1881510yx8;
import X.InterfaceC1881730yxU;
import X.InterfaceC741680SwN;
import Y.AObjectS291S0100000_37;
import Y.AUListenerS213S0100000_29;
import android.animation.ValueAnimator;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniMusicBeatModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.ReplaceMusicModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class InfiniPublishPhotosMusicBeatStrategy implements InterfaceC1881510yx8 {
    public static final /* synthetic */ int LJJIIZI = 0;
    public final FragmentActivity LIZ;
    public final InfiniWindowsPreviewApi LIZIZ;
    public final InfiniProgressBarApi LIZJ;
    public final CreationData LIZLLL;
    public final Function0<Boolean> LJ;
    public final Function1<String, Observable<AVMusic>> LJFF;
    public final Function3<AVMusic, InfiniMusicPlayInfo, Boolean, Unit> LJI;
    public final ArrayList<Integer> LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public boolean LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public boolean LJIJ;
    public final int LJIJI;
    public Boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public int LJJ;
    public final Lazy LJJI;
    public Function2<? super Integer, ? super Float, Unit> LJJIFFI;
    public Function1<? super Boolean, Unit> LJJII;
    public Function1<? super Boolean, Unit> LJJIII;
    public final int LJJIIJ;
    public final int LJJIIJZLJL;
    public final Function0<Integer> LJJIIZ;

    @Override // X.InterfaceC1881510yx8
    public final void LIZ() {
    }

    @Override // X.InterfaceC1881510yx8
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1881510yx8
    public final int LJ(InterfaceC741680SwN interfaceC741680SwN) {
        return -1;
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIIIIZZ(Function1<? super C1881520yx9, Unit> function1, Function1<? super Boolean, Unit> function12) {
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIIIZ(int i) {
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIIJ() {
        this.LJJIFFI = null;
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIILJJIL(int i) {
    }

    @Override // X.InterfaceC1881510yx8
    public final int LJIILL(InterfaceC741680SwN interfaceC741680SwN) {
        return -1;
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIILLIIL(int i) {
    }

    @Override // X.InterfaceC1881510yx8
    public final void destroy() {
    }

    @Override // X.InterfaceC1881510yx8
    public final void sh(boolean z) {
    }

    @Override // X.InterfaceC1881510yx8
    public final boolean Th() {
        return this.LJIJJLI;
    }

    @Override // X.InterfaceC1881510yx8
    public final AbstractC1881540yxB getStrategy() {
        return C1881560yxD.LIZ;
    }

    @Override // X.InterfaceC1881510yx8
    public final boolean isClickable() {
        return this.LJIL;
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIILIIL() {
        ((C1900250zRM) this.LJIIZILJ.getValue()).LIZJ();
        LJJIIZ();
    }

    public final ValueAnimator LJIJ() {
        return (ValueAnimator) this.LJJI.getValue();
    }

    public final int LJIJI() {
        return this.LIZLLL.getEditorData().getPackData().size();
    }

    public final boolean LJIJJ() {
        if (this.LJIL && this.LJIJJLI) {
            return true;
        }
        return false;
    }

    public final boolean LJIJJLI() {
        int i;
        int i2;
        if ((!this.LJII.isEmpty()) && (i = this.LJIIIIZZ) >= 0 && this.LJIIIZ > i && (i2 = this.LJIIJ) >= 0 && this.LJIIJJI > i2) {
            return true;
        }
        return false;
    }

    public final void LJJIIZ() {
        C432510Gqs tag = C432510Gqs.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LJIJ = false;
        LJIJ().cancel();
    }

    @Override // X.InterfaceC1881510yx8
    public final int q6() {
        if (this.LJIL) {
            if (this.LJIJJLI) {
                return 3;
            }
            return 1;
        }
        if (this.LJIJJLI) {
            return 2;
        }
        return 0;
    }

    public final void LJJIIJZLJL() {
        if (!LJIJJ()) {
            return;
        }
        C432510Gqs tag = C432510Gqs.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIJ().cancel();
        LJIJ().start();
        this.LJIJ = true;
    }

    public final void LJJIIZI() {
        int iQ6 = q6();
        C432510Gqs tag = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniMusicBeatConfig:updateImageBeatState] imageBeatState: ");
        sb.append(iQ6);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZLLL.getEditorData().getAudioData().setMusicBeatModel(new InfiniMusicBeatModel(iQ6, null, false, false));
    }

    @Override // X.InterfaceC1881510yx8
    public final boolean LJI() {
        boolean zIsMusicBeatOpen;
        boolean z;
        Boolean bool = this.LJIJJ;
        if (bool != null) {
            return bool.booleanValue();
        }
        InfiniMusicBeatModel musicBeatModel = this.LIZLLL.getEditorData().getAudioData().getMusicBeatModel();
        if (musicBeatModel == null) {
            zIsMusicBeatOpen = true;
            if (LJIJI() >= Math.max(3, this.LJIJI + 1)) {
                z = true;
            } else {
                z = false;
            }
            EditContextModel editContextModel = this.LIZLLL.getEditContextModel();
            if (editContextModel == null || !Intrinsics.areEqual(editContextModel.getOpenMusicBeats(), Boolean.TRUE)) {
                Object value = this.LJIILLIIL.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                if (!((Keva) value).getBoolean("key_is_open_switch", z)) {
                    zIsMusicBeatOpen = false;
                }
            }
        } else {
            zIsMusicBeatOpen = musicBeatModel.isMusicBeatOpen();
        }
        this.LJIJJ = Boolean.valueOf(zIsMusicBeatOpen);
        return zIsMusicBeatOpen;
    }

    public final boolean LJIL() {
        C696380RDd c696380RDdLIZ;
        List<String> listLIZ;
        Boolean boolIsImageBeat;
        ReplaceMusicModel replaceMusicModel = this.LIZLLL.getPassThroughData().getReplaceMusicModel();
        if (replaceMusicModel != null && (boolIsImageBeat = replaceMusicModel.isImageBeat()) != null) {
            return boolIsImageBeat.booleanValue();
        }
        if (!C0RDX.LIZ() || (c696380RDdLIZ = C696390RDe.LIZ()) == null || (listLIZ = c696380RDdLIZ.LIZ()) == null || listLIZ.isEmpty()) {
            return true;
        }
        boolean zContains = listLIZ.contains("image_beat");
        C432510Gqs tag = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniPhotosMusicBeatStrategy:isToolbarSupportImageBeat] supported: ");
        sb.append(zContains);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        return zContains;
    }

    public final void LJJI() {
        int iNextIndex;
        Iterator<Integer> it = this.LJII.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next().intValue() >= this.LJIIIIZZ) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        this.LJIIJ = i;
        ArrayList<Integer> arrayList = this.LJII;
        ListIterator<Integer> listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (listIterator.previous().intValue() <= this.LJIIIZ) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        this.LJIIJJI = iNextIndex;
        this.LJIIL = -1;
        this.LJIILIIL = -1;
        this.LJIILJJIL = -1;
        this.LJIILL = false;
        C432510Gqs tag = C432510Gqs.LIZIZ;
        int i2 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIIJJI(C1881530yxA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final void LJJIII(boolean z) {
        this.LJIL = z;
        Function1<? super Boolean, Unit> function1 = this.LJJIII;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        LJJIIZI();
    }

    public final void LJJIIJ(boolean z) {
        this.LJIJJLI = z;
        Function1<? super Boolean, Unit> function1 = this.LJJII;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        LJJIIZI();
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJJLIIIJJI(InfiniMusicPlayInfo infiniMusicPlayInfo) {
        Intrinsics.checkNotNullParameter(infiniMusicPlayInfo, "infiniMusicPlayInfo");
        long j = infiniMusicPlayInfo.LIZ;
        this.LJIIIIZZ = (int) j;
        this.LJIIIZ = (int) (j + infiniMusicPlayInfo.LIZIZ);
        LJJI();
    }

    public final void LJJII(int i) {
        boolean z;
        C432510Gqs tag = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniPhotosMusicBeatStrategy:setAnimationDuration] durationInMS: ");
        sb.append(i);
        sb.append(", isValid: ");
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        int i2 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (i <= 0) {
            return;
        }
        LJIJ().cancel();
        LJIJ().setDuration(i);
        LJIJ().start();
    }

    @Override // X.InterfaceC1881510yx8
    public final void LIZJ(C725690SRw snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        int i = snapshot.LIZIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    LJJIII(false);
                    LJJIIJ(false);
                } else {
                    LJJIII(true);
                    LJJIIJ(true);
                }
            } else {
                LJJIII(false);
                LJJIIJ(true);
            }
        } else {
            LJJIII(true);
            LJJIIJ(false);
        }
        if (LJIJJ()) {
            InfiniWindowsPreviewApi infiniWindowsPreviewApi = this.LIZIZ;
            if (infiniWindowsPreviewApi != null) {
                infiniWindowsPreviewApi.Mc0(InfiniWindowsPreviewApi.LoopMode.BEATS, "music_beats_click");
                return;
            }
            return;
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApi2 = this.LIZIZ;
        if (infiniWindowsPreviewApi2 == null) {
            return;
        }
        infiniWindowsPreviewApi2.Mc0(infiniWindowsPreviewApi2.YT(), "music_beats_click");
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJFF(int i) {
        InfiniWindowsPreviewApi infiniWindowsPreviewApi;
        boolean zLJIJJ = LJIJJ();
        C432510Gqs tag = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniPhotosMusicBeatStrategy:onMusicProgress] -> musicProgress: ");
        sb.append(i);
        sb.append(", nextSwitchTimeInMS: ");
        sb.append(this.LJIILIIL);
        sb.append(", lastSwitchTimeInMS: ");
        sb.append(this.LJIIL);
        sb.append(", isUseBeatMode: ");
        sb.append(zLJIJJ);
        sb.append(", checkSwitchUntilMusicRestart: ");
        sb.append(this.LJIILL);
        StringBuilderCache.release(sb);
        int i2 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!zLJIJJ) {
            return;
        }
        if (!LJIJJLI()) {
            C1G59.LJI(tag, "[InfiniPhotosMusicBeatStrategy:onMusicProgress] isMusicValid: false");
            return;
        }
        if (this.LJIIL < 0) {
            this.LJIIL = i;
            Triple<Integer, Integer, Boolean> tripleLJIIZILJ = LJIIZILJ(i);
            this.LJIILIIL = tripleLJIIZILJ.getFirst().intValue();
            this.LJJIIZ.invoke().intValue();
            LJJII(tripleLJIIZILJ.getSecond().intValue());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[InfiniPhotosMusicBeatStrategy:onMusicProgress] sync -> lastSwitchTimeInMS: ");
            sb2.append(this.LJIIL);
            sb2.append(", nextSwitchTimeInMS: ");
            sb2.append(this.LJIILIIL);
            sb2.append(" animationDuration: ");
            sb2.append(tripleLJIIZILJ.getSecond().intValue());
            StringBuilderCache.release(sb2);
        }
        if (this.LJIILJJIL - i > 200) {
            this.LJIILL = false;
        }
        if (!this.LJIILL) {
            int i3 = this.LJIILIIL;
            if (i - i3 > -10) {
                this.LJIIL = i3;
                Triple<Integer, Integer, Boolean> tripleLJIIZILJ2 = LJIIZILJ(i3);
                this.LJIILIIL = tripleLJIIZILJ2.getFirst().intValue();
                this.LJIILL = tripleLJIIZILJ2.getThird().booleanValue();
                LJJII(tripleLJIIZILJ2.getSecond().intValue());
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[InfiniPhotosMusicBeatStrategy:onMusicProgress] nextEvent lastSwitchTimeInMS: ");
                sb3.append(this.LJIIL);
                sb3.append(", nextSwitchTimeInMS: ");
                sb3.append(this.LJIILIIL);
                sb3.append(", animationDuration: ");
                sb3.append(tripleLJIIZILJ2.getSecond().intValue());
                sb3.append(", checkSwitchUntilMusicRestart: ");
                sb3.append(this.LJIILL);
                C1G59.LIZJ(tag, StringBuilderCache.release(sb3));
                if (this.LJIJ && (infiniWindowsPreviewApi = this.LIZIZ) != null && infiniWindowsPreviewApi.ky0(true) != null) {
                    this.LIZIZ.cV(false, InfiniWindowsPreviewApi.PackFrom.MUSIC_BEATS_AUTO);
                }
            }
        }
        this.LJIILJJIL = i;
    }

    public final Triple<Integer, Integer, Boolean> LJIIZILJ(int i) {
        boolean z;
        boolean z2;
        int iIntValue;
        int iIntValue2;
        Iterator<Integer> it = this.LJII.iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next().intValue() > i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= this.LJIIJ && i2 <= this.LJIIJJI) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            int i3 = this.LJIIIZ - i;
            int i4 = this.LJJIIJZLJL;
            if (i3 > i4) {
                int i5 = i + i4;
                C432510Gqs tag = C432510Gqs.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[InfiniPhotosMusicBeatStrategy:findNextSwitchTimeInMS] fallback1: nextTime: ");
                sb.append(i5);
                sb.append(", animDuration: ");
                sb.append(i4);
                sb.append(", curSwitchTimeInMS: ");
                sb.append(i);
                sb.append(", singlePhotoMaxDuration: ");
                sb.append(this.LJJIIJZLJL);
                sb.append(", headIndex: ");
                sb.append(this.LJIIJ);
                sb.append(", tailIndex: ");
                sb.append(this.LJIIJJI);
                sb.append(", beatPointsSize: ");
                sb.append(this.LJII.size());
                sb.append(", startMusicInMS: ");
                sb.append(this.LJIIIIZZ);
                sb.append(", endMusicInMS: ");
                sb.append(this.LJIIIZ);
                StringBuilderCache.release(sb);
                int i6 = C1G59.LIZ;
                Intrinsics.checkNotNullParameter(tag, "tag");
                return new Triple<>(Integer.valueOf(i5), Integer.valueOf(i4), Boolean.FALSE);
            }
            i2 = this.LJIIJJI;
        }
        C432510Gqs tag2 = C432510Gqs.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[InfiniPhotosMusicBeatStrategy:findNextSwitchTimeInMS] curSwitchTimeInMS: ");
        sb2.append(i);
        sb2.append(", findFromHead: ");
        sb2.append(z);
        sb2.append(", startIndex: ");
        sb2.append(i2);
        sb2.append(", headIndex: ");
        sb2.append(this.LJIIJ);
        sb2.append(", tailIndex: ");
        sb2.append(this.LJIIJJI);
        sb2.append(", beatPointsSize: ");
        sb2.append(this.LJII.size());
        sb2.append(", singlePhotoMinDuration: ");
        sb2.append(this.LJJIIJ);
        sb2.append(", singlePhotoMaxDuration: ");
        sb2.append(this.LJJIIJZLJL);
        StringBuilderCache.release(sb2);
        int i7 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag2, "tag");
        if (!z) {
            for (int i8 = i2; i8 <= this.LJIIJJI; i8++) {
                int iIntValue3 = this.LJII.get(i8).intValue() - i;
                if (iIntValue3 > this.LJJIIJ) {
                    int i9 = this.LJJIIJZLJL;
                    if (iIntValue3 < i9) {
                        Integer num = this.LJII.get(i8);
                        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                        iIntValue2 = num.intValue();
                        i9 = iIntValue3;
                    } else {
                        iIntValue2 = i + i9;
                    }
                    C432510Gqs tag3 = C432510Gqs.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[InfiniPhotosMusicBeatStrategy:findNextSwitchTimeInMS] find to tail: nextTime: ");
                    sb3.append(iIntValue2);
                    sb3.append(", animDuration: ");
                    sb3.append(i9);
                    sb3.append(", duration: ");
                    sb3.append(iIntValue3);
                    sb3.append(", index: ");
                    sb3.append(i8);
                    sb3.append(", tailBeatPointIndex: ");
                    sb3.append(this.LJIIJJI);
                    StringBuilderCache.release(sb3);
                    Intrinsics.checkNotNullParameter(tag3, "tag");
                    return new Triple<>(Integer.valueOf(iIntValue2), Integer.valueOf(i9), Boolean.FALSE);
                }
            }
        }
        for (int i10 = this.LJIIJ; i10 < i2; i10++) {
            int iIntValue4 = this.LJII.get(i10).intValue();
            int i11 = this.LJIIIIZZ;
            int i12 = this.LJIIIZ;
            int i13 = (iIntValue4 - i11) + (i12 - i);
            if (i13 > this.LJJIIJ) {
                int i14 = this.LJJIIJZLJL;
                if (i13 < i14) {
                    Integer num2 = this.LJII.get(i10);
                    Intrinsics.checkNotNullExpressionValue(num2, "get(...)");
                    iIntValue = num2.intValue();
                    i14 = i13;
                } else {
                    iIntValue = (i14 - (i12 - i)) + i11;
                }
                C432510Gqs tag4 = C432510Gqs.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[InfiniPhotosMusicBeatStrategy:findNextSwitchTimeInMS] find from head: nextTime: ");
                sb4.append(iIntValue);
                sb4.append(", animDuration: ");
                sb4.append(i14);
                sb4.append(", duration: ");
                sb4.append(i13);
                sb4.append(", totalHeadDuration: ");
                sb4.append(this.LJII.get(i10).intValue() - this.LJIIIIZZ);
                sb4.append(", index: ");
                sb4.append(i10);
                sb4.append(", headBeatPointIndex: ");
                sb4.append(this.LJIIJ);
                StringBuilderCache.release(sb4);
                Intrinsics.checkNotNullParameter(tag4, "tag");
                return new Triple<>(Integer.valueOf(iIntValue), Integer.valueOf(i14), Boolean.TRUE);
            }
        }
        int i15 = this.LJJIIJZLJL;
        int i16 = i + i15;
        int i17 = this.LJIIIZ;
        if (i16 < i17) {
            z2 = false;
        } else {
            i16 = (this.LJIIIIZZ + i16) - i17;
            z2 = true;
        }
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("[InfiniPhotosMusicBeatStrategy:findNextSwitchTimeInMS] fallback2: nextTime: ");
        sb5.append(i16);
        sb5.append(", animDuration: ");
        sb5.append(i15);
        sb5.append(", curSwitchTimeInMS: ");
        sb5.append(i);
        sb5.append(", singlePhotoMaxDuration: ");
        sb5.append(this.LJJIIJZLJL);
        sb5.append(", startMusicInMS: ");
        sb5.append(this.LJIIIIZZ);
        sb5.append(", endMusicInMS: ");
        sb5.append(this.LJIIIZ);
        C1G59.LJI(c432510Gqs, StringBuilderCache.release(sb5));
        return new Triple<>(Integer.valueOf(i16), Integer.valueOf(i15), Boolean.valueOf(z2));
    }

    public final void LJJ(int i, boolean z) {
        boolean z2;
        boolean zLJIL = LJIL();
        boolean z3 = true;
        if (i > this.LJIJI) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!zLJIL || !z || !z2) {
            z3 = false;
        }
        if (z3 != this.LJIL) {
            LJJIII(z3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    @Override // X.InterfaceC1881510yx8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zg(java.lang.String r5, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r6) {
        /*
            r4 = this;
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r1 = r4.q6()
            r3 = 1
            r0 = 3
            if (r1 == r0) goto L10
            if (r1 == r3) goto L10
            return
        L10:
            if (r1 != r0) goto L75
            r1 = 1
            int r0 = r4.LJJ
            if (r0 == 0) goto L26
        L17:
            r3 = r3 ^ r1
            kotlin.jvm.internal.ALambdaS14S1110000_16 r1 = new kotlin.jvm.internal.ALambdaS14S1110000_16
            r0 = 6
            r1.<init>(r4, r3, r5, r0)
            java.lang.String r0 = "change_sync_mode"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            r4.LJJIIJ(r3)
        L26:
            X.0Gqs r2 = X.C432510Gqs.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[InfiniPhotosMusicBeatStrategy:onBeatClick] "
            r1.append(r0)
            r1.append(r3)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            int r0 = X.C1G59.LIZ
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.Lazy r0 = r4.LJIILLIIL
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1
            java.lang.String r0 = "key_is_open_switch"
            r1.storeBoolean(r0, r3)
            r4.LJJI()
            boolean r0 = r4.LJIJJ()
            java.lang.String r2 = "music_beats_click"
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r1 = r4.LIZIZ
            if (r1 == 0) goto L64
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi$LoopMode r0 = com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi.LoopMode.BEATS
            r1.Mc0(r0, r2)
        L64:
            return
        L65:
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r1 = r4.LIZIZ
            if (r1 == 0) goto L64
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi$LoopMode r0 = r1.YT()
            if (r0 != 0) goto L71
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi$LoopMode r0 = com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi.LoopMode.BEATS
        L71:
            r1.Mc0(r0, r2)
            return
        L75:
            r1 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniPublishPhotosMusicBeatStrategy.zg(java.lang.String, kotlin.jvm.functions.Function1):void");
    }

    @Override // X.InterfaceC1881510yx8
    public final void LIZLLL(C723090SHw c723090SHw, boolean z) {
        ALambdaS868S0100000_37 aLambdaS868S0100000_37 = new ALambdaS868S0100000_37(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
        if (!LJIL()) {
            C432510Gqs tag = C432510Gqs.LIZIZ;
            int i = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            aLambdaS868S0100000_37.invoke();
            return;
        }
        if (c723090SHw == null) {
            C432510Gqs tag2 = C432510Gqs.LIZIZ;
            int i2 = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag2, "tag");
            aLambdaS868S0100000_37.invoke();
            return;
        }
        AVMusic aVMusic = c723090SHw.LIZ;
        InfiniMusicPlayInfo infiniMusicPlayInfo = c723090SHw.LIZJ;
        long j = infiniMusicPlayInfo.LIZ;
        final int i3 = (int) j;
        final int i4 = (int) (j + infiniMusicPlayInfo.LIZIZ);
        Pair<Boolean, List<Integer>> pairLIZ = ((C1900250zRM) this.LJIIZILJ.getValue()).LIZ(aVMusic, new InterfaceC1881730yxU() { // from class: X.0yxQ
            @Override // X.InterfaceC1881730yxU
            public final void LIZ(AVMusic music, List<Integer> list) {
                Intrinsics.checkNotNullParameter(music, "music");
                AVMusic music2 = this.LIZ.LIZLLL.getEditorData().getAudioData().getMusic();
                if (this.LIZ.LJ.invoke().booleanValue() && music2 != null && Intrinsics.areEqual(music2.mid, music.mid) && list != null && !list.isEmpty()) {
                    C432510Gqs tag3 = C432510Gqs.LIZIZ;
                    int i5 = C1G59.LIZ;
                    Intrinsics.checkNotNullParameter(tag3, "tag");
                    this.LIZ.LJJIJ(i3, i4, list);
                }
            }
        });
        List<Integer> second = pairLIZ.getSecond();
        if (second != null && !second.isEmpty()) {
            C432510Gqs tag3 = C432510Gqs.LIZIZ;
            int i5 = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag3, "tag");
            LJJIJ(i3, i4, second);
            return;
        }
        C432510Gqs tag4 = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniPhotosMusicBeatStrategy:initMusicParams] ");
        sb.append(second);
        StringBuilderCache.release(sb);
        int i6 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag4, "tag");
        aLambdaS868S0100000_37.invoke();
        if (q6() > 1 || pairLIZ.getFirst().booleanValue()) {
            return;
        }
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112153, this.LIZ);
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJII(C1881740yxV switchPoint, int i, int i2) {
        Intrinsics.checkNotNullParameter(switchPoint, "switchPoint");
    }

    public final void LJJIFFI(int i, int i2, List list) {
        Integer numValueOf;
        C432510Gqs tag = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniPhotosMusicBeatStrategy:saveBeatInfo] pointsSize: ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", startInMS: ");
        sb.append(i);
        sb.append(", endInMS: ");
        sb.append(i2);
        StringBuilderCache.release(sb);
        int i3 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LJII.clear();
        if (list != null && !list.isEmpty()) {
            this.LJII.addAll(list);
            this.LJIIIIZZ = i;
            this.LJIIIZ = i2;
        } else {
            this.LJIIIIZZ = 0;
            this.LJIIIZ = 0;
        }
        LJJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIJ(int i, int i2, List list) {
        InfiniWindowsPreviewApi infiniWindowsPreviewApi;
        MutableLiveData mutableLiveDataNm;
        Pair pair;
        Object first;
        C432510Gqs tag = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniPhotosMusicBeatStrategy:updateImageBeats] ");
        sb.append(list);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        StringBuilderCache.release(sb);
        int i3 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJJIFFI(i, i2, list);
        LJJ(LJIJI(), LJIJJLI());
        if (LJIJJ() && (infiniWindowsPreviewApi = this.LIZIZ) != null && (mutableLiveDataNm = infiniWindowsPreviewApi.Nm()) != null && (pair = (Pair) mutableLiveDataNm.getValue()) != null && (first = pair.getFirst()) != null && first == InfiniWindowsPreviewApi.LoopMode.VIEWPAGER) {
            this.LIZIZ.Mc0(InfiniWindowsPreviewApi.LoopMode.BEATS, "music_beats_click");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InfiniPublishPhotosMusicBeatStrategy(FragmentActivity activity, InfiniWindowsPreviewApi infiniWindowsPreviewApi, InfiniProgressBarApi infiniProgressBarApi, CreationData creationData, Function0<Boolean> isResumed, Function1<? super String, ? extends Observable<AVMusic>> loadMusic, Function3<? super AVMusic, ? super InfiniMusicPlayInfo, ? super Boolean, Unit> playMusic) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(isResumed, "isResumed");
        Intrinsics.checkNotNullParameter(loadMusic, "loadMusic");
        Intrinsics.checkNotNullParameter(playMusic, "playMusic");
        this.LIZ = activity;
        this.LIZIZ = infiniWindowsPreviewApi;
        this.LIZJ = infiniProgressBarApi;
        this.LIZLLL = creationData;
        this.LJ = isResumed;
        this.LJFF = loadMusic;
        this.LJI = playMusic;
        this.LJII = new ArrayList<>();
        this.LJIIIIZZ = -1;
        this.LJIIIZ = -1;
        this.LJIIL = -1;
        this.LJIILIIL = -1;
        this.LJIILJJIL = -1;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(712));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 509));
        this.LJIJ = true;
        this.LJIJI = AVExternalServiceImpl.LIZ().abTestService().getImageBeatMinPhotoCount();
        this.LJJ = 0;
        this.LJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(699));
        this.LJJIIJ = AVExternalServiceImpl.LIZ().abTestService().getSingleImageMinBeatDuration();
        this.LJJIIJZLJL = AVExternalServiceImpl.LIZ().abTestService().getSingleImageMaxBeatDuration();
        if (infiniWindowsPreviewApi != null) {
            C705340Rer<InfiniWindowsPreviewApi.PackFrom> c705340RerPh = infiniWindowsPreviewApi.Ph();
            if (c705340RerPh != null) {
                c705340RerPh.observe(activity, new AObjectS291S0100000_37(this, 6));
            }
            MutableLiveData mutableLiveDataWL = infiniWindowsPreviewApi.WL();
            if (mutableLiveDataWL != null) {
                mutableLiveDataWL.observe(activity, new C512920JxH(new ALambdaS902S0100000_18(this, 719)));
            }
            MutableLiveData mutableLiveDataNm = infiniWindowsPreviewApi.Nm();
            if (mutableLiveDataNm != null) {
                mutableLiveDataNm.observe(activity, new C512920JxH(new ALambdaS902S0100000_18(this, OpenOptimizeTakePhotoMaxW.OPTION_W)));
            }
        }
        this.LJJIIZ = AFLambdaS323S0000000_25.get$arr$(522);
        this.LJIJ = LJIJJ();
        LJIJ().setRepeatCount(0);
        LJIJ().setDuration(2000L);
        LJIJ().addUpdateListener(new AUListenerS213S0100000_29(this, 117));
        LJJI();
        LJJIIJ(LJI());
    }
}
