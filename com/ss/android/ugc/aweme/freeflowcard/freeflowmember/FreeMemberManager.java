package com.ss.android.ugc.aweme.freeflowcard.freeflowmember;

import X.C1G1N;
import X.C2329781G1l;
import X.C443990HMk;
import X.C444850HPs;
import X.C454620HlR;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.INetworkApi;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.net.CommonApi;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class FreeMemberManager implements CoroutineScope {
    public static final FreeMemberManager a;
    public static volatile boolean b;
    public static volatile String c;
    public static volatile String d;
    public static volatile String e;
    public static volatile long f;
    public static volatile boolean g;
    public static volatile boolean h;
    public static final Lazy i;
    public static volatile C2329781G1l j;
    public static final CommonApi k;
    public static INetworkApi l;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    public final boolean LJ() {
        boolean z;
        synchronized (this) {
            z = b;
        }
        return z;
    }

    public final Keva LIZLLL() {
        Object value = i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (j == null) {
            return jSONObject;
        }
        try {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            jSONObject.put("appid", 1128);
            String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
            if (strTryGetDeviceId == null) {
                strTryGetDeviceId = "";
            }
            jSONObject.put("device_id", strTryGetDeviceId);
            jSONObject.put("is_login", AccountProxyService.userService().isLogin());
            jSONObject.put("sdk_version", "2.9.0-rc.26");
            jSONObject.put("ac", C454620HlR.LIZLLL(applicationContext));
            jSONObject.put("carrier", C444850HPs.LIZLLL(applicationContext));
            jSONObject.put("city", "");
            jSONObject.put("province", "");
            jSONObject.put("ip", C443990HMk.LIZJ(applicationContext));
            return jSONObject;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fre1.fre13.fre14", "gcompj", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    static {
        FreeMemberManager freeMemberManager = new FreeMemberManager();
        a = freeMemberManager;
        c = "[]";
        d = "";
        e = "";
        f = -1L;
        i = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(333));
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        String str = String.format("https://%s/", Arrays.copyOf(new Object[]{Api.LIZ}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        k = (CommonApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(str).needCommonParams(false).build().create(CommonApi.class);
        b = freeMemberManager.LIZLLL().getBoolean("is_flow_card", false);
        String string = freeMemberManager.LIZLLL().getString("experiment_data", "[]");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c = string;
        String string2 = freeMemberManager.LIZLLL().getString("order_flow_button_tips", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        d = string2;
        String string3 = freeMemberManager.LIZLLL().getString("order_page_url_from_server", "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        e = string3;
        f = freeMemberManager.LIZLLL().getLong("last_update_time", -1L);
        if (freeMemberManager.LIZLLL().contains("is_flow_card")) {
            h = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load data with isFlowCard(");
        sb.append(b);
        sb.append(") lastUpdateTime(");
        sb.append(f);
        sb.append(')');
        CrashlyticsWrapper.log(4, "FreeMemberManager", StringBuilderCache.release(sb));
        EventBusWrapper.register(freeMemberManager);
    }

    public final void LIZ(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FreeMemberManager$freeFlowEventHelper$1(event, null), 2, null);
    }

    public static JsonObject LIZJ(JsonElement settings) {
        JsonObject asJsonObject;
        JsonObject asJsonObject2;
        JsonObject asJsonObject3;
        JsonObject asJsonObject4;
        JsonObject asJsonObject5;
        JsonObject asJsonObject6;
        JsonObject asJsonObject7;
        Intrinsics.checkNotNullParameter(settings, "settings");
        JsonObject asJsonObject8 = settings.getAsJsonObject();
        if (asJsonObject8 == null || (asJsonObject6 = asJsonObject8.getAsJsonObject("free_flow_sdk_settings")) == null || (asJsonObject7 = asJsonObject6.getAsJsonObject()) == null) {
            JsonObject asJsonObject9 = settings.getAsJsonObject();
            if (asJsonObject9 != null && (asJsonObject = asJsonObject9.getAsJsonObject("data")) != null && (asJsonObject2 = asJsonObject.getAsJsonObject()) != null && (asJsonObject3 = asJsonObject2.getAsJsonObject("settings")) != null && (asJsonObject4 = asJsonObject3.getAsJsonObject()) != null && (asJsonObject5 = asJsonObject4.getAsJsonObject("free_flow_sdk_settings")) != null) {
                return asJsonObject5.getAsJsonObject();
            }
            return null;
        }
        return asJsonObject7;
    }

    public final void LJFF(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        if (jSONObject == null) {
            return;
        }
        Keva kevaLIZLLL = LIZLLL();
        boolean z3 = true;
        if (jSONObject.optInt("is_enable", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        kevaLIZLLL.storeBoolean("is_enable", z);
        Keva kevaLIZLLL2 = LIZLLL();
        if (jSONObject.optInt("is_show_order_tips", 1) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        kevaLIZLLL2.storeBoolean("is_show_order_tips", z2);
        Keva kevaLIZLLL3 = LIZLLL();
        if (jSONObject.optInt("is_enable_upload_flow", 0) != 1) {
            z3 = false;
        }
        kevaLIZLLL3.storeBoolean("is_enable_upload_flow", z3);
        LIZLLL().storeInt("server_request_interval", jSONObject.optInt("server_request_interval", 900));
        LIZLLL().storeInt("remain_flow_thold", jSONObject.optInt("remain_flow_thold", 307200));
        LIZLLL().storeInt("local_query_interval", jSONObject.optInt("local_query_interval", 180));
        LIZLLL().storeInt("server_update_interval", jSONObject.optInt("server_update_interval", 120));
        LIZLLL().storeBoolean("enable_get_host_address_opt", jSONObject.optBoolean("enable_get_host_address_opt", false));
        LIZLLL().storeBoolean("enable_mobile_wifi_optimize", jSONObject.optBoolean("enable_mobile_wifi_optimize", false));
        LIZLLL().storeBoolean("enable_again_request_freemobile_service", jSONObject.optBoolean("enable_again_request_freemobile_service", false));
    }

    @Subscribe
    public final void onMobileDataRetriveSuccess(C1G1N event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMobileDataRetriveSuccess called, GetMobileDataInfoSuccessEvent = ");
        sb.append(event.LIZ);
        CrashlyticsWrapper.log(4, "FreeMemberManager", StringBuilderCache.release(sb));
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            if (event.LIZ.LIZ == 0) {
                if (!g && !NetworkUtils.isWifi(AppContextManager.INSTANCE.getApplicationContext())) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("try update (needUpdate ");
                sb2.append(z);
                sb2.append(") (fromRetry ");
                sb2.append(false);
                sb2.append(')');
                CrashlyticsWrapper.log(4, "FreeMemberManager", StringBuilderCache.release(sb2));
                if (j != null && z) {
                    BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FreeMemberManager$tryUpdate$1(null), 2, null);
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onMobileDataRetriveSuccess(");
            sb3.append(event.LIZ.LIZ);
            sb3.append(')');
            CrashlyticsWrapper.log(4, "FreeMemberManager", StringBuilderCache.release(sb3));
        }
    }
}
