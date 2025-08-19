package com.ss.android.ugc.aweme.services;

import X.AnonymousClass0133;
import X.C01BH;
import X.C1295330jhg;
import X.C205200jv;
import X.InterfaceC1294900jgz;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.security.Sword.Sword;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.android.ugc.aweme.requestcombine.ColdLaunchRequestCombinerImpl;
import com.ss.android.ugc.aweme.requestcombine.api.UserPortraitApi;
import com.ss.android.ugc.aweme.requestcombine.model.PortraitCombineModel;
import com.ss.android.ugc.aweme.video.simkit.picker.portrait.IServerPortraitService;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: classes21.dex */
public class ServerPortraitCollections implements IServerPortraitService {
    public static volatile ServerPortraitCollections singletonServiceImplInstanceOfSPI;
    public volatile JsonObject localPortraitMaps;
    public volatile JsonObject portraitMaps;

    public static ServerPortraitCollections createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (ServerPortraitCollections.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new ServerPortraitCollections();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    /* loaded from: classes.dex */
    public class PortraitRequestTask implements LegoTask {
        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
        public final /* synthetic */ Worker.Result doWork() {
            return LegoTask.CC.$default$doWork(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Condition getCondition() {
            return LegoTask.CC.$default$getCondition(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ int getPriority() {
            return LegoTask.CC.$default$getPriority(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ResourceType getResourceType() {
            return LegoTask.CC.$default$getResourceType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ScheduleType getScheduleType() {
            return LegoTask.CC.$default$getScheduleType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ int getState() {
            return LegoTask.CC.$default$getState(this);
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

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ ProcessType process() {
            return ProcessType.MAIN;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ boolean serialExecute() {
            return LegoTask.CC.$default$serialExecute(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ int targetProcess() {
            return LegoComponent.CC.$default$targetProcess(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ TriggerType triggerType() {
            return TriggerType.TASK_BOOT_FINISH;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public WorkType type() {
            return WorkType.BOOT_FINISH;
        }

        private void request() {
            try {
                ServerPortraitCollections.this.parsePortraitData(UserPortraitApi.LIZ());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.ser46", "re", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public PortraitRequestTask() {
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public void run(Context context) {
            CrashlyticsWrapper.log("PortraitRequestTask");
            request();
        }

        public /* synthetic */ PortraitRequestTask(ServerPortraitCollections serverPortraitCollections, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.services.ServerPortraitCollections$1, reason: invalid class name */
    public class AnonymousClass1 implements InterfaceC1294900jgz {
        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onSettingCombileFetchSuccess$0() {
            ServerPortraitCollections.this.parseResponse();
            return null;
        }

        @Override // X.InterfaceC1294900jgz
        public void onSettingCombileFetchSuccess() {
            Task.callInBackground(new Callable() { // from class: X.0jhf
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.lambda$onSettingCombileFetchSuccess$0();
                }
            });
        }

        public AnonymousClass1() {
        }

        @Override // X.InterfaceC1294900jgz
        public void onSettingCombileFetchError(Throwable th) {
            ServerPortraitCollections.this.requestConfig();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$new$0() {
        initConfig();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.simkit.picker.portrait.IServerPortraitService
    public JsonObject readLastStartupPortraits() {
        initConfig();
        return this.localPortraitMaps;
    }

    @Override // com.ss.android.ugc.aweme.video.simkit.picker.portrait.IServerPortraitService
    public JsonObject getPortraitMap() {
        if (this.portraitMaps != null && this.portraitMaps.size() > 0) {
            return this.portraitMaps;
        }
        if (this.localPortraitMaps != null && this.localPortraitMaps.size() > 0) {
            return this.localPortraitMaps;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.simkit.picker.portrait.IServerPortraitService
    public int portraitsStatus() {
        if (this.portraitMaps != null && this.portraitMaps.size() > 0) {
            return 2;
        }
        if (this.localPortraitMaps != null && this.localPortraitMaps.size() > 0) {
            return 1;
        }
        return 0;
    }

    public void requestConfig() {
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        taskTransaction.addTask((LegoTask) new PortraitRequestTask(this, null));
        taskTransaction.commit();
    }

    public ServerPortraitCollections() {
        if (AnonymousClass0133.LIZ.booleanValue() || C205200jv.LIZ.booleanValue() || C01BH.LIZ()) {
            Task.callInBackground(new Callable() { // from class: X.0jhe
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.lambda$new$0();
                }
            });
            ColdLaunchRequestCombinerImpl.LIZJ().LIZIZ(new AnonymousClass1());
        }
    }

    private PortraitCacheData readFromSP() {
        String string = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "user_portraits_sp", 0).getString("user_portraits_sp", null);
        return PortraitCacheData.fromSP((JsonObject) GsonProtectorUtils.fromJson(new Gson(), string, new TypeToken<JsonObject>() { // from class: com.ss.android.ugc.aweme.services.ServerPortraitCollections.2
        }.getType()), string);
    }

    public void parseResponse() {
        if (ColdLaunchRequestCombinerImpl.LIZJ().LIZ()) {
            PortraitCombineModel portraitCombineModel = (PortraitCombineModel) ColdLaunchRequestCombinerImpl.LIZJ().getResponse("/aweme/v1/efficiency_portrait/");
            if (portraitCombineModel != null) {
                if (portraitCombineModel.getHttpCode() == 200 && portraitCombineModel.getPortraitData() != null) {
                    parsePortraitData(portraitCombineModel.getPortraitData());
                    return;
                } else if (portraitCombineModel.getHttpCode() == 509) {
                    return;
                }
            }
            requestConfig();
            return;
        }
        requestConfig();
    }

    private synchronized void initConfig() {
        try {
        } finally {
        }
        if (portraitsStatus() != 0) {
            return;
        }
        if (this.localPortraitMaps == null) {
            PortraitCacheData fromSP = readFromSP();
            this.localPortraitMaps = fromSP.decodeJsonData;
            if (this.localPortraitMaps != null && portraitsStatus() != 2) {
                TTVideoEngine.businessEvent(31222, fromSP.decodeJsonString);
            }
            portraitsStatus();
            MLConstants.LIZ();
        }
    }

    public static class PortraitCacheData {
        public JsonObject decodeJsonData;
        public String decodeJsonString;
        public JsonObject originJsonData;
        public String originJsonString;
        public String saveSPJsonString;

        private void tryDecodePortraitMap() {
            JsonElement jsonElement;
            JsonElement jsonElement2;
            JsonObject jsonObject = this.originJsonData;
            if (jsonObject != null && jsonObject.has("s-encode") && jsonObject.has("data")) {
                System.currentTimeMillis();
                jsonObject.size();
                int i = 0;
                try {
                    jsonElement = jsonObject.get("s-encode");
                    jsonElement2 = jsonObject.get("data");
                } catch (Throwable th) {
                    th = th;
                }
                if (jsonElement != null && TextUtils.equals(jsonElement.getAsString(), ProfileManager.VERSION) && jsonElement2 != null && jsonElement2.isJsonPrimitive()) {
                    String str = new String(Sword.clientUnpackedBase64(jsonElement2.getAsString()));
                    if (!TextUtils.isEmpty(str)) {
                        i = 3;
                        JsonObject jsonObject2 = (JsonObject) new Gson().fromJson(str, new TypeToken<JsonObject>() { // from class: com.ss.android.ugc.aweme.services.ServerPortraitCollections.PortraitCacheData.1
                        }.getType());
                        if (jsonObject2 != null) {
                            try {
                            } catch (Throwable th2) {
                                th = th2;
                                i = 4;
                                jsonObject2 = jsonObject;
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.ser20", "trdecporma", "java/lang/Throwable", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("tryDecodePortraitMap error runCode:");
                                sb.append(i);
                                EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb));
                                jsonObject = jsonObject2;
                                jsonObject.size();
                            }
                            if (jsonObject2.size() > 0) {
                                i = 5;
                                try {
                                    for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                                        String key = entry.getKey();
                                        if (!"s-encode".equals(key) && !"data".equals(key)) {
                                            jsonObject2.add(key, entry.getValue());
                                            i = 6;
                                        }
                                    }
                                    this.decodeJsonData = jsonObject2;
                                    this.decodeJsonString = str;
                                } catch (Throwable th3) {
                                    th = th3;
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.ser20", "trdecporma", "java/lang/Throwable", ProfileManager.VERSION);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("tryDecodePortraitMap error runCode:");
                                    sb2.append(i);
                                    EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb2));
                                    jsonObject = jsonObject2;
                                    jsonObject.size();
                                }
                                jsonObject = jsonObject2;
                            }
                        }
                    }
                }
                jsonObject.size();
            }
        }

        public static String getJsonString(JsonObject jsonObject) {
            try {
                return new Gson().toJson((JsonElement) jsonObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.ser20", "gjstr", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(th, "PortraitCacheData getJsonString error");
                return null;
            }
        }

        public static PortraitCacheData fromResponse(JsonObject jsonObject) {
            PortraitCacheData portraitCacheData = new PortraitCacheData();
            portraitCacheData.originJsonData = jsonObject;
            portraitCacheData.tryDecodePortraitMap();
            if (portraitCacheData.decodeJsonData == null) {
                portraitCacheData.decodeJsonData = jsonObject;
                String jsonString = getJsonString(jsonObject);
                portraitCacheData.decodeJsonString = jsonString;
                portraitCacheData.saveSPJsonString = jsonString;
                return portraitCacheData;
            }
            if ((C1295330jhg.LIZ.getOptCode() & 1) != 0) {
                portraitCacheData.saveSPJsonString = portraitCacheData.decodeJsonString;
                return portraitCacheData;
            }
            portraitCacheData.saveSPJsonString = getJsonString(jsonObject);
            return portraitCacheData;
        }

        public static PortraitCacheData fromSP(JsonObject jsonObject, String str) {
            PortraitCacheData portraitCacheData = new PortraitCacheData();
            portraitCacheData.originJsonData = jsonObject;
            portraitCacheData.originJsonString = str;
            portraitCacheData.tryDecodePortraitMap();
            if (portraitCacheData.decodeJsonData == null) {
                portraitCacheData.decodeJsonData = jsonObject;
                portraitCacheData.decodeJsonString = str;
            }
            return portraitCacheData;
        }
    }

    public static IServerPortraitService createIServerPortraitServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IServerPortraitService.class, z);
        if (serviceFromMap != null) {
            return (IServerPortraitService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    private void saveToSP(PortraitCacheData portraitCacheData) {
        KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "user_portraits_sp", 0).edit().putString("user_portraits_sp", portraitCacheData.saveSPJsonString).apply();
    }

    public synchronized void parsePortraitData(JsonObject jsonObject) {
        if (jsonObject == null) {
            return;
        }
        try {
            PortraitCacheData portraitCacheDataFromResponse = PortraitCacheData.fromResponse(jsonObject);
            this.portraitMaps = portraitCacheDataFromResponse.decodeJsonData;
            saveToSP(portraitCacheDataFromResponse);
            TTVideoEngine.businessEvent(31222, portraitCacheDataFromResponse.decodeJsonString);
            SmartServiceManager.LIZJ().onNotifyCommonEvent("solaria_portraits_updated", null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.ser10", "papord", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simkit.picker.portrait.IServerPortraitService
    public void onNearLinePortraitsPulled(JsonObject jsonObject) {
        JsonObject jsonObject2;
        boolean z;
        JsonObject portraitMap = getPortraitMap();
        int iPortraitsStatus = portraitsStatus();
        if (portraitMap != null && (jsonObject2 = PortraitCacheData.fromResponse(jsonObject).decodeJsonData) != null && jsonObject2.size() > 0) {
            JsonObject jsonObject3 = new JsonObject();
            for (Map.Entry<String, JsonElement> entry : jsonObject2.entrySet()) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                if (value != null && !value.equals(portraitMap.get(key))) {
                    jsonObject3.add(key, value);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNearLinePortraitsPulled update:");
            if (jsonObject3.size() > 0) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" updateCache:");
            sb.append(jsonObject3);
            StringBuilderCache.release(sb);
            if (jsonObject3.size() > 0) {
                for (Map.Entry<String, JsonElement> entry2 : portraitMap.entrySet()) {
                    String key2 = entry2.getKey();
                    JsonElement value2 = entry2.getValue();
                    if (!jsonObject3.has(key2)) {
                        jsonObject3.add(key2, value2);
                    }
                }
                if (iPortraitsStatus == 1) {
                    this.localPortraitMaps = jsonObject3;
                } else {
                    if (iPortraitsStatus != 2) {
                        return;
                    }
                    this.portraitMaps = jsonObject3;
                }
            }
        }
    }
}
