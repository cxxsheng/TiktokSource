package com.tt.miniapp.business.permission;

import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.permission.PermissionService;
import com.bytedance.bdp.appbase.service.protocol.setting.SettingService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.util.JsonBuilder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS36S1400000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PermissionServiceImpl extends PermissionService {
    public final String TAG;
    public final Lazy securityCore$delegate;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final SecurityCore getSecurityCore() {
        return (SecurityCore) this.securityCore$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.TAG = "PermissionServiceImpl";
        this.securityCore$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.permission.PermissionService
    public boolean hasWhiteListApiPermission(String str) {
        if (((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).ignoreWhiteListApiPermissionCheck()) {
            return true;
        }
        return ((ApiPermissionManager) getAppContext().getService(ApiPermissionManager.class)).hasWhiteListApiPermission(str);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.permission.PermissionService
    public boolean isApiInBlockList(String str, String str2, String str3) {
        JSONObject sDKRootSetting;
        JSONArray jSONArrayOptJSONArray;
        if (Intrinsics.areEqual(str2, "dynamicPlugin")) {
            BdpAppContext appContext = getAppContext();
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            if (str3 != null && str != null && (sDKRootSetting = ((SettingService) appContext.getService(SettingService.class)).getSDKRootSetting("bdp_plugin_method_whitelist")) != null && (jSONArrayOptJSONArray = sDKRootSetting.optJSONArray(str3)) != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    if (!Intrinsics.areEqual(str, jSONArrayOptJSONArray.opt(i))) {
                    }
                }
            }
            String str4 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Plugin call ");
            sb.append(str);
            sb.append(" denied by whitelist");
            BdpLogger.e(str4, StringBuilderCache.release(sb));
            return true;
        }
        return ((ApiPermissionManager) getAppContext().getService(ApiPermissionManager.class)).isApiInBlockList(str);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.permission.PermissionService
    public void monitorErrorCheckDomain(String type, String url, String errMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        BdpAppContext appContext = getAppContext();
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("type", type);
        jsonBuilder.put("url", url);
        jsonBuilder.put("errCode", 1011);
        jsonBuilder.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
        JSONObject jSONObjectBuild = jsonBuilder.build();
        JsonBuilder jsonBuilder2 = new JsonBuilder();
        jsonBuilder2.put("url", url);
        AppBrandMonitor.event(appContext, null, null, "mp_start_error", jSONObjectBuild, null, jsonBuilder2.build());
        BdpLogger.e(this.TAG, "monitorSafeDomainCheckResult type:", type, "url:", url, "errMsg:", errMsg);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    @Override // com.bytedance.bdp.appbase.service.protocol.permission.PermissionService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean enableSkipDomainCheck(com.bytedance.bdp.appbase.core.IAppInfo r6, java.lang.String r7, java.lang.String r8) {
        /*
            r5 = this;
            java.lang.String r0 = "appInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r3 = 1
            r4 = 0
            if (r8 == 0) goto L15
            boolean r0 = kotlin.text.StringsKt.isBlank(r8)
            if (r0 != 0) goto L15
            return r4
        L15:
            int r0 = r7.hashCode()
            switch(r0) {
                case -1411064585: goto L1d;
                case -897048717: goto L56;
                case -838595071: goto L4c;
                case 1095692943: goto L43;
                case 1224424441: goto L39;
                case 1427818632: goto L30;
                default: goto L1c;
            }
        L1c:
            return r4
        L1d:
            java.lang.String r0 = "appids"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L1c
            com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r0 = r6.getMetaInfo()
            if (r0 == 0) goto La2
            boolean r0 = r0.isWhite
            if (r0 != r3) goto La2
            return r3
        L30:
            java.lang.String r0 = "download"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L5f
            return r4
        L39:
            java.lang.String r0 = "webview"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L5f
            return r4
        L43:
            java.lang.String r0 = "request"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L5f
            return r4
        L4c:
            java.lang.String r0 = "upload"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L5f
            return r4
        L56:
            java.lang.String r0 = "socket"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L5f
            return r4
        L5f:
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService> r0 = com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService r0 = (com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService) r0
            boolean r0 = r0.boeSkipDomainCheck()
            if (r0 == 0) goto L7d
            java.lang.String r2 = r5.TAG
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "boeSkipDomainCheck"
            r1[r4] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r2, r1)
            return r3
        L7d:
            boolean r0 = r6.isLocalDev()
            if (r0 != 0) goto L89
            boolean r0 = r6.isPreview()
            if (r0 == 0) goto La0
        L89:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getAppContext()
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService> r0 = com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService r0 = (com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService) r0
            com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService$IdeConfig r0 = r0.getIdeConfig()
            boolean r0 = r0.getSkipDomainCheck()
            if (r0 == 0) goto La0
            return r3
        La0:
            r3 = 0
            return r3
        La2:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.business.permission.PermissionServiceImpl.enableSkipDomainCheck(com.bytedance.bdp.appbase.core.IAppInfo, java.lang.String, java.lang.String):boolean");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.permission.PermissionService
    public void checkUnsafeParams(BdpAppContext context, String url, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        BdpPool.postLogicQuickly(new ALambdaS36S1400000_11(this, context, url, jSONObject, jSONObject2, 3));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.permission.PermissionService
    public void checkUnsafeParamsOpt(BdpAppContext context, String url, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        getSecurityCore().checkUnsafeParams(context, url, JsonUtils.Companion.safeToJsonObj(str), jSONObject);
    }
}
