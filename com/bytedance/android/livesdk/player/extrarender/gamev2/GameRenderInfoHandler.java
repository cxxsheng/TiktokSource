package com.bytedance.android.livesdk.player.extrarender.gamev2;

import X.C0ZPM;
import X.C0ZPO;
import Y.AObjectS160S0100000_22;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class GameRenderInfoHandler {
    public final GameExtraPlayerController LIZ;
    public final GameExtraPlayerMgr LIZIZ;
    public final Lazy LIZJ;
    public C0ZPO LIZLLL;
    public C0ZPO LJ;
    public C0ZPM LJFF;
    public final AObjectS160S0100000_22 LJI;
    public final AObjectS160S0100000_22 LJII;
    public final AObjectS160S0100000_22 LJIIIIZZ;
    public final AObjectS160S0100000_22 LJIIIZ;
    public final AObjectS160S0100000_22 LJIIJ;

    public final void LIZIZ(String str) {
        GameExtraPlayerController gameExtraPlayerController = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearLastSeiInfo by ");
        sb.append(str);
        gameExtraPlayerController.LJIIJ(StringBuilderCache.release(sb), true);
        this.LJFF = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public static C0ZPO LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        double dOptDouble = jSONObject.optDouble("x");
        double dOptDouble2 = jSONObject.optDouble("y");
        double dOptDouble3 = jSONObject.optDouble("w");
        double dOptDouble4 = jSONObject.optDouble("h");
        if (SetsKt__SetsKt.setOf((Object[]) new Double[]{Double.valueOf(dOptDouble), Double.valueOf(dOptDouble2), Double.valueOf(dOptDouble3), Double.valueOf(dOptDouble4)}).contains(Double.valueOf(Double.NaN))) {
            return null;
        }
        return new C0ZPO((float) dOptDouble, (float) dOptDouble2, (float) dOptDouble3, (float) dOptDouble4);
    }

    public final void LIZLLL(String from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        LJ(this.LIZ.LJ.LIZIZ, from, z);
    }

    public GameRenderInfoHandler(GameExtraPlayerController controller, GameExtraPlayerMgr playerMgr) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(playerMgr, "playerMgr");
        this.LIZ = controller;
        this.LIZIZ = playerMgr;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(535));
        this.LJI = new AObjectS160S0100000_22(this, 132);
        this.LJII = new AObjectS160S0100000_22(this, 129);
        this.LJIIIIZZ = new AObjectS160S0100000_22(this, 128);
        this.LJIIIZ = new AObjectS160S0100000_22(this, 130);
        this.LJIIJ = new AObjectS160S0100000_22(this, 131);
    }

    public final Unit LIZJ(C0ZPO c0zpo, int i) {
        GameExtraPlayerController gameExtraPlayerController = this.LIZ;
        if (((Boolean) this.LIZJ.getValue()).booleanValue() && !gameExtraPlayerController.LIZ.g.isTextureRender()) {
            gameExtraPlayerController.LIZ.g.dynamicOpenTextureRender();
        }
        LivePlayerClient livePlayerClient = gameExtraPlayerController.LIZ.g;
        IPlayerFeature.LIZ.getClass();
        livePlayerClient.registerPlayerFeature(IPlayerFeature.Companion.LIZIZ("use_surface_crop"));
        ITTLivePlayer iTTLivePlayer = gameExtraPlayerController.LIZ.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.cropSurfaceOrSurfaceHolder(c0zpo.LIZ, c0zpo.LIZIZ, c0zpo.LIZJ, c0zpo.LIZLLL, i);
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C0ZPM r15, java.lang.String r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.extrarender.gamev2.GameRenderInfoHandler.LJ(X.0ZPM, java.lang.String, boolean):void");
    }
}
