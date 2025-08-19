package com.ss.android.ugc.aweme.music.player;

import X.C1DQ8;
import Y.AConsumerS135S0100000_48;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.music.biz.MusicPlayerV2;
import com.ss.android.ugc.aweme.music.player.StaticMusicPlayerV2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS13S0000001_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class StaticMusicPlayerV2 extends MusicPlayerV2 {
    public static Disposable LJFF;
    public static WeakReference<C1DQ8> LJII;
    public static final StaticMusicPlayerV2 LJ = new StaticMusicPlayerV2();
    public static final long LJI = AvOutsideServiceImpl.LIZ().settingsService().musicAutoPlayFadeOutDuration();

    public StaticMusicPlayerV2() {
        super(AppContextManager.INSTANCE.getApplicationContext(), "static_music_player");
    }

    @Override // com.ss.android.ugc.aweme.music.biz.MusicPlayerV2
    public final C1DQ8 LIZIZ() {
        WeakReference<C1DQ8> weakReference = LJII;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.biz.MusicPlayerV2
    public final void LJIIIZ() {
        long j = LJI / 100;
        float f = 1.0f / j;
        Disposable disposable = LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        LJFF = Observable.interval(0L, 100L, TimeUnit.MILLISECONDS).take(j + 1).subscribeOn(Schedulers.io()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS13S0000001_48(f, 0), 58), new AConsumerS135S0100000_48((Function1) AFLambdaS383S0000000_25.get$arr$(454), 58), new Action() { // from class: X.1DO1
            @Override // io.reactivex.functions.Action
            public final void run() {
                StaticMusicPlayerV2.LJ.LJII();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.music.biz.MusicPlayerV2
    public final void LJIIIIZZ(C1DQ8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJII = new WeakReference<>(listener);
    }
}
