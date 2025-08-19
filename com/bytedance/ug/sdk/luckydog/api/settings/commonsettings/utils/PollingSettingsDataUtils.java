package com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.utils;

import X.C151L;
import X.C151N;
import X.C151S;
import X.C151U;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class PollingSettingsDataUtils {
    public static final PollingSettingsDataUtils INSTANCE = new PollingSettingsDataUtils();
    public static final ConcurrentHashMap<String, PollSettingsModel> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, ArrayList<PollSettingsModel.StageConfig>> LIZIZ = new ConcurrentHashMap<>();
    public static final AtomicInteger LIZJ = new AtomicInteger(0);
    public static JSONObject LIZLLL = new JSONObject();

    public final synchronized void LIZLLL() {
        int iIntValue;
        Integer num;
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.STATIC);
        if (c151sLIZIZ != null && (num = (Integer) c151sLIZIZ.LJIIIIZZ(Integer.TYPE, "data.common_info.extra.polling_config.polling_change_disaster")) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPollingChangeDisaster pollingChangeDisaster = ");
        sb.append(iIntValue);
        LuckyDogLogger.i("PollingSettingsDataUtils", StringBuilderCache.release(sb));
        LIZJ.set(iIntValue);
    }

    public static PollSettingsModel LIZIZ() {
        String userId = LuckyDogApiConfigManager.INSTANCE.getUserId();
        if (userId != null && userId.length() != 0) {
            return LIZ.get(userId);
        }
        PollSettingsModel pollSettingsModel = new PollSettingsModel();
        try {
            pollSettingsModel.LIZLLL((C151L) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZLLL), C151L.class));
            C151L c151lLIZIZ = pollSettingsModel.LIZIZ();
            JSONObject jSONObjectOptJSONObject = LIZLLL.optJSONObject("ext");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            c151lLIZIZ.LIZIZ(jSONObjectOptJSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
            return pollSettingsModel;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.set1.commonsettings.ut.PollingSettingsDataUtils", "getPollingSettingsData", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return pollSettingsModel;
        }
    }

    public final synchronized void LJI(String str) {
        List<PollSettingsModel.StageConfig> listLIZ;
        PollSettingsModel pollSettingsModel = LIZ.get(str);
        if (pollSettingsModel != null && (listLIZ = pollSettingsModel.LIZ()) != null) {
            LIZIZ.clear();
            for (PollSettingsModel.StageConfig stageConfig : listLIZ) {
                String stageName = stageConfig.LIZ();
                ConcurrentHashMap<String, ArrayList<PollSettingsModel.StageConfig>> concurrentHashMap = LIZIZ;
                if (concurrentHashMap.get(stageName) != null) {
                    ArrayList<PollSettingsModel.StageConfig> arrayList = concurrentHashMap.get(stageName);
                    if (arrayList != null) {
                        arrayList.add(stageConfig);
                    }
                } else {
                    ArrayList<PollSettingsModel.StageConfig> arrayList2 = new ArrayList<>();
                    arrayList2.add(stageConfig);
                    Intrinsics.checkExpressionValueIsNotNull(stageName, "stageName");
                    concurrentHashMap.put(stageName, arrayList2);
                }
            }
        }
    }

    public static void LIZJ(PollSettingsModel pollSettingsModel, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dg");
        if (jSONObjectOptJSONObject == null || (jSONObject2 = jSONObjectOptJSONObject.optJSONObject("ext")) == null) {
            jSONObject2 = new JSONObject();
        }
        pollSettingsModel.LIZIZ().LIZIZ(jSONObject2);
        INSTANCE.LJ(pollSettingsModel, jSONObject);
    }

    public final PollSettingsModel.StageConfig getPollingSettingsDataByNameAndCid(String str, int i) {
        ArrayList<PollSettingsModel.StageConfig> arrayList;
        if (str != null && (arrayList = LIZIZ.get(str)) != null) {
            Iterator<PollSettingsModel.StageConfig> it = arrayList.iterator();
            while (it.hasNext()) {
                PollSettingsModel.StageConfig next = it.next();
                if (next.getmCid() == i) {
                    return next;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045 A[Catch: Exception -> 0x0081, all -> 0x00a5, PHI: r10
      0x0045: PHI (r10v1 java.lang.Integer) = (r10v0 java.lang.Integer), (r10v3 java.lang.Integer) binds: [B:16:0x0030, B:18:0x0042] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x0081, blocks: (B:3:0x0001, B:5:0x0009, B:6:0x000e, B:8:0x0019, B:11:0x0023, B:13:0x0027, B:17:0x0032, B:22:0x004c, B:23:0x0050, B:25:0x0056, B:28:0x0068, B:30:0x006e, B:32:0x0074, B:34:0x007a, B:35:0x007e, B:20:0x0045), top: B:43:0x0001, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJ(com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel r13, org.json.JSONObject r14) {
        /*
            r12 = this;
            monitor-enter(r12)
            java.lang.String r0 = "activity"
            org.json.JSONArray r9 = r14.optJSONArray(r0)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            if (r9 != 0) goto Le
            org.json.JSONArray r9 = new org.json.JSONArray     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            r9.<init>()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
        Le:
            java.util.List r11 = r13.LIZJ()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            int r8 = r9.length()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            r7 = 0
        L17:
            if (r7 >= r8) goto La3
            java.lang.Object r1 = r9.get(r7)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            boolean r0 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            r10 = 0
            if (r0 != 0) goto L23
            r1 = r10
        L23:
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            if (r1 == 0) goto L2e
            java.lang.String r0 = "an"
            java.lang.String r6 = r1.optString(r0)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            goto L2f
        L2e:
            r6 = r10
        L2f:
            r5 = -1
            if (r1 == 0) goto L45
            java.lang.String r0 = "cid"
            int r0 = r1.optInt(r0, r5)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            java.lang.String r0 = "ext"
            org.json.JSONObject r4 = r1.optJSONObject(r0)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            if (r4 == 0) goto L45
            goto L4a
        L45:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            r4.<init>()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
        L4a:
            if (r11 == 0) goto L7e
            java.util.Iterator r3 = r11.iterator()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
        L50:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            if (r0 == 0) goto L7e
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel$StageConfig r2 = (com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel.StageConfig) r2     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            java.lang.String r0 = r2.LIZ()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            if (r0 == 0) goto L50
            if (r10 == 0) goto L6e
            int r0 = r10.intValue()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            if (r0 == r5) goto L50
        L6e:
            int r1 = r2.getmCid()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            if (r10 == 0) goto L50
            int r0 = r10.intValue()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            if (r0 != r1) goto L50
            r2.LIZIZ(r4)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> La5
            goto L50
        L7e:
            int r7 = r7 + 1
            goto L17
        L81:
            r4 = move-exception
            java.lang.String r3 = "c.b.ug.sd.luc.api.set1.commonsettings.ut.PollingSettingsDataUtils"
            java.lang.String r2 = "setStageExt"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> La5
            java.lang.String r2 = "PollingSettingsDataUtils"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La5
            r1.<init>()     // Catch: java.lang.Throwable -> La5
            java.lang.String r0 = "setStageExt e = "
            r1.append(r0)     // Catch: java.lang.Throwable -> La5
            r1.append(r4)     // Catch: java.lang.Throwable -> La5
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> La5
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.e(r2, r0)     // Catch: java.lang.Throwable -> La5
        La3:
            monitor-exit(r12)
            return
        La5:
            r0 = move-exception
            monitor-exit(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.utils.PollingSettingsDataUtils.LJ(com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel, org.json.JSONObject):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void LJFF(String str, JSONObject jSONObject) {
        Unit unit;
        JSONObject jSONObject2;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("dg");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                }
                LIZLLL = jSONObjectOptJSONObject2;
                try {
                    ConcurrentHashMap<String, PollSettingsModel> concurrentHashMap = LIZ;
                    Object objFromJson = new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), PollSettingsModel.class);
                    Intrinsics.checkExpressionValueIsNotNull(objFromJson, "Gson().fromJson(realData…ettingsModel::class.java)");
                    concurrentHashMap.put(str, objFromJson);
                    PollSettingsModel pollSettingsModel = (PollSettingsModel) concurrentHashMap.get(str);
                    if (pollSettingsModel != null) {
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("dg");
                        if (jSONObjectOptJSONObject3 == null || (jSONObject2 = jSONObjectOptJSONObject3.optJSONObject("ext")) == null) {
                            jSONObject2 = new JSONObject();
                        }
                        pollSettingsModel.LIZIZ().LIZIZ(jSONObject2);
                        INSTANCE.LJ(pollSettingsModel, jSONObjectOptJSONObject);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.set1.commonsettings.ut.PollingSettingsDataUtils", "updateDataModel", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public static boolean LIZ(String str, String str2, JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (str2 == null) {
            if (jSONObject == null) {
                return true;
            }
            return false;
        }
        if (jSONObject != null) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str2).optJSONObject(str);
                if (jSONObjectOptJSONObject == null || (jSONObject2 = jSONObjectOptJSONObject.optJSONObject("data")) == null) {
                    jSONObject2 = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                }
                PollSettingsModel pollSettingsModel = (PollSettingsModel) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2), PollSettingsModel.class);
                if (pollSettingsModel == null) {
                    pollSettingsModel = new PollSettingsModel();
                }
                LIZJ(pollSettingsModel, jSONObject2);
                PollSettingsModel pollSettingsModel2 = (PollSettingsModel) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), PollSettingsModel.class);
                if (pollSettingsModel2 == null) {
                    pollSettingsModel2 = new PollSettingsModel();
                }
                LIZJ(pollSettingsModel2, jSONObjectOptJSONObject2);
                return Intrinsics.areEqual(pollSettingsModel, pollSettingsModel2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.ut.PollingSettingsDataUtils", "checkEquals", "java/lang/Exception", ProfileManager.VERSION);
                LuckyDogLogger.e("PollingSettingsDataUtils", "checkEquals e = " + e);
                return false;
            }
        }
        return false;
    }
}
