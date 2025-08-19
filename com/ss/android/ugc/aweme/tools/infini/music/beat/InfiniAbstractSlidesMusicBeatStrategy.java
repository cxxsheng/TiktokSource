package com.ss.android.ugc.aweme.tools.infini.music.beat;

import X.C08VT;
import X.C0RDX;
import X.C0SH7;
import X.C0T7Q;
import X.C1881520yx9;
import X.C1881530yxA;
import X.C1881650yxM;
import X.C1881740yxV;
import X.C1881770yxY;
import X.C1900250zRM;
import X.C1G59;
import X.C432510Gqs;
import X.C694510R5y;
import X.C696380RDd;
import X.C696390RDe;
import X.C705340Rer;
import X.C723090SHw;
import X.C725690SRw;
import X.InterfaceC1095020eUb;
import X.InterfaceC1881510yx8;
import X.InterfaceC1881720yxT;
import X.InterfaceC1881730yxU;
import X.InterfaceC1881760yxX;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import Y.AUListenerS213S0100000_29;
import android.animation.ValueAnimator;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniMusicBeatModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.SlidesBeatInfo;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAbstractSlidesMusicBeatStrategy;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class InfiniAbstractSlidesMusicBeatStrategy implements InterfaceC1881510yx8 {
    public static final /* synthetic */ int LJJIJIIJI = 0;
    public final FragmentActivity LIZ;
    public final InfiniWindowsPreviewApi LIZIZ;
    public final C0SH7 LIZJ;
    public final CreationData LIZLLL;
    public final MutableLiveData<Integer> LJ;
    public final C705340Rer<InfiniWindowsPreviewApi.PackFrom> LJFF;
    public final UnifyEditorApi LJI;
    public final InterfaceC756950Tfu LJII;
    public final Function1<Boolean, Unit> LJIIIIZZ;
    public final Function0<Boolean> LJIIIZ;
    public final Function1<String, Observable<AVMusic>> LJIIJ;
    public final Function3<AVMusic, InfiniMusicPlayInfo, Boolean, Unit> LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public InterfaceC1095020eUb LJIJ;
    public final Lazy LJIJI;
    public C1881520yx9 LJIJJ;
    public boolean LJIJJLI;
    public int LJIL;
    public final Lazy LJJ;
    public Function2<? super Integer, ? super Float, Unit> LJJI;
    public Function1<? super C1881520yx9, Unit> LJJIFFI;
    public Function1<? super Boolean, Unit> LJJII;
    public final Lazy LJJIII;
    public final Lazy LJJIIJ;
    public final Lazy LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final Lazy LJJIIZI;
    public final Lazy LJJIJ;

    @Override // X.InterfaceC1881510yx8
    public final void LJIIIZ(int i) {
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIIJ() {
        this.LJJI = null;
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIIL() {
    }

    public abstract void LJJ(boolean z, boolean z2, boolean z3);

    @Override // X.InterfaceC1881510yx8
    public final void destroy() {
    }

    @Override // X.InterfaceC1881510yx8
    public final void sh(boolean z) {
    }

    @Override // X.InterfaceC1881510yx8
    public final boolean isClickable() {
        return this.LJIJJLI;
    }

    @Override // X.InterfaceC1881510yx8
    public final boolean Th() {
        return this.LJIJJ.LIZ;
    }

    @Override // X.InterfaceC1881510yx8
    public void LJIILIIL() {
        ((C1900250zRM) this.LJIILIIL.getValue()).LIZJ();
    }

    public final ValueAnimator LJIIZILJ() {
        return (ValueAnimator) this.LJJ.getValue();
    }

    public final InfiniAudioModel LJIJ() {
        return (InfiniAudioModel) this.LJIILJJIL.getValue();
    }

    public final InterfaceC1881720yxT LJIJI() {
        return (InterfaceC1881720yxT) this.LJJIIJ.getValue();
    }

    public final C1881650yxM LJIJJ() {
        return (C1881650yxM) this.LJIJI.getValue();
    }

    public final boolean LJIJJLI() {
        if (this.LJIJJLI && this.LJIJJ.LIZ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1881510yx8
    public final int q6() {
        if (this.LJIJJLI) {
            if (this.LJIJJ.LIZ) {
                return 3;
            }
            return 1;
        }
        if (this.LJIJJ.LIZ) {
            return 2;
        }
        return 0;
    }

    @Override // X.InterfaceC1881510yx8
    public void LIZ() {
        LJJI();
        this.LJFF.LJ((C08VT) this.LJJIJ.getValue());
        this.LIZJ.dg0().observeForever((Observer) this.LJJIII.getValue());
    }

    @Override // X.InterfaceC1881510yx8
    public void LIZIZ() {
        this.LJFF.LIZ((C08VT) this.LJJIJ.getValue());
        this.LIZJ.dg0().removeObserver((Observer) this.LJJIII.getValue());
        this.LJIILLIIL = false;
    }

    public final boolean LJIL() {
        C696380RDd c696380RDdLIZ;
        List<String> listLIZ;
        if (!C0RDX.LIZ() || (c696380RDdLIZ = C696390RDe.LIZ()) == null || (listLIZ = c696380RDdLIZ.LIZ()) == null || listLIZ.isEmpty()) {
            return true;
        }
        boolean zContains = listLIZ.contains("image_beat");
        C432510Gqs tag = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SlidesBeat:isToolbarSupportImageBeat] supported: ");
        sb.append(zContains);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        return zContains;
    }

    public final void LJJIIJZLJL() {
        ArrayList<SlidesBeatInfo> slidesBeatInfoList;
        int iQ6 = q6();
        C432510Gqs tag = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniMusicBeatConfig:updateImageBeatState] imageBeatState: ");
        sb.append(iQ6);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        InfiniAudioModel infiniAudioModelLJIJ = LJIJ();
        InfiniMusicBeatModel musicBeatModel = LJIJ().getMusicBeatModel();
        if (musicBeatModel != null) {
            slidesBeatInfoList = musicBeatModel.getSlidesBeatInfoList();
        } else {
            slidesBeatInfoList = null;
        }
        infiniAudioModelLJIJ.setMusicBeatModel(new InfiniMusicBeatModel(iQ6, slidesBeatInfoList, false, false));
    }

    @Override // X.InterfaceC1881510yx8
    public final boolean LJI() {
        boolean z;
        int size = this.LJII.LJJIJLIJ().size();
        InfiniMusicBeatModel musicBeatModel = LJIJ().getMusicBeatModel();
        if (musicBeatModel == null) {
            EditContextModel editContextModel = this.LIZLLL.getEditContextModel();
            if (editContextModel == null || !Intrinsics.areEqual(editContextModel.getOpenMusicBeats(), Boolean.TRUE)) {
                Object value = this.LJIIL.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                Keva keva = (Keva) value;
                if (size >= 5) {
                    z = true;
                } else {
                    z = false;
                }
                if (!keva.getBoolean("slides_key_is_open_switch", z)) {
                    return false;
                }
            }
        } else if (!musicBeatModel.isMusicBeatOpen()) {
            return false;
        }
        if (this.LIZLLL.getEditorData().getPackData().size() > 1) {
            return true;
        }
        return false;
    }

    public final void LJJI() {
        if (this.LJIILLIIL) {
            return;
        }
        this.LJIILL = LJIJJLI();
        LJIIZILJ().setRepeatCount(0);
        LJIIZILJ().setDuration(5000L);
        LJIIZILJ().addUpdateListener(new AUListenerS213S0100000_29(this, 115));
        LJIJI().LJ(new InterfaceC1881760yxX() { // from class: X.0yxS
            @Override // X.InterfaceC1881760yxX
            public final boolean LIZ() {
                InfiniAbstractSlidesMusicBeatStrategy infiniAbstractSlidesMusicBeatStrategy = this.LIZ;
                if (!infiniAbstractSlidesMusicBeatStrategy.LJIILL || infiniAbstractSlidesMusicBeatStrategy.LIZIZ.ky0(true) == null) {
                    return false;
                }
                return this.LIZ.LIZIZ.cV(false, InfiniWindowsPreviewApi.PackFrom.MUSIC_BEATS_AUTO);
            }

            @Override // X.InterfaceC1881760yxX
            public final void LIZIZ(int i) {
                boolean z;
                InfiniAbstractSlidesMusicBeatStrategy infiniAbstractSlidesMusicBeatStrategy = this.LIZ;
                infiniAbstractSlidesMusicBeatStrategy.getClass();
                C432510Gqs tag = C432510Gqs.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[SlidesBeat:setAnimationDuration] durationInMS: ");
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
                if (i > 0) {
                    infiniAbstractSlidesMusicBeatStrategy.LJIIZILJ().cancel();
                    infiniAbstractSlidesMusicBeatStrategy.LJIIZILJ().setDuration(i);
                    infiniAbstractSlidesMusicBeatStrategy.LJIIZILJ().start();
                }
            }
        });
        LJIJI().LIZJ();
        this.LJIILLIIL = true;
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIIJJI(C1881530yxA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIJ = listener;
    }

    public final void LJJIII(boolean z) {
        this.LJIJJLI = z;
        Function1<? super Boolean, Unit> function1 = this.LJJII;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        LJJIIJZLJL();
    }

    public final void LJJIIJ(C1881520yx9 value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJIJJ = value;
        Function1<? super C1881520yx9, Unit> function1 = this.LJJIFFI;
        if (function1 != null) {
            function1.invoke(value);
        }
        LJJIIJZLJL();
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJJLIIIJJI(InfiniMusicPlayInfo infiniMusicPlayInfo) {
        Intrinsics.checkNotNullParameter(infiniMusicPlayInfo, "infiniMusicPlayInfo");
        InterfaceC1881720yxT interfaceC1881720yxTLJIJI = LJIJI();
        long j = infiniMusicPlayInfo.LIZ;
        interfaceC1881720yxTLJIJI.LIZLLL((int) j, (int) (j + infiniMusicPlayInfo.LIZIZ));
    }

    @Override // X.InterfaceC1881510yx8
    public final void LIZJ(C725690SRw snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        LJIILLIIL(snapshot.LIZIZ);
        if (LJIJJLI()) {
            this.LIZIZ.Mc0(InfiniWindowsPreviewApi.LoopMode.BEATS, "music_beats_click");
            this.LJIIIIZZ.invoke(Boolean.TRUE);
        } else {
            InfiniWindowsPreviewApi infiniWindowsPreviewApi = this.LIZIZ;
            infiniWindowsPreviewApi.Mc0(infiniWindowsPreviewApi.YT(), "music_beats_click");
            this.LJIIIIZZ.invoke(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC1881510yx8
    public final int LJ(InterfaceC741680SwN interfaceC741680SwN) {
        if (interfaceC741680SwN == null) {
            return 6000;
        }
        if (C0T7Q.LIZ[interfaceC741680SwN.getMode().ordinal()] == 1) {
            return AVExternalServiceImpl.LIZ().abTestService().getSingleImageMinBeatDuration();
        }
        return Math.min(6000, interfaceC741680SwN.getPlayDuration()) - 300;
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIILJJIL(int i) {
        C1881650yxM c1881650yxMLJIJJ = LJIJJ();
        c1881650yxMLJIJJ.getClass();
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniTextReadProxy:ensureReadFinishInBeats] longestTime = ");
        sb.append(i);
        C1G59.LIZJ(c432510Gqs, StringBuilderCache.release(sb));
        c1881650yxMLJIJJ.LJ = true;
        c1881650yxMLJIJJ.LJFF = i;
    }

    @Override // X.InterfaceC1881510yx8
    public final int LJIILL(InterfaceC741680SwN interfaceC741680SwN) {
        if (interfaceC741680SwN == null) {
            return 6000;
        }
        if (C0T7Q.LIZ[interfaceC741680SwN.getMode().ordinal()] == 1) {
            return AVExternalServiceImpl.LIZ().abTestService().getSingleImageMaxBeatDuration();
        }
        return Math.min(6000, interfaceC741680SwN.getPlayDuration());
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIILLIIL(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    LJJIII(false);
                    LJJIIJ(new C1881520yx9(false, false));
                    return;
                } else {
                    LJJIII(true);
                    LJJIIJ(new C1881520yx9(true, false));
                    return;
                }
            }
            LJJIII(false);
            LJJIIJ(new C1881520yx9(true, false));
            return;
        }
        LJJIII(true);
        LJJIIJ(new C1881520yx9(false, false));
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJFF(int i) {
        if (!LJIJJLI()) {
            return;
        }
        if (!LJIJI().LIZ()) {
            C1G59.LJI(C432510Gqs.LIZIZ, "[SlidesBeat:onMusicProgress] isMusicValid: false");
            return;
        }
        InterfaceC741680SwN interfaceC741680SwNKy0 = this.LIZIZ.ky0(true);
        if (interfaceC741680SwNKy0 != null) {
            InterfaceC741680SwN interfaceC741680SwNR5 = this.LIZIZ.r5();
            LJIJI().LJIIIIZZ(i, new C1881770yxY(interfaceC741680SwNR5.toString(), ((Number) ((Function1) this.LJJIIJZLJL.getValue()).invoke(interfaceC741680SwNR5)).intValue(), ((Number) ((Function1) this.LJJIIZ.getValue()).invoke(interfaceC741680SwNR5)).intValue(), -1), new C1881770yxY(interfaceC741680SwNKy0.toString(), ((Number) ((Function1) this.LJJIIJZLJL.getValue()).invoke(interfaceC741680SwNKy0)).intValue(), ((Number) ((Function1) this.LJJIIZ.getValue()).invoke(interfaceC741680SwNKy0)).intValue(), -1));
        }
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIIIIZZ(Function1<? super C1881520yx9, Unit> function1, Function1<? super Boolean, Unit> function12) {
        this.LJJIFFI = function1;
        this.LJJII = function12;
    }

    public final void LJJIFFI(int i, boolean z) {
        boolean z2;
        boolean zLJIL = LJIL();
        boolean z3 = false;
        if (i > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (zLJIL && z && z2) {
            z3 = true;
        }
        if (z3 != this.LJIJJLI) {
            LJJIII(z3);
        }
    }

    @Override // X.InterfaceC1881510yx8
    public final void LIZLLL(C723090SHw c723090SHw, final boolean z) {
        LJJI();
        ALambdaS868S0100000_37 aLambdaS868S0100000_37 = new ALambdaS868S0100000_37(this, 489);
        if (c723090SHw == null) {
            C432510Gqs tag = C432510Gqs.LIZIZ;
            int i = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            aLambdaS868S0100000_37.invoke();
            LJJ(false, z, this.LJIIZILJ);
            if (!this.LJIIZILJ) {
                this.LJIIZILJ = false;
                return;
            }
            return;
        }
        if (!LJIL()) {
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
        List<Integer> second = ((C1900250zRM) this.LJIILIIL.getValue()).LIZ(aVMusic, new InterfaceC1881730yxU() { // from class: X.0yxO
            @Override // X.InterfaceC1881730yxU
            public final void LIZ(AVMusic music, List<Integer> list) {
                Intrinsics.checkNotNullParameter(music, "music");
                AVMusic music2 = this.LIZ.LJIJ().getMusic();
                if (this.LIZ.LJIIIZ.invoke().booleanValue() && music2 != null && Intrinsics.areEqual(music2.mid, music.mid) && list != null && !list.isEmpty()) {
                    C432510Gqs tag3 = C432510Gqs.LIZIZ;
                    int i5 = C1G59.LIZ;
                    Intrinsics.checkNotNullParameter(tag3, "tag");
                    this.LIZ.LJJIIZ(i3, i4, music.getMusicId(), z, this.LIZ.LJIIZILJ, list);
                    InfiniAbstractSlidesMusicBeatStrategy infiniAbstractSlidesMusicBeatStrategy = this.LIZ;
                    if (!infiniAbstractSlidesMusicBeatStrategy.LJIIZILJ) {
                        infiniAbstractSlidesMusicBeatStrategy.LJIIIIZZ.invoke(Boolean.TRUE);
                        this.LIZ.LJIIZILJ = false;
                    }
                }
            }
        }).getSecond();
        if (second != null && !second.isEmpty()) {
            C432510Gqs tag3 = C432510Gqs.LIZIZ;
            int i5 = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag3, "tag");
            LJJIIZ(i3, i4, aVMusic.getMusicId(), z, this.LJIIZILJ, second);
            if (!this.LJIIZILJ) {
                this.LJIIZILJ = false;
                return;
            }
            return;
        }
        C432510Gqs tag4 = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SlidesBeat:initMusicParams] ");
        sb.append(second);
        StringBuilderCache.release(sb);
        int i6 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag4, "tag");
        aLambdaS868S0100000_37.invoke();
        if (!this.LJIIZILJ) {
            this.LJIIIIZZ.invoke(Boolean.TRUE);
            this.LJIIZILJ = false;
        }
        q6();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d3  */
    @Override // X.InterfaceC1881510yx8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zg(java.lang.String r7, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r8) {
        /*
            r6 = this;
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r3 = r6.q6()
            r5 = 1
            r1 = 3
            if (r3 == r1) goto L42
            if (r3 == r5) goto L42
            com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel r0 = r6.LJIJ()
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r0.getMusic()
            if (r0 == 0) goto L39
            X.0Tfu r0 = r6.LJII
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getData()
            X.0Roq r2 = r0.getMediaCount()
            int r1 = r2.LIZ
            int r0 = r2.LIZIZ
            int r1 = r1 + r0
            int r0 = r2.LIZJ
            int r1 = r1 + r0
            if (r1 > r5) goto L3a
            r0 = 2131829118(0x7f11217e, float:1.9291196E38)
            java.lang.String r1 = X.C817760Vvn.LJFF(r0)
        L34:
            androidx.fragment.app.FragmentActivity r0 = r6.LIZ
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r0, r1)
        L39:
            return
        L3a:
            r0 = 2131829075(0x7f112153, float:1.9291109E38)
            java.lang.String r1 = X.C817760Vvn.LJFF(r0)
            goto L34
        L42:
            X.0yxT r0 = r6.LJIJI()
            r0.LIZJ()
            r2 = 0
            if (r3 != r1) goto Lb9
            r1 = 1
            int r0 = r6.LJIL
            if (r0 != 0) goto Lba
            r4 = 1
        L52:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.LIZLLL
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            boolean r0 = r0.isMultiImage()
            if (r0 != 0) goto L69
            if (r4 == 0) goto Laa
            java.lang.String r1 = X.C181100g2.LIZ()
        L64:
            androidx.fragment.app.FragmentActivity r0 = r6.LIZ
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r0, r1)
        L69:
            X.0Gqs r2 = X.C432510Gqs.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[SlidesBeat:onBeatClick] "
            r1.append(r0)
            r1.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            int r0 = X.C1G59.LIZ
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.Lazy r0 = r6.LJIIL
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1
            java.lang.String r0 = "slides_key_is_open_switch"
            r1.storeBoolean(r0, r4)
            boolean r0 = r6.LJIJJLI()
            java.lang.String r2 = "music_beats_click"
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r1 = r6.LIZIZ
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi$LoopMode r0 = com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi.LoopMode.BEATS
            r1.Mc0(r0, r2)
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r6.LJIIIIZZ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.invoke(r0)
            return
        Laa:
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r2 = "已恢复默认时长"
            java.lang.String r1 = "edit_beats_dismiss_note"
            r0 = 31744(0x7c00, float:4.4483E-41)
            java.lang.String r1 = r3.getStringValue(r5, r1, r0, r2)
            goto L64
        Lb9:
            r1 = 0
        Lba:
            r4 = r1 ^ 1
            kotlin.jvm.internal.ALambdaS14S1110000_16 r1 = new kotlin.jvm.internal.ALambdaS14S1110000_16
            r0 = 4
            r1.<init>(r6, r4, r7, r0)
            java.lang.String r0 = "change_sync_mode"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            r6.LJJ(r4, r2, r2)
            X.0yx9 r0 = new X.0yx9
            r0.<init>(r4, r5)
            r6.LJJIIJ(r0)
            goto L52
        Ld3:
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r1 = r6.LIZIZ
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi$LoopMode r0 = r1.YT()
            r1.Mc0(r0, r2)
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r6.LJIIIIZZ
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.invoke(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAbstractSlidesMusicBeatStrategy.zg(java.lang.String, kotlin.jvm.functions.Function1):void");
    }

    @Override // X.InterfaceC1881510yx8
    public void LJII(C1881740yxV switchPoint, int i, int i2) {
        Intrinsics.checkNotNullParameter(switchPoint, "switchPoint");
    }

    public final void LJJII(int i, int i2, List list) {
        Integer numValueOf;
        C432510Gqs tag = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SlidesBeat:saveBeatInfo] pointsSize: ");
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
        LJIJI().LJII(list);
        if (list != null && !list.isEmpty()) {
            LJIJI().LIZLLL(i, i2);
        } else {
            LJIJI().LIZLLL(0, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIIZ(int i, int i2, String str, boolean z, boolean z2, List list) {
        Object first;
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SlidesBeat:updateBeats] ");
        sb.append(list);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        C1G59.LJIILIIL(c432510Gqs, StringBuilderCache.release(sb));
        LJJII(i, i2, list);
        LJJIFFI(this.LJII.LJJIJLIJ().size(), LJIJI().LIZ());
        if (LJIJJLI()) {
            Pair pair = (Pair) this.LIZIZ.Nm().getValue();
            if (pair != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
            if (first == InfiniWindowsPreviewApi.LoopMode.VIEWPAGER) {
                this.LIZIZ.Mc0(InfiniWindowsPreviewApi.LoopMode.BEATS, "music_beats_click");
                LJJ(true, z, z2);
            }
        }
        InterfaceC1095020eUb interfaceC1095020eUb = this.LJIJ;
        if (interfaceC1095020eUb != null) {
            interfaceC1095020eUb.LIZ(str, list);
        }
    }

    public InfiniAbstractSlidesMusicBeatStrategy(FragmentActivity activity, InfiniWindowsPreviewApi previewApi, C0SH7 infiniAudioPlayApi, CreationData creationData, C694510R5y c694510R5y, MutableLiveData mutableLiveData, C694510R5y packListChangedEvent, UnifyEditorApi unifyEditorApi, InterfaceC756950Tfu infiniProject, Function1 setVolumeMuted, Function0 isResumed, Function1 loadMusic, Function3 playMusic) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        Intrinsics.checkNotNullParameter(infiniAudioPlayApi, "infiniAudioPlayApi");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packListChangedEvent, "packListChangedEvent");
        Intrinsics.checkNotNullParameter(infiniProject, "infiniProject");
        Intrinsics.checkNotNullParameter(setVolumeMuted, "setVolumeMuted");
        Intrinsics.checkNotNullParameter(isResumed, "isResumed");
        Intrinsics.checkNotNullParameter(loadMusic, "loadMusic");
        Intrinsics.checkNotNullParameter(playMusic, "playMusic");
        this.LIZ = activity;
        this.LIZIZ = previewApi;
        this.LIZJ = infiniAudioPlayApi;
        this.LIZLLL = creationData;
        this.LJ = mutableLiveData;
        this.LJFF = packListChangedEvent;
        this.LJI = unifyEditorApi;
        this.LJII = infiniProject;
        this.LJIIIIZZ = setVolumeMuted;
        this.LJIIIZ = isResumed;
        this.LJIIJ = loadMusic;
        this.LJIIJJI = playMusic;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(643));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 480));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 479));
        this.LJIILL = true;
        this.LJIIZILJ = creationData.fromDraft() && LJIJ().getMusicBeatModel() != null;
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 488));
        this.LJIJJ = new C1881520yx9(false, false);
        this.LJIL = 0;
        this.LJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(696));
        this.LJJIII = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 486));
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 485));
        this.LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 484));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 483));
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 482));
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 487));
    }
}
