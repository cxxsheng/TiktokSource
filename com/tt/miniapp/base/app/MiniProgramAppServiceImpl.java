package com.tt.miniapp.base.app;

import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.exit.AppBrandExitManager;
import com.tt.miniapp.thread.ThreadUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniProgramAppServiceImpl extends MiniProgramAppService {
    @Override // com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService
    public boolean isGame() {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService
    public String getDefaultStartPage() {
        AppConfig appConfigCache = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).getAppConfigCache();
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
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.base.app.MiniProgramAppServiceImpl.onBeforeExitReturn.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                ((AppBrandExitManager) MiniProgramAppServiceImpl.this.getAppContext().getService(AppBrandExitManager.class)).onBeforeExitReturn(z);
            }
        });
    }
}
