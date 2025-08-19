package com.ss.android.ugc.aweme.tools.infini.core.audio;

import X.C0SIA;
import X.C0SIQ;
import X.C0SIT;
import X.C14IW;
import X.C1DQ2;
import X.C1DWL;
import X.C712670Rqg;
import X.C723090SHw;
import X.InterfaceC725630SRq;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.core.audio.player.LifecycleAwareMusicPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class ProjectMusicPlayerStrategy implements InterfaceC725630SRq {
    public final ObjectContainer LIZ;
    public final C0SIT LIZIZ;
    public final InterfaceC756950Tfu LIZJ;
    public final FragmentActivity LIZLLL;
    public AVMusic LJ;
    public Function2<? super Float, ? super Integer, Unit> LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC725630SRq
    public final void LJFF(C0SIA op) {
        Intrinsics.checkNotNullParameter(op, "op");
    }

    @Override // X.InterfaceC725630SRq
    public final C0SIQ getType() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC725630SRq
    public final void pause() {
        LIZJ().LIZLLL();
    }

    public final LifecycleAwareMusicPlayer LIZJ() {
        return (LifecycleAwareMusicPlayer) this.LJI.getValue();
    }

    @Override // X.InterfaceC725630SRq
    public final long LLJILLL() {
        return LIZJ().LIZIZ().LIZ();
    }

    @Override // X.InterfaceC725630SRq
    public final long getPlayDuration() {
        if (this.LJ != null) {
            return r0.duration;
        }
        return 0L;
    }

    @Override // X.InterfaceC725630SRq
    public final boolean isPlaying() {
        return LIZJ().LIZJ();
    }

    @Override // X.InterfaceC725630SRq
    public final void LIZ() {
        LIZJ().LIZLLL();
        LIZJ().e = false;
        this.LJ = null;
    }

    @Override // X.InterfaceC725630SRq
    public final void resume() {
        LifecycleAwareMusicPlayer lifecycleAwareMusicPlayerLIZJ = LIZJ();
        if (!lifecycleAwareMusicPlayerLIZJ.c && lifecycleAwareMusicPlayerLIZJ.e) {
            lifecycleAwareMusicPlayerLIZJ.d = false;
            C1DQ2 c1dq2 = lifecycleAwareMusicPlayerLIZJ.LIZIZ().LIZJ;
            if (c1dq2 != null) {
                c1dq2.resume();
            }
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ProjectMusicPlayerStrategy.class.getSimpleName());
        sb.append('(');
        sb.append(hashCode());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC725630SRq
    public final void LIZIZ(Function2<? super Float, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJFF = listener;
    }

    @Override // X.InterfaceC725630SRq
    public final void LJ(C0SIA op) {
        Intrinsics.checkNotNullParameter(op, "op");
        LifecycleAwareMusicPlayer lifecycleAwareMusicPlayerLIZJ = LIZJ();
        float f = op.LIZIZ;
        lifecycleAwareMusicPlayerLIZJ.LJI(f, f);
    }

    @Override // X.InterfaceC725630SRq
    public final void LJJLIIIJJI(final InfiniMusicPlayInfo playInfo) {
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZLLL.getWindow()), new Runnable() { // from class: X.0Scb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleAwareMusicPlayer lifecycleAwareMusicPlayerLIZJ = this.a.LIZJ();
                final InfiniMusicPlayInfo infiniMusicPlayInfo = playInfo;
                long j = infiniMusicPlayInfo.LIZ;
                lifecycleAwareMusicPlayerLIZJ.LJFF((int) j, (int) (j + infiniMusicPlayInfo.LIZIZ), infiniMusicPlayInfo.LIZJ, new C14IW() { // from class: X.0Scc
                    @Override // X.C14IW
                    public final void onCompletion(boolean z) {
                        if (!z) {
                            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("seek to ");
                            sb.append(infiniMusicPlayInfo.LIZ);
                            sb.append(" fail");
                            C1G59.LJI(c432510Gqs, StringBuilderCache.release(sb));
                        }
                    }
                });
            }
        });
    }

    @Override // X.InterfaceC725630SRq
    public final void seek(final long j) {
        LifecycleAwareMusicPlayer lifecycleAwareMusicPlayerLIZJ = LIZJ();
        int i = (int) j;
        C14IW c14iw = new C14IW() { // from class: X.0Scd
            @Override // X.C14IW
            public final void onCompletion(boolean z) {
                if (!z) {
                    C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("seek to ");
                    sb.append(j);
                    sb.append(" fail");
                    C1G59.LJI(c432510Gqs, StringBuilderCache.release(sb));
                    return;
                }
                C432510Gqs c432510Gqs2 = C432510Gqs.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("music seek to ");
                sb2.append(j);
                sb2.append(" success");
                C1G59.LIZJ(c432510Gqs2, StringBuilderCache.release(sb2));
            }
        };
        C1DQ2 c1dq2 = lifecycleAwareMusicPlayerLIZJ.LIZIZ().LIZJ;
        if (c1dq2 != null) {
            c1dq2.LJIIIZ(i, c14iw);
        }
    }

    public ProjectMusicPlayerStrategy(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ = diContainer;
        this.LIZIZ = C0SIT.LIZ;
        this.LIZJ = (InterfaceC756950Tfu) diContainer.LJIILIIL(null, InterfaceC756950Tfu.class);
        Object objLJII = diContainer.LJII(null, FragmentActivity.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        this.LIZLLL = (FragmentActivity) objLJII;
        this.LJFF = (ProjectMusicPlayerStrategy$progressListener$1) new Function2<Float, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.core.audio.ProjectMusicPlayerStrategy$progressListener$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Integer num) {
                f.floatValue();
                num.intValue();
                return Unit.INSTANCE;
            }
        };
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 515));
    }

    @Override // X.InterfaceC725630SRq
    public final void LJI(C0SIA op) {
        List<InterfaceC741680SwN> listLJJIJLIJ;
        Intrinsics.checkNotNullParameter(op, "op");
        InterfaceC756950Tfu interfaceC756950Tfu = this.LIZJ;
        if (interfaceC756950Tfu != null && (listLJJIJLIJ = interfaceC756950Tfu.LJJIJLIJ()) != null) {
            for (InterfaceC741680SwN interfaceC741680SwN : listLJJIJLIJ) {
                if (interfaceC741680SwN.getMode() != InfiniPackMode.SINGLE_IMAGE) {
                    interfaceC741680SwN.getEditor().LJIIJJI().LJJII(new C712670Rqg(op.LIZIZ));
                }
            }
        }
    }

    @Override // X.InterfaceC725630SRq
    public final void LIZLLL(C723090SHw musicInfo) {
        Intrinsics.checkNotNullParameter(musicInfo, "musicInfo");
        this.LJ = musicInfo.LIZ;
        LIZJ().LJII();
        LifecycleAwareMusicPlayer lifecycleAwareMusicPlayerLIZJ = LIZJ();
        MusicBuzModel musicBuzModelLIZIZ = C1DWL.LIZIZ(musicInfo.LIZ);
        if (!TextUtils.isEmpty(musicBuzModelLIZIZ.getLocalPath())) {
            String localPath = musicBuzModelLIZIZ.getLocalPath();
            Boolean boolValueOf = null;
            if (localPath != null) {
                boolValueOf = Boolean.valueOf(StringsKt__StringsJVMKt.startsWith$default(localPath, "http", false, 2, null));
            }
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue()) {
                musicBuzModelLIZIZ.setMusicType(MusicBuzModel.MusicType.LOCAL);
            }
        }
        InfiniMusicPlayInfo infiniMusicPlayInfo = musicInfo.LIZJ;
        long j = infiniMusicPlayInfo.LIZ;
        lifecycleAwareMusicPlayerLIZJ.LJ(musicBuzModelLIZIZ, (int) j, (int) (j + infiniMusicPlayInfo.LIZIZ), true);
    }
}
