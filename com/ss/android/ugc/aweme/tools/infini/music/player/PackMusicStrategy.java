package com.ss.android.ugc.aweme.tools.infini.music.player;

import X.C0SIE;
import X.C712670Rqg;
import X.C712690Rqi;
import X.C712700Rqj;
import X.C714490Rtc;
import X.C723090SHw;
import X.C759160TjT;
import X.InterfaceC729480Sch;
import X.InterfaceC741680SwN;
import Y.AObjectS287S0100000_17;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.ss.android.ugc.aweme.editframe.InfiniRecordThe2ndSupportAddDelayInMusicApi;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PackMusicStrategy implements InterfaceC729480Sch {
    public final LifecycleOwner LIZ;
    public final Function0<InfiniWindowsPreviewApi> LIZIZ;
    public final Function0<InterfaceC741680SwN> LIZJ;
    public final Function0<Boolean> LIZLLL;
    public final Function3<INLEMainTrackEditorRuntime, Long, Boolean, Unit> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public long LJII;
    public final C0SIE LJIIIIZZ;

    @Override // X.InterfaceC729480Sch
    public final void pause() {
    }

    @Override // X.InterfaceC729480Sch
    public final void resume() {
    }

    @Override // X.InterfaceC729480Sch
    public final void seek(long j) {
    }

    public final PackEditorRuntime LJFF() {
        return this.LIZJ.invoke().getEditor();
    }

    @Override // X.InterfaceC729480Sch
    public final long LLJILLL() {
        return LJFF().LJIJJ.invoke().LJIIJ().getCurrentPosition() / 1000;
    }

    @Override // X.InterfaceC729480Sch
    public final long getPlayDuration() {
        return LJFF().LJIJJ.invoke().LJIIJ().getDuration() / 1000;
    }

    @Override // X.InterfaceC729480Sch
    public final boolean isPlaying() {
        if (LJFF().LJIJJ.invoke().LJIIJ().state() == NLEPlayerState.STARTED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC729480Sch
    public final void LIZ() {
        LJFF().LJIIJJI().LJLJL(null, false);
        if (this.LIZLLL.invoke().booleanValue()) {
            this.LJ.invoke(LJFF().LJIIJ(), Long.valueOf(LJI(0L)), Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC729480Sch
    public final void LIZIZ(Function2<? super Float, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.invoke().X4(this.LIZIZ.invoke().r5(), this.LJIIIIZZ);
    }

    @Override // X.InterfaceC729480Sch
    public final void LIZJ(float f) {
        MusicParams music = LJFF().LJIIJJI().getMusic();
        if (music != null) {
            music.LJIIIZ = f;
            LJFF().LJIIJJI().LJLJL(music, false);
        }
    }

    @Override // X.InterfaceC729480Sch
    public final void LJ(float f) {
        if (LJFF().LIZLLL().LJJIL()) {
            LJFF().LIZLLL().LJJIJIIJI(f);
        } else {
            LJFF().LJIIJJI().LJJII(new C712670Rqg(f));
        }
    }

    public final long LJI(long j) {
        return Math.min(Math.max(j, ((Number) this.LJFF.getValue()).longValue()), ((Number) this.LJI.getValue()).longValue());
    }

    @Override // X.InterfaceC729480Sch
    public final void LJJLIIIJJI(InfiniMusicPlayInfo playInfo) {
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        MusicParams music = LJFF().LJIIJJI().getMusic();
        if (music != null) {
            long j = playInfo.LIZ;
            music.LJFF = j;
            music.LJI = j + playInfo.LIZIZ;
            music.LJIL = playInfo.LIZJ;
            LJFF().LJIIJJI().LJLJL(music, false);
        }
    }

    @Override // X.InterfaceC729480Sch
    public final void LIZLLL(C723090SHw musicInfo) {
        Boolean boolValueOf;
        AdvanceEditorModel advanceEditorModel;
        Intrinsics.checkNotNullParameter(musicInfo, "musicInfo");
        int i = MusicParams.LJJI;
        AVMusic aVMusic = musicInfo.LIZ;
        final MusicParams musicParamsLIZ = C712690Rqi.LIZ(new C712700Rqj(aVMusic.path, aVMusic.musicName, aVMusic.mid, aVMusic.duration));
        InfiniMusicPlayInfo infiniMusicPlayInfo = musicInfo.LIZJ;
        long j = infiniMusicPlayInfo.LIZ;
        musicParamsLIZ.LJFF = j;
        musicParamsLIZ.LJI = j + infiniMusicPlayInfo.LIZIZ;
        musicParamsLIZ.LJIL = infiniMusicPlayInfo.LIZJ;
        if (((Boolean) InfiniRecordThe2ndSupportAddDelayInMusicApi.LIZ.getValue()).booleanValue() && musicInfo.LIZJ.getDelay() != 0) {
            C714490Rtc.LIZ(musicInfo.LIZJ.getDelay(), musicParamsLIZ.LJII, musicParamsLIZ.LJIIIIZZ, musicParamsLIZ.LJFF, musicParamsLIZ.LJI, new Function4<Long, Long, Long, Long, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.player.PackMusicStrategy$adjustBgmParamsFromDelay$1
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Long l, Long l2, Long l3, Long l4) {
                    long jLongValue = l.longValue();
                    long jLongValue2 = l2.longValue();
                    long jLongValue3 = l3.longValue();
                    long jLongValue4 = l4.longValue();
                    MusicParams musicParams = musicParamsLIZ;
                    musicParams.LJII = jLongValue;
                    musicParams.LJIIIIZZ = jLongValue2;
                    musicParams.LJFF = jLongValue3;
                    musicParams.LJI = jLongValue4;
                    return Unit.INSTANCE;
                }
            });
        }
        INLEMusicEditorRuntime iNLEMusicEditorRuntimeLJIIJJI = LJFF().LJIIJJI();
        CreationData creationData = this.LIZJ.invoke().getCreationData();
        if (creationData != null && (advanceEditorModel = creationData.getAdvanceEditorModel()) != null) {
            boolValueOf = Boolean.valueOf(advanceEditorModel.isAdvancedEditDraft());
        } else {
            boolValueOf = null;
        }
        iNLEMusicEditorRuntimeLJIIJJI.LJLJL(musicParamsLIZ, C759160TjT.LIZLLL(boolValueOf));
        if (this.LIZLLL.invoke().booleanValue()) {
            this.LJII = musicInfo.LIZJ.LIZIZ;
            this.LJ.invoke(LJFF().LJIIJ(), Long.valueOf(LJI(musicInfo.LIZJ.LIZIZ)), Boolean.FALSE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0SIE] */
    public PackMusicStrategy(LifecycleOwner lifeCycleOwner, Function0<? extends InfiniWindowsPreviewApi> previewApi, Function0<? extends InterfaceC741680SwN> packProvider, Function0<Boolean> affectDuration, Function3<? super INLEMainTrackEditorRuntime, ? super Long, ? super Boolean, Unit> setResourcePlayTime) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        Intrinsics.checkNotNullParameter(packProvider, "packProvider");
        Intrinsics.checkNotNullParameter(affectDuration, "affectDuration");
        Intrinsics.checkNotNullParameter(setResourcePlayTime, "setResourcePlayTime");
        this.LIZ = lifeCycleOwner;
        this.LIZIZ = previewApi;
        this.LIZJ = packProvider;
        this.LIZLLL = affectDuration;
        this.LJ = setResourcePlayTime;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(303));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(302));
        this.LJIIIIZZ = new INLEPurePlayer.INLEPurePlayerInfoListener() { // from class: X.0SIE
            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LIZIZ() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LJI() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void onPlayEnd() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void onPrepared() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LIZ(int i, long j) {
                this.LIZ.LJFF().LJIIJJI().getMusic();
                this.LIZ.getClass();
            }
        };
        ((InfiniWindowsPreviewApi) previewApi.invoke()).Y2().observe(lifeCycleOwner, new AObjectS287S0100000_17(this, 113));
    }
}
