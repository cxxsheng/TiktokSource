package com.tt.miniapp.business.preference;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService;
import com.bytedance.bdp.appbase.service.protocol.preference.ResultCallback;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.cpapi.impl.handler.account.helper.GetUserInfoHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.monitor.performance.PerfDataPacker;
import com.tt.miniapp.permission.AuthorizeConfig;
import com.tt.miniapp.permission.PermissionSettingActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class PreferenceServiceImpl extends PreferenceService {
    public static final Companion Companion = new Companion();
    public final AuthorizeConfig authorizeConfig;
    public OpenSettingSession openSettingSession;
    public final Lazy permissionSp$delegate;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final void reportRecordScreen(boolean z) {
    }

    public static final class OpenSettingSession {
        public final ResultCallback callback;
        public final JSONObject settingData;

        private Object[] getObjects() {
            return new Object[]{this.settingData, this.callback};
        }

        public final OpenSettingSession copy(JSONObject settingData, ResultCallback callback) {
            Intrinsics.checkNotNullParameter(settingData, "settingData");
            Intrinsics.checkNotNullParameter(callback, "callback");
            return new OpenSettingSession(settingData, callback);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof OpenSettingSession) {
                return CheckNpe.checkEqual(((OpenSettingSession) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("PreferenceServiceImpl$OpenSettingSession:%s,%s", getObjects());
        }

        public final ResultCallback getCallback() {
            return this.callback;
        }

        public final JSONObject getSettingData() {
            return this.settingData;
        }

        public OpenSettingSession(JSONObject settingData, ResultCallback callback) {
            Intrinsics.checkNotNullParameter(settingData, "settingData");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.settingData = settingData;
            this.callback = callback;
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService
    public JSONObject getSubscriptionsSetting() {
        return new JSONObject();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService
    public SharedPreferences getPermissionSp() {
        return (SharedPreferences) this.permissionSp$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService
    public void preload() {
        getPermissionSp();
        this.authorizeConfig.getHostSetting();
        this.authorizeConfig.getSystemSetting();
        this.authorizeConfig.getBindAccountSetting();
        this.authorizeConfig.getMicroApkSetting();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService
    public JSONObject getLifeServiceSetting() throws JSONException {
        List<AuthorizeConfig.SubPermissionConfig> subPermission;
        Boolean boolValueOf;
        JSONObject jSONObject = new JSONObject();
        AuthorizeConfig.SubPagePermissionConfig subPagePermissionConfig = this.authorizeConfig.getSubPagePermissionConfig("lifeService");
        if (subPagePermissionConfig != null && (subPermission = subPagePermissionConfig.getSubPermission()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : subPermission) {
                AuthorizeConfig.SubPermissionConfig subPermissionConfig = (AuthorizeConfig.SubPermissionConfig) obj;
                SharedPreferences permissionSp = getPermissionSp();
                if (permissionSp != null && permissionSp.contains(subPermissionConfig.getScope())) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AuthorizeConfig.SubPermissionConfig subPermissionConfig2 = (AuthorizeConfig.SubPermissionConfig) it.next();
                String scope = subPermissionConfig2.getScope();
                SharedPreferences permissionSp2 = getPermissionSp();
                if (permissionSp2 != null) {
                    boolValueOf = Boolean.valueOf(permissionSp2.getBoolean(subPermissionConfig2.getScope(), false));
                } else {
                    boolValueOf = null;
                }
                jSONObject.putOpt(scope, boolValueOf);
            }
        }
        return jSONObject;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService
    public JSONObject getAuthSetting() throws JSONException {
        String permissionScope;
        boolean z;
        String permissionScope2;
        JSONObject jSONObject = new JSONObject();
        try {
            AuthorizeManager authorizeManager = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
            List<AuthorizeConfig.PermissionConfig> hostSetting = this.authorizeConfig.getHostSetting();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = hostSetting.iterator();
            while (it.hasNext()) {
                BdpPermission permissionByScope = authorizeManager.getPermissionByScope(((AuthorizeConfig.PermissionConfig) it.next()).getScope());
                if (permissionByScope != null) {
                    arrayList.add(permissionByScope);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                BdpPermission bdpPermission = (BdpPermission) it2.next();
                if (Intrinsics.areEqual(bdpPermission.getPermissionScope(), MiniAppPermissions.USER_INFO.getPermissionScope()) && GetUserInfoHelper.INSTANCE.isGetUserInfoNewLogic(getAppContext())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    jSONObject.putOpt(bdpPermission.getPermissionScope(), Boolean.TRUE);
                } else if (authorizeManager.hasRequestedBefore(bdpPermission) && (permissionScope2 = bdpPermission.getPermissionScope()) != null) {
                    jSONObject.put(permissionScope2, authorizeManager.isGranted(bdpPermission));
                }
            }
            List<AuthorizeConfig.PermissionConfig> systemSetting = this.authorizeConfig.getSystemSetting();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it3 = systemSetting.iterator();
            while (it3.hasNext()) {
                BdpPermission permissionByScope2 = authorizeManager.getPermissionByScope(((AuthorizeConfig.PermissionConfig) it3.next()).getScope());
                if (permissionByScope2 != null) {
                    arrayList2.add(permissionByScope2);
                }
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                BdpPermission bdpPermission2 = (BdpPermission) it4.next();
                if (authorizeManager.hasRequestedBefore(bdpPermission2) && (permissionScope = bdpPermission2.getPermissionScope()) != null) {
                    jSONObject.put(permissionScope, authorizeManager.isGranted(bdpPermission2));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.bu.pre34.pre146", "gaut1set", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("PreferenceServiceImpl", e.getMessage());
        }
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferenceServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.authorizeConfig = new AuthorizeConfig(context);
        this.permissionSp$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 515));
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
        Intent intentGenIntent = PermissionSettingActivity.Companion.genIntent(getAppContext(), currentActivity);
        intentGenIntent.putExtra("extra_with_subscription", z);
        new BdpActivityResultRequest(currentActivity).startForResult(intentGenIntent, new BdpActivityResultRequest.Callback() { // from class: com.tt.miniapp.business.preference.PreferenceServiceImpl.openSetting.1
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i, int i2, Intent intent) throws JSONException, InterruptedException {
                OpenSettingSession openSettingSession;
                String permissionScope;
                CountDownLatch dataUpdateCountDownLatch = PreferenceServiceImpl.this.getDataUpdateCountDownLatch();
                if (dataUpdateCountDownLatch != null) {
                    dataUpdateCountDownLatch.await();
                }
                if (i2 == 51 && (openSettingSession = PreferenceServiceImpl.this.openSettingSession) != null && intent != null) {
                    Intrinsics.checkNotNull(openSettingSession);
                    JSONObject settingData = openSettingSession.getSettingData();
                    OpenSettingSession openSettingSession2 = PreferenceServiceImpl.this.openSettingSession;
                    Intrinsics.checkNotNull(openSettingSession2);
                    ResultCallback callback2 = openSettingSession2.getCallback();
                    Serializable serializableExtra = intent.getSerializableExtra("extra_change_permission_map");
                    Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Int, kotlin.Boolean>");
                    Map map = (Map) serializableExtra;
                    if (!map.isEmpty()) {
                        AuthorizeManager authorizeManager = ((AuthorizationService) PreferenceServiceImpl.this.getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
                        for (Map.Entry entry : map.entrySet()) {
                            int iIntValue = ((Number) entry.getKey()).intValue();
                            boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
                            authorizeManager.setGranted(iIntValue, zBooleanValue);
                            try {
                                BdpPermission permissionById = authorizeManager.getPermissionById(iIntValue);
                                if (permissionById != null && (permissionScope = permissionById.getPermissionScope()) != null) {
                                    settingData.put(permissionScope, zBooleanValue);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.tt.m.bu.pre34.PreferenceServiceImpl$openSetting$1", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("PreferenceServiceImpl", e);
                            }
                        }
                        try {
                            callback2.onSucceed(settingData);
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.tt.m.bu.pre34.PreferenceServiceImpl$openSetting$1", "oacres", "org/json/JSONException", ProfileManager.VERSION);
                            BdpLogger.e("PreferenceServiceImpl", e2);
                            callback2.onFailed("Failed to get open setting result.");
                        }
                    } else {
                        callback2.onFailed("Open setting return empty list.");
                    }
                    PreferenceServiceImpl.this.reportRecordScreen(settingData.optBoolean("scope.screenRecord", true));
                    PreferenceServiceImpl.this.openSettingSession = null;
                    return;
                }
                OpenSettingSession openSettingSession3 = PreferenceServiceImpl.this.openSettingSession;
                if (openSettingSession3 != null) {
                    Intrinsics.checkNotNull(openSettingSession3);
                    JSONObject settingData2 = openSettingSession3.getSettingData();
                    OpenSettingSession openSettingSession4 = PreferenceServiceImpl.this.openSettingSession;
                    Intrinsics.checkNotNull(openSettingSession4);
                    ResultCallback callback3 = openSettingSession4.getCallback();
                    try {
                        callback3.onSucceed(settingData2);
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.tt.m.bu.pre34.PreferenceServiceImpl$openSetting$1", "oacres", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("PreferenceServiceImpl", e3);
                        callback3.onFailed("Failed to get open setting result.");
                    }
                    PreferenceServiceImpl.this.reportRecordScreen(settingData2.optBoolean("scope.screenRecord", true));
                    PreferenceServiceImpl.this.openSettingSession = null;
                }
            }
        });
        this.openSettingSession = new OpenSettingSession(getAuthSetting(), callback);
    }
}
