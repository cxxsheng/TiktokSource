package com.ss.android.ugc.aweme.app.service;

import X.C1216780hez;
import X.C1216810hf2;
import Y.AConsumerS113S0100000_26;
import Y.AFunctionS459S0100000_26;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.deeplink.ILinkManagerService;
import com.ss.android.ugc.aweme.deeplink.ILongLinkClickService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchHpNewUserVideoGuideCardDisableExp;
import com.ss.android.ugc.aweme.search.api.hubble.DefaultNewStyleServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.zlink.DefaultLinkManagerImpl;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS151S1100000_26;
import kotlin.jvm.internal.ALambdaS53S0100100_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes20.dex */
public final class HubbleLongLinkClickImpl implements ILongLinkClickService {
    public static boolean forceLoginCanceled;
    public static boolean forceLoginSuccessed;
    public static boolean isLoginSuccessReFresh;
    public static String jumpSchema;
    public boolean hasGetFetchResponse;
    public boolean hasTriggerLoginCancel;
    public final Lazy keva$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(27));
    public static final C1216780hez Companion = new Object() { // from class: X.0hez
    };
    public static final String COLDSTART_SCHEMA_REQUEST_START = "clodstart_schema_request_start";
    public static final String COLDSTART_SCHEMA_REQUEST_FINISH = "clodstart_schema_request_finish";

    public String getQuerySchemaParam() {
        return jumpSchema;
    }

    private final Keva getKeva() {
        return (Keva) this.keva$delegate.getValue();
    }

    public final boolean forceLoginAlreadyExecuted() {
        if (!forceLoginSuccessed && !forceLoginCanceled) {
            return false;
        }
        return true;
    }

    public final void doRouterSchema() {
        String str;
        if (!getKeva().getBoolean("IS_SCHEMA_JUMPED_KEY", false) && (str = jumpSchema) != null && !isInterceptMainPageLanding(str)) {
            SmartRouter.buildRoute(ActivityStack.getMainActivity(), str).open();
            getKeva().storeBoolean("IS_SCHEMA_JUMPED_KEY", true);
        }
    }

    public final void doFeedRefresh() {
        if (getKeva().getBoolean("IS_FEED_REFRESHED_KEY", false)) {
            return;
        }
        ILinkManagerService iLinkManagerServiceLIZ = DefaultLinkManagerImpl.LIZ();
        if (iLinkManagerServiceLIZ.getColdStartExtraParam() == null && iLinkManagerServiceLIZ.getNewBieGuideExtraParamByColdStart() == null) {
            if (!SearchHpNewUserVideoGuideCardDisableExp.LIZ() && this.hasGetFetchResponse && this.hasTriggerLoginCancel) {
                this.hasTriggerLoginCancel = false;
                if (getKeva().getBoolean("IS_NEW_HUBBLE_FIRST_INSTALL_CANCEL_LOGIN_REFRESH_KEY", false)) {
                    return;
                }
                DefaultNewStyleServiceImpl.LIZJ().LIZ();
                return;
            }
            return;
        }
        EventBusWrapper.postSticky(new Object() { // from class: X.0hf1
        });
        getKeva().storeBoolean("IS_FEED_REFRESHED_KEY", true);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILongLinkClickService
    public void start() {
        if (getKeva().getBoolean("UG_GD_LABEL_KEY", false)) {
            if (!SearchHpNewUserVideoGuideCardDisableExp.LIZ()) {
                EventBusWrapper.postSticky(new Object() { // from class: X.0hf0
                });
            }
        } else {
            getKeva().storeBoolean("UG_GD_LABEL_KEY", true);
            if (!SearchHpNewUserVideoGuideCardDisableExp.LIZ()) {
                EventBusWrapper.postSticky(new Object() { // from class: X.0hf0
                });
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            EventBusWrapper.register(this);
            DeviceidManager.INSTANCE.getValidDeviceIdAsync().observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS459S0100000_26(new ALambdaS53S0100100_26(this, jCurrentTimeMillis, 0), 0)).subscribe();
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onLoginInSplashEvent(C1216810hf2 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.hasTriggerLoginCancel = false;
        throw null;
    }

    private final boolean isInterceptMainPageLanding(String str) {
        boolean zIsMainSchema = isMainSchema(str);
        if (ActivityStack.getMainActivity() == null || !zIsMainSchema) {
            return false;
        }
        ALog.d("LongLinkClickImpl", "拦截zlink==============》");
        return true;
    }

    public final boolean isNeedLogin(String str) {
        try {
            return Intrinsics.areEqual(Uri.parse(str).getQueryParameter("need_login"), ProfileManager.VERSION);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.se.hub3", "isneelog", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void mobCodeStartRequestStart(String str) {
        String str2 = COLDSTART_SCHEMA_REQUEST_START;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("device_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.app.service.HubbleLongLinkClickImpl", "com.ss.android.ugc.aweme.app.service.HubbleLongLinkClickImpl", "mobCodeStartRequestStart", "(Ljava/lang/String;)V", "0");
    }

    private final boolean isMainSchema(String str) {
        if (str != null) {
            try {
                if (Intrinsics.areEqual(Uri.parse(str).getAuthority(), "land_tab")) {
                    return true;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.se.hub3", "ismaisc", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("LongLinkClickImpl", e);
                return false;
            }
        }
        return false;
    }

    public final void fetchClodStart(String str) {
        ((FallFeedApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(FallFeedApi.class)).fetchClodStart().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS113S0100000_26(new ALambdaS151S1100000_26(this, str, 1), 1), new AConsumerS113S0100000_26(new ALambdaS151S1100000_26(this, str, 2), 1));
    }

    public final void mobLandingMonitor(String str, long j) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("landing_stage", str);
        eventMapBuilderNewBuilder.appendParam("time", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("landing_monitor_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.app.service.HubbleLongLinkClickImpl", "com.ss.android.ugc.aweme.app.service.HubbleLongLinkClickImpl", "mobLandingMonitor", "(Ljava/lang/String;J)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILongLinkClickService
    public void addExtraClientParam(JsonObject jsonObject, HashMap<String, Object> map) {
        boolean z;
        if (DefaultLinkManagerImpl.LIZ().getColdStartExtraParam() == null) {
            return;
        }
        if (map != null && map.containsKey("fromFirstColdStart")) {
            z = true;
        } else {
            z = false;
        }
        Object obj = null;
        if (z) {
            if (jsonObject != null) {
                JsonObject asJsonObject = jsonObject.getAsJsonObject("search_dual_new_user_info_client");
                if (asJsonObject != null) {
                    asJsonObject.addProperty("is_outer_first_landing", ProfileManager.VERSION);
                    return;
                } else {
                    if (jsonObject == null) {
                        return;
                    }
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty("is_outer_first_landing", ProfileManager.VERSION);
                    jsonObject.add("search_dual_new_user_info_client", jsonObject2);
                    return;
                }
            }
            return;
        }
        if (map != null) {
            obj = map.get("req_from");
        }
        if (Intrinsics.areEqual(obj, "login") && forceLoginAlreadyExecuted() && !isLoginSuccessReFresh) {
            if (jsonObject != null) {
                JsonObject asJsonObject2 = jsonObject.getAsJsonObject("search_dual_new_user_info_client");
                if (asJsonObject2 != null) {
                    asJsonObject2.addProperty("is_outer_first_landing", ProfileManager.VERSION);
                } else if (jsonObject != null) {
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject3.addProperty("is_outer_first_landing", ProfileManager.VERSION);
                    jsonObject.add("search_dual_new_user_info_client", jsonObject3);
                }
            }
            isLoginSuccessReFresh = true;
            forceLoginSuccessed = false;
        }
    }

    public final void mobCodeStartRequestFinish(String str, ColdStartResponse coldStartResponse) {
        JsonObject jsonObjectLJJLIIIJLJLI;
        String strLJJLIIJ;
        String str2;
        JsonObject data;
        JsonObject data2;
        JsonObject data3;
        String str3 = COLDSTART_SCHEMA_REQUEST_FINISH;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("device_id", str);
        JsonObject data4 = null;
        if (coldStartResponse != null) {
            jsonObjectLJJLIIIJLJLI = coldStartResponse.LJJLIIIJLJLI();
        } else {
            jsonObjectLJJLIIIJLJLI = null;
        }
        eventMapBuilderNewBuilder.appendParam("client_extra", String.valueOf(jsonObjectLJJLIIIJLJLI));
        if (coldStartResponse != null) {
            strLJJLIIJ = coldStartResponse.LJJLIIJ();
        } else {
            strLJJLIIJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("schema", strLJJLIIJ);
        if (coldStartResponse != null && coldStartResponse.status_code == 0) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_success_request", str2);
        if (coldStartResponse != null) {
            data = coldStartResponse.getData();
        } else {
            data = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_hit_ab", getStrByJob("is_hit_ab", data, ""));
        if (coldStartResponse != null) {
            data2 = coldStartResponse.getData();
        } else {
            data2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_ad_user", getStrByJob("is_ad_user", data2, ""));
        if (coldStartResponse != null) {
            data3 = coldStartResponse.getData();
        } else {
            data3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_landing_time", getStrByJob("is_landing_time", data3, ""));
        if (coldStartResponse != null) {
            data4 = coldStartResponse.getData();
        }
        eventMapBuilderNewBuilder.appendParam("material_click_time", getStrByJob("material_click_time", data4, ""));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.app.service.HubbleLongLinkClickImpl", "com.ss.android.ugc.aweme.app.service.HubbleLongLinkClickImpl", "mobCodeStartRequestFinish", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/app/service/ColdStartResponse;)V", "0");
    }

    private final String getStrByJob(String str, JsonObject jsonObject, String str2) {
        JsonElement jsonElement;
        String asString;
        if (jsonObject != null && (jsonElement = jsonObject.get(str)) != null && (asString = jsonElement.getAsString()) != null) {
            return asString;
        }
        return str2;
    }
}
