package com.bytedance.android.livesdk.player.extrarender.gamev2;

import X.C0ZOY;
import X.C0ZP7;
import X.C0ZPK;
import X.C0ZPL;
import X.C0ZPM;
import X.C0ZPO;
import X.C1685206c3;
import X.C903470ZPq;
import X.C905480ZXj;
import X.C905720ZYh;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.LivePlayerAppLogger;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class GameExtraPlayerController implements C0ZOY {
    public final C905480ZXj LIZ;
    public final LivePlayerClient LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public C0ZPL LJ;
    public boolean LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.C0ZOY
    public final C0ZPL LIZIZ() {
        return this.LJ;
    }

    @Override // X.C0ZOY
    public final boolean isEnable() {
        return this.LJFF;
    }

    @Override // X.C0ZOY
    public final GameExtraPlayerView LIZJ() {
        GameExtraPlayerView gameExtraPlayerViewLIZIZ = LJIIIIZZ().LIZIZ();
        if (gameExtraPlayerViewLIZIZ == null) {
            return null;
        }
        return gameExtraPlayerViewLIZIZ;
    }

    @Override // X.C0ZOY
    public final C1685206c3 LIZLLL() {
        return (C1685206c3) this.LIZLLL.getValue();
    }

    public final GameExtraPlayerMgr LJIIIIZZ() {
        return (GameExtraPlayerMgr) this.LJI.getValue();
    }

    @Override // X.C0ZOY
    public final int LJIIIZ() {
        if (!this.LJFF) {
            return 0;
        }
        if (this.LJ.LIZIZ.LIZLLL == 2) {
            return 4;
        }
        return 3;
    }

    @Override // X.C0ZOY
    public final void LIZ() {
        Integer numValueOf;
        GameExtraPlayerMgr gameExtraPlayerMgrLJIIIIZZ = LJIIIIZZ();
        GameExtraPlayerView gameExtraPlayerViewLIZIZ = gameExtraPlayerMgrLJIIIIZZ.LIZIZ();
        if (gameExtraPlayerViewLIZIZ != null && gameExtraPlayerViewLIZIZ.getVisibility() == 0) {
            GameExtraPlayerView gameExtraPlayerViewLIZIZ2 = gameExtraPlayerMgrLJIIIIZZ.LIZIZ();
            if (gameExtraPlayerViewLIZIZ2 != null) {
                gameExtraPlayerViewLIZIZ2.setVisibility(8);
            }
            GameExtraPlayerController gameExtraPlayerController = gameExtraPlayerMgrLJIIIIZZ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hide extraRenderView@");
            GameExtraPlayerView gameExtraPlayerViewLIZIZ3 = gameExtraPlayerMgrLJIIIIZZ.LIZIZ();
            if (gameExtraPlayerViewLIZIZ3 != null) {
                numValueOf = Integer.valueOf(gameExtraPlayerViewLIZIZ3.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            gameExtraPlayerController.LJIIJ(StringBuilderCache.release(sb), false);
        }
        ((C1685206c3) this.LIZLLL.getValue()).LIZ.setValue(Boolean.FALSE);
    }

    @Override // X.C0ZOY
    public final void LJIIJJI() {
        Integer numValueOf;
        GameExtraPlayerMgr gameExtraPlayerMgrLJIIIIZZ = LJIIIIZZ();
        GameExtraPlayerView gameExtraPlayerViewLIZIZ = gameExtraPlayerMgrLJIIIIZZ.LIZIZ();
        if (gameExtraPlayerViewLIZIZ != null && gameExtraPlayerViewLIZIZ.getVisibility() == 8) {
            GameExtraPlayerView gameExtraPlayerViewLIZIZ2 = gameExtraPlayerMgrLJIIIIZZ.LIZIZ();
            if (gameExtraPlayerViewLIZIZ2 != null) {
                gameExtraPlayerViewLIZIZ2.setVisibility(0);
            }
            GameExtraPlayerController gameExtraPlayerController = gameExtraPlayerMgrLJIIIIZZ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show extraRenderView@");
            GameExtraPlayerView gameExtraPlayerViewLIZIZ3 = gameExtraPlayerMgrLJIIIIZZ.LIZIZ();
            if (gameExtraPlayerViewLIZIZ3 != null) {
                numValueOf = Integer.valueOf(gameExtraPlayerViewLIZIZ3.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            gameExtraPlayerController.LJIIJ(StringBuilderCache.release(sb), false);
        }
        ((C1685206c3) this.LIZLLL.getValue()).LIZ.setValue(Boolean.TRUE);
    }

    public final void LJII(boolean z) {
        ((GameRenderInfoHandler) this.LJII.getValue()).LIZLLL("onVideoSizeChanged", z);
    }

    @Override // X.C0ZOY
    public final void LJI(boolean z) {
        Integer numValueOf;
        boolean z2;
        GameExtraPlayerView gameExtraPlayerViewLIZIZ;
        GameExtraPlayerMgr gameExtraPlayerMgrLJIIIIZZ = LJIIIIZZ();
        if (!this.LJFF) {
            gameExtraPlayerMgrLJIIIIZZ.getClass();
            return;
        }
        GameExtraPlayerController gameExtraPlayerController = gameExtraPlayerMgrLJIIIIZZ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invisible extraRenderView@");
        GameExtraPlayerView gameExtraPlayerViewLIZIZ2 = gameExtraPlayerMgrLJIIIIZZ.LIZIZ();
        if (gameExtraPlayerViewLIZIZ2 != null) {
            numValueOf = Integer.valueOf(gameExtraPlayerViewLIZIZ2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        gameExtraPlayerController.LJIIJ(StringBuilderCache.release(sb), false);
        GameExtraPlayerView gameExtraPlayerViewLIZIZ3 = gameExtraPlayerMgrLJIIIIZZ.LIZIZ();
        if (gameExtraPlayerViewLIZIZ3 != null && gameExtraPlayerViewLIZIZ3.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && !z) {
            GameExtraPlayerView gameExtraPlayerViewLIZIZ4 = gameExtraPlayerMgrLJIIIIZZ.LIZIZ();
            if (gameExtraPlayerViewLIZIZ4 == null) {
                return;
            }
            gameExtraPlayerViewLIZIZ4.setVisibility(4);
            return;
        }
        GameExtraPlayerView gameExtraPlayerViewLIZIZ5 = gameExtraPlayerMgrLJIIIIZZ.LIZIZ();
        if (gameExtraPlayerViewLIZIZ5 == null || gameExtraPlayerViewLIZIZ5.getVisibility() != 4 || !z || (gameExtraPlayerViewLIZIZ = gameExtraPlayerMgrLJIIIIZZ.LIZIZ()) == null) {
            return;
        }
        gameExtraPlayerViewLIZIZ.setVisibility(0);
    }

    @Override // X.C0ZOY
    public final void db(String str) {
        JSONObject jSONObject;
        boolean z;
        GameRenderInfoHandler gameRenderInfoHandler = (GameRenderInfoHandler) this.LJII.getValue();
        gameRenderInfoHandler.getClass();
        if (str != null) {
            try {
                ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
                if (iLivePlayerHostServiceHostService == null || (jSONObject = iLivePlayerHostServiceHostService.readSeiJsonCache(str)) == null) {
                    jSONObject = new JSONObject(str);
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("game_live_data");
                if (jSONObjectOptJSONObject != null) {
                    C0ZPO c0zpoLIZ = GameRenderInfoHandler.LIZ(jSONObjectOptJSONObject.optJSONObject("game_clip"));
                    if (c0zpoLIZ == null) {
                        c0zpoLIZ = new C0ZPO(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    C0ZPO c0zpoLIZ2 = GameRenderInfoHandler.LIZ(jSONObjectOptJSONObject.optJSONObject("camera_clip_custom"));
                    if (c0zpoLIZ2 == null) {
                        c0zpoLIZ2 = new C0ZPO(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    C0ZPO c0zpoLIZ3 = GameRenderInfoHandler.LIZ(jSONObjectOptJSONObject.optJSONObject("camera_horizontal_position"));
                    int iOptInt = jSONObjectOptJSONObject.optInt("camera_horizontal_type", 0);
                    if (jSONObjectOptJSONObject.optInt("camera_hidden") == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    gameRenderInfoHandler.LJ(new C0ZPM(c0zpoLIZ, c0zpoLIZ2, c0zpoLIZ3, iOptInt, z), "sei", false);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ext7.gam77.gam146", "hseims", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.C0ZOY
    public final void LJ(C0ZPL info) {
        LivePlayerAppLogger livePlayerAppLogger;
        Intrinsics.checkNotNullParameter(info, "info");
        int iLIZJ = ((C903470ZPq) this.LIZJ.getValue()).LIZJ();
        if (iLIZJ != 1 && iLIZJ != 3) {
            if (this.LJFF) {
                return;
            }
            LJIIJ("enable game extra render!", true);
            this.LJFF = true;
            this.LJ = info;
            LJIIIIZZ().LIZ();
            GameRenderInfoHandler gameRenderInfoHandler = (GameRenderInfoHandler) this.LJII.getValue();
            LivePlayerClient livePlayerClient = gameRenderInfoHandler.LIZ.LIZ.g;
            MutableLiveData<Boolean> playPrepared = livePlayerClient.getEventHub().getPlayPrepared();
            if (Intrinsics.areEqual(playPrepared.getValue(), Boolean.TRUE)) {
                gameRenderInfoHandler.LIZLLL("playPrepared", false);
            }
            playPrepared.observeForever(gameRenderInfoHandler.LJII);
            livePlayerClient.getEventHub().getPlaying().observeForever(gameRenderInfoHandler.LJIIIIZZ);
            livePlayerClient.getEventHub().getReleased().observeForever(gameRenderInfoHandler.LJIIIZ);
            livePlayerClient.getEventHub().getSceneChange().observeForever(gameRenderInfoHandler.LJIIJ);
            livePlayerClient.getEventHub().getStartPullStream().observeForever(gameRenderInfoHandler.LJI);
            C905720ZYh livePlayerLogger$live_player_impl_release = this.LIZIZ.getLivePlayerLogger$live_player_impl_release();
            if (livePlayerLogger$live_player_impl_release != null && (livePlayerAppLogger = livePlayerLogger$live_player_impl_release.LIZ) != null) {
                livePlayerAppLogger.LJIIIZ("extra_render_type", "0");
                return;
            }
            return;
        }
        LJIIJ("degrade extra render!", true);
    }

    public GameExtraPlayerController(C905480ZXj playerContext, LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = playerContext;
        this.LIZIZ = client;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(534));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(324));
        this.LJ = new C0ZPL(null, NitaOptAB.OPEN_ALL);
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 421));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 422));
    }

    public final void LJIIJ(String msg, boolean z) {
        String strRelease;
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" |room@");
            sb2.append(this.LIZIZ.getIdentifier());
            sb2.append(", client@");
            sb2.append(this.LIZIZ.hashCode());
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb);
        IPlayerLogger iPlayerLoggerLogger = this.LIZIZ.logger();
        if (iPlayerLoggerLogger != null) {
            iPlayerLoggerLogger.logExtraRender(strRelease2);
        }
    }

    @Override // X.C0ZOY
    public final void LJFF(C0ZPK config, String from) {
        boolean z;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(from, "from");
        GameExtraPlayerMgr gameExtraPlayerMgrLJIIIIZZ = LJIIIIZZ();
        gameExtraPlayerMgrLJIIIIZZ.getClass();
        GameExtraPlayerView gameExtraPlayerViewLIZIZ = gameExtraPlayerMgrLJIIIIZZ.LIZIZ();
        if (gameExtraPlayerViewLIZIZ != null) {
            gameExtraPlayerViewLIZIZ.getController().LJ.LJ = config.LJI;
            gameExtraPlayerViewLIZIZ.getController().LJ.LJFF = config.LJFF;
            gameExtraPlayerViewLIZIZ.getController().LJ.LIZLLL.LIZIZ = config.LIZ;
            gameExtraPlayerViewLIZIZ.getController().LJ.LIZLLL.LIZJ = config.LIZIZ;
            boolean z2 = config.LJI;
            Rect rect = config.LJFF;
            C0ZP7 c0zp7 = gameExtraPlayerViewLIZIZ.a.LJ.LIZLLL;
            int i = c0zp7.LIZLLL;
            int i2 = c0zp7.LJ;
            if (z2) {
                if (gameExtraPlayerViewLIZIZ.LIZIZ() && rect != null && !rect.isEmpty()) {
                    gameExtraPlayerViewLIZIZ.a.LJIIJ("reset surfaceView to textureView for crop!", false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(gameExtraPlayerViewLIZIZ, gameExtraPlayerViewLIZIZ.c.getSelfView());
                    gameExtraPlayerViewLIZIZ.c = gameExtraPlayerViewLIZIZ.LIZLLL();
                    gameExtraPlayerViewLIZIZ.setScaleType(2);
                    gameExtraPlayerViewLIZIZ.LJ(i, i2, true);
                    gameExtraPlayerViewLIZIZ.addView(gameExtraPlayerViewLIZIZ.c.getSelfView());
                }
            } else if (!gameExtraPlayerViewLIZIZ.LIZIZ()) {
                gameExtraPlayerViewLIZIZ.a.LJIIJ("reset textureView to surfaceView for smooth show!", false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(gameExtraPlayerViewLIZIZ, gameExtraPlayerViewLIZIZ.c.getSelfView());
                gameExtraPlayerViewLIZIZ.c = gameExtraPlayerViewLIZIZ.LIZJ();
                gameExtraPlayerViewLIZIZ.setScaleType(2);
                gameExtraPlayerViewLIZIZ.LJ(i, i2, true);
                gameExtraPlayerViewLIZIZ.addView(gameExtraPlayerViewLIZIZ.c.getSelfView());
            }
            ViewGroup.LayoutParams layoutParams = gameExtraPlayerViewLIZIZ.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            int i3 = config.LIZ;
            if (i3 != layoutParams2.width) {
                layoutParams2.width = i3;
                z = true;
            } else {
                z = false;
            }
            int i4 = config.LIZIZ;
            if (i4 != layoutParams2.height) {
                layoutParams2.height = i4;
                z = true;
            }
            int i5 = config.LIZJ;
            if (i5 != layoutParams2.topMargin) {
                layoutParams2.topMargin = i5;
                z = true;
            }
            int i6 = config.LIZLLL;
            if (i6 != layoutParams2.leftMargin) {
                layoutParams2.leftMargin = i6;
                z = true;
            }
            int i7 = config.LJ;
            if (i7 != layoutParams2.gravity) {
                layoutParams2.gravity = i7;
            } else if (!z) {
                return;
            }
            GameExtraPlayerController gameExtraPlayerController = gameExtraPlayerMgrLJIIIIZZ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("apply config success! from: ");
            sb.append(from);
            sb.append(", config: ");
            sb.append(config);
            gameExtraPlayerController.LJIIJ(StringBuilderCache.release(sb), false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gameExtraPlayerViewLIZIZ, layoutParams2);
            return;
        }
        gameExtraPlayerMgrLJIIIIZZ.LIZ.LJIIJ("apply config fail!", false);
    }
}
