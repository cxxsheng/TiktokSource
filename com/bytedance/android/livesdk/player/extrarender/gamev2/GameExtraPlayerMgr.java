package com.bytedance.android.livesdk.player.extrarender.gamev2;

import X.C0ZP7;
import X.InterfaceC903780ZQv;
import android.content.Context;
import android.view.Surface;
import android.view.View;
import android.view.ViewParent;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class GameExtraPlayerMgr {
    public final GameExtraPlayerController LIZ;
    public final Lazy LIZIZ;

    public final GameExtraPlayerView LIZIZ() {
        ViewParent parent;
        InterfaceC903780ZQv extraRenderView;
        LivePlayerView livePlayerView;
        IRenderView renderView = this.LIZ.LIZIZ.getRenderView();
        if (renderView != null) {
            parent = renderView.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) parent) != null) {
            extraRenderView = livePlayerView.getExtraRenderView();
        } else {
            extraRenderView = null;
        }
        if (!(extraRenderView instanceof GameExtraPlayerView)) {
            return null;
        }
        return (GameExtraPlayerView) extraRenderView;
    }

    public final void LIZ() {
        ViewParent parent;
        LivePlayerView livePlayerView;
        boolean z;
        View selfView;
        GameExtraPlayerView gameExtraPlayerViewLIZIZ = LIZIZ();
        boolean z2 = false;
        if (gameExtraPlayerViewLIZIZ != null) {
            GameExtraPlayerController gameExtraPlayerController = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update extraRenderView@");
            sb.append(gameExtraPlayerViewLIZIZ.hashCode());
            gameExtraPlayerController.LJIIJ(StringBuilderCache.release(sb), true);
            gameExtraPlayerViewLIZIZ.setController(this.LIZ);
            C0ZP7 c0zp7 = this.LIZ.LJ.LIZLLL;
            gameExtraPlayerViewLIZIZ.LJ(c0zp7.LIZLLL, c0zp7.LJ, false);
            Surface surface = gameExtraPlayerViewLIZIZ.b;
            if (surface != null) {
                gameExtraPlayerViewLIZIZ.a.LIZ.g.setExtraSurface(surface, 1);
                return;
            }
            return;
        }
        IRenderView renderView = this.LIZ.LIZIZ.getRenderView();
        Context context = null;
        if (renderView != null && (selfView = renderView.getSelfView()) != null) {
            parent = selfView.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof LivePlayerView) {
            livePlayerView = (LivePlayerView) parent;
        } else {
            livePlayerView = null;
        }
        if (renderView != null && (context = renderView.getContext()) != null && livePlayerView != null) {
            GameExtraPlayerView gameExtraPlayerView = new GameExtraPlayerView(context, this.LIZ);
            livePlayerView.setExtraRenderView(gameExtraPlayerView);
            livePlayerView.addView(gameExtraPlayerView);
            return;
        }
        GameExtraPlayerController gameExtraPlayerController2 = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create failed! context: ");
        if (context != null) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        sb2.append(" livePlayerView: ");
        if (livePlayerView != null) {
            z2 = true;
        }
        sb2.append(z2);
        gameExtraPlayerController2.LJIIJ(StringBuilderCache.release(sb2), true);
        this.LIZ.LIZIZ.getEventHub().getBindRenderView().observeForever((Observer) this.LIZIZ.getValue());
    }

    public GameExtraPlayerMgr(GameExtraPlayerController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = controller;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 423));
    }
}
