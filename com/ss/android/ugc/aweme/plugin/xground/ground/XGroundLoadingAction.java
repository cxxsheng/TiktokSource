package com.ss.android.ugc.aweme.plugin.xground.ground;

import X.InterfaceC789150Uqk;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.plugin.xground.ground.ui.CloudGameActivity;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService;
import com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class XGroundLoadingAction implements IRouteAction, IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "XGroundLoadingAction";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        Uri uri2;
        String path = null;
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
            host = uri2.getHost();
        } else {
            host = null;
        }
        if (TextUtils.equals("xground_player", host)) {
            if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                path = uri.getPath();
            }
            if (TextUtils.equals("/play", path)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameInfo parseParams(android.os.Bundle r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L1c
            java.lang.String r0 = "cloud_game_info"
            java.lang.String r2 = r7.getString(r0)
            java.lang.String r0 = "cloud_game_is_boe"
            java.lang.String r0 = r7.getString(r0)
            if (r0 == 0) goto L1d
            boolean r3 = java.lang.Boolean.parseBoolean(r0)
        L15:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r2)
            if (r0 == 0) goto L46
            goto L1f
        L1c:
            r2 = r5
        L1d:
            r3 = 0
            goto L15
        L1f:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L39
            r1.<init>(r2)     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = "id"
            java.lang.String r2 = r1.optString(r0)     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = "extra"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Exception -> L39
            com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameInfo r0 = new com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameInfo     // Catch: java.lang.Exception -> L39
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Exception -> L39
            r0.<init>(r2, r1, r3)     // Catch: java.lang.Exception -> L39
            return r0
        L39:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.plu.xg.gro4.xgr1"
            java.lang.String r0 = "pap"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        L46:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.plugin.xground.ground.XGroundLoadingAction.parseParams(android.os.Bundle):com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameInfo");
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) throws Exception {
        String url;
        Bundle extras = null;
        if (routeIntent != null) {
            url = routeIntent.getUrl();
            Intent extra = routeIntent.getExtra();
            if (extra != null) {
                extras = extra.getExtras();
            }
        } else {
            url = null;
        }
        open(context, url, extras);
        return true;
    }

    public final void onEvent(String event, Map<String, String> map, com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameInfo cloudGameInfo) {
        String id;
        String gameName;
        String awemeGroupId;
        String awemeAuthorUid;
        String enterFrom;
        Intrinsics.checkNotNullParameter(event, "event");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "cloud_games");
        String topicId = null;
        if (cloudGameInfo != null) {
            id = cloudGameInfo.getId();
        } else {
            id = null;
        }
        linkedHashMap.put("cl_g_id", id);
        if (cloudGameInfo != null) {
            gameName = cloudGameInfo.getGameName();
        } else {
            gameName = null;
        }
        linkedHashMap.put("cl_g_name", gameName);
        if (cloudGameInfo != null) {
            awemeGroupId = cloudGameInfo.getAwemeGroupId();
        } else {
            awemeGroupId = null;
        }
        linkedHashMap.put("group_id", awemeGroupId);
        if (cloudGameInfo != null) {
            awemeAuthorUid = cloudGameInfo.getAwemeAuthorUid();
        } else {
            awemeAuthorUid = null;
        }
        linkedHashMap.put("author_id", awemeAuthorUid);
        if (cloudGameInfo != null) {
            enterFrom = cloudGameInfo.getEnterFrom();
        } else {
            enterFrom = null;
        }
        linkedHashMap.put("enter_from", enterFrom);
        if (cloudGameInfo != null) {
            topicId = cloudGameInfo.getTopicId();
        }
        linkedHashMap.put("topic_id", topicId);
        linkedHashMap.put("enter_type", "user_init");
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, linkedHashMap, "com.ss.android.ugc.aweme.plugin.xground.ground.XGroundLoadingAction", "com.ss.android.ugc.aweme.plugin.xground.ground.XGroundLoadingAction", "onEvent", "(Ljava/lang/String;Ljava/util/Map;Lcom/ss/android/ugc/aweme/plugin/xground/player/api/CloudGameInfo;)V", "0");
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(final Context context, final String str, final Bundle bundle) throws Exception {
        String strValueOf = String.valueOf(bundle);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cl_g_start", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("all_params", strValueOf)), "com.ss.android.ugc.aweme.plugin.xground.ground.XGroundLoadingAction", "com.ss.android.ugc.aweme.plugin.xground.ground.XGroundLoadingAction", "open", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/Object;", "0");
        XGroundPlayerService.DefaultImpls.onSlardarEvent$default(XGroundPlayerService.Companion.get(), "xplay_loading_action_open", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, strValueOf)), null, null, 12, null);
        if (context != null) {
            if (TeenModeServiceImpl.LIZ().isTeenModeON()) {
                DmtToast.makeNeutralToast(ApplicationHolder.getApplication(), "该功能不能在未成年人模式使用").show();
                onEvent("cl_g_enter_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("fail_reason", "teen_mode")), parseParams(bundle));
                return null;
            }
            if (OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled("com.ss.android.ugc.aweme.plugin.xground.player")) {
                Intent intent = new Intent();
                intent.addFlags(268435456);
                intent.setClass(context, CloudGameActivity.class);
                if (bundle != null) {
                    intent.putExtras(bundle);
                }
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.xg.gro4.xgr1", "op", "java/lang/Exception", ProfileManager.VERSION);
                    onEvent("cl_g_enter_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("fail_reason", "start_activity_failed"), TuplesKt.to("error_msg", e.getMessage())), parseParams(bundle));
                    throw e;
                }
            }
            onEvent("cl_g_enter_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("fail_reason", "plugin_not_install")), parseParams(bundle));
            XGroundPlayerDependImpl.LJ().LIZ(false, new InterfaceC789150Uqk() { // from class: X.0jt9
                @Override // X.InterfaceC789150Uqk
                public final void onFailed(String str2, boolean z) {
                }

                @Override // X.InterfaceC789150Uqk
                public final void onFailed(String str2, boolean z, int i) {
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onFailedInMainThread(String str2, boolean z, int i) {
                    C789140Uqj.LIZ(this, str2, z, i);
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onSuccessInMainThread(String str2, boolean z) {
                    C789140Uqj.LIZIZ(this, str2, z);
                }

                @Override // X.InterfaceC789150Uqk
                public final void onSuccess(String str2, boolean z) throws Exception {
                    this.LIZ.open(context, str, bundle);
                }
            });
        }
        return null;
    }
}
