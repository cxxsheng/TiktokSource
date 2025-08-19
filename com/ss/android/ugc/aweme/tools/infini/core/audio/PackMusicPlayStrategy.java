package com.ss.android.ugc.aweme.tools.infini.core.audio;

import X.AbstractC729910SdO;
import X.C0SIA;
import X.C0SIC;
import X.C0SID;
import X.C0SIF;
import X.C0SIQ;
import X.C0SIS;
import X.C712670Rqg;
import X.C712690Rqi;
import X.C712700Rqj;
import X.C714490Rtc;
import X.C723090SHw;
import X.C759160TjT;
import X.InterfaceC725630SRq;
import X.InterfaceC741680SwN;
import Y.AObjectS287S0100000_17;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams;
import com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class PackMusicPlayStrategy implements InterfaceC725630SRq {
    public final Function0<Boolean> LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public long LJII;
    public final C0SIC LJIIIIZZ;
    public final C0SIS LJIIIZ;

    @Override // X.InterfaceC725630SRq
    public final void pause() {
    }

    @Override // X.InterfaceC725630SRq
    public final void resume() {
    }

    @Override // X.InterfaceC725630SRq
    public final void seek(long j) {
    }

    @Override // X.InterfaceC725630SRq
    public C0SIQ getType() {
        return this.LJIIIZ;
    }

    public final PackEditorRuntime LIZJ() {
        return ((LegacyWindowPreviewApi) this.LIZLLL.getValue()).r5().getEditor();
    }

    @Override // X.InterfaceC725630SRq
    public final long LLJILLL() {
        return LIZJ().LJIJJ.invoke().LJIIJ().getCurrentPosition() / 1000;
    }

    @Override // X.InterfaceC725630SRq
    public final long getPlayDuration() {
        return LIZJ().LJIJJ.invoke().LJIIJ().getDuration() / 1000;
    }

    @Override // X.InterfaceC725630SRq
    public final boolean isPlaying() {
        if (LIZJ().LJIJJ.invoke().LJIIJ().state() == NLEPlayerState.STARTED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC725630SRq
    public final void LIZ() {
        LIZJ().LJIIJJI().LJLJL(null, false);
        if (this.LIZ.invoke().booleanValue()) {
            LJIIIIZZ(LIZJ().LJIIJ(), LJII(0L), false);
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append('(');
        sb.append(hashCode());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC725630SRq
    public void LJFF(C0SIA op) {
        Intrinsics.checkNotNullParameter(op, "op");
        LJI(op);
    }

    @Override // X.InterfaceC725630SRq
    public final void LIZIZ(Function2<? super Float, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((LegacyWindowPreviewApi) this.LIZLLL.getValue()).X4(((LegacyWindowPreviewApi) this.LIZLLL.getValue()).r5(), this.LJIIIIZZ);
    }

    public final long LJII(long j) {
        return Math.min(Math.max(j, ((Number) this.LJFF.getValue()).longValue()), ((Number) this.LJI.getValue()).longValue());
    }

    @Override // X.InterfaceC725630SRq
    public final void LJJLIIIJJI(InfiniMusicPlayInfo playInfo) {
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        MusicParams music = LIZJ().LJIIJJI().getMusic();
        if (music != null) {
            long j = playInfo.LIZ;
            music.LJFF = j;
            music.LJI = j + playInfo.LIZIZ;
            music.LJIL = playInfo.LIZJ;
            LIZJ().LJIIJJI().LJLJL(music, false);
        }
    }

    @Override // X.InterfaceC725630SRq
    public void LJI(C0SIA op) {
        Intrinsics.checkNotNullParameter(op, "op");
        if (LIZJ().LIZLLL().LJJIL()) {
            LIZJ().LIZLLL().LJJIJIIJI(op.LIZIZ);
        } else {
            LIZJ().LJIIJJI().LJJII(new C712670Rqg(op.LIZIZ));
        }
        if (op.LIZJ.LIZIZ) {
            return;
        }
        InterfaceC741680SwN interfaceC741680SwNR5 = ((LegacyWindowPreviewApi) this.LIZLLL.getValue()).r5();
        if (!InfiniPackDataReviewerExtKt.LJIILLIIL(interfaceC741680SwNR5.getData())) {
            return;
        }
        interfaceC741680SwNR5.getEditor().LJI().q5(op.LIZIZ, !op.LIZJ.LIZ);
    }

    @Override // X.InterfaceC725630SRq
    public final void LIZLLL(C723090SHw musicInfo) {
        Intrinsics.checkNotNullParameter(musicInfo, "musicInfo");
        int i = MusicParams.LJJI;
        AVMusic aVMusic = musicInfo.LIZ;
        final MusicParams musicParamsLIZ = C712690Rqi.LIZ(new C712700Rqj(aVMusic.path, aVMusic.musicName, aVMusic.mid, aVMusic.duration));
        InfiniMusicPlayInfo infiniMusicPlayInfo = musicInfo.LIZJ;
        long j = infiniMusicPlayInfo.LIZ;
        musicParamsLIZ.LJFF = j;
        musicParamsLIZ.LJI = j + infiniMusicPlayInfo.LIZIZ;
        musicParamsLIZ.LJIL = infiniMusicPlayInfo.LIZJ;
        if (infiniMusicPlayInfo.getDelay() != 0) {
            C714490Rtc.LIZ(musicInfo.LIZJ.getDelay(), musicParamsLIZ.LJII, musicParamsLIZ.LJIIIIZZ, musicParamsLIZ.LJFF, musicParamsLIZ.LJI, new Function4<Long, Long, Long, Long, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.core.audio.PackMusicPlayStrategy$adjustBgmParamsFromDelay$1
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
        LIZJ().LJIIJJI().LJLJL(musicParamsLIZ, C759160TjT.LIZLLL(Boolean.valueOf(((CreationData) this.LJ.getValue()).getAdvanceEditorModel().isAdvancedEditDraft())));
        if (this.LIZ.invoke().booleanValue()) {
            this.LJII = musicInfo.LIZJ.LIZIZ;
            LJIIIIZZ(LIZJ().LJIIJ(), LJII(musicInfo.LIZJ.LIZIZ), false);
        }
    }

    @Override // X.InterfaceC725630SRq
    public void LJ(C0SIA op) {
        Intrinsics.checkNotNullParameter(op, "op");
        if (Intrinsics.areEqual(op.LIZ, AllMusicVolumeChangeType.LIZ)) {
            List<AudioParams> listLJJLIIIJLLLLLLLZ = LIZJ().LJIIJJI().LJJLIIIJLLLLLLLZ();
            if (!(listLJJLIIIJLLLLLLLZ instanceof Collection) || !listLJJLIIIJLLLLLLLZ.isEmpty()) {
                Iterator<T> it = listLJJLIIIJLLLLLLLZ.iterator();
                while (it.hasNext()) {
                    String str = ((AudioParams) it.next()).LJ;
                    if (str == null || str.length() == 0) {
                        INLEMusicEditorRuntime iNLEMusicEditorRuntimeLJIIJJI = LIZJ().LJIIJJI();
                        NLEModel nLEModelLJIIIZ = LIZJ().LIZ.LJIIIZ();
                        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                        iNLEMusicEditorRuntimeLJIIJJI.LJFF(nLEModelLJIIIZ);
                        break;
                    }
                }
            }
            List<AudioParams> listLJJLIIIJLLLLLLLZ2 = LIZJ().LJIIJJI().LJJLIIIJLLLLLLLZ();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJJLIIIJLLLLLLLZ2) {
                AudioParams.Type type = ((AudioParams) obj).LIZ;
                if (type != AudioParams.Type.GENERIC_TEMPLATE && AudioParams.LJIJI.contains(type)) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                AudioParams audioParams = (AudioParams) it2.next();
                audioParams.LJIIIZ = op.LIZIZ;
                LIZJ().LJIIJJI().LLIZLLLIL(audioParams);
            }
            MusicParams music = LIZJ().LJIIJJI().getMusic();
            if (music != null) {
                music.LJIIIZ = op.LIZIZ;
                LIZJ().LJIIJJI().LJLJL(music, false);
                return;
            }
            return;
        }
        MusicParams music2 = LIZJ().LJIIJJI().getMusic();
        if (music2 != null) {
            music2.LJIIIZ = op.LIZIZ;
            LIZJ().LJIIJJI().LJLJL(music2, false);
        }
    }

    public final void LJIIIIZZ(INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntime, long j, boolean z) {
        AbstractC729910SdO abstractC729910SdO;
        if (this.LIZIZ.invoke().booleanValue()) {
            if (z) {
                abstractC729910SdO = C0SID.LIZIZ;
            } else {
                abstractC729910SdO = C0SIF.LIZIZ;
            }
            iNLEMainTrackEditorRuntime.LLIIJLIL(j, abstractC729910SdO);
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0SIC] */
    public PackMusicPlayStrategy(ObjectContainer diContainer, Function0<Boolean> needUpdateDuration, Function0<Boolean> needUpdateResourcePlayTime) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(needUpdateDuration, "needUpdateDuration");
        Intrinsics.checkNotNullParameter(needUpdateResourcePlayTime, "needUpdateResourcePlayTime");
        this.LIZ = needUpdateDuration;
        this.LIZIZ = needUpdateResourcePlayTime;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(diContainer, 1004));
        this.LIZJ = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(diContainer, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        this.LIZLLL = lazy2;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(diContainer, 1003));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(286));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(285));
        this.LJIIIIZZ = new INLEPurePlayer.INLEPurePlayerInfoListener() { // from class: X.0SIC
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
                this.LIZ.LIZJ().LJIIJJI().getMusic();
                this.LIZ.getClass();
            }
        };
        this.LJIIIZ = C0SIS.LIZ;
        ((LegacyWindowPreviewApi) lazy2.getValue()).Y2().observe((LifecycleOwner) lazy.getValue(), new AObjectS287S0100000_17(this, 87));
    }
}
