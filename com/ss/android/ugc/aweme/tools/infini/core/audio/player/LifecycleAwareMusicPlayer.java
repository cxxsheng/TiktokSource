package com.ss.android.ugc.aweme.tools.infini.core.audio.player;

import X.C0R66;
import X.C14IW;
import X.C1DQ2;
import X.C1DQ8;
import X.InterfaceC729560Scp;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.music.biz.MusicPlayerV2;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.tools.infini.core.audio.player.LifecycleAwareMusicPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class LifecycleAwareMusicPlayer implements ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final Lazy b;
    public boolean c;
    public boolean d;
    public boolean e;
    public MusicBuzModel f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public boolean k;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    public final void LJII() {
        LIZIZ().LJ();
    }

    public final MusicPlayerV2 LIZIZ() {
        return (MusicPlayerV2) this.b.getValue();
    }

    public final void LIZLLL() {
        this.d = true;
        C1DQ2 c1dq2 = LIZIZ().LIZJ;
        if (c1dq2 != null) {
            c1dq2.LIZIZ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        MusicPlayerV2 musicPlayerV2LIZIZ = LIZIZ();
        if (musicPlayerV2LIZIZ != null) {
            musicPlayerV2LIZIZ.LJII();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onPause() {
        this.c = true;
        this.j = LIZIZ().LIZ();
        C1DQ2 c1dq2 = LIZIZ().LIZJ;
        if (c1dq2 != null) {
            c1dq2.LIZIZ();
        }
    }

    public final boolean LIZJ() {
        C1DQ2 c1dq2 = LIZIZ().LIZJ;
        if (c1dq2 != null && c1dq2.isPlaying()) {
            return true;
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.c = false;
        if (this.e && !this.d) {
            C1DQ2 c1dq2 = LIZIZ().LIZJ;
            if (c1dq2 != null && c1dq2.LIZJ() && this.f != null) {
                this.k = true;
                MusicPlayerV2 musicPlayerV2LIZIZ = LIZIZ();
                MusicBuzModel musicBuzModel = this.f;
                Intrinsics.checkNotNull(musicBuzModel);
                musicPlayerV2LIZIZ.LJI(musicBuzModel, this.g, this.h, this.i);
                return;
            }
            C1DQ2 c1dq22 = LIZIZ().LIZJ;
            if (c1dq22 == null) {
                return;
            }
            c1dq22.resume();
        }
    }

    public final void LIZ(final InterfaceC729560Scp interfaceC729560Scp) {
        LIZIZ().LJIIIIZZ(new C1DQ8() { // from class: X.0Sco
            @Override // X.C1DQ8
            public final void LJJIFFI() {
                interfaceC729560Scp.LJJIFFI();
            }

            @Override // X.C1DQ8
            public final void LJJII() {
                interfaceC729560Scp.LJJII();
            }

            @Override // X.C1DQ8
            public final void LJL() {
                interfaceC729560Scp.LJL();
            }

            @Override // X.C1DQ8
            public final void onPlayCompleted() {
                interfaceC729560Scp.onPlayCompleted();
            }

            @Override // X.C1DQ8
            public final void onPrepared() {
                interfaceC729560Scp.onPrepared();
            }

            @Override // X.C1DQ8
            public final void LJ() {
                LifecycleAwareMusicPlayer lifecycleAwareMusicPlayer = this;
                if (lifecycleAwareMusicPlayer.k) {
                    lifecycleAwareMusicPlayer.k = false;
                    MusicPlayerV2 musicPlayerV2LIZIZ = lifecycleAwareMusicPlayer.LIZIZ();
                    final LifecycleAwareMusicPlayer lifecycleAwareMusicPlayer2 = this;
                    int i = lifecycleAwareMusicPlayer2.j;
                    C14IW c14iw = new C14IW() { // from class: X.0Scn
                        @Override // X.C14IW
                        public final void onCompletion(boolean z) {
                            C729530Scm tag = C729530Scm.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[LifecycleAwareMusicPlayer:onResume] musicModel: ");
                            sb.append(lifecycleAwareMusicPlayer2.f);
                            sb.append(", musicStartTime: ");
                            sb.append(lifecycleAwareMusicPlayer2.g);
                            sb.append(", musicEndTime: ");
                            sb.append(lifecycleAwareMusicPlayer2.h);
                            sb.append(", musicLoop: ");
                            sb.append(lifecycleAwareMusicPlayer2.i);
                            sb.append(", curPlayTime: ");
                            sb.append(lifecycleAwareMusicPlayer2.j);
                            sb.append(", success: ");
                            sb.append(z);
                            StringBuilderCache.release(sb);
                            int i2 = C1G59.LIZ;
                            Intrinsics.checkNotNullParameter(tag, "tag");
                        }
                    };
                    C1DQ2 c1dq2 = musicPlayerV2LIZIZ.LIZJ;
                    if (c1dq2 != null) {
                        c1dq2.LJIIIZ(i, c14iw);
                    }
                }
                interfaceC729560Scp.LJ();
            }

            @Override // X.C1DQ8
            public final void LJJIJLIJ(float f, int i) {
                interfaceC729560Scp.LJJIJLIJ(f, i);
            }

            @Override // X.C1DQ8
            public final void onFailed(int i, String failedMsg) {
                Intrinsics.checkNotNullParameter(failedMsg, "failedMsg");
                interfaceC729560Scp.onFailed(i, failedMsg);
            }
        });
    }

    public final void LJI(float f, float f2) {
        C1DQ2 c1dq2 = LIZIZ().LIZJ;
        if (c1dq2 != null) {
            c1dq2.setVolume(f, f2);
        }
    }

    public LifecycleAwareMusicPlayer(FragmentActivity owner, ObjectContainer diContainer, boolean z) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = owner;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 516));
        if (z) {
            C0R66.LJIIIIZZ(diContainer, owner).getLifecycle().addObserver(this);
        }
        C0R66.LJIIIIZZ(diContainer, owner).getLifecycle().addObserver(this);
    }

    public final void LJFF(int i, int i2, boolean z, C14IW c14iw) {
        this.e = true;
        this.g = i;
        this.h = i2;
        this.i = z;
        C1DQ2 c1dq2 = LIZIZ().LIZJ;
        if (c1dq2 != null) {
            c1dq2.LJ(i, i2, z, c14iw);
        }
    }

    public final void LJ(MusicBuzModel model, int i, int i2, boolean z) {
        C1DQ2 c1dq2;
        Intrinsics.checkNotNullParameter(model, "model");
        this.e = true;
        this.f = model;
        this.g = i;
        this.h = i2;
        this.i = z;
        this.d = false;
        LIZIZ().LJI(model, i, i2, z);
        if (this.c && (c1dq2 = LIZIZ().LIZJ) != null) {
            c1dq2.LIZIZ();
        }
    }
}
