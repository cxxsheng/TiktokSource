package com.ss.android.ugc.aweme.tools.infini.music.player;

import X.C14IW;
import X.C1DQ2;
import X.C1DWL;
import X.C712670Rqg;
import X.C723090SHw;
import X.InterfaceC729480Sch;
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
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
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
public final class ProjectMusicStrategy implements InterfaceC729480Sch {
    public final FragmentActivity LIZ;
    public final ObjectContainer LIZIZ;
    public final InfiniWindowsPreviewApi LIZJ;
    public final boolean LIZLLL;
    public AVMusic LJ;
    public Function2<? super Float, ? super Integer, Unit> LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC729480Sch
    public final void pause() {
        LJFF().LIZLLL();
    }

    public final LifecycleAwareMusicPlayer LJFF() {
        return (LifecycleAwareMusicPlayer) this.LJI.getValue();
    }

    @Override // X.InterfaceC729480Sch
    public final long LLJILLL() {
        return LJFF().LIZIZ().LIZ();
    }

    @Override // X.InterfaceC729480Sch
    public final long getPlayDuration() {
        if (this.LJ != null) {
            return r0.duration;
        }
        return 0L;
    }

    @Override // X.InterfaceC729480Sch
    public final boolean isPlaying() {
        return LJFF().LIZJ();
    }

    @Override // X.InterfaceC729480Sch
    public final void LIZ() {
        LJFF().LIZLLL();
        LJFF().e = false;
        this.LJ = null;
    }

    @Override // X.InterfaceC729480Sch
    public final void resume() {
        LifecycleAwareMusicPlayer lifecycleAwareMusicPlayerLJFF = LJFF();
        if (!lifecycleAwareMusicPlayerLJFF.c && lifecycleAwareMusicPlayerLJFF.e) {
            lifecycleAwareMusicPlayerLJFF.d = false;
            C1DQ2 c1dq2 = lifecycleAwareMusicPlayerLJFF.LIZIZ().LIZJ;
            if (c1dq2 != null) {
                c1dq2.resume();
            }
        }
    }

    @Override // X.InterfaceC729480Sch
    public final void LIZIZ(Function2<? super Float, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJFF = listener;
    }

    @Override // X.InterfaceC729480Sch
    public final void LIZJ(float f) {
        LJFF().LJI(f, f);
    }

    @Override // X.InterfaceC729480Sch
    public final void LJJLIIIJJI(final InfiniMusicPlayInfo playInfo) {
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ.getWindow()), new Runnable() { // from class: X.0Sci
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleAwareMusicPlayer lifecycleAwareMusicPlayerLJFF = this.a.LJFF();
                final InfiniMusicPlayInfo infiniMusicPlayInfo = playInfo;
                long j = infiniMusicPlayInfo.LIZ;
                lifecycleAwareMusicPlayerLJFF.LJFF((int) j, (int) (j + infiniMusicPlayInfo.LIZIZ), infiniMusicPlayInfo.LIZJ, new C14IW() { // from class: X.0Scj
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

    @Override // X.InterfaceC729480Sch
    public final void seek(final long j) {
        LifecycleAwareMusicPlayer lifecycleAwareMusicPlayerLJFF = LJFF();
        int i = (int) j;
        C14IW c14iw = new C14IW() { // from class: X.0Sce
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
        C1DQ2 c1dq2 = lifecycleAwareMusicPlayerLJFF.LIZIZ().LIZJ;
        if (c1dq2 != null) {
            c1dq2.LJIIIZ(i, c14iw);
        }
    }

    @Override // X.InterfaceC729480Sch
    public final void LJ(float f) {
        InterfaceC756950Tfu interfaceC756950TfuAe;
        List<InterfaceC741680SwN> listLJJIJLIJ;
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = this.LIZJ;
        if (infiniWindowsPreviewApi != null && (interfaceC756950TfuAe = infiniWindowsPreviewApi.Ae()) != null && (listLJJIJLIJ = interfaceC756950TfuAe.LJJIJLIJ()) != null) {
            for (InterfaceC741680SwN interfaceC741680SwN : listLJJIJLIJ) {
                if (interfaceC741680SwN.getMode() != InfiniPackMode.SINGLE_IMAGE) {
                    interfaceC741680SwN.getEditor().LJIIJJI().LJJII(new C712670Rqg(f));
                }
            }
        }
    }

    @Override // X.InterfaceC729480Sch
    public final void LIZLLL(C723090SHw musicInfo) {
        Intrinsics.checkNotNullParameter(musicInfo, "musicInfo");
        this.LJ = musicInfo.LIZ;
        LJFF().LJII();
        LifecycleAwareMusicPlayer lifecycleAwareMusicPlayerLJFF = LJFF();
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
        lifecycleAwareMusicPlayerLJFF.LJ(musicBuzModelLIZIZ, (int) j, (int) (j + infiniMusicPlayInfo.LIZIZ), true);
    }

    public ProjectMusicStrategy(FragmentActivity activity, ObjectContainer diContainer, InfiniWindowsPreviewApi infiniWindowsPreviewApi, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ = activity;
        this.LIZIZ = diContainer;
        this.LIZJ = infiniWindowsPreviewApi;
        this.LIZLLL = z;
        this.LJFF = (ProjectMusicStrategy$progressListener$1) new Function2<Float, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.player.ProjectMusicStrategy$progressListener$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Integer num) {
                f.floatValue();
                num.intValue();
                return Unit.INSTANCE;
            }
        };
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 651));
    }
}
