package com.minigame.merge.miniapp.base.app;

import X.C0J9U;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService;
import com.minigame.merge.miniapp.exit.AppBrandExitManager;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniProgramAppServiceImpl extends MiniProgramAppService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService
    public boolean isGame() {
        return getAppContext().getAppInfo().isGame();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService
    public String getDefaultStartPage() {
        AppConfig appConfigCache = ((PkgSources) getAppContext().getService(PkgSources.class)).getAppConfigCache();
        if (appConfigCache != null) {
            return appConfigCache.getEntryPath();
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService
    public JSONObject getExtInfoJson() {
        String extJson = getAppContext().getAppInfo().getExtJson();
        if (extJson == null) {
            return null;
        }
        return new SandboxJsonObject(extJson).toJson();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniProgramAppServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService
    public void onBeforeExitReturn(final boolean z) {
        C0J9U.LIZLLL(new Runnable() { // from class: X.0IY9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                ((AppBrandExitManager) this.a.getAppContext().getService(AppBrandExitManager.class)).onBeforeExitReturn(z);
            }
        }, true);
    }
}
