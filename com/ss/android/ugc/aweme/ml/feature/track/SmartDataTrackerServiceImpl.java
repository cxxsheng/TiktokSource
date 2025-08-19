package com.ss.android.ugc.aweme.ml.feature.track;

import X.C13C9;
import X.C19940212tJ;
import X.C19953412vR;
import X.C19958612wH;
import X.C19961712wm;
import X.C19973112yc;
import X.C199849131g;
import X.C199852131j;
import X.C199861131s;
import X.C199862131t;
import X.C199875132g;
import X.C20011013Bh;
import X.InterfaceC19961212wh;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.ab.SmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.IMLDataCenterService;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.ml.api.SmartTriggerService;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.ml.infra.TriggerConfig;
import com.ss.android.ugc.aweme.ml.infra.TriggerEvent;
import com.ss.android.ugc.aweme.ml.infra.trigger.TriggerHandlerType;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SmartDataTrackerServiceImpl extends SmartDataTrackerService {
    public static volatile SmartDataTrackerServiceImpl LIZJ;
    public final Map<String, C199849131g> LIZ = new ConcurrentHashMap();
    public boolean LIZIZ;

    public static SmartDataTrackerServiceImpl LIZ() {
        if (LIZJ == null) {
            synchronized (SmartDataTrackerServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new SmartDataTrackerServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService, com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService
    public final void checkAndInit() {
        long jCurrentTimeMillis;
        List<OneSmartDataTrackConfig> configList;
        JsonObject configListV2;
        List<OneSmartDataTrackConfig> configList2;
        Object objFromJson;
        JsonObject jsonObject;
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        if (C20011013Bh.LIZ) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        Integer numValueOf = null;
        if (!C199861131s.LIZ) {
            SmartDataTrackConfig smartDataTrackConfig = (SmartDataTrackConfig) ABManager.getInstance().getValueSafely(true, "smart_data_track_config_v2", 31744, SmartDataTrackConfig.class, null);
            C199861131s.LIZIZ = smartDataTrackConfig;
            if (smartDataTrackConfig != null && (configListV2 = smartDataTrackConfig.getConfigListV2()) != null) {
                try {
                    ArrayList arrayList = new ArrayList();
                    Iterator<Map.Entry<String, JsonElement>> it = configListV2.entrySet().iterator();
                    while (it.hasNext()) {
                        JsonElement value = it.next().getValue();
                        if ((value instanceof JsonObject) && (jsonObject = (JsonObject) value) != null) {
                            Gson gson = C19953412vR.LIZ;
                            synchronized (gson) {
                                objFromJson = gson.fromJson((JsonElement) jsonObject, (Class<Object>) OneSmartDataTrackConfig.class);
                            }
                        } else {
                            objFromJson = null;
                        }
                        OneSmartDataTrackConfig oneSmartDataTrackConfig = (OneSmartDataTrackConfig) objFromJson;
                        if (oneSmartDataTrackConfig != null) {
                            arrayList.add(oneSmartDataTrackConfig);
                        }
                    }
                    SmartDataTrackConfig smartDataTrackConfig2 = C199861131s.LIZIZ;
                    if (smartDataTrackConfig2 != null && (configList2 = smartDataTrackConfig2.getConfigList()) != null) {
                        arrayList.addAll(configList2);
                    }
                    SmartDataTrackConfig smartDataTrackConfig3 = C199861131s.LIZIZ;
                    if (smartDataTrackConfig3 != null) {
                        smartDataTrackConfig3.setConfigList(arrayList);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fea.ab.sma66", "obtcon", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            C199861131s.LIZ = true;
        }
        SmartDataTrackConfig smartDataTrackConfig4 = C199861131s.LIZIZ;
        if (smartDataTrackConfig4 != null) {
            configList = smartDataTrackConfig4.getConfigList();
            if (configList != null) {
                Iterator<OneSmartDataTrackConfig> it2 = configList.iterator();
                while (it2.hasNext()) {
                    configOneNewTrack(it2.next());
                }
            }
        } else {
            configList = null;
        }
        if (C20011013Bh.LIZ) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkAndInit cost:");
            sb.append(jCurrentTimeMillis2);
            sb.append(" configList.size:");
            if (configList != null) {
                numValueOf = Integer.valueOf(configList.size());
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
        }
    }

    @Override // com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService, com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService
    public final boolean enable(String str) {
        if (str != null && ((ConcurrentHashMap) this.LIZ).containsKey(str)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService, com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService
    public final void configOneNewTrack(OneSmartDataTrackConfig oneSmartDataTrackConfig) {
        String scene;
        Integer numValueOf;
        ArrayList<TrackerMonitorData> list;
        ArrayList<TrackerMonitorData> list2;
        SmartServiceConfig smartServiceConfig;
        SmartSceneConfig smartSceneConfigLJIIJJI;
        InputFeaturesConfig features;
        if (oneSmartDataTrackConfig == null || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || (scene = oneSmartDataTrackConfig.getScene()) == null || ((ConcurrentHashMap) this.LIZ).containsKey(scene)) {
            return;
        }
        final C199849131g c199849131g = new C199849131g(scene, oneSmartDataTrackConfig);
        ((ConcurrentHashMap) this.LIZ).put(scene, c199849131g);
        if (oneSmartDataTrackConfig.getZipZero() && (smartServiceConfig = c199849131g.LJI) != null && (smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(smartServiceConfig)) != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null) {
            features.setIgnoreZeroOrEmpty(true);
        }
        MLDataCenterService.Companion.getClass();
        IMLDataCenterService iMLDataCenterService = C19940212tJ.LIZ;
        iMLDataCenterService.addSceneModelConfig(c199849131g.LJI);
        iMLDataCenterService.addSceneModelConfig(c199849131g.LJII);
        oneSmartDataTrackConfig.setRealTriggerConfig(C19958612wH.LIZ(oneSmartDataTrackConfig.getRealTriggerType(), oneSmartDataTrackConfig.getRealTriggerConfig()));
        oneSmartDataTrackConfig.setRunTriggerConfig(C19958612wH.LIZ(oneSmartDataTrackConfig.getRunTriggerType(), oneSmartDataTrackConfig.getRunTriggerConfig()));
        if (oneSmartDataTrackConfig.getNeedSave()) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Keva kevaLIZ = C199862131t.LIZ();
                if (kevaLIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ml_data_track_data_");
                    sb.append(c199849131g.LIZ);
                    String string = kevaLIZ.getString(StringBuilderCache.release(sb), null);
                    if (string != null) {
                        SaveContent saveContent = (SaveContent) C13C9.LIZ(string, SaveContent.class);
                        if (saveContent != null && (list2 = saveContent.getList()) != null) {
                            Iterator<TrackerMonitorData> it = list2.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                TrackerMonitorData next = it.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                TrackerMonitorData trackerMonitorData = next;
                                trackerMonitorData.setFromSaveCache(true);
                                c199849131g.LJ.addFirst(trackerMonitorData);
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("loadSaveContent ");
                        sb2.append(c199849131g.LIZ);
                        sb2.append(" cost:");
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        sb2.append(" contentSize:");
                        sb2.append(string.length());
                        sb2.append(" listSize:");
                        if (saveContent == null || (list = saveContent.getList()) == null) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(list.size());
                        }
                        sb2.append(numValueOf);
                        StringBuilderCache.release(sb2);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.tr.sma58", "losacon2", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (!oneSmartDataTrackConfig.getNeedWait() && c199849131g.LJ.size() > 0) {
                SmartInputData smartInputData = new SmartInputData(0, 1, null);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(scene);
                sb3.append("#config_track");
                smartInputData.LIZ = StringBuilderCache.release(sb3);
                TriggerEvent.Companion.getClass();
                onSceneRealCheckAndReport(scene, smartInputData, TriggerEvent.TRIGGER_SAVE_NOWAIT_REPORT);
            }
        }
        final TriggerConfig realTriggerConfig = oneSmartDataTrackConfig.getRealTriggerConfig();
        if (realTriggerConfig != null) {
            final TriggerHandlerType triggerHandlerType = TriggerHandlerType.REAL;
            InterfaceC19961212wh interfaceC19961212wh = new InterfaceC19961212wh(c199849131g, realTriggerConfig, triggerHandlerType) { // from class: X.12yb
                public final TriggerHandlerType LIZ;
                public final String LIZIZ;

                {
                    Intrinsics.checkNotNullParameter(c199849131g, "compose");
                    Intrinsics.checkNotNullParameter(realTriggerConfig, "triggerConfig");
                    Intrinsics.checkNotNullParameter(triggerHandlerType, "type");
                    this.LIZ = triggerHandlerType;
                    String str = c199849131g.LIZ;
                    this.LIZIZ = str;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("ml#");
                    sb4.append(str);
                    StringBuilderCache.release(sb4);
                }

                @Override // X.InterfaceC19961212wh
                public final void LIZ(final TriggerConfig trigger, final TriggerEvent event, final C19948512ue c19948512ue) {
                    Intrinsics.checkNotNullParameter(trigger, "trigger");
                    Intrinsics.checkNotNullParameter(event, "event");
                    final SmartInputData smartInputData2 = new SmartInputData(0, 1, null);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(event.getEvent());
                    sb4.append('#');
                    sb4.append(this.LIZ);
                    sb4.append('#');
                    sb4.append(event.getRunTimes());
                    smartInputData2.LIZ = StringBuilderCache.release(sb4);
                    C19946012uF.LIZ(new Runnable() { // from class: X.12we
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C19960612wb.LIZ(trigger, event, c19948512ue, smartInputData2);
                        }
                    });
                    TriggerHandlerType triggerHandlerType2 = this.LIZ;
                    if (triggerHandlerType2 == TriggerHandlerType.RUN) {
                        SmartDataTrackerService.Companion.getClass();
                        C131S.LIZ.onScenePredictCheckOrRun(this.LIZIZ, smartInputData2, event);
                    } else {
                        if (triggerHandlerType2 != TriggerHandlerType.REAL) {
                            return;
                        }
                        SmartDataTrackerService.Companion.getClass();
                        C131S.LIZ.onSceneRealCheckAndReport(this.LIZIZ, smartInputData2, event);
                    }
                }
            };
            SmartTriggerService.Companion.getClass();
            C199852131j.LIZ.addTrigger(realTriggerConfig, interfaceC19961212wh);
        }
        final TriggerConfig runTriggerConfig = oneSmartDataTrackConfig.getRunTriggerConfig();
        if (runTriggerConfig != null) {
            final TriggerHandlerType triggerHandlerType2 = TriggerHandlerType.RUN;
            InterfaceC19961212wh interfaceC19961212wh2 = new InterfaceC19961212wh(c199849131g, runTriggerConfig, triggerHandlerType2) { // from class: X.12yb
                public final TriggerHandlerType LIZ;
                public final String LIZIZ;

                {
                    Intrinsics.checkNotNullParameter(c199849131g, "compose");
                    Intrinsics.checkNotNullParameter(runTriggerConfig, "triggerConfig");
                    Intrinsics.checkNotNullParameter(triggerHandlerType2, "type");
                    this.LIZ = triggerHandlerType2;
                    String str = c199849131g.LIZ;
                    this.LIZIZ = str;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("ml#");
                    sb4.append(str);
                    StringBuilderCache.release(sb4);
                }

                @Override // X.InterfaceC19961212wh
                public final void LIZ(final TriggerConfig trigger, final TriggerEvent event, final C19948512ue c19948512ue) {
                    Intrinsics.checkNotNullParameter(trigger, "trigger");
                    Intrinsics.checkNotNullParameter(event, "event");
                    final SmartInputData smartInputData2 = new SmartInputData(0, 1, null);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(event.getEvent());
                    sb4.append('#');
                    sb4.append(this.LIZ);
                    sb4.append('#');
                    sb4.append(event.getRunTimes());
                    smartInputData2.LIZ = StringBuilderCache.release(sb4);
                    C19946012uF.LIZ(new Runnable() { // from class: X.12we
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C19960612wb.LIZ(trigger, event, c19948512ue, smartInputData2);
                        }
                    });
                    TriggerHandlerType triggerHandlerType22 = this.LIZ;
                    if (triggerHandlerType22 == TriggerHandlerType.RUN) {
                        SmartDataTrackerService.Companion.getClass();
                        C131S.LIZ.onScenePredictCheckOrRun(this.LIZIZ, smartInputData2, event);
                    } else {
                        if (triggerHandlerType22 != TriggerHandlerType.REAL) {
                            return;
                        }
                        SmartDataTrackerService.Companion.getClass();
                        C131S.LIZ.onSceneRealCheckAndReport(this.LIZIZ, smartInputData2, event);
                    }
                }
            };
            SmartTriggerService.Companion.getClass();
            C199852131j.LIZ.addTrigger(runTriggerConfig, interfaceC19961212wh2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService, com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService
    public final void onScenePredictCheckOrRun(String str, SmartInputData smartInputData) {
        TriggerEvent.Companion.getClass();
        onScenePredictCheckOrRun(str, smartInputData, TriggerEvent.TRIGGER_BY_CUSTOM);
    }

    @Override // com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService, com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService
    public final void onSceneRealCheckAndReport(String str, SmartInputData smartInputData) {
        TriggerEvent.Companion.getClass();
        onSceneRealCheckAndReport(str, smartInputData, TriggerEvent.TRIGGER_BY_CUSTOM);
    }

    @Override // com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService, com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService
    public final void onScenePredictCheckOrRun(String str, SmartInputData smartInputData, TriggerEvent triggerEvent) {
        Intrinsics.checkNotNullParameter(triggerEvent, "triggerEvent");
        if (smartInputData != null && str != null) {
            try {
                C199849131g c199849131g = (C199849131g) ((ConcurrentHashMap) this.LIZ).get(str);
                if (c199849131g == null) {
                    return;
                }
                c199849131g.LIZLLL++;
                LIZIZ(smartInputData, c199849131g, triggerEvent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.tr.sma13", "oscepre7chorru", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService, com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService
    public final void onSceneRealCheckAndReport(String str, SmartInputData smartInputData, TriggerEvent triggerEvent) {
        Intrinsics.checkNotNullParameter(triggerEvent, "triggerEvent");
        if (smartInputData != null && str != null) {
            try {
                C199849131g c199849131g = (C199849131g) ((ConcurrentHashMap) this.LIZ).get(str);
                if (c199849131g == null) {
                    return;
                }
                LIZJ(smartInputData, c199849131g, triggerEvent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.tr.sma13", "oscerea1chandr", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZIZ(SmartInputData smartInputData, C199849131g c199849131g, TriggerEvent triggerEvent) {
        long jCurrentTimeMillis;
        Number number;
        SmartServiceConfig smartServiceConfig = c199849131g.LJI;
        if (smartServiceConfig == null) {
            return;
        }
        try {
            if (c199849131g.LJIIIZ == null && Random.Default.nextFloat() >= c199849131g.LJIIIIZZ) {
                return;
            }
            String event = triggerEvent.getEvent();
            String strLJIIJ = C199875132g.LJIIJ(smartInputData);
            String str = smartInputData.LIZIZ;
            if (str == null) {
                str = "";
            }
            smartInputData.LIZJ = true;
            SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(smartServiceConfig);
            InputFeaturesConfig features = null;
            if (smartSceneConfigLJIIJJI != null) {
                features = smartSceneConfigLJIIJJI.getFeatures();
            }
            MLDataCenterService.Companion.getClass();
            C19940212tJ.LIZ.fillFeatures(smartServiceConfig, smartInputData);
            TrackerMonitorData trackerMonitorData = new TrackerMonitorData();
            trackerMonitorData.setKey(strLJIIJ);
            Object objLIZ = smartInputData.LIZ("predict_time");
            if ((objLIZ instanceof Number) && (number = (Number) objLIZ) != null) {
                jCurrentTimeMillis = number.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            trackerMonitorData.setPredictTime(jCurrentTimeMillis);
            C19961712wm.LIZIZ.getClass();
            trackerMonitorData.setAppStartTime(C19961712wm.LJ);
            trackerMonitorData.setAppColdStartTime(MLConstants.LIZ);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObjectLIZLLL = C199875132g.LIZLLL(smartInputData, c199849131g.LIZJ, features);
            jSONObject.put(Scene.SCENE_SERVICE, c199849131g.LIZ);
            jSONObject.put("track_type", c199849131g.LIZIZ.getRunTriggerType());
            jSONObject.put("predict_track_event", event);
            jSONObject.put("enter_type", str);
            jSONObject.put("run_key", strLJIIJ);
            jSONObjectLIZLLL.put("predict_time", trackerMonitorData.getPredictTime());
            jSONObjectLIZLLL.put("predict_app_start_time", trackerMonitorData.getAppStartTime());
            jSONObjectLIZLLL.put("predict_app_cold_start_time", trackerMonitorData.getAppColdStartTime());
            if (c199849131g.LIZIZ.getLibraTreatmentId() > 0) {
                jSONObject.put("libra_treatment_id", c199849131g.LIZIZ.getLibraTreatmentId());
            }
            jSONObject.put("predict", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL));
            jSONObject.put("run_count", c199849131g.LIZLLL);
            if (c199849131g.LJ.size() > c199849131g.LJFF) {
                c199849131g.LJ.removeFirst();
            }
            trackerMonitorData.setJsonData(jSONObject);
            trackerMonitorData.setWaitNextRealCnt(c199849131g.LIZIZ.getNextRealCnt());
            c199849131g.LJ.addLast(trackerMonitorData);
            if (c199849131g.LIZIZ.getNeedSave()) {
                c199849131g.LIZIZ();
            }
            TriggerConfig realTriggerConfig = c199849131g.LIZIZ.getRealTriggerConfig();
            if (realTriggerConfig != null && realTriggerConfig.getRunAfterEvent() != null) {
                C19973112yc.LIZ(c199849131g, trackerMonitorData, smartInputData);
            }
            c199849131g.LIZIZ.getRunTriggerType();
            triggerEvent.toString();
            c199849131g.LJ.size();
            jSONObject.toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.tr.sma13", "hpre7mod", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008b A[Catch: all -> 0x0240, TryCatch #0 {all -> 0x0240, blocks: (B:9:0x0016, B:10:0x0024, B:13:0x002f, B:15:0x0040, B:17:0x004e, B:44:0x00c3, B:45:0x00d3, B:20:0x0058, B:23:0x0062, B:26:0x006a, B:28:0x0072, B:30:0x0081, B:33:0x008b, B:35:0x0091, B:38:0x009b, B:40:0x00aa, B:41:0x00b3, B:46:0x00e0, B:48:0x00e8, B:50:0x00f0, B:51:0x00f4, B:52:0x010b, B:54:0x0111, B:56:0x0120, B:60:0x015a, B:64:0x0171, B:68:0x0183, B:70:0x01a8, B:76:0x01b4, B:77:0x01b8, B:79:0x01c2, B:81:0x01c6, B:82:0x01ca, B:86:0x01e7, B:88:0x01f0, B:90:0x021b, B:92:0x022c, B:93:0x022f), top: B:98:0x0016 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.ss.ugc.clientai.core.api.SmartInputData r17, X.C199849131g r18, com.ss.android.ugc.aweme.ml.infra.TriggerEvent r19) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.feature.track.SmartDataTrackerServiceImpl.LIZJ(com.ss.ugc.clientai.core.api.SmartInputData, X.131g, com.ss.android.ugc.aweme.ml.infra.TriggerEvent):void");
    }
}
