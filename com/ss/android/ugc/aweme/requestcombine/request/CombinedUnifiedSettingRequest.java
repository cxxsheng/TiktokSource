package com.ss.android.ugc.aweme.requestcombine.request;

import X.AbstractC1294860jgv;
import X.C02EH;
import X.C02EJ;
import X.C02EL;
import X.C02FC;
import X.C1263920it1;
import X.C1270740j41;
import X.C1294800jgp;
import X.C1294810jgq;
import X.C19362310iI;
import X.C19R6;
import X.C2319031FjG;
import X.C334301Bi;
import X.C385001Uv;
import X.C461700Hwr;
import X.C610102Jk;
import X.C681402eX;
import X.C683202ep;
import X.C937170aO0;
import X.RunnableC1239570iFk;
import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.util.DoubleReflector;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.ConfigSyncRequestManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.oscar.channel.CmdManager;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ABMockCacheOpt;
import com.ss.android.ugc.aweme.experiment.CombineSettingsKeyMD5Opt;
import com.ss.android.ugc.aweme.experiment.JsonMemOptAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.keva.MixConfigCenterRepoHolder;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.UnifiedSettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.request.CombinedUnifiedSettingRequest;
import com.ss.android.ugc.aweme.requesttask.p0.FetchUnifiedSettingRequest;
import com.ss.android.ugc.aweme.setting.AbTestManagerImpl;
import com.ss.android.ugc.aweme.setting.SettingManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public final class CombinedUnifiedSettingRequest extends AbstractC1294860jgv {
    public BaseCombineMode LIZ;
    public final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("settings_big_key_keva", 1);
    public final String LIZJ = "key_settings_fp";
    public final String LIZLLL = "key_settings_fp_all";
    public SettingCombineModel LJ;
    public C681402eX<JsonObject> LJFF;

    @Override // X.AbstractC1294860jgv
    public final String LIZIZ() {
        return "/service/settings/v3/";
    }

    @Override // X.AbstractC1294860jgv
    public final BaseCombineMode LIZLLL() {
        return this.LIZ;
    }

    @Override // X.AbstractC1294860jgv
    public final void LJ(Lego.RequestTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        EventBusWrapper.postSticky(new C1294810jgq(null));
        transaction.addRequest((LegoRequest) new FetchUnifiedSettingRequest("combine_backup"));
        ConfigSyncRequestManager.INSTANCE.markAppStart(System.currentTimeMillis() / 1000);
    }

    @Override // X.AbstractC1294860jgv
    public final Map<String, String> LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap map = new HashMap();
        if (CombineSettingsKeyMD5Opt.LIZ()) {
            map.put("settings_fp", this.LIZIZ.getString(this.LIZJ, ""));
        }
        if (C1294800jgp.LIZ) {
            map.put("settings_fp_all", this.LIZIZ.getString(this.LIZLLL, ""));
            map.put("group_num", String.valueOf(C1294800jgp.LIZIZ));
        }
        if (SettingsManager.getInstance().getBooleanValue("mate_fission_local_read_enable", false)) {
            map.put("mate_fission", String.valueOf(C19362310iI.LIZIZ.LJIIJJI()));
        }
        return map;
    }

    @Override // X.AbstractC1294860jgv
    public final SettingCombineModel LJI(SettingCombineModel settingModel) {
        UnifiedSettingCombineModel unifiedSettingCombineModel;
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        if (!C461700Hwr.LIZJ()) {
            return settingModel;
        }
        SettingCombineDataModel data = settingModel.getData();
        if (data != null) {
            unifiedSettingCombineModel = data.getUnifiedSettingCombineModel();
        } else {
            unifiedSettingCombineModel = null;
        }
        SettingCombineModel settingCombineModel = new SettingCombineModel(new SettingCombineDataModel(unifiedSettingCombineModel, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null));
        C681402eX<JsonObject> c681402eXLJIIIZ = LJIIIZ(settingCombineModel);
        this.LJFF = c681402eXLJIIIZ;
        if (c681402eXLJIIIZ != null) {
            this.LJ = settingCombineModel;
        }
        return settingCombineModel;
    }

    public final C681402eX<JsonObject> LJIIIZ(SettingCombineModel settingCombineModel) {
        SettingCombineDataModel data;
        UnifiedSettingCombineModel unifiedSettingCombineModel;
        JsonObject asJsonObject;
        JsonObject asJsonObject2;
        if (CombineSettingsKeyMD5Opt.LIZ() || !C461700Hwr.LIZJ() || !JsonMemOptAB.LIZJ()) {
            return null;
        }
        C681402eX<JsonObject> c681402eX = this.LJFF;
        if ((c681402eX == null || !Intrinsics.areEqual(this.LJ, settingCombineModel)) && (data = settingCombineModel.getData()) != null && (unifiedSettingCombineModel = data.getUnifiedSettingCombineModel()) != null && (asJsonObject = unifiedSettingCombineModel.getSetting().getAsJsonObject().getAsJsonObject("data")) != null && (asJsonObject2 = asJsonObject.getAsJsonObject("settings")) != null) {
            C681402eX<JsonObject> c681402eXLIZ = C683202ep.LIZ(asJsonObject2);
            asJsonObject.remove("settings");
            return c681402eXLIZ;
        }
        return c681402eX;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, X.02eX] */
    @Override // X.AbstractC1294860jgv
    public final boolean LJFF(SettingCombineModel settingCombineModel) {
        final UnifiedSettingCombineModel unifiedSettingCombineModel;
        long longValue;
        SettingCombineDataModel data;
        if (settingCombineModel != null && (data = settingCombineModel.getData()) != null) {
            unifiedSettingCombineModel = data.getUnifiedSettingCombineModel();
        } else {
            unifiedSettingCombineModel = null;
        }
        if (!ABMockCacheOpt.LIZ() || !C461700Hwr.LIZJ()) {
            this.LIZ = unifiedSettingCombineModel;
        }
        if (unifiedSettingCombineModel != null && unifiedSettingCombineModel.getHttpCode() == 200) {
            Schedulers.io().scheduleDirect(RunnableC1239570iFk.a);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = LJIIIZ(settingCombineModel);
            if (!CombineSettingsKeyMD5Opt.LIZ() && C461700Hwr.LIZJ() && JsonMemOptAB.LIZJ()) {
                this.LJFF = null;
                this.LJ = null;
            }
            Scheduler schedulerIo = Schedulers.io();
            Runnable runnable = new Runnable() { // from class: X.0jgn
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v21, types: [T, X.02eX] */
                /* JADX WARN: Type inference failed for: r0v58, types: [T, X.02eX] */
                @Override // java.lang.Runnable
                public final void run() {
                    JsonObject asJsonObject;
                    JsonObject asJsonObject2;
                    JsonArray asJsonArray;
                    JsonObject asJsonObject3;
                    String asString;
                    String strLJFF;
                    long jLongValue;
                    JsonObject jsonObject;
                    JsonPrimitive asJsonPrimitive;
                    String strLJFF2;
                    String strLJFF3;
                    JsonElement jsonElement;
                    JsonObject asJsonObject4 = unifiedSettingCombineModel.getSetting().getAsJsonObject();
                    if (asJsonObject4 != null) {
                        asJsonObject = asJsonObject4.getAsJsonObject("data");
                    } else {
                        asJsonObject = null;
                    }
                    C681402eX<JsonObject> c681402eX = objectRef.element;
                    if (c681402eX != null && (asJsonObject2 = c681402eX.LIZ()) != null) {
                        if (asJsonObject != null) {
                            asJsonArray = asJsonObject.getAsJsonArray("unchanged_key_list");
                            asJsonObject3 = asJsonObject.getAsJsonObject("key_vids_mp");
                        } else {
                            asJsonArray = null;
                            asJsonObject3 = null;
                        }
                    } else if (asJsonObject != null) {
                        asJsonObject2 = asJsonObject.getAsJsonObject("settings");
                        asJsonArray = asJsonObject.getAsJsonArray("unchanged_key_list");
                        asJsonObject3 = asJsonObject.getAsJsonObject("key_vids_mp");
                    } else {
                        asJsonObject2 = null;
                        asJsonArray = null;
                        asJsonObject3 = null;
                    }
                    if (asJsonObject4 == null || (jsonElement = asJsonObject4.get("message")) == null || (asString = jsonElement.getAsString()) == null) {
                        asString = "";
                    }
                    if (C1294800jgp.LIZ) {
                        if (asJsonObject != null) {
                            strLJFF2 = JsonObjectExtensionKt.LJFF(asJsonObject, "settings_fp");
                        } else {
                            strLJFF2 = null;
                        }
                        CombinedUnifiedSettingRequest combinedUnifiedSettingRequest = this;
                        combinedUnifiedSettingRequest.LJIIJ(strLJFF2, combinedUnifiedSettingRequest.LIZJ);
                        if (asJsonObject != null) {
                            strLJFF3 = JsonObjectExtensionKt.LJFF(asJsonObject, "settings_fp_all");
                        } else {
                            strLJFF3 = null;
                        }
                        CombinedUnifiedSettingRequest combinedUnifiedSettingRequest2 = this;
                        combinedUnifiedSettingRequest2.LJIIJ(strLJFF3, combinedUnifiedSettingRequest2.LIZLLL);
                        if (asJsonArray != null && asJsonArray.size() > 0) {
                            this.getClass();
                            CombinedUnifiedSettingRequest.LJII(asJsonObject2, asJsonArray);
                        }
                    } else if (CombineSettingsKeyMD5Opt.LIZ()) {
                        if (asJsonObject != null) {
                            strLJFF = JsonObjectExtensionKt.LJFF(asJsonObject, "settings_fp");
                        } else {
                            strLJFF = null;
                        }
                        CombinedUnifiedSettingRequest combinedUnifiedSettingRequest3 = this;
                        combinedUnifiedSettingRequest3.LJIIJ(strLJFF, combinedUnifiedSettingRequest3.LIZJ);
                        if (asJsonArray != null && asJsonArray.size() > 0) {
                            this.getClass();
                            CombinedUnifiedSettingRequest.LJII(asJsonObject2, asJsonArray);
                        }
                    }
                    if (Intrinsics.areEqual("demotion", asString)) {
                        EventBusWrapper.postSticky(new C1294810jgq(null));
                        return;
                    }
                    if (asJsonObject != null && (asJsonPrimitive = asJsonObject.getAsJsonPrimitive("settings_time")) != null) {
                        jLongValue = asJsonPrimitive.getAsLong();
                    } else {
                        jLongValue = 0;
                    }
                    try {
                        if (C2370751HkU.LIZIZ().LIZLLL()) {
                            JsonObject jsonObjectLIZJ = C2370751HkU.LIZIZ().LIZJ();
                            if (jsonObjectLIZJ == null) {
                                return;
                            }
                            asJsonObject2 = jsonObjectLIZJ.getAsJsonObject("data");
                            JsonElement jsonElement2 = jsonObjectLIZJ.get("settingsTime");
                            if (jsonElement2 != null) {
                                jLongValue = Long.valueOf(jsonElement2.getAsLong()).longValue();
                            }
                            Intrinsics.checkNotNullExpressionValue(String.format("replace CombinedUnifiedSettingRequest config settingsTime: %d", Arrays.copyOf(new Object[]{Long.valueOf(jLongValue)}, 1)), "format(...)");
                        } else {
                            if (!C2370801HkZ.LJIIIZ(AppContextManager.INSTANCE.getApplicationContext()).LJIILLIIL(asJsonObject2, jLongValue)) {
                                return;
                            }
                            if (asJsonObject2 != null) {
                                Ref.ObjectRef<C681402eX<JsonObject>> objectRef2 = objectRef;
                                if (objectRef2.element == null && C461700Hwr.LIZJ() && JsonMemOptAB.LIZJ()) {
                                    objectRef2.element = C683202ep.LIZ(asJsonObject2);
                                }
                                if (C461700Hwr.LIZJ() && JsonMemOptAB.LIZJ()) {
                                    C2370751HkU.LIZIZ().getClass();
                                    C2370801HkZ.LJIIIZ(C2370781HkX.LJIJI.LIZ).LJIILL(objectRef2.element, jLongValue);
                                } else if (C237300p6.LIZ) {
                                    C2370751HkU.LIZIZ().getClass();
                                    C2370801HkZ c2370801HkZLJIIIZ = C2370801HkZ.LJIIIZ(C2370781HkX.LJIJI.LIZ);
                                    c2370801HkZLJIIIZ.getClass();
                                    if (asJsonObject2.size() != 0) {
                                        synchronized (C2370801HkZ.class) {
                                            c2370801HkZLJIIIZ.LIZJ = C2370821Hkb.LIZ(asJsonObject2, jLongValue);
                                            c2370801HkZLJIIIZ.LIZLLL = asJsonObject2;
                                            c2370801HkZLJIIIZ.LJ = null;
                                        }
                                    }
                                } else {
                                    C2370751HkU.LIZIZ().getClass();
                                    C2370801HkZ.LJIIIZ(C2370781HkX.LJIJI.LIZ).LJIILJJIL(asJsonObject2, jLongValue);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.req3.req1.CombinedUnifiedSettingRequest$onSuccess$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(th);
                    }
                    if (!C2370801HkZ.LJIIIZ(AppContextManager.INSTANCE.getApplicationContext()).LJIILLIIL(asJsonObject2, jLongValue)) {
                        return;
                    }
                    if (SettingsManager.getInstance().getBooleanValue("rig_config_upload", true)) {
                        Npth.setAttachUserData(new AttachUserData() { // from class: X.0ilu
                            @Override // com.bytedance.crash.AttachUserData
                            public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                                HashMap map = new HashMap();
                                map.put("abtest/settings", C664202bl.LIZ().LIZ.getString("config", ""));
                                return map;
                            }
                        }, CrashType.ALL);
                    }
                    if (LocalTest.get().isOscarRun(AppContextManager.INSTANCE.getApplicationContext()) && asJsonObject2 != null) {
                        CmdManager.LJJI.getClass();
                        if (CmdManager.LJJIFFI()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("recordAbSettings:");
                            sb.append(asJsonObject2.size());
                            LLog.LIZJ("CmdManager", StringBuilderCache.release(sb), new Object[0]);
                            String json = GsonProtectorUtils.toJson(C857760Xe7.LIZ, (JsonElement) asJsonObject2);
                            Intrinsics.checkExpressionValueIsNotNull(json, "GsonUtils.getGson().toJson(jsonObject)");
                            CmdManager.LJIL = json;
                        } else if (CmdManager.LJIIZILJ && (jsonObject = CmdManager.LJJ) != null) {
                            asJsonObject2 = jsonObject;
                        }
                    }
                    Ref.ObjectRef<C681402eX<JsonObject>> objectRef3 = objectRef;
                    if (objectRef3.element == null) {
                        objectRef3.element = C683202ep.LIZ(asJsonObject2);
                    }
                    CombinedUnifiedSettingRequest combinedUnifiedSettingRequest4 = this;
                    C681402eX<JsonObject> c681402eX2 = objectRef.element;
                    combinedUnifiedSettingRequest4.getClass();
                    CombinedUnifiedSettingRequest.LJIIIIZZ(asJsonObject2, c681402eX2, asJsonObject3, jLongValue, false, true);
                    C664202bl.LIZ().getClass();
                }
            };
            if (C2319031FjG.LJ()) {
                longValue = 5000;
            } else {
                longValue = ABManager.getInstance().getLongValue(true, "combined_unified_setting_request_delay_time", 31744, 0L);
            }
            Intrinsics.checkNotNull(schedulerIo.scheduleDirect(runnable, longValue, TimeUnit.MILLISECONDS));
        } else {
            ConfigSyncRequestManager.INSTANCE.markAppStart(System.currentTimeMillis() / 1000);
        }
        if (unifiedSettingCombineModel != null && unifiedSettingCombineModel.getHttpCode() == 200) {
            return true;
        }
        return false;
    }

    public final void LJIIJ(String str, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringExtKt.isNotNullOrEmpty(str)) {
            this.LIZIZ.storeString(key, str);
        }
    }

    public static JsonObject LJII(JsonObject jsonObject, JsonArray unchangedList) {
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
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("abmockKeyNoExist", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.requestcombine.request.CombinedUnifiedSettingRequest", "com.ss.android.ugc.aweme.requestcombine.request.CombinedUnifiedSettingRequest", "combineBigKeyListSettingsConfig", "(Lcom/google/gson/JsonObject;Lcom/google/gson/JsonArray;)Lcom/google/gson/JsonObject;", "0");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.req3.req1.com97", "com14bigkliset1con", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jsonObject;
    }

    public static void LJIIIIZZ(final JsonObject jsonObject, C681402eX c681402eX, JsonObject jsonObject2, long j, boolean z, boolean z2) {
        Executor executor;
        if (jsonObject != null) {
            LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
            if (localTestApi != null) {
                localTestApi.filterForceDefaultKey(jsonObject);
            }
            C1263920it1.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            long jCurrentTimeMillis = System.currentTimeMillis();
            C02FC.LIZ(jsonObject);
            C610102Jk.LIZIZ().getClass();
            C02EJ.LIZ().LIZJ(jsonObject, jsonObject2);
            C02EL.LJFF().LIZ();
            MixConfigCenterRepoHolder.updateMultiVersion(jCurrentTimeMillis);
            if (MixConfigCenterRepoHolder.singleMultiMixKeva != null && MixConfigCenterRepoHolder.status.get() != 0) {
                MixConfigCenterRepoHolder.stopRecord();
                MixConfigCenterRepoHolder.singleMultiMixKeva.saveDefaultValues();
                MixConfigCenterRepoHolder.updateSingleVersion(jCurrentTimeMillis);
            }
            ConfigSyncRequestManager configSyncRequestManager = ConfigSyncRequestManager.INSTANCE;
            configSyncRequestManager.markAppStart(j);
            configSyncRequestManager.markSyncConfigFinish(j);
            int asInt = 0;
            if (z2) {
                Callable callable = new Callable() { // from class: X.0iDB
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        AbTestManagerImpl.createIAbTestManagerbyMonsterPlugin(false).onAbTestCompleteEvent(true);
                        return Unit.INSTANCE;
                    }
                };
                if (!C2319031FjG.LJ() && !ABManager.getInstance().getBooleanValue(true, "combined_unified_setting_bg_opt", 31744, false)) {
                    executor = Task.UI_THREAD_EXECUTOR;
                } else {
                    executor = Task.BACKGROUND_EXECUTOR;
                }
                Task.call(callable, executor).continueWith(new Continuation() { // from class: X.0L7D
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        return new ALambdaS843S0100000_12(task, (Task<Unit>) 293);
                    }
                });
            }
            Unit unit = null;
            if (c681402eX != null && C461700Hwr.LIZJ()) {
                SettingManager.inst().setResponse(c681402eX, false);
                if (!ABMockCacheOpt.LIZ()) {
                    if (C461700Hwr.LIZJ == null) {
                        C461700Hwr.LIZJ = DoubleReflector.getMethod(C02EH.class, "saveForPlugins", JsonObject.class);
                    }
                    if (C461700Hwr.LIZJ != null) {
                        C02EH.LIZIZ = null;
                    }
                }
            } else {
                SettingManager.inst().setResponse(jsonObject, false);
            }
            if (z2 && !z) {
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.add("data", jsonObject);
                C19R6.LIZ(jsonObject3);
            }
            HashMap map = new HashMap();
            map.put("trigger_scene", "combine");
            map.put("status", "success");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("setting_request_trace", map, "com.ss.android.ugc.aweme.requestcombine.request.CombinedUnifiedSettingRequest", "com.ss.android.ugc.aweme.requestcombine.request.CombinedUnifiedSettingRequest", "traceFetchSettingResult", "(Ljava/lang/String;Z)V", "0");
            String[] strArr = (String[]) SettingsManager.getInstance().getValueSafely("upload_key_list", String[].class, C1270740j41.LIZ);
            JsonObject jsonObject4 = new JsonObject();
            if (strArr != null) {
                try {
                    for (String str : strArr) {
                        jsonObject4.add(str, jsonObject.get(str));
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("value", jsonObject4.toString());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("abmockFetchResult", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.requestcombine.request.CombinedUnifiedSettingRequest", "com.ss.android.ugc.aweme.requestcombine.request.CombinedUnifiedSettingRequest", "uploadValueIfNeed", "(Lcom/google/gson/JsonObject;)V", "0");
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.req3.req1.com97", "upvaifnee", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
            Lazy lazy = C334301Bi.LIZ;
            boolean zLIZ = new C385001Uv("ab_repo_cold_boot", true).LIZ("refactor_applog_enable", "com/ss/android/ugc/aweme/experiment/RefactorAppLogEnableExperiment", "default", false);
            C334301Bi.LIZIZ = true;
            C334301Bi.LIZJ = zLIZ;
            if (zLIZ && !C334301Bi.LIZ()) {
                C937170aO0.LIZIZ().storeBoolean("migrate_old_appLog_data_enable", true);
            }
            ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.0TFm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!C238000pD.LIZ) {
                        return;
                    }
                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("publish_setting_preload_repo", 0);
                    JsonObject jsonObject5 = jsonObject;
                    for (PublishSettingName publishSettingName : PublishSettingName.values()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("awe_publish_");
                        sb.append(publishSettingName.getUniqueName());
                        sb.append("_config");
                        JsonElement jsonElement = jsonObject5.get(StringBuilderCache.release(sb));
                        if (jsonElement != null) {
                            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString(publishSettingName.getUniqueName(), GsonUtil.toJson(jsonElement));
                        }
                    }
                }
            });
            if (SettingsManager.getInstance().getBooleanValue("mate_fission_local_read_enable", false)) {
                C19362310iI c19362310iI = C19362310iI.LIZIZ;
                JsonElement jsonElement = jsonObject.get("mate_fission");
                if (jsonElement != null) {
                    asInt = jsonElement.getAsInt();
                }
                c19362310iI.LJIIIZ(asInt);
            }
        }
    }
}
