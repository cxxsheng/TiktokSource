package com.minigame.merge.miniapp.business.app;

import X.C0JRY;
import X.C483500Iqv;
import X.C483820IrR;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class SandboxAppServiceImpl extends SandboxAppService {
    public final int a;
    public final int b;
    public final int c;

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService
    public long getLoadDuration() {
        return 0L;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService, com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService
    public Set<String> getApiBlockList() {
        JSONArray blackListJsonArray = ((ApiPermissionManager) getAppContext().getService(ApiPermissionManager.class)).getBlackListJsonArray();
        Intrinsics.checkNotNullExpressionValue(blackListJsonArray, "appContext.getService(Ap….java).blackListJsonArray");
        return LIZ(blackListJsonArray);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService
    public Set<String> getApiWhiteList() {
        JSONArray whiteListJsonArray = ((ApiPermissionManager) getAppContext().getService(ApiPermissionManager.class)).getWhiteListJsonArray();
        Intrinsics.checkNotNullExpressionValue(whiteListJsonArray, "appContext.getService(Ap….java).whiteListJsonArray");
        return LIZ(whiteListJsonArray);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService
    public String getBdpLaunchQuery() {
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (appInfo.getSchemeInfo() == null) {
            return "";
        }
        MiniAppSchemaParseHelper miniAppSchemaParseHelper = MiniAppSchemaParseHelper.INSTANCE;
        SchemaInfo schemeInfo = appInfo.getSchemeInfo();
        Intrinsics.checkNotNull(schemeInfo);
        return miniAppSchemaParseHelper.getBdpLaunchQuery(schemeInfo);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService
    public String getPlatformSession() {
        String appId = getAppId();
        if (appId == null) {
            return null;
        }
        if (getAppContext().getAppInfo().isInteractGame()) {
            return C483500Iqv.LIZIZ(appId);
        }
        return C483820IrR.LIZJ(appId);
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
    public String getOpenId() {
        String string;
        if (getAppContext().getAppInfo().isInteractGame()) {
            string = C0JRY.LIZIZ(getAppContext().getApplicationContext(), "tmaOpenid").getString("openId", "");
            if (string == null) {
                return "";
            }
        } else {
            string = C0JRY.LIZIZ(getAppContext().getApplicationContext(), "mgl_openid").getString("openId", "");
            if (string == null) {
                return "";
            }
        }
        return string;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService
    public int getPkgType() {
        LoadStateManager loadStateManager = (LoadStateManager) getAppContext().getService(LoadStateManager.class);
        int i = loadStateManager.startUpSubPkgCount;
        if (i != 1) {
            if (i != 2) {
                return 0;
            }
            if (loadStateManager.isLocalBasePkg) {
                if (loadStateManager.isLocalSubPkg) {
                    return this.a;
                }
                return this.b;
            }
            if (!loadStateManager.isLocalSubPkg) {
                return 0;
            }
            return this.c;
        }
        if (!loadStateManager.isLocalBasePkg) {
            return 0;
        }
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SandboxAppServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = 2;
        this.b = 3;
        this.c = 4;
    }

    public static Set LIZ(JSONArray jSONArray) {
        HashSet hashSet = new HashSet();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArray.optString(i);
                Intrinsics.checkNotNullExpressionValue(strOptString, "jsonArray.optString(i)");
                hashSet.add(strOptString);
            }
        }
        return hashSet;
    }
}
