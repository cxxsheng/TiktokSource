package com.minigame.merge.miniapphost.ubasicbase.ucbase.service.settings;

import X.C0J6M;
import X.C0J6P;
import X.C0J9U;
import X.C482310Ip0;
import X.InterfaceC484190Is2;
import X.RunnableC482490IpI;
import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.service.protocol.preference.PreferenceService;
import com.bytedance.minigame.merge.appbase.service.protocol.preference.ResultCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.permission.PermissionSettingActivity;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.activity.ActivityResultService;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UcPreferenceServiceImpl extends PreferenceService {
    public static final C0J6P Companion = new Object() { // from class: X.0J6P
    };
    public C0J6M a;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.preference.PreferenceService
    public JSONObject getSetting() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            AuthorizeManager authorizeManager = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
            for (BdpPermission bdpPermission : authorizeManager.getUserDefinablePermissionList()) {
                if (authorizeManager.hasRequestedBefore(bdpPermission)) {
                    jSONObject.put(bdpPermission.getPermissionScope(), authorizeManager.isGranted(bdpPermission));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.se.set1.ucp", "gset", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UcPreferenceServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.preference.PreferenceService
    public void openSetting(ResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            callback.onFailed("Can't get activity.");
            return;
        }
        Intent intentGenIntent = PermissionSettingActivity.genIntent(getAppContext(), currentActivity);
        Intrinsics.checkNotNullExpressionValue(intentGenIntent, "genIntent(appContext, activity)");
        intentGenIntent.addFlags(67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(currentActivity, intentGenIntent, 6);
        ((ActivityResultService) getAppContext().getService(ActivityResultService.class)).registerActivityResultHandler(new InterfaceC484190Is2() { // from class: X.0J6N
            @Override // X.InterfaceC484190Is2
            public final boolean LIZ(int i, int i2, Intent intent) throws JSONException {
                this.LIZ.onHandleActivityResult(i, i2, intent);
                return true;
            }
        });
        this.a = new C0J6M(getSetting(), callback);
    }

    public final boolean onHandleActivityResult(int i, int i2, Intent intent) throws JSONException {
        C0J6M c0j6m;
        BdpLogger.d("UcPreferenceServiceImpl", "handleActivityResult ", Integer.valueOf(i), " ", Integer.valueOf(i2));
        if (i == 6 && i2 == 51 && (c0j6m = this.a) != null && intent != null) {
            Intrinsics.checkNotNull(c0j6m);
            JSONObject jSONObject = c0j6m.LIZ;
            C0J6M c0j6m2 = this.a;
            Intrinsics.checkNotNull(c0j6m2);
            ResultCallback resultCallback = c0j6m2.LIZIZ;
            Serializable serializableExtra = intent.getSerializableExtra("extra_change_permission_map");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Int, kotlin.Boolean>");
            Map map = (Map) serializableExtra;
            AuthorizeManager authorizeManager = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
                    authorizeManager.setGranted(iIntValue, zBooleanValue);
                    try {
                        BdpPermission permissionById = authorizeManager.getPermissionById(iIntValue);
                        if (permissionById != null) {
                            jSONObject.put(permissionById.getPermissionScope(), zBooleanValue);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.se.set1.ucp", "ohacres", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("PreferenceServiceImpl", e);
                    }
                    authorizeManager.syncAuthorizeToServer(iIntValue, zBooleanValue);
                }
                try {
                    resultCallback.onSucceed(jSONObject);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.mi.me.min1.ubasicbase.uc.se.set1.ucp", "ohacres", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("PreferenceServiceImpl", e2);
                    resultCallback.onFailed("Failed to get open setting result.");
                }
            } else {
                resultCallback.onFailed("Open setting return empty list.");
            }
            boolean zOptBoolean = jSONObject.optBoolean("scope.screenRecord", true);
            BdpAppContext appContext = getAppContext();
            int i3 = C482310Ip0.LIZIZ;
            C0J9U.LJFF(new RunnableC482490IpI(appContext, zOptBoolean), ThreadPools.backGround(), true);
            this.a = null;
            return true;
        }
        C0J6M c0j6m3 = this.a;
        if (c0j6m3 != null) {
            Intrinsics.checkNotNull(c0j6m3);
            JSONObject jSONObject2 = c0j6m3.LIZ;
            C0J6M c0j6m4 = this.a;
            Intrinsics.checkNotNull(c0j6m4);
            ResultCallback resultCallback2 = c0j6m4.LIZIZ;
            try {
                resultCallback2.onSucceed(jSONObject2);
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.mi.me.min1.ubasicbase.uc.se.set1.ucp", "ohacres", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("PreferenceServiceImpl", e3);
                resultCallback2.onFailed("Failed to get open setting result.");
            }
            if (i == 6) {
                boolean zOptBoolean2 = jSONObject2.optBoolean("scope.screenRecord", true);
                BdpAppContext appContext2 = getAppContext();
                int i4 = C482310Ip0.LIZIZ;
                C0J9U.LJFF(new RunnableC482490IpI(appContext2, zOptBoolean2), ThreadPools.backGround(), true);
            }
            this.a = null;
            return false;
        }
        return false;
    }
}
