package com.bytedance.ies.ugc.aweme.classroom.player.info;

import X.C2362151HRy;
import X.C845570WzY;
import X.InterfaceC842820Wv7;
import android.util.Range;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer;
import com.bytedance.ies.ugc.aweme.classroom.player.EPPlayController;
import com.bytedance.ies.ugc.aweme.classroom.player.fullscreen.VideoScreenState;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class EPVideoStateInquirer implements InterfaceC842820Wv7 {
    public final EPPlayController LIZ;
    public final IVideoPlayer LIZIZ;
    public boolean LIZJ;
    public final C2362151HRy LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC842820Wv7
    public final boolean LIZ() {
        return this.LIZLLL.LJIIIIZZ;
    }

    @Override // X.InterfaceC842820Wv7
    public final List<IEPVideoResolution> LIZLLL() {
        return this.LIZLLL.LJIIJ;
    }

    @Override // X.InterfaceC842820Wv7
    public final boolean LJI() {
        return this.LIZ.k;
    }

    @Override // X.InterfaceC842820Wv7
    public final IEPVideoResolution getCurrentResolution() {
        return this.LIZLLL.LJIIIZ;
    }

    @Override // X.InterfaceC842820Wv7
    public final float getCurrentSpeed() {
        return this.LIZLLL.LJI;
    }

    @Override // X.InterfaceC842820Wv7
    public final EPPlayerState getCurrentState() {
        return LJII().b;
    }

    @Override // X.InterfaceC842820Wv7
    public final long getStartPlayPosition() {
        return this.LIZLLL.LJFF;
    }

    @Override // X.InterfaceC842820Wv7
    public final boolean isLoop() {
        return this.LIZLLL.LJII;
    }

    @Override // X.InterfaceC842820Wv7
    public final boolean LIZJ() {
        if (isFullScreen() && LJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC842820Wv7
    public final boolean LJ() {
        int i;
        C2362151HRy c2362151HRy = this.LIZLLL;
        int i2 = c2362151HRy.LIZIZ;
        if (i2 == 0 || (i = c2362151HRy.LIZJ) == 0 || i <= i2) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC842820Wv7
    public final long LJFF() {
        Long l = this.LIZLLL.LJ;
        if (l != null) {
            return l.longValue();
        }
        return getDurationMs();
    }

    public final C845570WzY LJII() {
        return (C845570WzY) this.LJ.getValue();
    }

    public final boolean LJIIIIZZ() {
        if (LJII().b == EPPlayerState.STATE_RELEASED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC842820Wv7
    public final long getDurationMs() {
        return ((long) this.LIZLLL.LIZLLL) * 1000;
    }

    @Override // X.InterfaceC842820Wv7
    public final boolean isPaused() {
        if (LJII().b == EPPlayerState.STATE_PAUSED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC842820Wv7
    public final boolean isVideoPlayCompleted() {
        if (LJII().b == EPPlayerState.STATE_COMPLETED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC842820Wv7
    public final boolean LIZIZ() {
        if (!isPlaying() && !LJIIIIZZ()) {
            return this.LIZJ;
        }
        return false;
    }

    @Override // X.InterfaceC842820Wv7
    public final long getCurrentPlayPosition() {
        return Math.min((long) (this.LIZLLL.LIZLLL * 1000), this.LIZIZ.getCurrentPlayPosition());
    }

    @Override // X.InterfaceC842820Wv7
    public final boolean isFullScreen() {
        VideoScreenState videoScreenState = this.LIZ.l.b;
        if (videoScreenState != VideoScreenState.FULL && videoScreenState != VideoScreenState.ENTERING_FULL) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC842820Wv7
    public final boolean isPlayed() {
        return new Range(EPPlayerState.STATE_PLAYING, EPPlayerState.STATE_COMPLETED).contains((Range) LJII().b);
    }

    @Override // X.InterfaceC842820Wv7
    public final boolean isPlaying() {
        if (LJII().b != EPPlayerState.STATE_PLAYING && LJII().b != EPPlayerState.STATE_BUFFERING) {
            return false;
        }
        return true;
    }

    public EPVideoStateInquirer(EPPlayController videoPlayController, IVideoPlayer hostPlayer) {
        Intrinsics.checkNotNullParameter(videoPlayController, "videoPlayController");
        Intrinsics.checkNotNullParameter(hostPlayer, "hostPlayer");
        this.LIZ = videoPlayController;
        this.LIZIZ = hostPlayer;
        this.LIZLLL = new C2362151HRy();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 178));
    }
}
