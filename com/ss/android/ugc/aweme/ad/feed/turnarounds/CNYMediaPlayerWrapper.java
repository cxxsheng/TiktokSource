package com.ss.android.ugc.aweme.ad.feed.turnarounds;

import X.InterfaceC21395018hN;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CNYMediaPlayerWrapper implements InterfaceC21395018hN {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS342S0000000_44.get$arr$(158));
    public int LIZIZ = -1;

    public final MediaPlayer LIZ() {
        return (MediaPlayer) this.LIZ.getValue();
    }

    @Override // X.InterfaceC21395018hN
    public final void start() {
        if (this.LIZIZ == 2) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(LIZ());
                LIZ().setVolume(1.0f, 1.0f);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.tu.cny", "st", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void LIZIZ(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        LIZ().setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
        LIZ().setDataSource(str);
        LIZ().setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: X.18hg
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                this.a.LIZIZ = 2;
            }
        });
        LIZ().setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.18hf
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                this.a.LIZ().release();
                this.a.LIZIZ = 3;
            }
        });
        LIZ().prepareAsync();
        this.LIZIZ = 1;
    }

    @Override // X.InterfaceC21395018hN
    public final void prepare(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            LIZIZ(path);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.tu.cny", "pre2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
