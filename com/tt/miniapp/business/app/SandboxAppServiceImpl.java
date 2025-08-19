package com.tt.miniapp.business.app;

import X.C0IYM;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.util.MiniAppSchemaParseHelper;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SandboxAppServiceImpl extends SandboxAppService {
    public final int PKG_TYPE_LOCAL;
    public final int PKG_TYPE_LOCAL_BASE_NET_SUB;
    public final int PKG_TYPE_NET;
    public final int PKG_TYPE_NET_BASE_LOCAL_SUB;
    public final int PKG_TYPE_RESUME;

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService, com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService
    public Set<String> getApiBlockList() {
        return C0IYM.LIZ(getAppContext());
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService
    public Set<String> getApiWhiteList() {
        return C0IYM.LIZIZ(getAppContext());
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService
    public String getPlatformSession() {
        String appId = getAppId();
        if (appId == null) {
            return null;
        }
        return InnerHostProcessBridge.getPlatformSession(appId);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService
    public String getCurRouteId() {
        return ((PageTimeline) getAppContext().getService(PageTimeline.class)).getCurRouteId();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService
    public long getLoadDuration() {
        return ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getLaunchDuration();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService
    public String getOpenId() {
        String string = KVUtil.getSharedPreferences(getAppContext().getApplicationContext(), "tmaOpenid").getString("openId", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService
    public String getSchema() {
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            return schemeInfo.toSchema();
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService
    public String getBdpLaunchQuery() {
        String customField;
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (appInfo.getSchemeInfo() != null) {
            MiniAppSchemaParseHelper miniAppSchemaParseHelper = MiniAppSchemaParseHelper.INSTANCE;
            SchemaInfo schemeInfo = appInfo.getSchemeInfo();
            Intrinsics.checkNotNull(schemeInfo);
            miniAppSchemaParseHelper.getClass();
            if (schemeInfo != null && (customField = schemeInfo.getCustomField("bdp_launch_query")) != null) {
                return customField;
            }
        }
        return "";
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService
    public int getPkgType() {
        LoadStateManager loadStateManager = (LoadStateManager) getAppContext().getService(LoadStateManager.class);
        int i = loadStateManager.startUpSubPkgCount;
        if (i != 1) {
            if (i != 2) {
                return this.PKG_TYPE_NET;
            }
            if (loadStateManager.isLocalBasePkg) {
                if (loadStateManager.isLocalSubPkg) {
                    return this.PKG_TYPE_LOCAL;
                }
                return this.PKG_TYPE_LOCAL_BASE_NET_SUB;
            }
            if (loadStateManager.isLocalSubPkg) {
                return this.PKG_TYPE_NET_BASE_LOCAL_SUB;
            }
            return this.PKG_TYPE_NET;
        }
        if (loadStateManager.isLocalBasePkg) {
            return this.PKG_TYPE_LOCAL;
        }
        return this.PKG_TYPE_NET;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SandboxAppServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.PKG_TYPE_RESUME = 1;
        this.PKG_TYPE_LOCAL = 2;
        this.PKG_TYPE_LOCAL_BASE_NET_SUB = 3;
        this.PKG_TYPE_NET_BASE_LOCAL_SUB = 4;
    }
}
