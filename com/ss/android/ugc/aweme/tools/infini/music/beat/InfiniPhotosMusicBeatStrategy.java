package com.ss.android.ugc.aweme.tools.infini.music.beat;

import X.AbstractC1881540yxB;
import X.C08VT;
import X.C0RDX;
import X.C0SH7;
import X.C0TSQ;
import X.C1395270mIs;
import X.C1881520yx9;
import X.C1881530yxA;
import X.C1881560yxD;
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
import X.C764390Tru;
import X.InterfaceC1881510yx8;
import X.InterfaceC1881720yxT;
import X.InterfaceC1881730yxU;
import X.InterfaceC1881760yxX;
import X.InterfaceC725620SRp;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC769300Tzp;
import Y.AUListenerS213S0100000_29;
import android.animation.ValueAnimator;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.property.CreateEnableImageDynamic;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniMusicBeatModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.ReplaceMusicModel;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniPhotosMusicBeatStrategy;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.aweme.tools.infini.settings.EnableEditPlayControlNewStyle;
import com.vivo.push.BuildConfig;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class InfiniPhotosMusicBeatStrategy implements InterfaceC1881510yx8 {
    public static final /* synthetic */ int LJJIJL = 0;
    public final FragmentActivity LIZ;
    public final InfiniWindowsPreviewApi LIZIZ;
    public final C0SH7 LIZJ;
    public final InterfaceC725620SRp LIZLLL;
    public final InfiniProgressBarApi LJ;
    public final InterfaceC769300Tzp LJFF;
    public final CreationData LJI;
    public final MutableLiveData<Integer> LJII;
    public final C705340Rer<InfiniWindowsPreviewApi.PackFrom> LJIIIIZZ;
    public final InterfaceC756950Tfu LJIIIZ;
    public final Function0<Boolean> LJIIJ;
    public final Function1<String, Observable<AVMusic>> LJIIJJI;
    public final Function3<AVMusic, InfiniMusicPlayInfo, Boolean, Unit> LJIIL;
    public final Function1<InterfaceC1881510yx8, Unit> LJIILIIL;
    public C723090SHw LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public boolean LJIJ;
    public final int LJIJI;
    public Boolean LJIJJ;
    public C1881520yx9 LJIJJLI;
    public boolean LJIL;
    public int LJJ;
    public final Lazy LJJI;
    public Function2<? super Integer, ? super Float, Unit> LJJIFFI;
    public Function1<? super C1881520yx9, Unit> LJJII;
    public Function1<? super Boolean, Unit> LJJIII;
    public final Lazy LJJIIJ;
    public final Lazy LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final Lazy LJJIIZI;
    public final Lazy LJJIJ;
    public final Lazy LJJIJIIJI;
    public final Lazy LJJIJIIJIL;
    public final Lazy LJJIJIL;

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
    public final void destroy() {
    }

    @Override // X.InterfaceC1881510yx8
    public final void sh(boolean z) {
    }

    @Override // X.InterfaceC1881510yx8
    public final AbstractC1881540yxB getStrategy() {
        return C1881560yxD.LIZ;
    }

    @Override // X.InterfaceC1881510yx8
    public final boolean Th() {
        return this.LJIJJLI.LIZ;
    }

    @Override // X.InterfaceC1881510yx8
    public final boolean isClickable() {
        return LJIJ();
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIILIIL() {
        ((C1900250zRM) this.LJIILLIIL.getValue()).LIZJ();
        LJJIIJ(null);
    }

    public final ValueAnimator LJIIZILJ() {
        return (ValueAnimator) this.LJJI.getValue();
    }

    public final boolean LJIJ() {
        if (this.LJIL && !CreationReviewerExtKt.J(this.LJI)) {
            return true;
        }
        return false;
    }

    public final InterfaceC1881720yxT LJIJI() {
        return (InterfaceC1881720yxT) this.LJJIIJ.getValue();
    }

    public final int LJIJJ() {
        return this.LJIIIZ.LJJIJLIJ().size();
    }

    public final boolean LJIJJLI() {
        if (LJIJ() && this.LJIJJLI.LIZ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1881510yx8
    public final int q6() {
        if (LJIJ()) {
            if (this.LJIJJLI.LIZ) {
                return 3;
            }
            return 1;
        }
        if (this.LJIJJLI.LIZ) {
            return 2;
        }
        return 0;
    }

    @Override // X.InterfaceC1881510yx8
    public final void LIZIZ() {
        this.LJIIIIZZ.LIZ((C08VT) this.LJJIJIIJI.getValue());
        this.LIZIZ.WL().removeObserver((Observer) this.LJJIJIIJIL.getValue());
        this.LIZIZ.Nm().removeObserver((Observer) this.LJJIJIL.getValue());
    }

    public final void LJJIIJZLJL() {
        int iQ6 = q6();
        C432510Gqs tag = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniMusicBeatConfig:updateImageBeatState] imageBeatState: ");
        sb.append(iQ6);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        ((InfiniAudioModel) this.LJIIZILJ.getValue()).setMusicBeatModel(new InfiniMusicBeatModel(iQ6, null, false, false));
    }

    @Override // X.InterfaceC1881510yx8
    public final void LIZ() {
        this.LJIIIIZZ.LJ((C08VT) this.LJJIJIIJI.getValue());
        this.LIZIZ.WL().observeForever((Observer) this.LJJIJIIJIL.getValue());
        this.LIZIZ.Nm().observeForever((Observer) this.LJJIJIL.getValue());
        this.LJIJ = LJIJJLI();
        LJIIZILJ().setRepeatCount(0);
        LJIIZILJ().setDuration(2000L);
        LJIIZILJ().addUpdateListener(new AUListenerS213S0100000_29(this, 116));
        LJIJI().LJ(new InterfaceC1881760yxX() { // from class: X.0yxR
            @Override // X.InterfaceC1881760yxX
            public final boolean LIZ() {
                InfiniPhotosMusicBeatStrategy infiniPhotosMusicBeatStrategy = this.LIZ;
                if (!infiniPhotosMusicBeatStrategy.LJIJ || infiniPhotosMusicBeatStrategy.LIZIZ.ky0(true) == null) {
                    return false;
                }
                return this.LIZ.LIZIZ.cV(false, InfiniWindowsPreviewApi.PackFrom.MUSIC_BEATS_AUTO);
            }

            @Override // X.InterfaceC1881760yxX
            public final void LIZIZ(int i) {
                boolean z;
                InfiniPhotosMusicBeatStrategy infiniPhotosMusicBeatStrategy = this.LIZ;
                infiniPhotosMusicBeatStrategy.getClass();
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
                if (i > 0) {
                    infiniPhotosMusicBeatStrategy.LJIIZILJ().cancel();
                    infiniPhotosMusicBeatStrategy.LJIIZILJ().setDuration(i);
                    infiniPhotosMusicBeatStrategy.LJIIZILJ().start();
                }
            }
        });
        LJIJI().LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    @Override // X.InterfaceC1881510yx8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI() {
        /*
            r4 = this;
            java.lang.Boolean r0 = r4.LJIJJ
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            kotlin.Lazy r0 = r4.LJIIZILJ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel r0 = (com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel) r0
            com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniMusicBeatModel r0 = r0.getMusicBeatModel()
            if (r0 != 0) goto L6c
            int r3 = r4.LJIJJ()
            int r0 = r4.LJIJI
            r2 = 1
            int r1 = r0 + 1
            r0 = 3
            int r0 = java.lang.Math.max(r0, r1)
            if (r3 < r0) goto L6a
            r3 = 1
        L28:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LJI
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()
            if (r0 == 0) goto L3c
            java.lang.Boolean r1 = r0.getOpenMusicBeats()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L51
        L3c:
            kotlin.Lazy r0 = r4.LJIILL
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1
            java.lang.String r0 = "key_is_open_switch"
            boolean r0 = r1.getBoolean(r0, r3)
            if (r0 == 0) goto L68
        L51:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LJI
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            int r0 = r0.size()
            if (r0 <= r2) goto L68
        L61:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r4.LJIJJ = r0
            return r2
        L68:
            r2 = 0
            goto L61
        L6a:
            r3 = 0
            goto L28
        L6c:
            boolean r2 = r0.isMusicBeatOpen()
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniPhotosMusicBeatStrategy.LJI():boolean");
    }

    public final boolean LJIL() {
        C696380RDd c696380RDdLIZ;
        List<String> listLIZ;
        ReplaceMusicModel replaceMusicModel;
        Boolean boolIsImageBeat;
        if (CreationReviewerExtKt.LLZZLLIL(this.LJI)) {
            return false;
        }
        if (!ABManager.getInstance().getBooleanValue(true, "replace_music_beat_optimize", 31744, false) && (replaceMusicModel = this.LJI.getPassThroughData().getReplaceMusicModel()) != null && (boolIsImageBeat = replaceMusicModel.isImageBeat()) != null) {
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

    @Override // X.InterfaceC1881510yx8
    public final void LJIIJJI(C1881530yxA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC1881510yx8
    public final int LJ(InterfaceC741680SwN interfaceC741680SwN) {
        return AVExternalServiceImpl.LIZ().abTestService().getSingleImageMinBeatDuration();
    }

    @Override // X.InterfaceC1881510yx8
    public final int LJIILL(InterfaceC741680SwN interfaceC741680SwN) {
        return AVExternalServiceImpl.LIZ().abTestService().getSingleImageMaxBeatDuration();
    }

    public final void LJJII(C1881520yx9 c1881520yx9) {
        this.LJIJJLI = c1881520yx9;
        Function1<? super C1881520yx9, Unit> function1 = this.LJJII;
        if (function1 != null) {
            function1.invoke(c1881520yx9);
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
        } else {
            InfiniWindowsPreviewApi infiniWindowsPreviewApi = this.LIZIZ;
            infiniWindowsPreviewApi.Mc0(infiniWindowsPreviewApi.YT(), "music_beats_click");
        }
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIILJJIL(int i) {
        C1881650yxM c1881650yxM = (C1881650yxM) this.LJJIIZI.getValue();
        c1881650yxM.getClass();
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniTextReadProxy:ensureReadFinishInBeats] longestTime = ");
        sb.append(i);
        C1G59.LIZJ(c432510Gqs, StringBuilderCache.release(sb));
        c1881650yxM.LJ = true;
        c1881650yxM.LJFF = i;
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIILLIIL(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    LJJIFFI(false);
                    LJJII(new C1881520yx9(false, false));
                    return;
                } else {
                    LJJIFFI(true);
                    LJJII(new C1881520yx9(true, false));
                    return;
                }
            }
            LJJIFFI(false);
            LJJII(new C1881520yx9(true, false));
            return;
        }
        LJJIFFI(true);
        LJJII(new C1881520yx9(false, false));
    }

    public final void LJJIFFI(boolean z) {
        this.LJIL = z;
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableClickBeat: ");
        sb.append(z);
        C1G59.LIZJ(c432510Gqs, StringBuilderCache.release(sb));
        Function1<? super Boolean, Unit> function1 = this.LJJIII;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        LJJIIJZLJL();
    }

    public final void LJJIIJ(String str) {
        if ((Intrinsics.areEqual(str, "SingleFingerFocus") || Intrinsics.areEqual(str, "SingleFingerFocusV2")) && EnableEditPlayControlNewStyle.LIZ()) {
            LJIIZILJ().pause();
            return;
        }
        C432510Gqs tag = C432510Gqs.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIJI().LJI(false);
        this.LJIJ = false;
        LJIIZILJ().cancel();
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJFF(int i) {
        if (!LJIJJLI()) {
            return;
        }
        if (!LJIJI().LIZ()) {
            C1G59.LJI(C432510Gqs.LIZIZ, "[InfiniPhotosMusicBeatStrategy:onMusicProgress] isMusicValid: false");
            return;
        }
        InterfaceC741680SwN interfaceC741680SwNR5 = this.LIZIZ.r5();
        InterfaceC741680SwN interfaceC741680SwNKy0 = this.LIZIZ.ky0(true);
        LJIJI().LJIIIIZZ(i, new C1881770yxY(interfaceC741680SwNR5.toString(), ((Number) ((Function1) this.LJJIIJZLJL.getValue()).invoke(interfaceC741680SwNR5)).intValue(), ((Number) ((Function1) this.LJJIIZ.getValue()).invoke(interfaceC741680SwNR5)).intValue(), -1), new C1881770yxY(String.valueOf(interfaceC741680SwNKy0), ((Number) ((Function1) this.LJJIIJZLJL.getValue()).invoke(interfaceC741680SwNKy0)).intValue(), ((Number) ((Function1) this.LJJIIZ.getValue()).invoke(interfaceC741680SwNKy0)).intValue(), -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIII(String str) {
        Number numberValueOf;
        if (!LJIJJLI()) {
            return;
        }
        if ((Intrinsics.areEqual(str, "SingleFingerFocus") || Intrinsics.areEqual(str, "SingleFingerFocusV2")) && EnableEditPlayControlNewStyle.LIZ()) {
            C1395270mIs.LIZJ(100L, new ALambdaS868S0100000_37(this, 505));
            return;
        }
        C432510Gqs tag = C432510Gqs.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (CreateEnableImageDynamic.LIZ()) {
            int iLLJILLL = (int) this.LIZJ.LLJILLL();
            C1881650yxM c1881650yxM = (C1881650yxM) this.LJJIIZI.getValue();
            if (c1881650yxM.LJ && c1881650yxM.LJFF == -1) {
                ((C1881650yxM) this.LJJIIZI.getValue()).LIZLLL();
            } else {
                C764390Tru c764390Tru = (C764390Tru) this.LIZIZ.L40().getValue();
                if (c764390Tru != null) {
                    numberValueOf = Float.valueOf(this.LIZIZ.r5().getPlayDuration() - c764390Tru.LIZJ);
                } else {
                    numberValueOf = Integer.valueOf(this.LIZIZ.r5().getPlayDuration());
                }
                C1881740yxV c1881740yxVLIZIZ = LJIJI().LIZIZ(iLLJILLL, numberValueOf.intValue() + 300, numberValueOf.intValue());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MusicBeatStrategy-switchPoint:");
                sb.append(c1881740yxVLIZIZ);
                sb.append(" restTime:");
                sb.append(numberValueOf);
                C1G59.LIZJ(tag, StringBuilderCache.release(sb));
                LJII(c1881740yxVLIZIZ, iLLJILLL, numberValueOf.intValue());
            }
        }
        LJIJI().LJI(true);
        LJIIZILJ().cancel();
        LJIIZILJ().start();
        this.LJIJ = true;
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIIIIZZ(Function1<? super C1881520yx9, Unit> function1, Function1<? super Boolean, Unit> function12) {
        this.LJJII = function1;
        this.LJJIII = function12;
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
        if (z3 != LJIJ()) {
            LJJIFFI(z3);
        }
    }

    @Override // X.InterfaceC1881510yx8
    public final void LIZLLL(C723090SHw c723090SHw, boolean z) {
        ALambdaS868S0100000_37 aLambdaS868S0100000_37 = new ALambdaS868S0100000_37(this, 506);
        if (!LJIL()) {
            C432510Gqs tag = C432510Gqs.LIZIZ;
            int i = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (C0TSQ.LIZJ(this.LJI)) {
                this.LJIILJJIL = c723090SHw;
            }
            LJJ(LJIJJ(), false);
            aLambdaS868S0100000_37.invoke();
            return;
        }
        if (c723090SHw == null) {
            C432510Gqs tag2 = C432510Gqs.LIZIZ;
            int i2 = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag2, "tag");
            aLambdaS868S0100000_37.invoke();
            LJJ(LJIJJ(), false);
            return;
        }
        this.LJIILJJIL = c723090SHw;
        AVMusic aVMusic = c723090SHw.LIZ;
        InfiniMusicPlayInfo infiniMusicPlayInfo = c723090SHw.LIZJ;
        long j = infiniMusicPlayInfo.LIZ;
        final int i3 = (int) j;
        final int i4 = (int) (j + infiniMusicPlayInfo.LIZIZ);
        List<Integer> second = ((C1900250zRM) this.LJIILLIIL.getValue()).LIZ(aVMusic, new InterfaceC1881730yxU() { // from class: X.0yxP
            @Override // X.InterfaceC1881730yxU
            public final void LIZ(AVMusic music, List<Integer> list) {
                Intrinsics.checkNotNullParameter(music, "music");
                AVMusic music2 = ((InfiniAudioModel) this.LIZ.LJIIZILJ.getValue()).getMusic();
                if (this.LIZ.LJIIJ.invoke().booleanValue() && music2 != null && Intrinsics.areEqual(music2.mid, music.mid) && list != null && !list.isEmpty()) {
                    C432510Gqs tag3 = C432510Gqs.LIZIZ;
                    int i5 = C1G59.LIZ;
                    Intrinsics.checkNotNullParameter(tag3, "tag");
                    this.LIZ.LJJIIZ(i3, i4, list);
                    return;
                }
                InfiniPhotosMusicBeatStrategy infiniPhotosMusicBeatStrategy = this.LIZ;
                infiniPhotosMusicBeatStrategy.LJJ(infiniPhotosMusicBeatStrategy.LJIJJ(), false);
            }
        }).getSecond();
        if (second != null && !second.isEmpty()) {
            C432510Gqs tag3 = C432510Gqs.LIZIZ;
            int i5 = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag3, "tag");
            LJJIIZ(i3, i4, second);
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
        q6();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008b  */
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
            int r1 = r6.q6()
            com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniMusicBeatModel$Companion r0 = com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniMusicBeatModel.Companion
            r0.getClass()
            r0 = 3
            r5 = 1
            if (r1 == r5) goto L64
            if (r1 != r0) goto L95
            r1 = 1
            int r0 = r6.LJJ
            if (r0 != 0) goto L65
            r4 = 1
        L1a:
            java.lang.String r1 = X.C181100g2.LIZ()
        L1e:
            androidx.fragment.app.FragmentActivity r0 = r6.LIZ
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r0, r1)
            X.0Gqs r2 = X.C432510Gqs.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[InfiniPhotosMusicBeatStrategy:onBeatClick] "
            r1.append(r0)
            r1.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            int r0 = X.C1G59.LIZ
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.Lazy r0 = r6.LJIILL
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1
            java.lang.String r0 = "key_is_open_switch"
            r1.storeBoolean(r0, r4)
            X.0yxT r0 = r6.LJIJI()
            r0.LIZJ()
            boolean r0 = r6.LJIJJLI()
            java.lang.String r2 = "music_beats_click"
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r1 = r6.LIZIZ
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi$LoopMode r0 = com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi.LoopMode.BEATS
            r1.Mc0(r0, r2)
            return
        L64:
            r1 = 0
        L65:
            r4 = r1 ^ 1
            kotlin.jvm.internal.ALambdaS14S1110000_16 r1 = new kotlin.jvm.internal.ALambdaS14S1110000_16
            r0 = 5
            r1.<init>(r6, r4, r7, r0)
            java.lang.String r0 = "change_sync_mode"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            X.0yx9 r0 = new X.0yx9
            r0.<init>(r4, r5)
            r6.LJJII(r0)
            if (r4 != 0) goto L1a
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r2 = "已恢复默认时长"
            java.lang.String r1 = "edit_beats_dismiss_note"
            r0 = 31744(0x7c00, float:4.4483E-41)
            java.lang.String r1 = r3.getStringValue(r5, r1, r0, r2)
            goto L1e
        L8b:
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r1 = r6.LIZIZ
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi$LoopMode r0 = r1.YT()
            r1.Mc0(r0, r2)
            return
        L95:
            kotlin.Lazy r0 = r6.LJIIZILJ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel r0 = (com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel) r0
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r0.getMusic()
            if (r0 == 0) goto Lc0
            X.0Tfu r0 = r6.LJIIIZ
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getData()
            X.0Roq r0 = r0.getMediaCount()
            int r1 = r0.LIZIZ
            int r0 = r0.LIZ
            int r1 = r1 + r0
            if (r1 > r5) goto Lc1
            r0 = 2131829076(0x7f112154, float:1.929111E38)
            java.lang.String r1 = X.C817760Vvn.LJFF(r0)
        Lbb:
            androidx.fragment.app.FragmentActivity r0 = r6.LIZ
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r0, r1)
        Lc0:
            return
        Lc1:
            r0 = 2131829075(0x7f112153, float:1.9291109E38)
            java.lang.String r1 = X.C817760Vvn.LJFF(r0)
            goto Lbb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniPhotosMusicBeatStrategy.zg(java.lang.String, kotlin.jvm.functions.Function1):void");
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJII(C1881740yxV switchPoint, int i, int i2) {
        Intrinsics.checkNotNullParameter(switchPoint, "switchPoint");
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicBeatStrategy-switchPoint:");
        sb.append(switchPoint);
        sb.append(" progress:");
        sb.append(i);
        C1G59.LIZJ(c432510Gqs, StringBuilderCache.release(sb));
        LJIJI().LJFF(i, switchPoint);
    }

    public final void LJJI(int i, int i2, List list) {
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
        LJIJI().LJII(list);
        if (list != null && !list.isEmpty()) {
            LJIJI().LIZLLL(i, i2);
        } else {
            LJIJI().LIZLLL(0, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIIZ(int i, int i2, List list) {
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
        LJJI(i, i2, list);
        LJJ(LJIJJ(), LJIJI().LIZ());
        if (LJIJJLI() && (pair = (Pair) this.LIZIZ.Nm().getValue()) != null && (first = pair.getFirst()) != null && first == InfiniWindowsPreviewApi.LoopMode.VIEWPAGER) {
            this.LIZIZ.Mc0(InfiniWindowsPreviewApi.LoopMode.BEATS, "music_beats_click");
        }
    }

    public InfiniPhotosMusicBeatStrategy(FragmentActivity activity, InfiniWindowsPreviewApi previewApi, C0SH7 infiniAudioPlayApi, InterfaceC725620SRp interfaceC725620SRp, InfiniProgressBarApi infiniProgressBarApi, InterfaceC769300Tzp interfaceC769300Tzp, CreationData creationData, C694510R5y c694510R5y, MutableLiveData mutableLiveData, C694510R5y packListChangedEvent, InterfaceC756950Tfu infiniProject, Function0 isResumed, Function1 loadMusic, Function3 playMusic, Function1 showCancelableToast) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        Intrinsics.checkNotNullParameter(infiniAudioPlayApi, "infiniAudioPlayApi");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packListChangedEvent, "packListChangedEvent");
        Intrinsics.checkNotNullParameter(infiniProject, "infiniProject");
        Intrinsics.checkNotNullParameter(isResumed, "isResumed");
        Intrinsics.checkNotNullParameter(loadMusic, "loadMusic");
        Intrinsics.checkNotNullParameter(playMusic, "playMusic");
        Intrinsics.checkNotNullParameter(showCancelableToast, "showCancelableToast");
        this.LIZ = activity;
        this.LIZIZ = previewApi;
        this.LIZJ = infiniAudioPlayApi;
        this.LIZLLL = interfaceC725620SRp;
        this.LJ = infiniProgressBarApi;
        this.LJFF = interfaceC769300Tzp;
        this.LJI = creationData;
        this.LJII = mutableLiveData;
        this.LJIIIIZZ = packListChangedEvent;
        this.LJIIIZ = infiniProject;
        this.LJIIJ = isResumed;
        this.LJIIJJI = loadMusic;
        this.LJIIL = playMusic;
        this.LJIILIIL = showCancelableToast;
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(711));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 497));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 496));
        this.LJIJ = true;
        this.LJIJI = AVExternalServiceImpl.LIZ().abTestService().getImageBeatMinPhotoCount();
        this.LJIJJLI = new C1881520yx9(false, false);
        this.LJJ = 0;
        this.LJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(697));
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 502));
        this.LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 501));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, LivePhotoEditExperiments.DEFAULT));
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, BuildConfig.VERSION_CODE));
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 499));
        this.LJJIJIIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 503));
        this.LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 735));
        this.LJJIJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 734));
    }
}
