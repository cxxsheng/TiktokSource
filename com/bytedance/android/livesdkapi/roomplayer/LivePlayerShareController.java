package com.bytedance.android.livesdkapi.roomplayer;

import Y.AObjectS160S0100000_22;
import android.graphics.Bitmap;
import android.view.PixelCopy;
import android.view.Surface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.model.PlayerShareConfig;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePlayerShareController implements ByteXGenericLifecycleObserver {
    public final LivePlayerView a;
    public Bitmap b;
    public PlayerDelayTimer c;
    public boolean d;
    public boolean e;
    public final boolean f;
    public final PlayerShareConfig g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6990m;

    public static void LIZ(Surface surface, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, TransmitHandler transmitHandler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, transmitHandler);
            return;
        }
        Object[] objArr = {surface, bitmap, onPixelCopyFinishedListener, transmitHandler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, transmitHandler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(-177425389);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, transmitHandler);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void LIZIZ() {
        PlayerDelayTimer playerDelayTimer = this.c;
        if (playerDelayTimer != null && playerDelayTimer.LIZJ == 2) {
            if (Intrinsics.areEqual(this.a.getClient().context().LIZJ, this.a.getConfig().LIZ)) {
                LIZJ("directRunningDelayStopOrRelease()");
                this.d = true;
                if (this.e) {
                    this.a.getClient().release();
                } else {
                    this.a.getClient().stop();
                }
                PlayerDelayTimer playerDelayTimer2 = this.c;
                if (playerDelayTimer2 != null) {
                    playerDelayTimer2.LIZ();
                    return;
                }
                return;
            }
            LIZJ("directRunStopOrRelease run failed!");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdkapi.view.IRenderView LIZLLL() {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.roomplayer.LivePlayerShareController.LIZLLL():com.bytedance.android.livesdkapi.view.IRenderView");
    }

    public final void LIZJ(String str) {
        IPlayerLogger iPlayerLoggerLogger = this.a.getClient().logger();
        if (iPlayerLoggerLogger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[live_player_view@");
            sb.append(this.a.hashCode());
            sb.append("][");
            sb.append(this.a.getConfig().LIZ);
            sb.append("] ");
            sb.append(str);
            iPlayerLoggerLogger.logLifeCycle(StringBuilderCache.release(sb), null, true);
        }
    }

    public LivePlayerShareController(LivePlayerView livePlayerView) {
        boolean z;
        List<String> disableDelayStopOrReleaseScenes;
        Intrinsics.checkNotNullParameter(livePlayerView, "livePlayerView");
        this.a = livePlayerView;
        PlayerModularizationConfig playerModularizationConfig = (PlayerModularizationConfig) livePlayerView.getLivePlayerService().getConfig(PlayerModularizationConfig.class);
        if (playerModularizationConfig != null && playerModularizationConfig.getEnableV2()) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        PlayerShareConfig playerShareConfig = (PlayerShareConfig) livePlayerView.getLivePlayerService().getConfig(PlayerShareConfig.class);
        this.g = playerShareConfig == null ? new PlayerShareConfig(true, 0, new ArrayList(), new ArrayList(), 100L, false, new ArrayList(), new ArrayList(), false, new ArrayList(), true, false, false, false) : playerShareConfig;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 450));
        this.h = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 448));
        this.i = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 449));
        this.j = lazy3;
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 447));
        this.k = lazy4;
        this.f6990m = true;
        if (z) {
            PlayerShareConfig playerShareConfig2 = (PlayerShareConfig) LivePlayer.playerService().getConfig(PlayerShareConfig.class);
            if (playerShareConfig2 != null) {
                disableDelayStopOrReleaseScenes = playerShareConfig2.getDisableDelayStopOrReleaseScenes();
            } else {
                disableDelayStopOrReleaseScenes = null;
            }
            if (livePlayerView.getConfig().LIZLLL && disableDelayStopOrReleaseScenes != null && !disableDelayStopOrReleaseScenes.contains(livePlayerView.getConfig().LIZ.LIZ())) {
                livePlayerView.getClient().addSharePlayerController((LivePlayerShareController$stopAndReleaseIntercept$2$1) lazy.getValue());
                livePlayerView.getClient().getEventHub().getSceneChange().observeForever((AObjectS160S0100000_22) lazy2.getValue());
                livePlayerView.getClient().getEventHub().getStartPullStream().observeForever((Observer) lazy3.getValue());
                livePlayerView.addOnAttachStateChangeListener((LivePlayerShareController$attachStateListener$2$1) lazy4.getValue());
                this.l = true;
            }
        }
    }
}
