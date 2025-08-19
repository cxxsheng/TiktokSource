package com.ss.android.ugc.aweme.music.core.player;

import X.C14IP;
import X.C14IU;
import X.C14IW;
import X.C1DQ2;
import X.InterfaceC20284914Iq;
import X.InterfaceC20285014Ir;
import X.InterfaceC2405551IzW;
import com.ss.android.ugc.aweme.music.utils.ThreadUtilsKt;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS137S0201000_53;
import kotlin.jvm.internal.ALambdaS1S0212000_53;
import kotlin.jvm.internal.ALambdaS578S0200000_53;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class AsyncTTMusicPlayer implements C1DQ2 {
    public TTMusicPlayer LIZ;
    public final ExecutorService LIZIZ = MusicPlayerManager.LIZJ;

    @Override // X.C1DQ2
    public final void LIZIZ() {
        ThreadUtilsKt.LIZ(this.LIZIZ, new ALambdaS884S0100000_53(this, 50));
    }

    @Override // X.C1DQ2
    public final boolean LIZJ() {
        TTMusicPlayer tTMusicPlayer = this.LIZ;
        if (tTMusicPlayer != null) {
            return tTMusicPlayer.LIZJ();
        }
        return false;
    }

    @Override // X.C1DQ2
    public final int LJFF() {
        TTMusicPlayer tTMusicPlayer = this.LIZ;
        if (tTMusicPlayer != null) {
            return tTMusicPlayer.LJFF();
        }
        return -1;
    }

    @Override // X.C1DQ2
    public final void LJIIIIZZ() {
        ThreadUtilsKt.LIZ(this.LIZIZ, new ALambdaS578S0200000_53(this, (InterfaceC2405551IzW) null, 39));
    }

    @Override // X.C1DQ2
    public final int duration() {
        TTMusicPlayer tTMusicPlayer = this.LIZ;
        if (tTMusicPlayer != null) {
            return tTMusicPlayer.duration();
        }
        return 0;
    }

    @Override // X.C1DQ2
    public final boolean isPlaying() {
        TTMusicPlayer tTMusicPlayer = this.LIZ;
        if (tTMusicPlayer != null && tTMusicPlayer.isPlaying()) {
            return true;
        }
        return false;
    }

    @Override // X.C1DQ2
    public final void pause() {
        ThreadUtilsKt.LIZ(this.LIZIZ, new ALambdaS884S0100000_53(this, 51));
    }

    @Override // X.C1DQ2
    public final void release() {
        ThreadUtilsKt.LIZ(this.LIZIZ, new ALambdaS884S0100000_53(this, 52));
    }

    @Override // X.C1DQ2
    public final void resume() {
        ThreadUtilsKt.LIZ(this.LIZIZ, new ALambdaS884S0100000_53(this, 53));
    }

    public AsyncTTMusicPlayer(String str) {
        this.LIZ = new TTMusicPlayer(str);
    }

    @Override // X.C1DQ2
    public final void LIZ(InterfaceC20284914Iq interfaceC20284914Iq) {
        ThreadUtilsKt.LIZ(this.LIZIZ, new ALambdaS578S0200000_53(this, interfaceC20284914Iq, 38));
    }

    @Override // X.C1DQ2
    public final void LIZLLL(InterfaceC20285014Ir interfaceC20285014Ir) {
        ThreadUtilsKt.LIZ(this.LIZIZ, new ALambdaS578S0200000_53(this, interfaceC20285014Ir, 40));
    }

    @Override // X.C1DQ2
    public final void LJII(C14IU c14iu) {
        ThreadUtilsKt.LIZ(this.LIZIZ, new ALambdaS578S0200000_53(this, c14iu, 37));
    }

    @Override // X.C1DQ2
    public final void LJI(final C14IP musicPlayModel, final boolean z) {
        Intrinsics.checkNotNullParameter(musicPlayModel, "musicPlayModel");
        ThreadUtilsKt.LIZ(this.LIZIZ, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.music.core.player.AsyncTTMusicPlayer$play$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                TTMusicPlayer tTMusicPlayer = this.this$0.LIZ;
                if (tTMusicPlayer != null) {
                    tTMusicPlayer.LJI(musicPlayModel, z);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.C1DQ2
    public final void LJIIIZ(int i, C14IW c14iw) {
        ThreadUtilsKt.LIZ(this.LIZIZ, new ALambdaS137S0201000_53(this, i, c14iw, 7));
    }

    @Override // X.C1DQ2
    public final void setVolume(final float f, final float f2) {
        ThreadUtilsKt.LIZ(this.LIZIZ, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.music.core.player.AsyncTTMusicPlayer.setVolume.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                TTMusicPlayer tTMusicPlayer = AsyncTTMusicPlayer.this.LIZ;
                if (tTMusicPlayer != null) {
                    tTMusicPlayer.setVolume(f, f2);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.C1DQ2
    public final void LJ(int i, int i2, boolean z, C14IW c14iw) {
        ThreadUtilsKt.LIZ(this.LIZIZ, new ALambdaS1S0212000_53(this, i, i2, z, c14iw, 1));
    }

    @Override // X.C1DQ2
    public final void LJIIJ(int i, int i2, C14IP musicPlayModel, boolean z) {
        Intrinsics.checkNotNullParameter(musicPlayModel, "musicPlayModel");
        ThreadUtilsKt.LIZ(this.LIZIZ, new ALambdaS1S0212000_53(this, musicPlayModel, i, i2, z, 0));
    }
}
