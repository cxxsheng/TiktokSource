package com.minigame.merge.miniapp.business.permission;

import X.C0JHM;
import X.C472780IZd;
import X.C477550IhK;
import X.C486640Ivz;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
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
    public final String a;
    public final Lazy b;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final C0JHM getSecurityCore() {
        return (C0JHM) this.b.getValue();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService
    public boolean enableTeenMode() {
        JSONArray jSONArrayOptJSONArray;
        String appId = getAppContext().getAppInfo().getAppId();
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MGL_AUTH_CONFIG.toString());
        if (jSONObjectLIZLLL != null && !TextUtils.isEmpty(appId) && (jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("teen_mode_white_list")) != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                if (Intrinsics.areEqual(appId, jSONArrayOptJSONArray.optString(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = "PermissionServiceImpl";
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 373));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService
    public boolean isApiInBlockList(String str) {
        return ((ApiPermissionManager) getAppContext().getService(ApiPermissionManager.class)).isApiInBlockList(str);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService
    public boolean hasWhiteListApiPermission(String str) {
        if (getAppContext().getAppInfo().isInteractGame() && ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).ignoreWhiteListApiPermissionCheck()) {
            return true;
        }
        return ((ApiPermissionManager) getAppContext().getService(ApiPermissionManager.class)).hasWhiteListApiPermission(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0013 A[RETURN] */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean enableSkipDomainCheck(com.bytedance.bdp.appbase.core.IAppInfo r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "appInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r7.hashCode()
            r4 = 0
            r3 = 1
            switch(r0) {
                case -1411064585: goto L14;
                case -897048717: goto L4e;
                case -838595071: goto L44;
                case 1095692943: goto L3b;
                case 1224424441: goto L31;
                case 1427818632: goto L28;
                default: goto L13;
            }
        L13:
            return r4
        L14:
            java.lang.String r0 = "appids"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L13
            com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r0 = r6.getMetaInfo()
            if (r0 == 0) goto L13
            boolean r0 = r0.isWhite
            if (r0 != r3) goto L13
            r4 = 1
            return r4
        L28:
            java.lang.String r0 = "download"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L57
            return r4
        L31:
            java.lang.String r0 = "webview"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L57
            return r4
        L3b:
            java.lang.String r0 = "request"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L57
            return r4
        L44:
            java.lang.String r0 = "upload"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L57
            return r4
        L4e:
            java.lang.String r0 = "socket"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L57
            return r4
        L57:
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService> r0 = com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService r0 = (com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService) r0
            boolean r0 = r0.boeSkipDomainCheck()
            if (r0 == 0) goto L75
            java.lang.String r2 = r5.a
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "boeSkipDomainCheck"
            r1[r4] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r2, r1)
            return r3
        L75:
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService> r0 = com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r1 = r1.getService(r0)
            com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService r1 = (com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService) r1
            java.lang.String r0 = r6.getAppId()
            boolean r0 = r1.isInGameEngineChangeConfig(r0)
            if (r0 == 0) goto L8c
            return r3
        L8c:
            boolean r0 = r6.isLocalDev()
            if (r0 != 0) goto L98
            boolean r0 = r6.isPreview()
            if (r0 == 0) goto Laf
        L98:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getAppContext()
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService> r0 = com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService r0 = (com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService) r0
            com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService$IdeConfig r0 = r0.getIdeConfig()
            boolean r0 = r0.getSkipDomainCheck()
            if (r0 == 0) goto Laf
            r4 = 1
        Laf:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.permission.PermissionServiceImpl.enableSkipDomainCheck(com.bytedance.bdp.appbase.core.IAppInfo, java.lang.String):boolean");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService
    public void monitorErrorCheckDomain(String type, String url, String errMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        BdpAppContext appContext = getAppContext();
        C477550IhK c477550IhK = new C477550IhK();
        ((ArrayMap) c477550IhK.LIZIZ).put("type", type);
        ((ArrayMap) c477550IhK.LIZIZ).put("url", url);
        ((ArrayMap) c477550IhK.LIZIZ).put("errCode", 1011);
        ((ArrayMap) c477550IhK.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
        JSONObject jSONObjectLIZ = c477550IhK.LIZ();
        C477550IhK c477550IhK2 = new C477550IhK();
        ((ArrayMap) c477550IhK2.LIZIZ).put("url", url);
        C486640Ivz.LIZ(appContext, null, "mp_start_error", jSONObjectLIZ, null, c477550IhK2.LIZ());
        AppBrandLogger.e(this.a, "monitorSafeDomainCheckResult type:", type, "url:", url, "errMsg:", errMsg);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService
    public void checkUnsafeParams(BdpAppContext context, String url, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        BdpPool.postLogicQuickly(new ALambdaS36S1400000_11(this, context, url, jSONObject, jSONObject2, 2));
    }
}
