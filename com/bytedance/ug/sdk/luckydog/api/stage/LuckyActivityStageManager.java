package com.bytedance.ug.sdk.luckydog.api.stage;

import X.AnonymousClass1514;
import X.AnonymousClass1526;
import X.C151N;
import X.C151S;
import X.C151T;
import X.C151U;
import X.C152E;
import X.C204946151h;
import X.C204960151v;
import X.C204963151y;
import X.C471280ITj;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.IServiceTimeListener;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IteratorsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LuckyActivityStageManager implements WeakHandler.IHandler {
    public static final LuckyActivityStageManager INSTANCE;
    public static final AtomicInteger a;
    public static final AtomicLong b;
    public static final ConcurrentHashMap<String, Pair<Integer, Long>> c;
    public static final WeakHandler d;
    public static ConcurrentHashMap<String, ArrayList<ActivityStageBean>> e;
    public static final ConcurrentHashMap<IActivityStatusListener, Map<String, Long>> f;
    public static final CopyOnWriteArrayList<C204963151y> g;
    public static final ConcurrentHashMap<String, Boolean> h;
    public static final AtomicBoolean i;
    public static final AtomicBoolean j;
    public static IServiceTimeListener k;
    public static final ConcurrentHashMap<String, String> l;

    /* renamed from: m, reason: collision with root package name */
    public static final AtomicBoolean f8129m;

    static {
        LuckyActivityStageManager luckyActivityStageManager = new LuckyActivityStageManager();
        INSTANCE = luckyActivityStageManager;
        a = new AtomicInteger(0);
        b = new AtomicLong(0L);
        c = new ConcurrentHashMap<>();
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), luckyActivityStageManager);
        QmiHandler.setName2(weakHandler, "LuckyActivityStageManager_<clinit>");
        d = weakHandler;
        e = new ConcurrentHashMap<>();
        f = new ConcurrentHashMap<>();
        g = new CopyOnWriteArrayList<>();
        h = new ConcurrentHashMap<>();
        i = new AtomicBoolean(false);
        j = new AtomicBoolean(false);
        l = new ConcurrentHashMap<>();
        f8129m = new AtomicBoolean(false);
        if (!C204946151h.LIZ()) {
            LuckyDogLogger.i("LuckyActivityStageManager", "init activity stage from app launch");
            LJIIJ();
        }
    }

    public static JSONObject LJ() {
        Integer numValueOf;
        JSONObject jSONObject;
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.DYNAMIC);
        String strOptString = null;
        if (!(c151sLIZIZ instanceof C151T)) {
            c151sLIZIZ = null;
        }
        C151T c151t = (C151T) c151sLIZIZ;
        try {
            JSONObject jSONObject2 = new JSONObject();
            TimeManager timeManagerInst = TimeManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
            jSONObject2.put("lucky_timestamp", timeManagerInst.getCurrentTimeStamp());
            if (c151t != null) {
                numValueOf = Integer.valueOf(c151t.LJJIII());
            } else {
                numValueOf = null;
            }
            jSONObject2.put("lucky_dynamic_settings_version", numValueOf);
            if (c151t != null && (jSONObject = c151t.LIZJ) != null) {
                strOptString = jSONObject.optString("key_setting_hash");
            }
            jSONObject2.put("lucky_dynamic_settings_hash", strOptString);
            return jSONObject2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sta65.LuckyActivityStageManager", "getCommonTrackingParamsForDynamicSettings", "java/lang/Throwable", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static long LJIIIIZZ() {
        TimeManager timeManagerInst = TimeManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
        long currentTimeStamp = timeManagerInst.getCurrentTimeStamp();
        int i2 = 1;
        if (currentTimeStamp <= 0) {
            j.set(true);
            if (k == null) {
                k = new IServiceTimeListener() { // from class: X.151t
                    @Override // com.bytedance.ug.sdk.luckydog.api.callback.IServiceTimeListener
                    public final void onchange(boolean z, long j2) {
                        LuckyActivityStageManager luckyActivityStageManager = LuckyActivityStageManager.INSTANCE;
                        LuckyActivityStageManager.j.set(false);
                        luckyActivityStageManager.getClass();
                        LuckyActivityStageManager.LJIIIZ();
                        TimeManager timeManagerInst2 = TimeManager.inst();
                        timeManagerInst2.LJ.remove(LuckyActivityStageManager.k);
                        LuckyActivityStageManager.k = null;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("时间校准回调 current = ");
                        sb.append(j2);
                        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
                    }
                };
                TimeManager.inst().registerTimeCheckListener(k);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use local time: ");
            sb.append(currentTimeStamp);
            LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (currentTimeStamp <= 0) {
                i2 = 0;
            }
            jSONObject.put("status_code", i2);
            LJIJI("check_time", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sta65.LuckyActivityStageManager", "getTimeWithCallback", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return currentTimeStamp / 1000;
    }

    public static void LJIIIZ() {
        Set<String> setKeySet;
        ConcurrentHashMap<IActivityStatusListener, Map<String, Long>> concurrentHashMap = f;
        synchronized (concurrentHashMap) {
            Set<IActivityStatusListener> setKeySet2 = concurrentHashMap.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet2, "mStageStatusListeners.keys");
            for (IActivityStatusListener listener : setKeySet2) {
                Map<String, Long> map = f.get(listener);
                if (map != null && (setKeySet = map.keySet()) != null) {
                    for (String str : setKeySet) {
                        LuckyActivityStageManager luckyActivityStageManager = INSTANCE;
                        Intrinsics.checkExpressionValueIsNotNull(listener, "listener");
                        Long l2 = map.get(str);
                        if (l2 == null) {
                            Intrinsics.throwNpe();
                        }
                        long jLongValue = l2.longValue();
                        luckyActivityStageManager.getClass();
                        LJIJ(listener, str, jLongValue, true);
                    }
                }
            }
        }
    }

    public static void LJIIJ() {
        String dynamicSettings;
        boolean z;
        JSONObject jSONObject;
        Object objLIZLLL;
        boolean z2;
        String staticSettings;
        boolean z3;
        JSONObject jSONObject2;
        boolean z4;
        boolean z5;
        JSONObject jSONObject3;
        String pollSettings;
        boolean z6;
        if (!i.get()) {
            ILuckyDogCommonSettingsService.Channel channel = ILuckyDogCommonSettingsService.Channel.DYNAMIC;
            C151U c151u = C151N.LIZ;
            C151S c151sLIZIZ = C151N.LIZIZ(channel);
            Object objLIZLLL2 = null;
            String str = "";
            boolean z7 = true;
            if (c151sLIZIZ != null) {
                Object objLJIIIZ = c151sLIZIZ.LJIIIZ("data.entry_info");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initDynamicStages, dynamicActivityInfo is null? ");
                if (objLJIIIZ == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                sb.append(z6);
                LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
                if (objLJIIIZ instanceof JSONObject) {
                    LJJI(channel, (JSONObject) objLJIIIZ, false);
                }
            } else {
                LuckyDogLogger.i("LuckyActivityStageManager", "initDynamicStages, dynamic settings is not init");
                LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                Context appContext = luckyDogApiConfigManager.getAppContext();
                if (appContext != null) {
                    LuckyDogSettingsManager.LIZ(appContext);
                    LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
                    if (localSettings == null || (dynamicSettings = localSettings.getDynamicSettings()) == null) {
                        dynamicSettings = "";
                    }
                    StringBuilder sb2 = new StringBuilder("initDynamicStages, dynamicSettingStr is empty? ");
                    if (dynamicSettings.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb2.append(z);
                    LuckyDogLogger.i("LuckyActivityStageManager", sb2.toString());
                    try {
                        jSONObject = new JSONObject(dynamicSettings).optJSONObject(luckyDogApiConfigManager.getUserId());
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.api.sta65.LuckyActivityStageManager", "initDynamicStages", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("dynamic settings load cache fail ");
                        sb3.append(e2);
                        LuckyDogLogger.e("LuckyActivityStageManager", StringBuilderCache.release(sb3));
                        jSONObject = new JSONObject();
                    }
                    if (jSONObject != null) {
                        objLIZLLL = C471280ITj.LIZLLL("data.entry_info", jSONObject);
                    } else {
                        objLIZLLL = null;
                    }
                    StringBuilder sb4 = new StringBuilder("initDynamicStages, dynamicActivityInfo is null? ");
                    if (objLIZLLL == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb4.append(z2);
                    LuckyDogLogger.i("LuckyActivityStageManager", sb4.toString());
                    if (objLIZLLL instanceof JSONObject) {
                        LJJI(channel, new JSONObject(objLIZLLL.toString()), false);
                    }
                }
            }
            ILuckyDogCommonSettingsService.Channel channel2 = ILuckyDogCommonSettingsService.Channel.STATIC;
            C151U c151u2 = C151N.LIZ;
            C151S c151sLIZIZ2 = C151N.LIZIZ(channel2);
            if (c151sLIZIZ2 != null) {
                if (c151sLIZIZ2.LJ()) {
                    LuckyDogLogger.i("LuckyActivityStageManager", "initStaticStages, settings not update");
                } else {
                    Object objLJIIIZ2 = c151sLIZIZ2.LJIIIZ("data.entry_info");
                    if (objLJIIIZ2 != null) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("initStaticStages, staticActivityInfo is null? ");
                        sb5.append(false);
                        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb5));
                        if (objLJIIIZ2 instanceof JSONObject) {
                            LJJI(channel2, (JSONObject) objLJIIIZ2, false);
                        }
                    }
                }
            } else {
                LuckyDogLogger.i("LuckyActivityStageManager", "initStaticStages, static settings is not init");
                Context appContext2 = LuckyDogApiConfigManager.INSTANCE.getAppContext();
                if (appContext2 != null) {
                    LuckyDogSettingsManager.LIZ(appContext2);
                    LuckyDogLocalSettings localSettings2 = LuckyDogSettingsManager.getLocalSettings();
                    if (localSettings2 == null || (staticSettings = localSettings2.getStaticSettings()) == null) {
                        staticSettings = "";
                    }
                    StringBuilder sb6 = new StringBuilder("initStaticStages, staticSettingStr is empty? ");
                    if (staticSettings.length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    sb6.append(z3);
                    LuckyDogLogger.i("LuckyActivityStageManager", sb6.toString());
                    try {
                        jSONObject2 = new JSONObject(staticSettings);
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.ug.sd.luc.api.sta65.LuckyActivityStageManager", "initStaticStages", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("static settings load cache fail ");
                        sb7.append(e3);
                        LuckyDogLogger.e("LuckyActivityStageManager", StringBuilderCache.release(sb7));
                        jSONObject2 = new JSONObject();
                    }
                    Object objLIZLLL3 = C471280ITj.LIZLLL("data.entry_info", jSONObject2);
                    StringBuilder sb8 = new StringBuilder("initStaticStages, staticActivityInfo is null? ");
                    if (objLIZLLL3 == null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    sb8.append(z4);
                    LuckyDogLogger.i("LuckyActivityStageManager", sb8.toString());
                    if (objLIZLLL3 instanceof JSONObject) {
                        LJJI(channel2, new JSONObject(objLIZLLL3.toString()), false);
                    }
                }
            }
            ILuckyDogCommonSettingsService.Channel channel3 = ILuckyDogCommonSettingsService.Channel.POLL;
            C151U c151u3 = C151N.LIZ;
            C151S c151sLIZIZ3 = C151N.LIZIZ(channel3);
            if (c151sLIZIZ3 != null) {
                if (c151sLIZIZ3.LJ()) {
                    LuckyDogLogger.i("LuckyActivityStageManager", "initPollingStages, settings not update");
                    return;
                }
                Object objLJIIIZ3 = c151sLIZIZ3.LJIIIZ("data.entry_info");
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("initPollingStages, pollActivityInfo is null? ");
                if (objLJIIIZ3 != null) {
                    z7 = false;
                }
                sb9.append(z7);
                LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb9));
                if (!(objLJIIIZ3 instanceof JSONObject)) {
                    return;
                }
                LJJI(channel3, (JSONObject) objLJIIIZ3, false);
                return;
            }
            LuckyDogLogger.i("LuckyActivityStageManager", "initPollingStages, polling settings is not init");
            LuckyDogLocalSettings localSettings3 = LuckyDogSettingsManager.getLocalSettings();
            if (localSettings3 != null && (pollSettings = localSettings3.getPollSettings()) != null) {
                str = pollSettings;
            }
            StringBuilder sb10 = new StringBuilder("initPollingStages, pollSettingStr is empty? ");
            if (str.length() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            sb10.append(z5);
            LuckyDogLogger.i("LuckyActivityStageManager", sb10.toString());
            try {
                jSONObject3 = new JSONObject(str).optJSONObject(LuckyDogApiConfigManager.INSTANCE.getUserId());
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.b.ug.sd.luc.api.sta65.LuckyActivityStageManager", "initPollingStages", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("poll settings load cache fail ");
                sb11.append(e4);
                LuckyDogLogger.e("LuckyActivityStageManager", StringBuilderCache.release(sb11));
                jSONObject3 = new JSONObject();
            }
            if (jSONObject3 != null) {
                objLIZLLL2 = C471280ITj.LIZLLL("data.entry_info", jSONObject3);
            }
            StringBuilder sb12 = new StringBuilder("initPollingStages, pollActivityInfo is null? ");
            if (objLIZLLL2 != null) {
                z7 = false;
            }
            sb12.append(z7);
            LuckyDogLogger.i("LuckyActivityStageManager", sb12.toString());
            if (!(objLIZLLL2 instanceof JSONArray)) {
                return;
            }
            LJJI(channel3, new JSONObject(objLIZLLL2.toString()), false);
        }
    }

    public static void LJIJJLI(boolean z) {
        Set<String> setKeySet = h.keySet();
        Intrinsics.checkExpressionValueIsNotNull(setKeySet, "mHasChange.keys");
        for (String it : setKeySet) {
            LuckyActivityStageManager luckyActivityStageManager = INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            luckyActivityStageManager.getClass();
            LJIL(it, z, false);
        }
    }

    public static JSONObject LJFF(ConcurrentHashMap concurrentHashMap) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Enumeration enumerationKeys = concurrentHashMap.keys();
        Intrinsics.checkExpressionValueIsNotNull(enumerationKeys, "map.keys()");
        Iterator it = CollectionsKt__IteratorsJVMKt.iterator(enumerationKeys);
        while (it.hasNext()) {
            String str = (String) it.next();
            JSONObject jSONObject2 = new JSONObject();
            ArrayList arrayList = (ArrayList) concurrentHashMap.get(str);
            if (arrayList != null) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ActivityStageBean activityStageBean = (ActivityStageBean) it2.next();
                    jSONObject2.put(activityStageBean.LIZIZ, activityStageBean.LIZJ);
                }
            }
            jSONObject.put(str, jSONObject2);
        }
        return jSONObject;
    }

    public static ArrayList LJI(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LuckyDogLogger.i("LuckyActivityStageManager", "getEntranceAllData entranceName is null");
            return null;
        }
        if (C204946151h.LIZ() && !i.get()) {
            LuckyDogLogger.i("LuckyActivityStageManager", "enable app launch optimize, try init dynamic settings from local in getEntranceAllData");
            LJIIJ();
        }
        LJJIII(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getEntranceAllData data = ");
        sb.append(e.get(str));
        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
        return e.get(str);
    }

    public static void LJIIL(ActivityStageBean activityStageBean) {
        Set<String> setKeySet;
        ConcurrentHashMap<IActivityStatusListener, Map<String, Long>> concurrentHashMap = f;
        synchronized (concurrentHashMap) {
            Set<IActivityStatusListener> setKeySet2 = concurrentHashMap.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet2, "mStageStatusListeners.keys");
            for (IActivityStatusListener listener : setKeySet2) {
                Map<String, Long> map = f.get(listener);
                if (map != null && (setKeySet = map.keySet()) != null) {
                    Iterator<T> it = setKeySet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (Intrinsics.areEqual(activityStageBean.LIZ, (String) it.next())) {
                                LuckyActivityStageManager luckyActivityStageManager = INSTANCE;
                                Intrinsics.checkExpressionValueIsNotNull(listener, "listener");
                                luckyActivityStageManager.getClass();
                                WeakHandler weakHandler = d;
                                Message messageObtain = Message.obtain();
                                messageObtain.what = 2;
                                messageObtain.obj = new C204963151y(0L, activityStageBean, listener);
                                weakHandler.sendMessage(messageObtain);
                                break;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void LJJIII(String str) {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
        if (luckyDogSDKApiManager.LJJIFFI.get()) {
            LuckyDogLogger.i("LuckyActivityStageManager", "updateMidSettingsStatus disable");
            return;
        }
        ConcurrentHashMap<String, Pair<Integer, Long>> concurrentHashMap = c;
        synchronized (concurrentHashMap) {
            AtomicInteger atomicInteger = a;
            Integer numValueOf = Integer.valueOf(atomicInteger.get());
            AtomicLong atomicLong = b;
            concurrentHashMap.put(str, new Pair<>(numValueOf, Long.valueOf(atomicLong.get())));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateMidSettingsStatus entryId = ");
            sb.append(str);
            sb.append(" , dynamicSettingsStatus = ");
            sb.append(atomicInteger.get());
            sb.append(" , dynamicSettingsStatusTime = ");
            sb.append(atomicLong.get());
            LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        Object obj = null;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null) {
            if (numValueOf.intValue() == 1) {
                Object obj2 = message.obj;
                if (obj2 instanceof C204963151y) {
                    obj = obj2;
                }
                C204963151y c204963151y = (C204963151y) obj;
                if (c204963151y != null) {
                    if (message.arg1 == 1) {
                        c204963151y.LIZ.onActivityStart(c204963151y.LIZIZ, c204963151y.LIZJ);
                    } else {
                        c204963151y.LIZ.onActivityEnd(c204963151y.LIZIZ);
                    }
                    g.remove(c204963151y);
                    return;
                }
                return;
            }
            if (numValueOf.intValue() != 2) {
                return;
            }
            Object obj3 = message.obj;
            if (obj3 instanceof C204963151y) {
                obj = obj3;
            }
            C204963151y c204963151y2 = (C204963151y) obj;
            if (c204963151y2 == null) {
                return;
            }
            ActivityStageBean activityStageBean = c204963151y2.LIZIZ;
            if (activityStageBean.LJI != LuckyActivityBlockStage.UNKNOWN) {
                c204963151y2.LIZ.onActivityBlock(activityStageBean);
            } else {
                LuckyDogLogger.i("LuckyActivityStageManager", "update bk unknown");
            }
        }
    }

    public static void LIZIZ(ConcurrentHashMap concurrentHashMap) {
        ArrayList arrayList;
        QmiHandler.removeMessages2(d, 1);
        long jLJIIIIZZ = LJIIIIZZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkFinishActivity currentTime = ");
        sb.append(jLJIIIIZZ);
        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
        Iterator<C204963151y> it = g.iterator();
        while (it.hasNext()) {
            final C204963151y next = it.next();
            ActivityStageBean activityStageBean = next.LIZIZ;
            if (jLJIIIIZZ >= activityStageBean.LIZLLL && jLJIIIIZZ < activityStageBean.LJ) {
                Set setKeySet = concurrentHashMap.keySet();
                Intrinsics.checkExpressionValueIsNotNull(setKeySet, "stageList.keys");
                Iterator it2 = setKeySet.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (Intrinsics.areEqual(next2, next.LIZIZ.LIZ) && (arrayList = (ArrayList) concurrentHashMap.get(next2)) != null) {
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                ActivityStageBean activityStageBean2 = (ActivityStageBean) it3.next();
                                activityStageBean2.LJIIIZ = j.get();
                                if (!Intrinsics.areEqual(activityStageBean2.LIZIZ, next.LIZIZ.LIZIZ) || !Intrinsics.areEqual(activityStageBean2.LIZJ, next.LIZIZ.LIZJ) || jLJIIIIZZ < activityStageBean2.LIZLLL || jLJIIIIZZ >= activityStageBean2.LJ) {
                                }
                            }
                        }
                    } else {
                        d.post(new Runnable() { // from class: X.151x
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("checkFinishActivity activity finished data = ");
                                sb2.append(next.LIZIZ);
                                LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb2));
                                C204963151y c204963151y = next;
                                c204963151y.LIZ.onActivityEnd(c204963151y.LIZIZ);
                            }
                        });
                        break;
                    }
                }
            }
        }
        g.clear();
    }

    public static void LJIILIIL(String str) {
        Set<String> setKeySet;
        if (str != null) {
            ConcurrentHashMap<IActivityStatusListener, Map<String, Long>> concurrentHashMap = f;
            synchronized (concurrentHashMap) {
                Set<IActivityStatusListener> setKeySet2 = concurrentHashMap.keySet();
                Intrinsics.checkExpressionValueIsNotNull(setKeySet2, "mStageStatusListeners.keys");
                for (IActivityStatusListener iActivityStatusListener : setKeySet2) {
                    Map<String, Long> map = f.get(iActivityStatusListener);
                    if (map != null && (setKeySet = map.keySet()) != null) {
                        for (String str2 : setKeySet) {
                            if (Intrinsics.areEqual(str2, str)) {
                                INSTANCE.getClass();
                                LJJIII(str);
                                iActivityStatusListener.LIZ(e.get(str2));
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("notifyDataChangeWithRid rid = ");
                                sb.append(str2);
                                sb.append(" , data = ");
                                Object obj = (ArrayList) e.get(str2);
                                if (obj == null) {
                                    obj = "";
                                }
                                sb.append(obj);
                                LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
                            }
                        }
                    }
                }
            }
        }
    }

    public static void LJJIFFI(ILuckyDogCommonSettingsService.Channel channel) {
        Object objLJIIIZ;
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(channel);
        Object objLJIIIZ2 = null;
        if (c151sLIZIZ != null) {
            objLJIIIZ = c151sLIZIZ.LJIIIZ("data.entry_info");
        } else {
            objLJIIIZ = null;
        }
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
        if (luckyDogSDKApiManager.LJJIFFI.get()) {
            LuckyDogLogger.i("LuckyActivityStageManager", "updateSettingStatus disable");
        } else if (channel != ILuckyDogCommonSettingsService.Channel.DYNAMIC) {
            LuckyDogLogger.i("LuckyActivityStageManager", "updateSettingStatus not dynamic");
        } else {
            AtomicLong atomicLong = b;
            TimeManager timeManagerInst = TimeManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
            atomicLong.set(timeManagerInst.getCurrentTimeStamp());
            if (objLJIIIZ == null) {
                a.set(1);
            } else {
                a.set(2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateSettingStatus dynamicSettingsStatusTime = ");
            sb.append(atomicLong.get());
            sb.append(" , dynamicSettingsStatus = ");
            sb.append(a.get());
            LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("upDateResourceData settings channel = ");
        sb2.append(channel);
        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb2));
        if (c151sLIZIZ != null) {
            objLJIIIZ2 = c151sLIZIZ.LJIIIZ("data.entry_info");
        }
        if (objLJIIIZ2 instanceof JSONObject) {
            LJJI(channel, (JSONObject) objLJIIIZ2, true);
        }
    }

    public static ConcurrentHashMap LIZJ(C152E c152e) {
        List<AnonymousClass1526> listLIZ;
        String strLIZ;
        String strLIZIZ;
        boolean z;
        String strLIZIZ2;
        List<C204960151v> listLIZJ;
        List<C204960151v> listLIZJ2;
        String str;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (c152e != null && (listLIZ = c152e.LIZ()) != null) {
            for (AnonymousClass1526 anonymousClass1526 : listLIZ) {
                String str2 = "";
                if (anonymousClass1526 == null || (strLIZ = anonymousClass1526.LIZ()) == null) {
                    strLIZ = "";
                }
                ArrayList arrayList = new ArrayList();
                ConcurrentHashMap<String, String> concurrentHashMap2 = l;
                String str3 = concurrentHashMap2.get(strLIZ);
                if (anonymousClass1526 == null || (strLIZIZ = anonymousClass1526.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                boolean z2 = !Intrinsics.areEqual(str3, strLIZIZ);
                AtomicBoolean atomicBoolean = f8129m;
                if (!atomicBoolean.get() && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                atomicBoolean.set(z);
                INSTANCE.getClass();
                LJIL(strLIZ, z2, false);
                if (anonymousClass1526 == null || (strLIZIZ2 = anonymousClass1526.LIZIZ()) == null) {
                    strLIZIZ2 = "";
                }
                concurrentHashMap2.put(strLIZ, strLIZIZ2);
                if (anonymousClass1526 != null && (listLIZJ = anonymousClass1526.LIZJ()) != null && !listLIZJ.isEmpty() && strLIZ.length() > 0) {
                    if (anonymousClass1526 != null && (listLIZJ2 = anonymousClass1526.LIZJ()) != null) {
                        for (C204960151v c204960151v : listLIZJ2) {
                            if (c204960151v != null) {
                                String strLJ = c204960151v.LJ();
                                if (strLJ == null) {
                                    strLJ = str2;
                                }
                                String strLIZIZ3 = c204960151v.LIZIZ();
                                if (strLIZIZ3 == null) {
                                    strLIZIZ3 = str2;
                                }
                                long jLJFF = c204960151v.LJFF();
                                long jLIZLLL = c204960151v.LIZLLL();
                                String strLIZJ = c204960151v.LIZJ();
                                LuckyActivityStageManager luckyActivityStageManager = INSTANCE;
                                String strLJ2 = c204960151v.LJ();
                                if (strLJ2 == null) {
                                    strLJ2 = str2;
                                }
                                String strLIZIZ4 = c204960151v.LIZIZ();
                                str = str2;
                                if (strLIZIZ4 != null) {
                                    str2 = strLIZIZ4;
                                }
                                Integer numValueOf = Integer.valueOf(c204960151v.LIZ());
                                luckyActivityStageManager.getClass();
                                arrayList.add(new ActivityStageBean(strLIZ, strLJ, strLIZIZ3, jLJFF, jLIZLLL, strLIZJ, LIZLLL(numValueOf, strLIZ, strLJ2, str2), anonymousClass1526.LIZIZ(), c204960151v.LJI(), j.get()));
                            } else {
                                str = str2;
                            }
                            str2 = str;
                        }
                    }
                    concurrentHashMap.put(strLIZ, arrayList);
                }
            }
        }
        LJIILL("merge new data: ", new ConcurrentHashMap(concurrentHashMap), new ConcurrentHashMap(l));
        return concurrentHashMap;
    }

    public static boolean LJIIJJI(C152E c152e) {
        ConcurrentHashMap concurrentHashMapLIZJ = LIZJ(c152e);
        if (!e.isEmpty() && !concurrentHashMapLIZJ.isEmpty()) {
            boolean z = f8129m.get();
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(e);
            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
            Set<String> setKeySet = concurrentHashMapLIZJ.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet, "newMap.keys");
            for (String rouId : setKeySet) {
                ArrayList arrayList = (ArrayList) concurrentHashMapLIZJ.get(rouId);
                ArrayList arrayList2 = (ArrayList) concurrentHashMap.get(rouId);
                ArrayList arrayList3 = new ArrayList();
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ActivityStageBean activityStageBean = (ActivityStageBean) it.next();
                        if (arrayList2 == null || arrayList2.isEmpty() || !arrayList2.contains(activityStageBean)) {
                            if (!arrayList3.contains(activityStageBean)) {
                                LuckyActivityStageManager luckyActivityStageManager = INSTANCE;
                                Intrinsics.checkExpressionValueIsNotNull(rouId, "rouId");
                                luckyActivityStageManager.getClass();
                                LJIL(rouId, true, false);
                                arrayList3.add(activityStageBean);
                                z = true;
                            } else if (arrayList2 != null) {
                            }
                        }
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            ActivityStageBean activityStageBean2 = (ActivityStageBean) it2.next();
                            if (!Intrinsics.areEqual(activityStageBean.LJII, activityStageBean2.LJII)) {
                                LuckyActivityStageManager luckyActivityStageManager2 = INSTANCE;
                                Intrinsics.checkExpressionValueIsNotNull(rouId, "rouId");
                                luckyActivityStageManager2.getClass();
                                LJIL(rouId, true, false);
                                activityStageBean2.LJII = activityStageBean.LJII;
                                z = true;
                            }
                            if (Intrinsics.areEqual(activityStageBean2.LIZIZ, activityStageBean.LIZIZ) && Intrinsics.areEqual(activityStageBean2.LIZJ, activityStageBean.LIZJ)) {
                                if (activityStageBean2.LJIIIIZZ >= activityStageBean.LJIIIIZZ && !arrayList3.contains(activityStageBean2)) {
                                    arrayList3.add(activityStageBean2);
                                } else if (!arrayList3.contains(activityStageBean)) {
                                    LuckyActivityStageManager luckyActivityStageManager3 = INSTANCE;
                                    Intrinsics.checkExpressionValueIsNotNull(rouId, "rouId");
                                    luckyActivityStageManager3.getClass();
                                    LJIL(rouId, true, false);
                                    arrayList3.add(activityStageBean);
                                    z = true;
                                }
                            }
                        }
                    }
                }
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList3, new Comparator<ActivityStageBean>() { // from class: X.152B
                    @Override // java.util.Comparator
                    public final int compare(ActivityStageBean activityStageBean3, ActivityStageBean activityStageBean4) {
                        long j2;
                        ActivityStageBean activityStageBean5 = activityStageBean3;
                        ActivityStageBean activityStageBean6 = activityStageBean4;
                        if (activityStageBean5 != null) {
                            long j3 = activityStageBean5.LIZLLL;
                            if (activityStageBean6 != null) {
                                j2 = activityStageBean6.LIZLLL;
                            } else {
                                j2 = 0;
                            }
                            return (j3 > j2 ? 1 : (j3 == j2 ? 0 : -1));
                        }
                        return 0;
                    }
                });
                Intrinsics.checkExpressionValueIsNotNull(rouId, "rouId");
                concurrentHashMap2.put(rouId, arrayList3);
            }
            e.clear();
            e = new ConcurrentHashMap<>(concurrentHashMap2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("newStageMap, update = ");
            sb.append(z);
            LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
            return z;
        }
        e = new ConcurrentHashMap<>(concurrentHashMapLIZJ);
        LJIJJLI(true);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01ee A[PHI: r12
      0x01ee: PHI (r12v6 java.lang.String) = (r12v5 java.lang.String), (r12v11 java.lang.String) binds: [B:105:0x01ea, B:76:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0202 A[PHI: r14
      0x0202: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v5 java.lang.String) binds: [B:112:0x01fe, B:67:0x013f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013b A[PHI: r14
      0x013b: PHI (r14v5 java.lang.String) = (r14v0 java.lang.String), (r14v6 java.lang.String) binds: [B:112:0x01fe, B:65:0x0139] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015b A[PHI: r12
      0x015b: PHI (r12v11 java.lang.String) = (r12v5 java.lang.String), (r12v12 java.lang.String) binds: [B:105:0x01ea, B:74:0x0159] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0161 A[PHI: r11 r12
      0x0161: PHI (r11v14 java.lang.String) = (r11v7 java.lang.String), (r11v15 java.lang.String) binds: [B:108:0x01f0, B:76:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r12v10 java.lang.String) = (r12v6 java.lang.String), (r12v11 java.lang.String) binds: [B:108:0x01f0, B:76:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJJIIJ(X.C152E r37) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager.LJJIIJ(X.152E):boolean");
    }

    public static void LIZ(ActivityStageBean activityStageBean, IActivityStatusListener iActivityStatusListener) {
        long jLJIIIIZZ = LJIIIIZZ();
        activityStageBean.LJIIIZ = j.get();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkActivityBlock current_time = ");
        sb.append(jLJIIIIZZ);
        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
        if (jLJIIIIZZ >= activityStageBean.LIZLLL && jLJIIIIZZ < activityStageBean.LJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkActivityBlock send block data = ");
            sb2.append(activityStageBean);
            LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb2));
            WeakHandler weakHandler = d;
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            messageObtain.obj = new C204963151y(0L, activityStageBean, iActivityStatusListener);
            weakHandler.sendMessage(messageObtain);
        }
    }

    public static void LJIJI(String str, JSONObject jSONObject) throws JSONException {
        Integer numValueOf;
        JSONObject jSONObject2;
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.DYNAMIC);
        String strOptString = null;
        if (!(c151sLIZIZ instanceof C151T)) {
            c151sLIZIZ = null;
        }
        C151T c151t = (C151T) c151sLIZIZ;
        jSONObject.put("event_name", str);
        TimeManager timeManagerInst = TimeManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
        jSONObject.put("lucky_timestamp", timeManagerInst.getCurrentTimeStamp());
        if (c151t != null) {
            numValueOf = Integer.valueOf(c151t.LJJIII());
        } else {
            numValueOf = null;
        }
        jSONObject.put("lucky_dynamic_settings_version", numValueOf);
        if (c151t != null && (jSONObject2 = c151t.LIZJ) != null) {
            strOptString = jSONObject2.optString("key_setting_hash");
        }
        jSONObject.put("lucky_dynamic_settings_hash", strOptString);
        LuckyDogAppLog.onAppLogEvent("lucky_activity_stage_events", jSONObject);
    }

    public static ArrayList LJII(String str, C152E c152e) {
        List<AnonymousClass1526> listLIZ;
        List<C204960151v> listLIZJ;
        ArrayList arrayList = new ArrayList();
        if (c152e != null && (listLIZ = c152e.LIZ()) != null) {
            boolean z = false;
            for (AnonymousClass1526 rouData : listLIZ) {
                if (rouData != null) {
                    String strLIZ = rouData.LIZ();
                    List<C204960151v> listLIZJ2 = rouData.LIZJ();
                    if (listLIZJ2 != null && !listLIZJ2.isEmpty()) {
                        Intrinsics.checkExpressionValueIsNotNull(rouData, "rouData");
                        List<C204960151v> listLIZJ3 = rouData.LIZJ();
                        if (listLIZJ3 == null || !listLIZJ3.isEmpty()) {
                            if (str != null && str.length() != 0 && strLIZ != null && strLIZ.length() != 0 && !(!Intrinsics.areEqual(strLIZ, str)) && (listLIZJ = rouData.LIZJ()) != null) {
                                for (C204960151v item : listLIZJ) {
                                    Intrinsics.checkExpressionValueIsNotNull(item, "item");
                                    String strLJ = item.LJ();
                                    String str2 = "";
                                    if (strLJ == null) {
                                        strLJ = "";
                                    }
                                    String strLIZIZ = item.LIZIZ();
                                    if (strLIZIZ == null) {
                                        strLIZIZ = "";
                                    }
                                    long jLJFF = item.LJFF();
                                    long jLIZLLL = item.LIZLLL();
                                    String strLIZJ = item.LIZJ();
                                    LuckyActivityStageManager luckyActivityStageManager = INSTANCE;
                                    String strLJ2 = item.LJ();
                                    if (strLJ2 == null) {
                                        strLJ2 = "";
                                    }
                                    String strLIZIZ2 = item.LIZIZ();
                                    if (strLIZIZ2 != null) {
                                        str2 = strLIZIZ2;
                                    }
                                    Integer numValueOf = Integer.valueOf(item.LIZ());
                                    luckyActivityStageManager.getClass();
                                    ActivityStageBean activityStageBean = new ActivityStageBean(str, strLJ, strLIZIZ, jLJFF, jLIZLLL, strLIZJ, LIZLLL(numValueOf, str, strLJ2, str2), rouData.LIZIZ(), item.LJI(), j.get());
                                    if (!item.LJII()) {
                                        arrayList.add(activityStageBean);
                                        z = true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (z) {
                return arrayList;
            }
            return null;
        }
        return null;
    }

    public static boolean LJJII(ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        Set<String> setKeySet = concurrentHashMap.keySet();
        Intrinsics.checkExpressionValueIsNotNull(setKeySet, "oldMap.keys");
        boolean z = false;
        for (String oldKey : setKeySet) {
            Set setKeySet2 = concurrentHashMap2.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet2, "newMap.keys");
            Iterator it = setKeySet2.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), oldKey)) {
                    z2 = true;
                }
            }
            if (!z2) {
                LuckyActivityStageManager luckyActivityStageManager = INSTANCE;
                Intrinsics.checkExpressionValueIsNotNull(oldKey, "oldKey");
                luckyActivityStageManager.getClass();
                LJIL(oldKey, true, false);
                z = true;
            }
        }
        Set<String> setKeySet3 = concurrentHashMap.keySet();
        Intrinsics.checkExpressionValueIsNotNull(setKeySet3, "oldMap.keys");
        for (String oldKey2 : setKeySet3) {
            ArrayList arrayList = (ArrayList) concurrentHashMap.get(oldKey2);
            ArrayList arrayList2 = (ArrayList) concurrentHashMap2.get(oldKey2);
            if (arrayList != null) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ActivityStageBean activityStageBean = (ActivityStageBean) it2.next();
                    if (arrayList2 != null) {
                        Iterator it3 = arrayList2.iterator();
                        boolean z3 = false;
                        while (it3.hasNext()) {
                            if (activityStageBean.equals(it3.next())) {
                                z3 = true;
                            }
                        }
                        if (!z3) {
                        }
                    }
                    LuckyActivityStageManager luckyActivityStageManager2 = INSTANCE;
                    Intrinsics.checkExpressionValueIsNotNull(oldKey2, "oldKey");
                    luckyActivityStageManager2.getClass();
                    LJIL(oldKey2, true, false);
                    z = true;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateChangeStatus, change = ");
        sb.append(z);
        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
        return z;
    }

    public static void LJIIZILJ(ILuckyDogCommonSettingsService.Channel channel, boolean z) {
        String str;
        Set<String> setKeySet;
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
        if (luckyDogSDKApiManager.LJJI) {
            LuckyDogLogger.i("LuckyActivityStageManager", "sendMsgToFe is forbidden");
        } else {
            int i2 = AnonymousClass1514.LIZ[channel.ordinal()];
            int i3 = 1;
            if (i2 != 1) {
                if (i2 != 2) {
                    i3 = 2;
                }
            } else {
                i3 = 0;
            }
            HashMap map = new HashMap();
            map.put("type", Integer.valueOf(i3));
            map.put("key", "entry_info");
            Event event = new Event("luckyActivityStage", System.currentTimeMillis(), null);
            event.setMapParams(map);
            EventCenter.enqueueEvent(event);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendMsgToFe type = ");
            sb.append(map.get("type"));
            sb.append(", key = ");
            sb.append(map.get("key"));
            LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
        }
        ConcurrentHashMap<IActivityStatusListener, Map<String, Long>> concurrentHashMap = f;
        synchronized (concurrentHashMap) {
            Set<IActivityStatusListener> setKeySet2 = concurrentHashMap.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet2, "mStageStatusListeners.keys");
            for (IActivityStatusListener iActivityStatusListener : setKeySet2) {
                Map<String, Long> map2 = f.get(iActivityStatusListener);
                ArrayList arrayList = new ArrayList();
                if (map2 != null && (setKeySet = map2.keySet()) != null) {
                    for (String str2 : setKeySet) {
                        if (Intrinsics.areEqual(h.get(str2), Boolean.TRUE)) {
                            INSTANCE.getClass();
                            LJJIII(str2);
                            iActivityStatusListener.LIZ(e.get(str2));
                            arrayList.add(str2);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("notifyDataChange rid = ");
                            sb2.append(str2);
                            sb2.append(" , data = ");
                            Object obj = (ArrayList) e.get(str2);
                            if (obj == null) {
                                obj = "";
                            }
                            sb2.append(obj);
                            LuckyDogLogger.i("LuckyActivityStageManager", sb2.toString());
                        }
                    }
                }
                try {
                    LuckyActivityStageManager luckyActivityStageManager = INSTANCE;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("change_list", arrayList);
                    if (z) {
                        str = "settings did update";
                    } else {
                        str = "setup";
                    }
                    jSONObject.put("change_scene", str);
                    luckyActivityStageManager.getClass();
                    LJIJI("activity_data_change", jSONObject);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sta65.LuckyActivityStageManager", "nodcha", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    public final void onActivityBlockChanged(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityBlockChanged, key = ");
        sb.append(str);
        sb.append(", block = ");
        sb.append(str2);
        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0 && StringsKt__StringsJVMKt.startsWith$default(str, "lucky_block_", false, 2, null) && str2 != null && str2.length() != 0) {
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "_status_", 0, false, 6, (Object) null);
            int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "_resource_", 0, false, 6, (Object) null) + 10;
            int iLastIndexOf$default3 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "_cycle_", 0, false, 6, (Object) null);
            int iLastIndexOf$default4 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "_cycle_", 0, false, 6, (Object) null) + 7;
            if (iLastIndexOf$default != -1 && iLastIndexOf$default > 12 && iLastIndexOf$default2 != -1 && iLastIndexOf$default2 < str.length() && iLastIndexOf$default3 != -1 && iLastIndexOf$default3 < str.length() && iLastIndexOf$default4 != -1 && iLastIndexOf$default4 < str.length()) {
                String strSubstring = str.substring(12, iLastIndexOf$default);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String strSubstring2 = str.substring(iLastIndexOf$default2, iLastIndexOf$default3);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String strSubstring3 = str.substring(iLastIndexOf$default4, str.length());
                Intrinsics.checkExpressionValueIsNotNull(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onActivityBlockChanged, rid = ");
                sb2.append(strSubstring);
                sb2.append(", resourceId = ");
                sb2.append(strSubstring2);
                sb2.append(", cycleId = ");
                sb2.append(strSubstring3);
                LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb2));
                synchronized (e) {
                    ArrayList<ActivityStageBean> arrayList = e.get(strSubstring);
                    if (arrayList != null) {
                        Iterator<ActivityStageBean> it = arrayList.iterator();
                        while (it.hasNext()) {
                            ActivityStageBean next = it.next();
                            if (Intrinsics.areEqual(next.LIZIZ, strSubstring2) && Intrinsics.areEqual(next.LIZJ, strSubstring3)) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onActivityBlockChanged, change block ");
                                sb3.append(next.LJI.name());
                                sb3.append(" to ");
                                sb3.append(str2);
                                LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb3));
                                if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                                    next.LJI = LuckyActivityBlockStage.PLAYED;
                                } else if (Intrinsics.areEqual(str2, "0")) {
                                    next.LJI = LuckyActivityBlockStage.NOT_PLAY;
                                } else {
                                    next.LJI = LuckyActivityBlockStage.UNKNOWN;
                                }
                                INSTANCE.getClass();
                                LJIIL(next);
                                try {
                                    String str3 = next.LIZ;
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put(next.LIZIZ, next.LJI);
                                    jSONObject.put(str3, jSONObject2);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sta65.LuckyActivityStageManager", "onActivityBlockChanged", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance("luckydog_block_storage.prefs");
                                Integer integer = Integer.getInteger(str2, -1);
                                Intrinsics.checkExpressionValueIsNotNull(integer, "Integer.getInteger(block, -1)");
                                sharePrefHelper.setPref(str, integer.intValue());
                                return;
                            }
                        }
                    }
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("change_list", jSONObject);
                        jSONObject3.put("change_scene", "from storage");
                        LJIJI("activity_stage_change", jSONObject3);
                        return;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.api.sta65.LuckyActivityStageManager", "onActivityBlockChanged", "java/lang/Throwable", ProfileManager.VERSION);
                        return;
                    }
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onActivityBlockChanged return, statusPos = ");
            sb4.append(iLastIndexOf$default);
            sb4.append(", resourcePos = ");
            sb4.append(iLastIndexOf$default2);
            sb4.append(", cyclePosFirst = ");
            sb4.append(iLastIndexOf$default3);
            sb4.append(" , cyclePosFinished = ");
            sb4.append(iLastIndexOf$default4);
            LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb4));
        }
    }

    public static Message LJIILJJIL(long j2, ActivityStageBean activityStageBean, IActivityStatusListener iActivityStatusListener) {
        Message messageObtain = Message.obtain();
        int i2 = 1;
        messageObtain.what = 1;
        C204963151y c204963151y = new C204963151y(j2, activityStageBean, iActivityStatusListener);
        messageObtain.obj = c204963151y;
        if (j2 < 0) {
            i2 = 0;
        }
        messageObtain.arg1 = i2;
        g.add(c204963151y);
        return messageObtain;
    }

    public static void LJIL(String str, boolean z, boolean z2) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap = h;
        synchronized (concurrentHashMap) {
            if (z2 || concurrentHashMap.keySet().contains(str)) {
                concurrentHashMap.put(str, Boolean.valueOf(z));
            }
        }
    }

    public static void LJIILL(String str, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        int size;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("\n");
        Set<String> setKeySet = concurrentHashMap.keySet();
        Intrinsics.checkExpressionValueIsNotNull(setKeySet, "map.keys");
        for (String str2 : setKeySet) {
            ArrayList arrayList = (ArrayList) concurrentHashMap.get(str2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("入口: ");
            sb2.append(str2);
            sb2.append(" , 资源数: ");
            if (arrayList != null) {
                size = arrayList.size();
            } else {
                size = 0;
            }
            sb2.append(size);
            sb.append(StringBuilderCache.release(sb2));
            sb.append("\n");
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    sb.append(((ActivityStageBean) it.next()).toString());
                    sb.append("\n");
                }
            }
        }
        sb.append("兜底数据输出:\n");
        Set<String> setKeySet2 = concurrentHashMap2.keySet();
        Intrinsics.checkExpressionValueIsNotNull(setKeySet2, "default.keys");
        for (String str3 : setKeySet2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("入口: ");
            sb3.append(str3);
            sb3.append(" , 兜底数据: ");
            sb3.append((String) concurrentHashMap2.get(str3));
            sb.append(StringBuilderCache.release(sb3));
            sb.append("\n");
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("printDataALog, ");
        sb4.append((Object) sb);
        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb4));
    }

    public static boolean LJIILLIIL(String str, long j2, IActivityStatusListener iActivityStatusListener) {
        if (str != null && str.length() != 0 && iActivityStatusListener != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerActivityStatus, entryId = ");
            sb.append(str);
            sb.append(", aheadTime = ");
            sb.append(j2);
            LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
            ConcurrentHashMap<IActivityStatusListener, Map<String, Long>> concurrentHashMap = f;
            synchronized (concurrentHashMap) {
                INSTANCE.getClass();
                LJIL(str, false, true);
                if (j2 < 0) {
                    j2 = 0;
                }
                if (concurrentHashMap.containsKey(iActivityStatusListener)) {
                    Map<String, Long> map = concurrentHashMap.get(iActivityStatusListener);
                    if (map != null) {
                        map.put(str, Long.valueOf(j2));
                    }
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(str, Long.valueOf(j2));
                    concurrentHashMap.put(iActivityStatusListener, linkedHashMap);
                }
                LJIJ(iActivityStatusListener, str, j2, false);
            }
            LJIILIIL(str);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("entry_id", str);
                LJIJI("entry_register", jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sta65.LuckyActivityStageManager", "registerActivityStatus", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return !j.get();
        }
        LuckyDogLogger.d("LuckyActivityStageManager", "registerActivityStatus param is invalid");
        return false;
    }

    public static void LJIJJ(long j2, ActivityStageBean activityStageBean, IActivityStatusListener iActivityStatusListener) {
        long jLJIIIIZZ = LJIIIIZZ();
        long j3 = activityStageBean.LIZLLL - jLJIIIIZZ;
        long j4 = activityStageBean.LJ - jLJIIIIZZ;
        activityStageBean.LJIIIZ = j.get();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSchedule current_time = ");
        sb.append(jLJIIIIZZ);
        sb.append(", data = ");
        sb.append(activityStageBean);
        sb.append(", start_time = ");
        sb.append(j3);
        sb.append(", end_time = ");
        sb.append(j4);
        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
        if (j3 > j2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendSchedule, ");
            sb2.append(activityStageBean.LIZ);
            sb2.append(" resource_id = ");
            sb2.append(activityStageBean.LIZIZ);
            sb2.append(" cycle_id = ");
            sb2.append(activityStageBean.LIZJ);
            sb2.append(" handle start callback after ");
            long j5 = j3 - j2;
            sb2.append(1000 * j5);
            LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb2));
            d.sendMessageDelayed(LJIILJJIL(j2, activityStageBean, iActivityStatusListener), j5 * 1000);
        } else if (j4 > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sendSchedule,  ");
            sb3.append(activityStageBean.LIZ);
            sb3.append(" resource_id = ");
            sb3.append(activityStageBean.LIZIZ);
            sb3.append(" cycle_id = ");
            sb3.append(activityStageBean.LIZJ);
            sb3.append("  handle start callback right now");
            LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb3));
            d.sendMessage(LJIILJJIL(j2, activityStageBean, iActivityStatusListener));
        }
        if (j4 > 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("sendSchedule, ");
            sb4.append(activityStageBean.LIZ);
            sb4.append(" resource_id = ");
            sb4.append(activityStageBean.LIZIZ);
            sb4.append(" cycle_id = ");
            sb4.append(activityStageBean.LIZJ);
            sb4.append("  handle end callback after ");
            long j6 = j4 * 1000;
            sb4.append(j6);
            LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb4));
            d.sendMessageDelayed(LJIILJJIL(-1L, activityStageBean, iActivityStatusListener), j6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    public static void LJJI(ILuckyDogCommonSettingsService.Channel channel, JSONObject jSONObject, boolean z) throws JSONException {
        Object objCreateFailure;
        boolean zLJIIJJI;
        String strOptString;
        String strOptString2;
        List<AnonymousClass1526> listLIZ;
        String strLIZ;
        List<C204960151v> listLIZJ;
        String strLJ;
        String strLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync settings, isSettingsUpdate: ");
        sb.append(z);
        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
        AtomicBoolean atomicBoolean = i;
        if (atomicBoolean.get() && !z) {
            LuckyDogLogger.i("LuckyActivityStageManager", "syncSettingsStages, already init &&  settings not update");
            return;
        }
        atomicBoolean.set(true);
        try {
            objCreateFailure = (C152E) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), C152E.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sta65.LuckyActivityStageManager", "syncSettingsStages", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C152E c152e = (C152E) objCreateFailure;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("entry_items");
        ?? r4 = 0;
        if (jSONArrayOptJSONArray != null) {
            int i2 = 0;
            while (i2 < jSONArrayOptJSONArray.length()) {
                Object obj = jSONArrayOptJSONArray.get(i2);
                if (!(obj instanceof JSONObject)) {
                    obj = null;
                }
                JSONObject jSONObject2 = (JSONObject) obj;
                i2++;
                if (jSONObject2 == null) {
                    break;
                }
                String strOptString3 = jSONObject2.optString("entry_id");
                JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("resource_items");
                if (jSONArrayOptJSONArray2 == null) {
                    break;
                }
                int i3 = 0;
                while (i3 < jSONArrayOptJSONArray2.length()) {
                    Object obj2 = jSONArrayOptJSONArray2.get(i3);
                    if (!(obj2 instanceof JSONObject)) {
                        obj2 = null;
                    }
                    JSONObject jSONObject3 = (JSONObject) obj2;
                    i3++;
                    if (jSONObject3 != null) {
                        strOptString = jSONObject3.optString("resource_id", "");
                        strOptString2 = jSONObject3.optString("cycle_id", "");
                    } else {
                        strOptString = null;
                        strOptString2 = null;
                    }
                    int iOptInt = -1;
                    if (jSONObject3 != null) {
                        iOptInt = jSONObject3.optInt("bk", -1);
                    }
                    if (c152e != null && (listLIZ = c152e.LIZ()) != null) {
                        for (AnonymousClass1526 anonymousClass1526 : listLIZ) {
                            if (anonymousClass1526 != null) {
                                strLIZ = anonymousClass1526.LIZ();
                            } else {
                                strLIZ = null;
                            }
                            if (!(!Intrinsics.areEqual(strLIZ, strOptString3)) && anonymousClass1526 != null && (listLIZJ = anonymousClass1526.LIZJ()) != null) {
                                for (C204960151v c204960151v : listLIZJ) {
                                    if (c204960151v != null) {
                                        strLJ = c204960151v.LJ();
                                    } else {
                                        strLJ = null;
                                    }
                                    if (Intrinsics.areEqual(strLJ, strOptString)) {
                                        if (c204960151v != null) {
                                            strLIZIZ = c204960151v.LIZIZ();
                                        } else {
                                            strLIZIZ = null;
                                        }
                                        if (Intrinsics.areEqual(strLIZIZ, strOptString2) && c204960151v != null) {
                                            c204960151v.LJIIIIZZ(iOptInt);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        LJIJJLI(false);
        f8129m.set(false);
        synchronized (e) {
            LuckyActivityStageManager luckyActivityStageManager = INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("before ");
            sb2.append(channel);
            sb2.append(" merge: ");
            String strRelease = StringBuilderCache.release(sb2);
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(e);
            ConcurrentHashMap<String, String> concurrentHashMap2 = l;
            ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap(concurrentHashMap2);
            luckyActivityStageManager.getClass();
            LJIILL(strRelease, concurrentHashMap, concurrentHashMap3);
            ConcurrentHashMap concurrentHashMap4 = new ConcurrentHashMap(e);
            if (channel == ILuckyDogCommonSettingsService.Channel.POLL) {
                zLJIIJJI = LJJIIJ(c152e);
            } else {
                zLJIIJJI = LJIIJJI(c152e);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("after ");
            sb3.append(channel);
            sb3.append(" merge: ");
            LJIILL(StringBuilderCache.release(sb3), new ConcurrentHashMap(e), new ConcurrentHashMap(concurrentHashMap2));
            if (LJJII(concurrentHashMap4, e) || zLJIIJJI) {
                r4 = 1;
            }
            if (channel == ILuckyDogCommonSettingsService.Channel.DYNAMIC) {
                JSONObject jSONObjectLJFF = LJFF(concurrentHashMap4);
                JSONObject jSONObjectLJFF2 = LJFF(e);
                try {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("has_diff", (int) r4);
                    jSONObject4.put("new_data", jSONObjectLJFF2);
                    jSONObject4.put("old_data", jSONObjectLJFF);
                    LJIJI("dynamic_settings_merge", jSONObject4);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.api.sta65.LuckyActivityStageManager", "syncSettingsStages", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (z && r4 != 0) {
                    LuckyActivityStageManager luckyActivityStageManager2 = INSTANCE;
                    ConcurrentHashMap<String, ArrayList<ActivityStageBean>> concurrentHashMap5 = e;
                    luckyActivityStageManager2.getClass();
                    LIZIZ(concurrentHashMap5);
                }
            } else if (z) {
                LuckyActivityStageManager luckyActivityStageManager22 = INSTANCE;
                ConcurrentHashMap<String, ArrayList<ActivityStageBean>> concurrentHashMap52 = e;
                luckyActivityStageManager22.getClass();
                LIZIZ(concurrentHashMap52);
            }
        }
        ConcurrentHashMap concurrentHashMap6 = new ConcurrentHashMap(h);
        StringBuilder sb4 = new StringBuilder();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("整体数据是否变更: ");
        sb5.append((boolean) r4);
        sb4.append(StringBuilderCache.release(sb5));
        sb4.append("\n");
        Set<String> setKeySet = concurrentHashMap6.keySet();
        Intrinsics.checkExpressionValueIsNotNull(setKeySet, "map.keys");
        for (String str : setKeySet) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("入口: ");
            sb6.append(str);
            sb6.append(" , 数据变更(true为变更): ");
            sb6.append(concurrentHashMap6.get(str));
            sb4.append(StringBuilderCache.release(sb6));
            sb4.append("\n");
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("printChangeStatus, ");
        sb7.append((Object) sb4);
        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb7));
        if (z) {
            if (r4 != 0) {
                LJIIIZ();
            } else {
                return;
            }
        } else if (r4 == 0) {
            return;
        }
        LJIIZILJ(channel, z);
    }

    public static LuckyActivityBlockStage LIZLLL(Integer num, String str, String str2, String str3) {
        int iIntValue;
        int pref = -1;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        LuckyActivityBlockStage luckyActivityBlockStage = LuckyActivityBlockStage.PLAYED;
        if (iIntValue != luckyActivityBlockStage.getValue()) {
            int value = LuckyActivityBlockStage.UNKNOWN.getValue();
            boolean zContains = false;
            if (str2.length() > 0 && str3.length() > 0) {
                SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance("luckydog_block_storage.prefs");
                LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                String secUid = luckyDogApiConfigManager.getSecUid();
                if (secUid == null || secUid.length() == 0) {
                    secUid = luckyDogApiConfigManager.getUserId();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lucky_block_");
                sb.append(str);
                sb.append("_status_");
                sb.append(secUid);
                sb.append("_resource_");
                sb.append(str2);
                sb.append("_cycle_");
                sb.append(str3);
                String strRelease = StringBuilderCache.release(sb);
                SharedPreferences sharedPreferences = sharePrefHelper.LIZ;
                if (sharedPreferences != null) {
                    zContains = sharedPreferences.contains(strRelease);
                }
                if (!zContains) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getStorageData, no key = ");
                    sb2.append(strRelease);
                    LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb2));
                } else {
                    pref = sharePrefHelper.getPref(strRelease, -1);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getStorageData, data = ");
                    sb3.append(pref);
                    LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb3));
                }
                value = pref;
            }
            if (value >= iIntValue) {
                iIntValue = value;
            }
        }
        if (iIntValue != luckyActivityBlockStage.getValue()) {
            LuckyActivityBlockStage luckyActivityBlockStage2 = LuckyActivityBlockStage.NOT_PLAY;
            if (iIntValue != luckyActivityBlockStage2.getValue()) {
                return LuckyActivityBlockStage.UNKNOWN;
            }
            return luckyActivityBlockStage2;
        }
        return luckyActivityBlockStage;
    }

    public static void LJIJ(IActivityStatusListener iActivityStatusListener, String str, long j2, boolean z) {
        String str2;
        ArrayList<ActivityStageBean> arrayList;
        if (C204946151h.LIZ() && !i.get()) {
            LuckyDogLogger.i("LuckyActivityStageManager", "enable app launch optimize, try init dynamic settings from local in scheduleStageChanged");
            LJIIJ();
        }
        JSONObject jSONObject = new JSONObject();
        synchronized (e) {
            Set<String> setKeySet = e.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet, "mSettingsStageMap.keys");
            for (String str3 : setKeySet) {
                if (Intrinsics.areEqual(str, str3) && (arrayList = e.get(str3)) != null) {
                    Iterator<ActivityStageBean> it = arrayList.iterator();
                    while (it.hasNext()) {
                        ActivityStageBean next = it.next();
                        INSTANCE.getClass();
                        LJIJJ(j2, next, iActivityStatusListener);
                        LIZ(next, iActivityStatusListener);
                        try {
                            String str4 = next.LIZ;
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(next.LIZIZ, next.LJI);
                            jSONObject.put(str4, jSONObject2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sta65.LuckyActivityStageManager", "scheduleStageChanged", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            }
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("change_list", jSONObject);
            if (z) {
                str2 = "settings did update";
            } else {
                str2 = MiPushClient.COMMAND_REGISTER;
            }
            jSONObject3.put("change_scene", str2);
            LJIJI("activity_stage_change", jSONObject3);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.api.sta65.LuckyActivityStageManager", "scheduleStageChanged", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
