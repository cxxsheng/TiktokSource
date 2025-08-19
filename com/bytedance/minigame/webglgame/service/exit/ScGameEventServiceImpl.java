package com.bytedance.minigame.webglgame.service.exit;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.stark.StarkNavigateToGame;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.ScGameEventService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS124S0110000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class ScGameEventServiceImpl extends ScGameEventService {
    public final BdpAppContext bdpAppContext;
    public final Function0<Unit> exitGame;

    public final BdpAppContext getBdpAppContext() {
        return this.bdpAppContext;
    }

    public final Function0<Unit> getExitGame() {
        return this.exitGame;
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.ucbase.service.ScGameEventService
    public void showExitGameDialog(boolean z) {
        BdpPool.postMain(new ALambdaS124S0110000_11(z, this, 2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScGameEventServiceImpl(BdpAppContext bdpAppContext, Function0<Unit> exitGame) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(exitGame, "exitGame");
        this.bdpAppContext = bdpAppContext;
        this.exitGame = exitGame;
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.ucbase.service.ScGameEventService
    public void navigateToGame(String str, JSONArray jSONArray, String str2) throws JSONException {
        StarkNavigateToGame starkNavigateToGame = StarkNavigateToGame.INSTANCE;
        BdpAppContext bdpAppContext = this.bdpAppContext;
        if (str == null) {
            str = "";
        }
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        if (str2 == null) {
            str2 = "";
        }
        starkNavigateToGame.navigateToGame(bdpAppContext, str, jSONArray, str2);
    }
}
