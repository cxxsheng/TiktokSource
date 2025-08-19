package com.minigame.merge.miniapp.business.render;

import X.C0JTV;
import X.C485420Iu1;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.render.RenderService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class RenderServiceImpl extends RenderService {
    public final String a;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.render.RenderService
    public boolean isRenderInBrowser() {
        C0JTV.LIZJ(this.a, "not set render in browser", new Throwable());
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.render.RenderService
    public boolean useTextureViewCanvas() {
        getAppContext().getApplicationContext();
        if (C485420Iu1.LIZIZ(0, GameSettings.TT_TMA_SWITCH, GameSettings.TmaSwitch.USE_TEXTURE_VIEW_CANVAS) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.render.RenderService
    public boolean useWebVideo() {
        C0JTV.LIZJ(this.a, "not set render in browser", new Throwable());
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.render.RenderService
    public boolean useWebLivePlayer() {
        getAppContext().getApplicationContext();
        if (C485420Iu1.LIZIZ(1, GameSettings.TT_TMA_SWITCH, GameSettings.TmaSwitch.USE_NATIVE_LIVE_PLAYER) != 1) {
            return true;
        }
        C0JTV.LIZJ(this.a, "not set render in browser", new Throwable());
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RenderServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "RenderService";
    }
}
