package com.ss.android.ugc.aweme.requesttask.p0;

import X.C0IJF;
import X.C1294800jgp;
import X.C1318810kJY;
import X.C1629580sOn;
import X.C446150HUs;
import X.C453690Hjw;
import Y.AConsumerS114S0100000_27;
import Y.AFunctionS460S0100000_27;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.ConfigSyncRequestManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CombineSettingsKeyMD5Opt;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.RequestType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.setting.api.SettingApi;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Maybe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS500S0200000_27;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FetchUnifiedSettingRequest implements LegoRequest {
    public static final Keva c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("settings_big_key_keva", 1);
    public static final String d = "key_settings_fp";
    public static final String e = "key_settings_fp_all";
    public final String a;
    public final CompositeDisposable b;

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoRequest.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoRequest.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoRequest.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return ResourceType.REMOTE_IO;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoRequest.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ void run(Context context) {
        LegoRequest.CC.$default$run(this, context);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
    public final RequestType type() {
        return RequestType.P0;
    }

    public FetchUnifiedSettingRequest(String triggerScene) {
        Intrinsics.checkNotNullParameter(triggerScene, "triggerScene");
        this.a = triggerScene;
        this.b = new CompositeDisposable();
    }

    public static void LIZJ(String triggerScene, boolean z) {
        Intrinsics.checkNotNullParameter(triggerScene, "triggerScene");
        HashMap map = new HashMap();
        map.put("trigger_scene", triggerScene);
        if (z) {
            map.put("status", "success");
        } else {
            map.put("status", "failed");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("setting_request_trace", map, "com.ss.android.ugc.aweme.requesttask.p0.FetchUnifiedSettingRequest", "com.ss.android.ugc.aweme.requesttask.p0.FetchUnifiedSettingRequest", "traceFetchSettingResult", "(Ljava/lang/String;Z)V", "0");
    }

    public static JsonObject LIZ(JsonObject jsonObject, JsonArray unchangedList) {
        Intrinsics.checkNotNullParameter(unchangedList, "unchangedList");
        if (jsonObject == null) {
            return jsonObject;
        }
        int size = unchangedList.size();
        for (int i = 0; i < size; i++) {
            try {
                String asString = unchangedList.get(i).getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                Gson gson = new Gson();
                Object valueByKey = ConfigCenter.getInstance().getValueByKey(asString, false);
                if (valueByKey != null && !valueByKey.equals("") && !valueByKey.equals("null")) {
                    jsonObject.add(asString, gson.toJsonTree(valueByKey));
                } else {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("key", asString);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("abmockKeyNoExist", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.requesttask.p0.FetchUnifiedSettingRequest", "com.ss.android.ugc.aweme.requesttask.p0.FetchUnifiedSettingRequest", "combineBigKeyListSettingsConfig", "(Lcom/google/gson/JsonObject;Lcom/google/gson/JsonArray;)Lcom/google/gson/JsonObject;", "0");
                }
                jsonObject.add(asString, gson.toJsonTree(ConfigCenter.getInstance().getValueByKey(asString, false)));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.req2.p0.fet4", "com14bigkliset1con", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return jsonObject;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
    public final void request(Context context, boolean z) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJI = C0IJF.LJIIL().LJI(context, "last_setting_version", "");
        int iLIZJ = C453690Hjw.LIZJ(context, TokenCert.Companion.with("bpea-getSimOperator_params_ab_settings_v3"));
        String strLIZ = C446150HUs.LIZ();
        long lastSyncConfigFinishTime = ConfigSyncRequestManager.INSTANCE.getLastSyncConfigFinishTime();
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.requesttask.p0.FetchUnifiedSettingRequest$request$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        boolean zIsElderModeEnable = C1318810kJY.LIZIZ.isElderModeEnable();
        SettingApi settingApi = (SettingApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(SettingApi.class);
        if (!CombineSettingsKeyMD5Opt.LIZ()) {
            string = "";
        } else {
            string = c.getString(d, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        if (C1294800jgp.LIZ) {
            string = c.getString(e, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        Maybe<JsonElement> maybeObserveOn = settingApi.queryV3Setting(str, strLIZ, iLIZJ, strLJI, lastSyncConfigFinishTime, zIsElderModeEnable ? 1 : 0, string).subscribeOn(Schedulers.io()).observeOn(Schedulers.io());
        final FetchUnifiedSettingRequest$request$request$1 fetchUnifiedSettingRequest$request$request$1 = (FetchUnifiedSettingRequest$request$request$1) new Function1<JsonElement, Boolean>() { // from class: com.ss.android.ugc.aweme.requesttask.p0.FetchUnifiedSettingRequest$request$request$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(JsonElement jsonElement) {
                JsonElement it = jsonElement;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(it instanceof JsonObject);
            }
        };
        Predicate predicate = new Predicate(fetchUnifiedSettingRequest$request$request$1) { // from class: X.0jgo
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(fetchUnifiedSettingRequest$request$request$1, "function");
                this.a = fetchUnifiedSettingRequest$request$request$1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        };
        maybeObserveOn.getClass();
        ObjectHelper.requireNonNull(predicate, "predicate is null");
        this.b.add(new C1629580sOn(maybeObserveOn, predicate).map(new AFunctionS460S0100000_27(new Function1<JsonElement, JsonObject>() { // from class: com.ss.android.ugc.aweme.requesttask.p0.FetchUnifiedSettingRequest$request$request$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JsonObject invoke(JsonElement jsonElement) {
                JsonElement it = jsonElement;
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getAsJsonObject();
            }
        }, 2)).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS500S0200000_27(this, context, 25), 66), new AConsumerS114S0100000_27((Function1) new ALambdaS911S0100000_27(this, 73), 66)));
    }
}
