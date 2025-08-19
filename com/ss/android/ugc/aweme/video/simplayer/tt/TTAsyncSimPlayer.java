package com.ss.android.ugc.aweme.video.simplayer.tt;

import X.C0IT4;
import X.C13ZL;
import X.C13ZS;
import X.C20072713Za;
import X.C20102013eJ;
import X.C20112813g3;
import X.C787870Uog;
import X.InterfaceC20106313f0;
import android.os.Bundle;
import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.PlayerCreateConfig;
import com.ss.android.ugc.aweme.video.simplayer.VideoInfoProvider;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS151S0110000_40;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS96S0210000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class TTAsyncSimPlayer extends C13ZL {
    public static final /* synthetic */ int LJJIJ = 0;
    public final Lazy LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final Lazy LJJIIZI;

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void pause() {
        LJJJJJL(new ALambdaS871S0100000_40(this, 277));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void release() {
        LJJJJJL(new ALambdaS871S0100000_40(this, 278));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void reset() {
        LJJJJJL(new ALambdaS871S0100000_40(this, 279));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void resume() {
        LJJJJJL(new ALambdaS871S0100000_40(this, 280));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void sleep() {
        LJJJJJL(new ALambdaS871S0100000_40(this, 281));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void stop() {
        LJJJJJL(new ALambdaS871S0100000_40(this, 282));
    }

    public static boolean LJJJJJ() {
        int i = C787870Uog.LIZIZ;
        if (i > -1) {
            if (i != 1) {
                return false;
            }
            return true;
        }
        int sim_player_async_mode_scene = PlayerSettingCenter.INSTANCE.getSIM_PLAYER_ASYNC_MODE_SCENE();
        if (sim_player_async_mode_scene != 1) {
            if (sim_player_async_mode_scene == 2) {
                return Cbof.LJI;
            }
            return true;
        }
        if (Cbof.LJI) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final ISimPlayer.IConfigSetter getConfigSetter() {
        if (LJJJJJ()) {
            return (C20112813g3) this.LJJIIZ.getValue();
        }
        C20112813g3 c20112813g3 = this.LJIILLIIL;
        Intrinsics.checkNotNull(c20112813g3);
        return c20112813g3;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final ISimPlayer.IVideoInfoProvider getVideoInfoProvider() {
        if (LJJJJJ()) {
            return (ISimPlayer.IVideoInfoProvider) this.LJJIIZI.getValue();
        }
        VideoInfoProvider videoInfoProvider = this.LJIILL;
        Intrinsics.checkNotNull(videoInfoProvider);
        return videoInfoProvider;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void configGaussianParams(Bundle bundle) {
        LJJJJJL(new ALambdaS565S0200000_40(this, bundle, 43));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void prepare(PlayRequest playRequest) {
        LJJJJJL(new ALambdaS565S0200000_40(this, playRequest, 45));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void prepareMidRoll(PlayRequest playRequest) {
        LJJJJJL(new ALambdaS565S0200000_40(this, playRequest, 47));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void prepareNext(InterfaceC20106313f0 interfaceC20106313f0) {
        LJJJJJL(new ALambdaS565S0200000_40(this, interfaceC20106313f0, 51));
    }

    @Override // X.C13ZL, com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void seek(final float f) {
        LJJJJJL(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.video.simplayer.tt.TTAsyncSimPlayer.seek.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                TTAsyncSimPlayer.super.seek(f);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void setEnableTextureRender(boolean z) {
        LJJJJJL(new ALambdaS151S0110000_40(this, z, 5));
    }

    public static void LJJJJJL(final Function0 function0) {
        if (LJJJJJ()) {
            C0IT4.LIZ.post(new Runnable() { // from class: X.0Jbb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } else {
            function0.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void pause(boolean z) {
        LJJJJJL(new ALambdaS151S0110000_40(this, z, 4));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void prepare(PrepareData prepareData) {
        LJJJJJL(new ALambdaS565S0200000_40(this, prepareData, 44));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void prepareNext(PrepareData prepareData) {
        LJJJJJL(new ALambdaS565S0200000_40(this, prepareData, 48));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void setMidRollSurface(Surface surface) {
        LJJJJJL(new ALambdaS565S0200000_40(this, surface, 52));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void setSurface(Surface surface) {
        LJJJJJL(new ALambdaS565S0200000_40(this, surface, 53));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void prepare(C13ZS c13zs) {
        LJJJJJL(new ALambdaS565S0200000_40(this, c13zs, 46));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void prepareNext(PlayRequest playRequest) {
        LJJJJJL(new ALambdaS565S0200000_40(this, playRequest, 49));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void prepareNext(C13ZS c13zs) {
        LJJJJJL(new ALambdaS565S0200000_40(this, c13zs, 50));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void setMidRollSurface(Surface surface, boolean z) {
        LJJJJJL(new ALambdaS96S0210000_40(this, surface, z, 1));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void setSurface(Surface surface, boolean z) {
        LJJJJJL(new ALambdaS96S0210000_40(this, surface, z, 2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TTAsyncSimPlayer(PlaySessionConfig psc, boolean z, PlayerCreateConfig playerCreateConfig) {
        super(new C20072713Za(PlayerConfig.Type.TT, psc, C20102013eJ.LIZ), z, playerCreateConfig);
        Intrinsics.checkNotNullParameter(psc, "psc");
        this.LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(896));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 275));
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 276));
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0IT5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TransmitHandler transmitHandler = C0IT4.LIZ;
            }
        }));
    }
}
