package com.minigame.merge.miniapp.business.host;

import X.C477550IhK;
import X.C485620IuL;
import X.C486640Ivz;
import X.C488880Izb;
import android.app.Activity;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserIdRequesterParams;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.customer.service.CustomerServiceManager;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService;
import com.minigame.merge.miniapp.util.UserIdRequester;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS109S1300000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class HostRelatedServiceImpl extends HostRelatedService {
    public final String a;
    public final String b;
    public boolean mTriggeredHostClientLogin;
    public HostRelatedService.OpenCustomerServiceCallback openCustomerServiceListener;
    public final String openUserProfileTAG;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final String getNavigateToVideoViewTAG() {
        return this.a;
    }

    public final String getOpenCustomerServiceTAG() {
        return this.b;
    }

    public final HostRelatedService.OpenCustomerServiceCallback getOpenCustomerServiceListener() {
        HostRelatedService.OpenCustomerServiceCallback openCustomerServiceCallback = this.openCustomerServiceListener;
        if (openCustomerServiceCallback != null) {
            return openCustomerServiceCallback;
        }
        Intrinsics.throwUninitializedPropertyAccessException("openCustomerServiceListener");
        return null;
    }

    public final void setOpenCustomerServiceListener(HostRelatedService.OpenCustomerServiceCallback openCustomerServiceCallback) {
        Intrinsics.checkNotNullParameter(openCustomerServiceCallback, "<set-?>");
        this.openCustomerServiceListener = openCustomerServiceCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostRelatedServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.openUserProfileTAG = "tmg_ApiOpenProfileCtrl";
        this.a = "tmg_ExtApiNavigateToVideoViewCtrl";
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.hos.hos16", "gappilog23", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.e(this.a, e);
            }
        }
        return null;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService
    public void openCustomerService(HostRelatedService.OpenCustomerServiceCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        setOpenCustomerServiceListener(callback);
        if (!((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).supportCustomerService()) {
            getOpenCustomerServiceListener().hostNotSupport();
            return;
        }
        boolean z = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().LJFF;
        C488880Izb c488880Izb = new C488880Izb(this);
        if (z) {
            ((CustomerServiceManager) getAppContext().getService(CustomerServiceManager.class)).openCustomerService(c488880Izb);
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("key_customer_service_login_flag", "");
        ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).requestLoginHostClient(c488880Izb, map, null);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService
    public void navigateToVideoView(String str, HostRelatedService.AwemeVideoViewCallback callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (TextUtils.isEmpty(str)) {
            callback.onFailure("gid is empty!", 1008);
            AppBrandLogger.e(this.a, "gid is empty!");
            return;
        }
        if (currentActivity == null) {
            callback.onFailure("currentActivity == null", 1007);
            AppBrandLogger.e(this.a, "currentActivity == null");
            return;
        }
        if (!NetUtil.isNetworkAvailable(currentActivity)) {
            callback.onFailure("network is unavailable", 1006);
            AppBrandLogger.e(this.a, "network is unavailable");
            return;
        }
        if (((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openVideoView(currentActivity, str)) {
            callback.onSuccess();
            JSONObject jSONObject = new JSONObject();
            try {
                IAppInfo appInfo = getAppContext().getAppInfo();
                if (appInfo != null) {
                    jSONObject.put("entrance", "small_game");
                    jSONObject.put("mp_id", appInfo.getAppId());
                    jSONObject.put("mp_name", appInfo.getAppName());
                    if (!TextUtils.isEmpty(appInfo.getLaunchFrom())) {
                        jSONObject.put("launch_from", appInfo.getLaunchFrom());
                    }
                    jSONObject.put("_param_for_special", "micro_game");
                    jSONObject.put("mp_gid", appInfo.getTtId());
                    JSONObject jSONObjectLIZ = LIZ(appInfo);
                    if (jSONObjectLIZ != null) {
                        jSONObject.put("log_pb", jSONObjectLIZ);
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.hos.hos16", "rplvie", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.e(this.a, e);
            }
            C485620IuL.LJII("mp_short_video_play", jSONObject);
            return;
        }
        callback.hostNotSupport();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService
    public void openUserProfile(String openId, ExtendOperateListener<HostRelatedService.OpenUserProfileError> openUserProfileListener, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(openId, "openId");
        Intrinsics.checkNotNullParameter(openUserProfileListener, "openUserProfileListener");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            BdpAppContext appContext = getAppContext();
            C477550IhK c477550IhK = new C477550IhK();
            ((ArrayMap) c477550IhK.LIZIZ).put("errCode", 2004);
            JSONObject jSONObjectLIZ = c477550IhK.LIZ();
            C477550IhK c477550IhK2 = new C477550IhK();
            ((ArrayMap) c477550IhK2.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "activity is null");
            C486640Ivz.LIZ(appContext, null, "mp_start_error", jSONObjectLIZ, null, c477550IhK2.LIZ());
            openUserProfileListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createInternalError("activity is null"));
            return;
        }
        ((UserIdRequester) getAppContext().getService(UserIdRequester.class)).requestUserId(new UserIdRequesterParams(openId)).map(new ALambdaS109S1300000_11(this, (HostRelatedServiceImpl) currentActivity, (Activity) str, (String) openUserProfileListener, (ExtendOperateListener<HostRelatedService.OpenUserProfileError>) 7)).start();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.minigame.merge.miniapp.business.host.HostRelatedServiceImpl$dealUserRelation$1] */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService
    public void dealUserRelation(JSONObject originParamJSON, String str, String str2, final HostRelatedService.DealUserRelationListener dealUserRelationListener) {
        Intrinsics.checkNotNullParameter(originParamJSON, "originParamJSON");
        Intrinsics.checkNotNullParameter(dealUserRelationListener, "dealUserRelationListener");
        if (!((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).enableHandleUserRelation()) {
            dealUserRelationListener.hostNotSupport();
            return;
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.equals(str2, "null")) {
            if (!TextUtils.equals(str, "follow") && !TextUtils.equals(str, "unfollow")) {
                dealUserRelationListener.onDealUserRelationFail("action");
                return;
            }
            final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(originParamJSON);
            final String ttId = getAppContext().getAppInfo().getTtId();
            final ?? r2 = new IpcBaseCallback<String>() { // from class: com.minigame.merge.miniapp.business.host.HostRelatedServiceImpl.dealUserRelation.1
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public void onResponse(int i, String str3, String str4) {
                    if (i == 100) {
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
                        return;
                    }
                    dealUserRelationListener.onInternalError("ipc fail");
                }
            };
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0Izc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C485620IuL.LIZLLL().handleUserRelation(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, ttId, r2);
                }
            });
            return;
        }
        dealUserRelationListener.onDealUserRelationFail("userId");
    }
}
