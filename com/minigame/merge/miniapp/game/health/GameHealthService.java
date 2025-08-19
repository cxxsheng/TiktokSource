package com.minigame.merge.miniapp.game.health;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class GameHealthService extends ContextService<BdpAppContext> {
    public Boolean getIsUserVerifiedFromCache() {
        return null;
    }

    public boolean isShipRealNameAuth() {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public JSONObject requestIsUserVerified(String str, String str2, String str3) {
        return null;
    }

    public JSONObject requestIsUserVerifiedWithNameMask(String str, String str2, String str3) {
        return null;
    }

    /* loaded from: classes4.dex */
    public static class GameHealthStub extends GameHealthService {
        public GameHealthStub(BdpAppContext bdpAppContext) {
            super(bdpAppContext);
        }
    }

    public GameHealthService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
