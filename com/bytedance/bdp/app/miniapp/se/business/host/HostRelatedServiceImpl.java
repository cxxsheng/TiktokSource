package com.bytedance.bdp.app.miniapp.se.business.host;

import X.C477370Ih2;
import X.C477390Ih4;
import X.C488790IzS;
import X.InterfaceC488820IzV;
import X.InterfaceC488830IzW;
import X.InterfaceC488840IzX;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.HostRelatedService;
import com.bytedance.bdp.app.miniapp.se.customer.service.CustomerServiceManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.util.MiniAppSchemaParseHelper;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsSecUidRequester;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.util.NetUtil;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.process.HostProcessBridge;
import com.tt.miniapphost.util.JsonBuilder;
import java.util.HashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS30S2300000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class HostRelatedServiceImpl extends HostRelatedService {
    public final String a;
    public final String b;
    public boolean mTriggeredHostClientLogin;
    public InterfaceC488820IzV openCustomerServiceListener;
    public final String openUserProfileTAG;

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.HostRelatedService
    public long getUseDuration() {
        return 1000L;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final String getNavigateToVideoViewTAG() {
        return this.a;
    }

    public final String getOpenCustomerServiceTAG() {
        return this.b;
    }

    public final InterfaceC488820IzV getOpenCustomerServiceListener() {
        InterfaceC488820IzV interfaceC488820IzV = this.openCustomerServiceListener;
        if (interfaceC488820IzV != null) {
            return interfaceC488820IzV;
        }
        Intrinsics.throwUninitializedPropertyAccessException("openCustomerServiceListener");
        return null;
    }

    public final void setOpenCustomerServiceListener(InterfaceC488820IzV interfaceC488820IzV) {
        Intrinsics.checkNotNullParameter(interfaceC488820IzV, "<set-?>");
        this.openCustomerServiceListener = interfaceC488820IzV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostRelatedServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.openUserProfileTAG = "tma_ApiOpenProfileCtrl";
        this.a = "tma_ExtApiNavigateToVideoViewCtrl";
        this.b = "OpenCustomerService";
    }

    public final JSONObject LIZ(IAppInfo iAppInfo) {
        String extra;
        SchemaInfo schemeInfo = iAppInfo.getSchemeInfo();
        if (schemeInfo != null && (extra = MiniAppSchemaParseHelper.INSTANCE.getExtra(schemeInfo)) != null) {
            try {
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(extra), "event_extra");
                if (jSONObject != null) {
                    return JSONObjectProtectorUtils.getJSONObject(jSONObject, "log_pb");
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.hos.hos16", "gappilog23", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e(this.a, e);
            }
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.HostRelatedService
    public void openCustomerService(InterfaceC488820IzV callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        setOpenCustomerServiceListener(callback);
        if (!((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).supportCustomerService()) {
            getOpenCustomerServiceListener().hostNotSupport();
            return;
        }
        boolean z = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().isLogin;
        C488790IzS c488790IzS = new C488790IzS(this);
        if (z) {
            ((CustomerServiceManager) getAppContext().getService(CustomerServiceManager.class)).openCustomerService(c488790IzS);
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("key_customer_service_login_flag", "");
        ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).requestLoginHostClient(c488790IzS, map, null);
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.HostRelatedService
    public void navigateToVideoView(String str, InterfaceC488840IzX callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (TextUtils.isEmpty(str)) {
            callback.onFailure("gid is empty!", 1008);
            BdpLogger.e(this.a, "gid is empty!");
            return;
        }
        if (currentActivity == null) {
            callback.onFailure("currentActivity == null", 1007);
            BdpLogger.e(this.a, "currentActivity == null");
            return;
        }
        if (!NetUtil.isNetworkAvailable(currentActivity)) {
            callback.onFailure("network is unavailable", 1006);
            BdpLogger.e(this.a, "network is unavailable");
            return;
        }
        if (((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openVideoView(currentActivity, str)) {
            callback.onSuccess();
            JSONObject jSONObject = new JSONObject();
            try {
                IAppInfo appInfo = getAppContext().getAppInfo();
                if (appInfo != null) {
                    jSONObject.put("entrance", "small_app");
                    jSONObject.put("mp_id", appInfo.getAppId());
                    jSONObject.put("mp_name", appInfo.getAppName());
                    if (!TextUtils.isEmpty(appInfo.getLaunchFrom())) {
                        jSONObject.put("launch_from", appInfo.getLaunchFrom());
                    }
                    jSONObject.put("_param_for_special", "micro_app");
                    jSONObject.put("mp_gid", appInfo.getTtId());
                    JSONObject jSONObjectLIZ = LIZ(appInfo);
                    if (jSONObjectLIZ != null) {
                        jSONObject.put("log_pb", jSONObjectLIZ);
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.hos.hos16", "rplvie", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e(this.a, e);
            }
            HostProcessBridge.logEvent("mp_short_video_play", jSONObject);
            return;
        }
        callback.hostNotSupport();
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.HostRelatedService
    public void dealUserRelation(JSONObject originParamJSON, String str, String str2, final InterfaceC488830IzW dealUserRelationListener) {
        Intrinsics.checkNotNullParameter(originParamJSON, "originParamJSON");
        Intrinsics.checkNotNullParameter(dealUserRelationListener, "dealUserRelationListener");
        if (!HostProcessBridge.enableHandleUserRelation()) {
            dealUserRelationListener.hostNotSupport();
            return;
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.equals(str2, "null")) {
            if (!TextUtils.equals(str, "follow") && !TextUtils.equals(str, "unfollow")) {
                dealUserRelationListener.onDealUserRelationFail("action");
                return;
            } else {
                HostProcessBridge.handleUserRelation(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(originParamJSON), getAppContext().getAppInfo().getTtId(), new IpcBaseCallback<String>() { // from class: com.bytedance.bdp.app.miniapp.se.business.host.HostRelatedServiceImpl.dealUserRelation.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str3, String str4) {
                        if (i != 100) {
                            if (i == 104) {
                                dealUserRelationListener.onInternalError("ipc fail");
                            }
                        } else {
                            if (str4 != null) {
                                if (str4.length() == 0) {
                                    str4 = "fail";
                                }
                                if (Intrinsics.areEqual(str4, "ok")) {
                                    dealUserRelationListener.onSuccess();
                                    return;
                                } else {
                                    dealUserRelationListener.onDealUserRelationFail("resultFail");
                                    return;
                                }
                            }
                            dealUserRelationListener.onInternalError("null callbackData");
                        }
                    }
                });
                return;
            }
        }
        dealUserRelationListener.onDealUserRelationFail("userId");
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.HostRelatedService
    public void openUserProfile(String openId, String clientKey, String str, ExtendOperateListener<HostRelatedService.OpenUserProfileError> openUserProfileListener) throws JSONException {
        Intrinsics.checkNotNullParameter(openId, "openId");
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(openUserProfileListener, "openUserProfileListener");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            BdpAppContext appContext = getAppContext();
            JsonBuilder jsonBuilder = new JsonBuilder();
            jsonBuilder.put("errCode", 2004);
            JSONObject jSONObjectBuild = jsonBuilder.build();
            JsonBuilder jsonBuilder2 = new JsonBuilder();
            jsonBuilder2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "activity is null");
            AppBrandMonitor.event(appContext, null, null, "mp_start_error", jSONObjectBuild, null, jsonBuilder2.build());
            openUserProfileListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createInternalError("activity is null"));
            return;
        }
        C477370Ih2 c477370Ih2 = new C477370Ih2(new C477390Ih4(CollectionsKt__CollectionsJVMKt.listOf(openId), clientKey));
        final BdpAppContext appContext2 = getAppContext();
        new AbsSecUidRequester(appContext2) { // from class: X.0Ih1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(appContext2);
                Intrinsics.checkNotNullParameter(appContext2, "appContext");
            }
        }.LIZ(c477370Ih2).map(new ALambdaS30S2300000_11(openId, (String) this, (HostRelatedServiceImpl) currentActivity, (Activity) str, (String) openUserProfileListener, (ExtendOperateListener<HostRelatedService.OpenUserProfileError>) 0)).start();
    }
}
