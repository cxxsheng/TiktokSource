package com.bytedance.bdp.app.miniapp.business.security;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.AppbrandSinglePage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SecurityCheckRequestAdapter extends ContextService<MiniAppContext> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecurityCheckRequestAdapter(MiniAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final void requestCheckPolicy(AppbrandSinglePage page) {
        String entryPath;
        Intrinsics.checkNotNullParameter(page, "page");
        MiniAppContext appContext = getAppContext();
        String pagePath = page.getPagePath();
        SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (entryPath = schemeInfo.getStartPagePath()) == null) {
            AppConfig appConfigCache = ((AbsPkgSource) appContext.getService(AbsPkgSource.class)).getAppConfigCache();
            if (appConfigCache != null) {
                entryPath = appConfigCache.getEntryPath();
            } else {
                entryPath = "";
            }
        }
        ((SecurityCheckService) BdpManager.getInst().getService(SecurityCheckService.class)).requestSecurityRules(getAppContext(), page, TextUtils.equals(pagePath, entryPath), false);
    }
}
