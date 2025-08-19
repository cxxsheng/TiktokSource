package com.bytedance.ies.ugc.aweme.classroom.course.video.note;

import X.InterfaceC2362161HRz;
import X.InterfaceC842820Wv7;
import X.InterfaceC843780Wwf;
import X.InterfaceC844030Wx4;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes14.dex */
public final class VideoNoteController implements InterfaceC844030Wx4 {
    public final Context LIZ;
    public final Lazy LIZIZ;

    public final InterfaceC843780Wwf LJ() {
        return (InterfaceC843780Wwf) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC844030Wx4
    public final void pause() {
        InterfaceC843780Wwf interfaceC843780WwfLJ = LJ();
        if (interfaceC843780WwfLJ != null) {
            interfaceC843780WwfLJ.pause(true);
        }
    }

    @Override // X.InterfaceC844030Wx4
    public final void resume() {
        InterfaceC843780Wwf interfaceC843780WwfLJ = LJ();
        if (interfaceC843780WwfLJ != null) {
            interfaceC843780WwfLJ.resume();
        }
    }

    @Override // X.InterfaceC844030Wx4
    public final boolean isPlaying() {
        InterfaceC842820Wv7 videoStateInquirer;
        InterfaceC843780Wwf interfaceC843780WwfLJ = LJ();
        if (interfaceC843780WwfLJ == null || (videoStateInquirer = interfaceC843780WwfLJ.getVideoStateInquirer()) == null || !videoStateInquirer.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC844030Wx4
    public final Long getCurrentVideoPosition() {
        long startPlayPosition;
        InterfaceC842820Wv7 videoStateInquirer;
        InterfaceC842820Wv7 videoStateInquirer2;
        InterfaceC842820Wv7 videoStateInquirer3;
        InterfaceC843780Wwf interfaceC843780WwfLJ = LJ();
        if (interfaceC843780WwfLJ != null && (videoStateInquirer2 = interfaceC843780WwfLJ.getVideoStateInquirer()) != null && videoStateInquirer2.isPlayed()) {
            InterfaceC843780Wwf interfaceC843780WwfLJ2 = LJ();
            if (interfaceC843780WwfLJ2 != null && (videoStateInquirer3 = interfaceC843780WwfLJ2.getVideoStateInquirer()) != null) {
                return Long.valueOf(videoStateInquirer3.getCurrentPlayPosition());
            }
            return null;
        }
        InterfaceC843780Wwf interfaceC843780WwfLJ3 = LJ();
        if (interfaceC843780WwfLJ3 != null && (videoStateInquirer = interfaceC843780WwfLJ3.getVideoStateInquirer()) != null) {
            startPlayPosition = videoStateInquirer.getStartPlayPosition();
        } else {
            startPlayPosition = 0;
        }
        return Long.valueOf(startPlayPosition);
    }

    @Override // X.InterfaceC844030Wx4
    public final void LIZJ(InterfaceC2362161HRz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC843780Wwf interfaceC843780WwfLJ = LJ();
        if (interfaceC843780WwfLJ != null) {
            interfaceC843780WwfLJ.LIZ(listener);
        }
    }

    @Override // X.InterfaceC844030Wx4
    public final void LIZLLL(InterfaceC2362161HRz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC843780Wwf interfaceC843780WwfLJ = LJ();
        if (interfaceC843780WwfLJ != null) {
            interfaceC843780WwfLJ.LJIILIIL(listener);
        }
    }

    @Override // X.InterfaceC844030Wx4
    public final void setLoop(boolean z) {
        InterfaceC843780Wwf interfaceC843780WwfLJ = LJ();
        if (interfaceC843780WwfLJ != null) {
            interfaceC843780WwfLJ.setLoop(z);
        }
    }

    public VideoNoteController(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 110));
    }

    @Override // X.InterfaceC844030Wx4
    public final void LIZ(long j) {
        InterfaceC842820Wv7 videoStateInquirer;
        EPPlayerState currentState;
        InterfaceC843780Wwf interfaceC843780WwfLJ;
        InterfaceC842820Wv7 videoStateInquirer2;
        InterfaceC843780Wwf interfaceC843780WwfLJ2 = LJ();
        if (interfaceC843780WwfLJ2 != null && (videoStateInquirer = interfaceC843780WwfLJ2.getVideoStateInquirer()) != null) {
            float fCoerceIn = RangesKt___RangesKt.coerceIn((((j * 1000) + 100) * 100.0f) / videoStateInquirer.getDurationMs(), 0.0f, 100.0f);
            InterfaceC843780Wwf interfaceC843780WwfLJ3 = LJ();
            if (interfaceC843780WwfLJ3 != null) {
                interfaceC843780WwfLJ3.seek(fCoerceIn);
            }
            InterfaceC843780Wwf interfaceC843780WwfLJ4 = LJ();
            if (interfaceC843780WwfLJ4 != null && (videoStateInquirer2 = interfaceC843780WwfLJ4.getVideoStateInquirer()) != null) {
                currentState = videoStateInquirer2.getCurrentState();
            } else {
                currentState = null;
            }
            if (currentState == EPPlayerState.STATE_PAUSED && (interfaceC843780WwfLJ = LJ()) != null) {
                interfaceC843780WwfLJ.resume();
            }
        }
    }

    @Override // X.InterfaceC844030Wx4
    public final void LIZIZ(Context context, Function1<? super Bitmap, Unit> fetcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        InterfaceC843780Wwf interfaceC843780WwfLJ = LJ();
        if (interfaceC843780WwfLJ != null) {
            interfaceC843780WwfLJ.LIZLLL(fetcher);
        }
    }
}
