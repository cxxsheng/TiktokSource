package com.minigame.merge.miniapp.business.preference;

import X.C0J6L;
import X.C0J6O;
import X.C0J9U;
import X.C482310Ip0;
import X.RunnableC482490IpI;
import android.app.Activity;
import android.content.Intent;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService;
import com.bytedance.bdp.appbase.service.protocol.preference.ResultCallback;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account.GetUserInfoHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.permission.PermissionSettingActivity;
import com.tt.miniapp.monitor.performance.PerfDataPacker;
import com.tt.miniapphost.AppBrandLogger;
import java.io.Serializable;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PreferenceServiceImpl extends PreferenceService {
    public static final C0J6O Companion = new Object() { // from class: X.0J6O
    };
    public C0J6L a;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final C0J6L getOpenSettingSession() {
        return this.a;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService
    public JSONObject getLifeServiceSetting() {
        return new JSONObject();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService
    public JSONObject getSubscriptionsSetting() {
        return new JSONObject();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService
    public JSONObject getAuthSetting() throws JSONException {
        String permissionScope;
        JSONObject jSONObject = new JSONObject();
        try {
            AuthorizeManager authorizeManager = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
            for (BdpPermission bdpPermission : authorizeManager.getUserDefinablePermissionList()) {
                if (getAppContext().getAppInfo().isInteractGame() && Intrinsics.areEqual(bdpPermission, MiniAppPermissions.USER_INFO) && GetUserInfoHelper.INSTANCE.isGetUserInfoNewLogic(getAppContext())) {
                    String permissionScope2 = bdpPermission.getPermissionScope();
                    if (permissionScope2 != null) {
                        jSONObject.put(permissionScope2, true);
                    }
                } else if (authorizeManager.hasRequestedBefore(bdpPermission) && (permissionScope = bdpPermission.getPermissionScope()) != null) {
                    jSONObject.put(permissionScope, authorizeManager.isGranted(bdpPermission));
                }
            }
            if (getAppContext().getAppInfo().isGame() && !getAppContext().getAppInfo().isCloudNormalGame()) {
                BdpPermission bdpPermission2 = MiniGamePermissions.SCREEN_RECORD;
                jSONObject.put(bdpPermission2.getPermissionScope(), authorizeManager.isGranted(bdpPermission2, true));
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.pre34.pre146", "gaut1set", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public final void setOpenSettingSession(C0J6L c0j6l) {
        this.a = c0j6l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferenceServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void reportRecordScreen(boolean z) {
        if (getAppContext().getAppInfo().isGame()) {
            BdpAppContext appContext = getAppContext();
            int i = C482310Ip0.LIZIZ;
            C0J9U.LJFF(new RunnableC482490IpI(appContext, z), ThreadPools.backGround(), true);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService
    public void openSetting(boolean z, ResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            callback.onFailed("Can't get activity.");
            return;
        }
        ((PerformanceService) getAppContext().getService(PerformanceService.class)).recordDialogShow(new PerfDataPacker.DialogShowEntity("openSettings"));
        ((ExitReasonService) getAppContext().getService(ExitReasonService.class)).setExitReason(ExitReason.API, "openSetting");
        new BdpActivityResultRequest(currentActivity).startForResult(PermissionSettingActivity.genIntent(getAppContext(), currentActivity), new BdpActivityResultRequest.Callback() { // from class: X.0J6K
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i, int i2, Intent intent) throws JSONException {
                Map map;
                if (i2 == 51 && this.LIZ.getOpenSettingSession() != null && intent != null) {
                    C0J6L openSettingSession = this.LIZ.getOpenSettingSession();
                    Intrinsics.checkNotNull(openSettingSession);
                    final JSONObject jSONObject = openSettingSession.LIZ;
                    C0J6L openSettingSession2 = this.LIZ.getOpenSettingSession();
                    Intrinsics.checkNotNull(openSettingSession2);
                    ResultCallback resultCallback = openSettingSession2.LIZIZ;
                    Serializable serializableExtra = intent.getSerializableExtra("extra_change_permission_map");
                    Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Int, kotlin.Boolean>");
                    Map map2 = (Map) serializableExtra;
                    Serializable serializableExtra2 = intent.getSerializableExtra("extra_server_permission_map");
                    if (serializableExtra2 instanceof Map) {
                        map = (Map) serializableExtra2;
                    } else {
                        map = null;
                    }
                    if (!(!map2.isEmpty()) && (map == null || map.isEmpty())) {
                        resultCallback.onFailed("Open setting return empty list.");
                    } else {
                        AuthorizeManager authorizeManager = ((AuthorizationService) this.LIZ.getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
                        for (Map.Entry entry : map2.entrySet()) {
                            int iIntValue = ((Number) entry.getKey()).intValue();
                            boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
                            authorizeManager.setGranted(iIntValue, zBooleanValue);
                            try {
                                BdpPermission permissionById = authorizeManager.getPermissionById(iIntValue);
                                if (permissionById != null) {
                                    jSONObject.put(permissionById.getPermissionScope(), zBooleanValue);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.pre34.PreferenceServiceImpl$openSetting$1", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                                AppBrandLogger.e("PreferenceServiceImpl", e);
                            }
                        }
                        if (map != null) {
                            map.forEach(new BiConsumer() { // from class: X.0Ihr
                                @Override // java.util.function.BiConsumer
                                public final void accept(Object obj, Object obj2) throws JSONException {
                                    jSONObject.put(String.valueOf(obj), obj2);
                                }
                            });
                        }
                        try {
                            resultCallback.onSucceed(jSONObject);
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.mi.me.m.bu.pre34.PreferenceServiceImpl$openSetting$1", "oacres", "org/json/JSONException", ProfileManager.VERSION);
                            AppBrandLogger.e("PreferenceServiceImpl", e2);
                            resultCallback.onFailed("Failed to get open setting result.");
                        }
                    }
                    this.LIZ.reportRecordScreen(jSONObject.optBoolean("scope.screenRecord", true));
                    this.LIZ.setOpenSettingSession(null);
                    return;
                }
                if (this.LIZ.getOpenSettingSession() == null) {
                    return;
                }
                C0J6L openSettingSession3 = this.LIZ.getOpenSettingSession();
                Intrinsics.checkNotNull(openSettingSession3);
                JSONObject jSONObject2 = openSettingSession3.LIZ;
                C0J6L openSettingSession4 = this.LIZ.getOpenSettingSession();
                Intrinsics.checkNotNull(openSettingSession4);
                ResultCallback resultCallback2 = openSettingSession4.LIZIZ;
                try {
                    resultCallback2.onSucceed(jSONObject2);
                } catch (JSONException e3) {
                    CatcherTrace.reportThrowable(e3, "c.mi.me.m.bu.pre34.PreferenceServiceImpl$openSetting$1", "oacres", "org/json/JSONException", ProfileManager.VERSION);
                    AppBrandLogger.e("PreferenceServiceImpl", e3);
                    resultCallback2.onFailed("Failed to get open setting result.");
                }
                this.LIZ.reportRecordScreen(jSONObject2.optBoolean("scope.screenRecord", true));
                this.LIZ.setOpenSettingSession(null);
            }
        });
        this.a = new C0J6L(getAuthSetting(), callback);
    }
}
