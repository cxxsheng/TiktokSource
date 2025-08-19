package com.ss.android.ugc.aweme.tools.infini.music.beat;

import X.C1277204sR;
import X.C181100g2;
import X.C1879530ytw;
import X.C1879590yu2;
import X.C1881520yx9;
import X.C1881530yxA;
import X.C1881740yxV;
import X.C1881780yxZ;
import X.C1900810zSG;
import X.C1G59;
import X.C432510Gqs;
import X.C677850Qbc;
import X.C677860Qbd;
import X.C723090SHw;
import X.C725690SRw;
import X.C759160TjT;
import X.C817760Vvn;
import X.InterfaceC1881510yx8;
import X.InterfaceC1881620yxJ;
import X.InterfaceC679930Qey;
import X.InterfaceC683340QkT;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import Y.AConsumerS124S0100000_37;
import Y.AFunctionS469S0100000_37;
import Y.AObjectS291S0100000_37;
import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MusicSyncData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniMusicBeatModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilm;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS14S1110000_16;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS63S0201000_9;
import kotlin.jvm.internal.ALambdaS64S1300000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class InfiniStableMusicBeatStrategy implements InterfaceC1881510yx8 {
    public final FragmentActivity LIZ;
    public final LifecycleOwner LIZIZ;
    public final InfiniWindowsPreviewApi LIZJ;
    public final InfiniAudioModel LIZLLL;
    public final CreationData LJ;
    public final Function1<Boolean, Unit> LJFF;
    public final Function0<Boolean> LJI;
    public final Function0<Unit> LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public InterfaceC1881620yxJ LJIIJ;
    public final ArrayList<MusicSyncData> LJIIJJI;
    public C1881520yx9 LJIIL;
    public boolean LJIILIIL;
    public Function2<? super Integer, ? super Float, Unit> LJIILJJIL;
    public Function1<? super C1881520yx9, Unit> LJIILL;
    public Function1<? super Boolean, Unit> LJIILLIIL;
    public final int LJIIZILJ;
    public int LJIJ;
    public String LJIJI;
    public AVMusic LJIJJ;
    public long LJIJJLI;
    public boolean LJIL;
    public Long LJJ;
    public Long LJJI;
    public Long LJJIFFI;
    public Long LJJII;
    public Long LJJIII;
    public String LJJIIJ;
    public final CompositeDisposable LJJIIJZLJL;
    public final InfiniStableMusicBeatStrategy$downloadMusicInfo$1 LJJIIZ;

    @Override // X.InterfaceC1881510yx8
    public final void LIZIZ() {
        this.LJIL = false;
    }

    @Override // X.InterfaceC1881510yx8
    public final int LJ(InterfaceC741680SwN interfaceC741680SwN) {
        return -1;
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJFF(int i) {
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIIJ() {
        this.LJIILJJIL = null;
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIILJJIL(int i) {
    }

    @Override // X.InterfaceC1881510yx8
    public final int LJIILL(InterfaceC741680SwN interfaceC741680SwN) {
        return -1;
    }

    public abstract void LJIJJLI();

    public abstract List<InterfaceC732090Sgu> LJJIFFI();

    public abstract Function0<Boolean> LJJII();

    public abstract long LJJIII();

    public abstract long LJJIIJZLJL();

    public abstract Function1<String, Observable<AVMusic>> LJJIIZ();

    public abstract List<InfiniClipOriginalData> LJJIJ();

    public abstract Function3<AVMusic, InfiniMusicPlayInfo, Boolean, Unit> LJJIJIIJI();

    public abstract Function1<InterfaceC1881510yx8, Unit> LJJIJIIJIL();

    public abstract void LJJJ();

    @Override // X.InterfaceC1881510yx8
    public final void LJJLIIIJJI(InfiniMusicPlayInfo infiniMusicPlayInfo) {
        Intrinsics.checkNotNullParameter(infiniMusicPlayInfo, "infiniMusicPlayInfo");
    }

    @Override // X.InterfaceC1881510yx8
    public final boolean isClickable() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC1881510yx8
    public final boolean Th() {
        return this.LJIIL.LIZ;
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIIL() {
        this.LJJ = Long.valueOf(SystemClock.elapsedRealtime());
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIILIIL() {
        CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
        C1879590yu2.LJI(this.LIZ);
        LJJIJLIJ(0);
    }

    @Override // X.InterfaceC1881510yx8
    public final boolean LJI() {
        Boolean boolValueOf;
        InfiniMusicBeatModel musicBeatModel = this.LIZLLL.getMusicBeatModel();
        if (musicBeatModel != null) {
            boolValueOf = Boolean.valueOf(musicBeatModel.isMusicBeatOpen());
        } else {
            boolValueOf = null;
        }
        return C759160TjT.LIZLLL(boolValueOf);
    }

    @Override // X.InterfaceC1881510yx8
    public final int q6() {
        if (this.LJIILIIL) {
            if (this.LJIIL.LIZ) {
                return 3;
            }
            return 1;
        }
        if (this.LJIIL.LIZ) {
            return 2;
        }
        return 0;
    }

    @Override // X.InterfaceC1881510yx8
    public void LIZ() {
        LJJIL(LJJI(true));
        if (this.LJIIZILJ == 3) {
            LJJIJLIJ(9);
            this.LJIJI = this.LIZLLL.getMusicId();
        }
        this.LIZJ.Y2().observe(this.LIZIZ, new AObjectS291S0100000_37(this, 7));
        this.LJIL = true;
    }

    public final void LJIJI() {
        LJJJ();
        LJJIJLIJ(9);
        AVMusic aVMusic = this.LJIJJ;
        if (aVMusic != null) {
            Intrinsics.checkNotNull(aVMusic);
            LJIIZILJ(aVMusic, 0L, this.LJJIIJ, new ALambdaS510S0200000_37(this, aVMusic, 83));
        } else {
            LJIJJ(this);
        }
    }

    public final void LJJJI() {
        int iQ6 = q6();
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SingleMusicBeatStrategy]updateBeatState BeatState: ");
        sb.append(iQ6);
        sb.append(", openState ");
        sb.append(this.LJIIL);
        sb.append(" , enableClick ");
        sb.append(this.LJIILIIL);
        C1G59.LJIILIIL(c432510Gqs, StringBuilderCache.release(sb));
        this.LIZLLL.setMusicBeatModel(new InfiniMusicBeatModel(iQ6, null, false, false));
    }

    @Override // X.InterfaceC1881510yx8
    public final void destroy() {
        Context context;
        this.LJIL = false;
        CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
        FragmentActivity fragmentActivity = this.LIZ;
        if (fragmentActivity != null) {
            Iterator<C1879530ytw> it = C1879590yu2.LIZJ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C1879530ytw next = it.next();
                WeakReference<Context> weakReference = next.LIZ;
                if (weakReference != null) {
                    context = weakReference.get();
                } else {
                    context = null;
                }
                if (Intrinsics.areEqual(context, fragmentActivity)) {
                    next.LIZIZ = null;
                }
            }
        } else {
            Iterator<C1879530ytw> it2 = C1879590yu2.LIZJ.iterator();
            while (it2.hasNext()) {
                it2.next().LIZIZ = null;
            }
        }
        C1879590yu2.LIZJ.clear();
        this.LJJIIJZLJL.clear();
    }

    public static String LJJ(String str) {
        if (!FileHelper.LIZ(str)) {
            return null;
        }
        return str;
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIIJJI(C1881530yxA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIIIZ(int i) {
        if (i == 3) {
            LJJIJLIJ(9);
        } else {
            LJJIJLIJ(6);
        }
    }

    @Override // X.InterfaceC1881510yx8
    public final void sh(boolean z) {
        int i;
        if (z || (i = this.LJIIIZ) == 9 || i == 7) {
            LJIL(null, z);
        }
    }

    public static final void LJIJJ(InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy) {
        infiniStableMusicBeatStrategy.LJIJJ = null;
        InterfaceC1881620yxJ interfaceC1881620yxJ = infiniStableMusicBeatStrategy.LJIIJ;
        if (interfaceC1881620yxJ != null && interfaceC1881620yxJ.isShowing()) {
            C1G59.LIZJ(C432510Gqs.LIZIZ, "[SingleMusicBeatStrategy]Close Dialog#1");
            InterfaceC1881620yxJ interfaceC1881620yxJ2 = infiniStableMusicBeatStrategy.LJIIJ;
            if (interfaceC1881620yxJ2 != null) {
                interfaceC1881620yxJ2.dismiss();
            }
        }
    }

    @Override // X.InterfaceC1881510yx8
    public final void LIZJ(C725690SRw snapshot) {
        int i;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        C723090SHw c723090SHw = snapshot.LIZ;
        if (c723090SHw != null && c723090SHw.LIZ != null) {
            if (snapshot.LIZIZ == 3) {
                i = 9;
            } else {
                i = 4;
            }
            LJJIJLIJ(i);
            return;
        }
        LJJIJLIJ(0);
    }

    public final boolean LJJI(boolean z) {
        if (z) {
            int size = LJJIJ().size();
            LJIJJLI();
            if (size > 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long LJJIIJ(long j) {
        Lazy lazy = MusicBeatsImageDurationCancelLimit.LIZ;
        if (!((Boolean) MusicBeatsImageDurationCancelLimit.LIZ.getValue()).booleanValue()) {
            return Math.max(j, LJJIII());
        }
        return j;
    }

    public final void LJJIL(boolean z) {
        this.LJIILIIL = z;
        Function1<? super Boolean, Unit> function1 = this.LJIILLIIL;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        LJJJI();
    }

    public final void LJJIZ(C1881520yx9 value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJIIL = value;
        Function1<? super C1881520yx9, Unit> function1 = this.LJIILL;
        if (function1 != null) {
            function1.invoke(value);
        }
        LJJJI();
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIILLIIL(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    LJJIL(false);
                    LJJIZ(new C1881520yx9(false, false));
                    return;
                } else {
                    LJJIL(true);
                    LJJIZ(new C1881520yx9(true, false));
                    return;
                }
            }
            LJJIL(false);
            LJJIZ(new C1881520yx9(true, false));
            return;
        }
        LJJIL(true);
        LJJIZ(new C1881520yx9(false, false));
    }

    public final float LJJIIZI(AVMusic aVMusic) {
        int iMin;
        Lazy lazy = MusicBeatsMaxDurationEnable.LIZ;
        if (((Boolean) MusicBeatsMaxDurationEnable.LIZ.getValue()).booleanValue()) {
            int size = LJJIJ().size();
            Lazy lazy2 = MusicBeatsTrackDuration.LIZ;
            int iMax = Math.max(20000, size * ((Number) MusicBeatsTrackDuration.LIZ.getValue()).intValue() * 1000);
            Lazy lazy3 = MusicBeatsMaxDuration.LIZ;
            iMin = Math.min(iMax, Math.min(((Number) MusicBeatsMaxDuration.LIZ.getValue()).intValue() * 1000, aVMusic.duration));
        } else {
            iMin = Math.min(20000, aVMusic.duration);
        }
        return iMin;
    }

    public final void LJJIJLIJ(int i) {
        this.LJIIIZ = i;
        if (i != 0 && i != 1) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            if (i != 7) {
                                if (i == 9) {
                                    LJJIZ(new C1881520yx9(true, false));
                                    LJJIL(LJJI(true));
                                    return;
                                }
                                return;
                            }
                        } else {
                            LJJIZ(new C1881520yx9(false, false));
                            LJJIL(LJJI(true));
                            return;
                        }
                    }
                } else {
                    LJJIL(LJJI(true));
                    return;
                }
            }
            LJJIZ(new C1881520yx9(false, false));
            LJJJ();
            LJJIL(LJJI(true));
            return;
        }
        LJJIZ(new C1881520yx9(this.LJIIL.LIZ, false));
        LJJIL(LJJI(true));
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJIIIIZZ(Function1<? super C1881520yx9, Unit> function1, Function1<? super Boolean, Unit> function12) {
        this.LJIILL = function1;
        this.LJIILLIIL = function12;
    }

    public final void LJJIJIL(int i, AVMusic aVMusic) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l = this.LJJ;
        long jLongValue4 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jElapsedRealtime - jLongValue;
        Long l2 = this.LJJI;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = 0;
        }
        long j2 = j - jLongValue2;
        Long l3 = this.LJJIFFI;
        if (l3 != null) {
            jLongValue3 = l3.longValue();
        } else {
            jLongValue3 = 0;
        }
        long j3 = j2 - jLongValue3;
        Long l4 = this.LJJII;
        if (l4 != null) {
            jLongValue4 = l4.longValue();
        }
        this.LJJIII = Long.valueOf(j3 - jLongValue4);
        CreativeMonitorExperiment.LJII("auto_load_music_sound_sync", new ALambdaS63S0201000_9(this, aVMusic, i, 14));
    }

    @Override // X.InterfaceC1881510yx8
    public final void LIZLLL(C723090SHw c723090SHw, boolean z) {
        String musicId;
        String musicId2;
        long j;
        AVMusic aVMusic;
        AVMusic aVMusic2;
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SingleMusicBeatStrategy]updateMusicInfo: lastBeatMusicId:");
        sb.append(this.LJIJI);
        sb.append(", curMusicId: ");
        if (c723090SHw != null && (aVMusic2 = c723090SHw.LIZ) != null) {
            musicId = aVMusic2.getMusicId();
        } else {
            musicId = null;
        }
        sb.append(musicId);
        sb.append(", isInit:");
        sb.append(z);
        sb.append(", fromDraft:");
        sb.append(this.LJ.fromDraft());
        sb.append(' ');
        C1G59.LJIILIIL(c432510Gqs, StringBuilderCache.release(sb));
        if (CreationReviewerExtKt.LJLZ(this.LJ)) {
            return;
        }
        String str = this.LJIJI;
        if (c723090SHw != null && (aVMusic = c723090SHw.LIZ) != null) {
            musicId2 = aVMusic.getMusicId();
        } else {
            musicId2 = null;
        }
        if (!Intrinsics.areEqual(str, musicId2)) {
            if (z && this.LJ.fromDraft()) {
                return;
            }
            this.LJIJ = q6();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[SingleMusicBeatStrategy]updateMusicInfo: beforeState ");
            sb2.append(this.LJIJ);
            C1G59.LJIILIIL(c432510Gqs, StringBuilderCache.release(sb2));
            int i = this.LJIIIZ;
            if (1 <= i && i < 6) {
                LJIILIIL();
            }
            if (c723090SHw != null && c723090SHw.LIZ != null) {
                this.LJIJJ = c723090SHw.LIZ;
                InfiniMusicPlayInfo infiniMusicPlayInfo = c723090SHw.LIZJ;
                if (infiniMusicPlayInfo != null) {
                    j = infiniMusicPlayInfo.LIZ;
                } else {
                    j = 0;
                }
                this.LJIJJLI = j;
                LJJIJLIJ(1);
                String str2 = C1900810zSG.LIZ;
                C1900810zSG.LJIIIIZZ(c723090SHw.LIZ);
                CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
                C1879590yu2.LIZLLL(this.LIZ, c723090SHw.LIZ, this.LJJIIZ, CreationReviewerExtKt.LLLFF(this.LJ));
                return;
            }
            if (this.LJIIIZ == 9) {
                LJIL(null, false);
            }
            if (CreationReviewerExtKt.LLLLLL(this.LJ) && EnableEditKitAudio.LIZ() && this.LJ.getAdvanceEditorModel().getMusicList().isEmpty()) {
                this.LJFF.invoke(Boolean.FALSE);
            }
            LJJIJLIJ(6);
        }
    }

    public final void LJIL(String str, boolean z) {
        long jLJJIIJZLJL;
        C1G59.LJIILIIL(C432510Gqs.LIZIZ, "[SingleMusicBeatStrategy] cancelAlgorithmToPack");
        if (z || this.LJI.invoke().booleanValue()) {
            long j = 0;
            int i = 0;
            for (Object obj : LJJIFFI()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) obj;
                if (interfaceC732090Sgu.getResourceInfo().getSecond().intValue() == 3) {
                    jLJJIIJZLJL = interfaceC732090Sgu.LJJIL();
                } else {
                    jLJJIIJZLJL = LJJIIJZLJL();
                }
                long j2 = j + jLJJIIJZLJL;
                interfaceC732090Sgu.LJIIJJI(interfaceC732090Sgu.LJJIJ().getSpeedInTrack(), 0L, jLJJIIJZLJL, j, (long) (j2 / interfaceC732090Sgu.LJJIJ().getSpeedInTrack()), "StableMusicBeatCancelAlgo");
                j = j2;
                i = i2;
            }
        }
        LJJIJLIJ(6);
        if (MixMaterialEditOneClickFilm.LIZ(this.LJ) && CreationReviewerExtKt.LLIILII(this.LJ)) {
            return;
        }
        if ((CreationReviewerExtKt.LLLLLLIL(this.LJ, null) && CreationReviewerExtKt.LLIILII(this.LJ)) || this.LJ.getAdvanceEditorModel().isAdvancedEditDraft() || Intrinsics.areEqual(str, "InfiniMemoriesMusicBeatStrategy")) {
            return;
        }
        this.LJII.invoke();
        FragmentActivity context = this.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        String stringValue = ABManager.getInstance().getStringValue(true, "edit_beats_dismiss_note", 31744, "已恢复默认时长");
        Intrinsics.checkNotNullExpressionValue(stringValue, "text(...)");
        C1277204sR c1277204sR = new C1277204sR(context);
        c1277204sR.setTipsText(stringValue);
        c1277204sR.d.setVisibility(8);
        c1277204sR.b.setVisibility(8);
        C677850Qbc c677850Qbc = new C677850Qbc();
        C677860Qbd c677860Qbd = c677850Qbc.LIZ;
        c677860Qbd.LIZIZ = c1277204sR;
        c677860Qbd.LJFF = ReportExperiment.REPORT_RANDOM_MAX;
        CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
    }

    @Override // X.InterfaceC1881510yx8
    public final void zg(String from, Function1<? super Integer, Unit> function1) {
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        InfiniMusicPlayInfo infiniMusicPlayInfo2;
        InterfaceC1881620yxJ interfaceC1881620yxJ;
        Observable<R> map;
        Observable observableDoOnSubscribe;
        Intrinsics.checkNotNullParameter(from, "from");
        this.LJJIIJ = from;
        this.LJJ = Long.valueOf(SystemClock.elapsedRealtime());
        int i = this.LJIIIZ;
        if (i != 3) {
            long j = 0;
            if (i != 5 && i != 6) {
                String musicId = null;
                if (i != 8) {
                    if (i != 9) {
                        LJJJ();
                        LJJJ();
                        if (!Intrinsics.areEqual(from, "music_auto_film_click")) {
                            LJIILIIL();
                        }
                        if (Intrinsics.areEqual(from, "from_template_beat")) {
                            interfaceC1881620yxJ = null;
                        } else if (((Boolean) MusicBeatsToastAB.LIZ.getValue()).booleanValue()) {
                            FragmentActivity context = this.LIZ;
                            CreationData creationData = this.LJ;
                            ALambdaS868S0100000_37 aLambdaS868S0100000_37 = new ALambdaS868S0100000_37(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(creationData, "creationData");
                            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115f9c);
                            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                            final InterfaceC683340QkT toast = C1881780yxZ.LIZ(-1, context, strLJFF, new ALambdaS534S0200000_9(creationData, (CreationData) aLambdaS868S0100000_37, (Function0<Unit>) 106), true);
                            Intrinsics.checkNotNullParameter(toast, "toast");
                            interfaceC1881620yxJ = new InterfaceC1881620yxJ() { // from class: X.0yxI
                                public boolean LIZ;

                                @Override // X.InterfaceC1881620yxJ
                                public final boolean isShowing() {
                                    return this.LIZ;
                                }

                                @Override // X.InterfaceC1881620yxJ
                                public final void dismiss() {
                                    toast.hide();
                                    this.LIZ = false;
                                }

                                @Override // X.InterfaceC1881620yxJ
                                public final void show() {
                                    toast.show();
                                    this.LIZ = true;
                                }
                            };
                        } else {
                            FragmentActivity context2 = this.LIZ;
                            final ALambdaS868S0100000_37 aLambdaS868S0100000_372 = new ALambdaS868S0100000_37(this, 512);
                            Intrinsics.checkNotNullParameter(context2, "context");
                            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE_AFTER_5S);
                            creativeStyleProgressBuilder.LIZ.LJI = new DialogInterface.OnCancelListener() { // from class: X.0jks
                                @Override // android.content.DialogInterface.OnCancelListener
                                public final void onCancel(DialogInterface dialogInterface) {
                                    aLambdaS868S0100000_372.invoke();
                                }
                            };
                            creativeStyleProgressBuilder.LIZ.LIZJ = C817760Vvn.LJFF(R.string.__res_0x7f11862b);
                            final InterfaceC679930Qey progress = CreativeStyleProgressFactory.LIZ(context2, 1605, creativeStyleProgressBuilder);
                            Intrinsics.checkNotNullParameter(progress, "progress");
                            interfaceC1881620yxJ = new InterfaceC1881620yxJ() { // from class: X.0yxH
                                @Override // X.InterfaceC1881620yxJ
                                public final void dismiss() {
                                    progress.dismiss();
                                }

                                @Override // X.InterfaceC1881620yxJ
                                public final boolean isShowing() {
                                    return progress.isShowing();
                                }

                                @Override // X.InterfaceC1881620yxJ
                                public final void show() {
                                    progress.show();
                                }
                            };
                        }
                        this.LJIIJ = interfaceC1881620yxJ;
                        if (CreationReviewerExtKt.LLLLLLJ(this.LJ, null)) {
                            String strLJJLIIIJL = CreationReviewerExtKt.LJJLIIIJL(this.LJ, null);
                            if (strLJJLIIIJL == null) {
                                AVMusic music = this.LIZLLL.getMusic();
                                if (music != null) {
                                    musicId = music.getMusicId();
                                }
                            } else {
                                musicId = strLJJLIIIJL;
                            }
                        } else {
                            AVMusic music2 = this.LIZLLL.getMusic();
                            if (music2 != null) {
                                musicId = music2.getMusicId();
                            }
                        }
                        Observable<AVMusic> observableInvoke = LJJIIZ().invoke(musicId);
                        if (observableInvoke != null && (map = observableInvoke.map(new AFunctionS469S0100000_37((Function1) new ALambdaS913S0100000_29(this, 936), 11))) != 0 && (observableDoOnSubscribe = map.doOnSubscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 566), 47))) != null) {
                            observableDoOnSubscribe.subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 567), 47), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 568), 47));
                            return;
                        }
                        return;
                    }
                    Boolean boolInvoke = LJJII().invoke();
                    Boolean bool = Boolean.FALSE;
                    if (Intrinsics.areEqual(boolInvoke, bool)) {
                        CreativeMonitorExperiment.LJII("change_sync_mode", new ALambdaS14S1110000_16(this, true, from, 7));
                        if (this.LIZLLL.getMusic() == null) {
                            if (this.LJIJJ != null) {
                                LJIJI();
                                return;
                            } else {
                                LJJIJLIJ(0);
                                return;
                            }
                        }
                        AVMusic music3 = this.LIZLLL.getMusic();
                        if (music3 == null) {
                            return;
                        }
                        C723090SHw musicInfo = this.LIZLLL.getMusicInfo();
                        if (musicInfo != null && (infiniMusicPlayInfo2 = musicInfo.LIZJ) != null) {
                            j = infiniMusicPlayInfo2.LIZ;
                        }
                        LJIIZILJ(music3, j, from, null);
                        return;
                    }
                    CreativeMonitorExperiment.LJII("change_sync_mode", new ALambdaS14S1110000_16(this, false, from, 7));
                    LJIL(from, false);
                    if (!CreationReviewerExtKt.LLLLLL(this.LJ)) {
                        return;
                    }
                    this.LJFF.invoke(bool);
                    return;
                }
                CreativeStyleToastFactory.LIZJ(this.LIZ, "卡点失败");
                C723090SHw musicInfo2 = this.LIZLLL.getMusicInfo();
                if (musicInfo2 == null) {
                    return;
                }
                LJJIJL(musicInfo2.LIZ, musicInfo2.LIZJ.LIZ, null);
                return;
            }
            CreativeMonitorExperiment.LJII("change_sync_mode", new ALambdaS14S1110000_16(this, true, from, 7));
            if (this.LIZLLL.getMusic() == null) {
                if (this.LJIJJ != null) {
                    LJIJI();
                    return;
                } else {
                    LJJIJLIJ(0);
                    return;
                }
            }
            AVMusic music4 = this.LIZLLL.getMusic();
            if (music4 == null) {
                return;
            }
            C723090SHw musicInfo3 = this.LIZLLL.getMusicInfo();
            if (musicInfo3 != null && (infiniMusicPlayInfo = musicInfo3.LIZJ) != null) {
                j = infiniMusicPlayInfo.LIZ;
            }
            LJIIZILJ(music4, j, from, function1);
            return;
        }
        CreativeStyleToastFactory.LIZJ(this.LIZ, "当前音乐不支持卡点");
    }

    @Override // X.InterfaceC1881510yx8
    public final void LJII(C1881740yxV switchPoint, int i, int i2) {
        Intrinsics.checkNotNullParameter(switchPoint, "switchPoint");
    }

    public final void LJJIJL(final AVMusic musicModel, final long j, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Disposable disposableSubscribe = Single.create(new SingleOnSubscribe() { // from class: X.0yxG
            /* JADX WARN: Removed duplicated region for block: B:17:0x0086  */
            @Override // io.reactivex.SingleOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(io.reactivex.SingleEmitter<com.ss.android.ttve.vealgorithm.params.VESmartCutParam> r8) {
                /*
                    Method dump skipped, instructions count: 289
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1881590yxG.subscribe(io.reactivex.SingleEmitter):void");
            }
        }).map(new AFunctionS469S0100000_37((Function1) AFLambdaS383S0000000_25.get$arr$(579), 11)).map(new AFunctionS469S0100000_37((Function1) new ALambdaS921S0100000_37(this, 569), 11)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS510S0200000_37(this, (InfiniStableMusicBeatStrategy) function1, (Function1<? super Boolean, Unit>) 84), 47), new AConsumerS124S0100000_37((Function1) new ALambdaS510S0200000_37(this, (InfiniStableMusicBeatStrategy) function1, (Function1<? super Boolean, Unit>) 85), 47));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LJJIIJZLJL.add(disposableSubscribe);
    }

    public final void LJIIZILJ(AVMusic aVMusic, long j, String str, Function1<? super Integer, Unit> function1) {
        if (this.LJIIJJI.isEmpty()) {
            if (!Intrinsics.areEqual(str, "InfiniMemoriesMusicBeatStrategy")) {
                CreativeStyleToastFactory.LIZJ(this.LIZ, "该音乐不支持卡点");
            }
            if (function1 != null) {
                function1.invoke(-1);
            }
        }
        if (LJJIFFI().size() != this.LJIIJJI.size()) {
            LJJIJL(aVMusic, j, new ALambdaS64S1300000_37(this, (InfiniStableMusicBeatStrategy) function1, (Function1<? super Integer, Unit>) str, (String) aVMusic, (AVMusic) 5));
        } else {
            LJIJ(this, function1, str, aVMusic);
        }
    }

    public static final void LJIJ(InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy, Function1 function1, String str, AVMusic aVMusic) {
        if (infiniStableMusicBeatStrategy.LJI.invoke().booleanValue()) {
            long j = 0;
            int i = 0;
            for (Object obj : infiniStableMusicBeatStrategy.LJJIFFI()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) obj;
                MusicSyncData musicSyncData = infiniStableMusicBeatStrategy.LJIIJJI.get(i);
                Intrinsics.checkNotNullExpressionValue(musicSyncData, "get(...)");
                MusicSyncData musicSyncData2 = musicSyncData;
                long videoEnd = (musicSyncData2.getVideoEnd() - musicSyncData2.getVideoStart()) + j;
                interfaceC732090Sgu.LJIIJJI(interfaceC732090Sgu.LJJIJ().getSpeedInTrack(), musicSyncData2.getVideoStart(), musicSyncData2.getVideoEnd(), j, (long) (videoEnd / interfaceC732090Sgu.LJJIJ().getSpeedInTrack()), "StableMusicBeatApplyAlgoAsync");
                i = i2;
                j = videoEnd;
            }
        }
        infiniStableMusicBeatStrategy.LJJIJLIJ(9);
        if (str == null && !infiniStableMusicBeatStrategy.LJIIIIZZ && !CreationReviewerExtKt.LLLIIII(infiniStableMusicBeatStrategy.LJ)) {
            infiniStableMusicBeatStrategy.LJJIJIIJIL().invoke(infiniStableMusicBeatStrategy);
            infiniStableMusicBeatStrategy.LJIIIIZZ = true;
        } else {
            if (!Intrinsics.areEqual(str, "InfiniMemoriesMusicBeatStrategy")) {
                if (Intrinsics.areEqual(str, "from_template_beat")) {
                    infiniStableMusicBeatStrategy.LJII.invoke();
                }
                if (infiniStableMusicBeatStrategy.LJI.invoke().booleanValue()) {
                    CreativeStyleToastFactory.LIZJ(infiniStableMusicBeatStrategy.LIZ, C181100g2.LIZ());
                }
            }
            if (CreationReviewerExtKt.LLLLLL(infiniStableMusicBeatStrategy.LJ)) {
                infiniStableMusicBeatStrategy.LJFF.invoke(Boolean.TRUE);
            }
        }
        infiniStableMusicBeatStrategy.LJIJI = aVMusic.getMusicId();
        if (function1 != null) {
            function1.invoke(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InfiniStableMusicBeatStrategy(FragmentActivity activity, LifecycleOwner lifecycleOwner, InfiniWindowsPreviewApi previewApi, InfiniAudioModel audioData, CreationData creationData, Function1<? super Boolean, Unit> setVolumeMuted, Function0<Boolean> shouldUpdatePackDuration, Function0<Unit> hideMusicBeatLoading) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        Intrinsics.checkNotNullParameter(audioData, "audioData");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(setVolumeMuted, "setVolumeMuted");
        Intrinsics.checkNotNullParameter(shouldUpdatePackDuration, "shouldUpdatePackDuration");
        Intrinsics.checkNotNullParameter(hideMusicBeatLoading, "hideMusicBeatLoading");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = previewApi;
        this.LIZLLL = audioData;
        this.LJ = creationData;
        this.LJFF = setVolumeMuted;
        this.LJI = shouldUpdatePackDuration;
        this.LJII = hideMusicBeatLoading;
        this.LJIIJJI = new ArrayList<>();
        this.LJIIL = new C1881520yx9(false, false);
        this.LJIL = true;
        this.LJJIIJZLJL = new CompositeDisposable();
        InfiniMusicBeatModel musicBeatModel = audioData.getMusicBeatModel();
        int beatModeState = musicBeatModel != null ? musicBeatModel.getBeatModeState() : 0;
        this.LJIIZILJ = beatModeState;
        this.LJIJ = beatModeState;
        this.LJJIIZ = new InfiniStableMusicBeatStrategy$downloadMusicInfo$1(this);
    }
}
