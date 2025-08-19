package com.bytedance.ug.sdk.luckydog.task;

import X.C1127650fLE;
import X.C20465214vn;
import X.C20475814xV;
import X.C20483214yh;
import X.InterfaceC20481514yQ;
import X.InterfaceC20483814yn;
import X.RunnableC20484714yw;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.LuckyDogSchemaBean;
import com.bytedance.ug.sdk.luckydog.api.model.SchemaAckType;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantModel;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.bytedance.ug.sdk.luckydog.task.pendant.LuckyDogPendantManager;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class AppActivateTimerManager {
    public final AtomicInteger LIZ;
    public final AtomicInteger LIZIZ;
    public volatile boolean LIZJ;
    public volatile int LIZLLL;
    public volatile int LJ;
    public Set<String> LJFF;
    public volatile int LJI;
    public volatile Map<String, Integer> LJII;
    public volatile Gson LJIIIIZZ;
    public String LJIIIZ;
    public LuckyDogSchemaBean LJIIJ;

    public static AppActivateTimerManager getInstance() {
        return C20483214yh.LIZ;
    }

    public final void LIZLLL() {
        TransmitHandler transmitHandler = C20465214vn.LIZ;
        SharePrefHelper.getInstance("luckydog_task_union.prefs").setPref("key_save_date", new SimpleDateFormat("yyyy-MM-dd").format(new Date(TimeManager.inst().getCurrentTimeStamp())));
        SharePrefHelper.getInstance("luckydog_task_union.prefs").setPref("key_usage_time", this.LIZ.get());
        SharePrefHelper.getInstance("luckydog_task_union.prefs").setPref("key_read_time", this.LIZIZ.get());
        try {
            SharePrefHelper.getInstance("luckydog_task_union.prefs").setPref("key_scene_time", GsonProtectorUtils.toJson(this.LJIIIIZZ, this.LJII));
        } catch (JsonIOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.AppActivateTimerManager", "saveDurationToSp", "com/google/gson/JsonIOException", ProfileManager.VERSION);
            LuckyDogLogger.e("AppActivateTimerManager", e.getMessage());
        }
    }

    public AppActivateTimerManager() {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.LIZ = atomicInteger;
        AtomicInteger atomicInteger2 = new AtomicInteger(0);
        this.LIZIZ = atomicInteger2;
        this.LIZLLL = 60;
        this.LJ = 30;
        this.LJFF = new HashSet();
        this.LJII = new ConcurrentHashMap();
        this.LJIIIIZZ = new Gson();
        LuckyDogLogger.d("AppActivateTimerManager", "AppActivateTimerManager() on call");
        TransmitHandler transmitHandler = C20465214vn.LIZ;
        String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date(TimeManager.inst().getCurrentTimeStamp()));
        if (!TextUtils.isEmpty(str) && str.equals(SharePrefHelper.getInstance("luckydog_task_union.prefs").getPref("key_save_date", ""))) {
            atomicInteger.set(SharePrefHelper.getInstance("luckydog_task_union.prefs").getPref("key_usage_time", 0));
            atomicInteger2.set(SharePrefHelper.getInstance("luckydog_task_union.prefs").getPref("key_read_time", 0));
            this.LJI = SharePrefHelper.getInstance("luckydog_task_union.prefs").getPref("key_request_fail_count", 0);
            try {
                this.LJII = (Map) this.LJIIIIZZ.fromJson(SharePrefHelper.getInstance("luckydog_task_union.prefs").getPref("key_scene_time", "{}"), new TypeToken<HashMap<String, Integer>>() { // from class: X.01mG
                }.getType());
                if (this.LJII == null) {
                    this.LJII = new HashMap();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.AppActivateTimerManager", "<i", "java/lang/Exception", ProfileManager.VERSION);
                LuckyDogLogger.e("AppActivateTimerManager", e.getMessage());
            }
        }
        this.LJFF = C20465214vn.LIZJ();
    }

    public String getLocalTime() throws JSONException {
        List list;
        String strValueOf;
        List list2 = null;
        try {
            ILuckyDogSettingsService iLuckyDogSettingsService = (ILuckyDogSettingsService) ABServiceManager.get(ILuckyDogSettingsService.class);
            if (iLuckyDogSettingsService != null) {
                Object settingsByKey = iLuckyDogSettingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.scene_time_infos");
                int appId = LuckyDogApiConfigManager.INSTANCE.getAppId();
                if (settingsByKey instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) settingsByKey;
                    for (int i = 0; i < jSONArray.length(); i++) {
                        Object obj = jSONArray.get(i);
                        if (obj instanceof JSONObject) {
                            JSONObject jSONObject = (JSONObject) obj;
                            if (jSONObject.optInt(Constants.APP_ID) == appId) {
                                list = (List) this.LJIIIIZZ.fromJson(jSONObject.optJSONArray("scenes").toString(), new TypeToken<List<String>>() { // from class: X.089l
                                }.getType());
                                try {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("fusion settings replace mark: addScenesParams, scenes ");
                                    sb.append(list);
                                    LuckyDogLogger.d("AppActivateTimerManager", StringBuilderCache.release(sb));
                                    list2 = list;
                                } catch (Exception e) {
                                    e = e;
                                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.AppActivateTimerManager", "getLocalTime", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("exception when get scenes list ");
                                    sb2.append(e);
                                    LuckyDogLogger.e("AppActivateTimerManager", StringBuilderCache.release(sb2));
                                    strValueOf = "";
                                    list2 = list;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("usage_time = ");
                                    sb3.append(this.LIZ);
                                    sb3.append("\nread_time = ");
                                    sb3.append(this.LIZIZ);
                                    sb3.append("\n");
                                    sb3.append(this.LJII);
                                    sb3.append("\ncross_tokens = ");
                                    sb3.append(this.LJFF);
                                    sb3.append("\nsettings_scene_time_infos = ");
                                    sb3.append(list2);
                                    sb3.append("\n pendantModel = ");
                                    sb3.append(strValueOf);
                                    return StringBuilderCache.release(sb3);
                                }
                            }
                        }
                    }
                }
            }
            LuckyDogPendantManager.p.getClass();
            strValueOf = String.valueOf(LuckyDogPendantManager.a);
        } catch (Exception e2) {
            e = e2;
            list = list2;
        }
        StringBuilder sb32 = StringBuilderCache.get();
        sb32.append("usage_time = ");
        sb32.append(this.LIZ);
        sb32.append("\nread_time = ");
        sb32.append(this.LIZIZ);
        sb32.append("\n");
        sb32.append(this.LJII);
        sb32.append("\ncross_tokens = ");
        sb32.append(this.LJFF);
        sb32.append("\nsettings_scene_time_infos = ");
        sb32.append(list2);
        sb32.append("\n pendantModel = ");
        sb32.append(strValueOf);
        return StringBuilderCache.release(sb32);
    }

    public final void LIZJ(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            HashSet hashSet = new HashSet();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    String string = jSONArray.get(i).toString();
                    if (!TextUtils.isEmpty(string)) {
                        hashSet.add(string);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.AppActivateTimerManager", "deleteCrossTokens", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (hashSet.size() > 0) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    this.LJFF.remove(it.next());
                }
                C20465214vn.LIZLLL(this.LJFF);
            }
        }
    }

    public synchronized void checkUpload(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkUpload(), checkInterval = ");
        sb.append(z);
        sb.append("mHadUsageDurationSec = ");
        sb.append(this.LIZ);
        sb.append("mHadReadDurationSec = ");
        sb.append(this.LIZIZ);
        LuckyDogLogger.d("AppActivateTimerManager", StringBuilderCache.release(sb));
        if (this.LIZJ) {
            return;
        }
        if (!z || this.LIZ.get() >= this.LIZLLL * (this.LJI + 1) || this.LIZIZ.get() >= this.LJ * (this.LJI + 1)) {
            LJI(false);
        }
    }

    public final void LJI(final boolean z) throws JSONException {
        if (C20475814xV.LIZ()) {
            LuckyDogLogger.i("AppActivateTimerManager", "uploadTime() 为新的逻辑，这里return");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("err_code", 100);
                jSONObject.put("err_msg", "uploadTime");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "sendNewTimerErrorEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            LuckyDogAppLog.onAppLogEvent("ug_sdk_luckydog_new_timer_error", jSONObject);
            return;
        }
        if (C20465214vn.LIZIZ) {
            this.LJFF = C20465214vn.LIZJ();
        }
        JSONArray jSONArrayLIZIZ = C20465214vn.LIZIZ(this.LJFF);
        boolean z2 = false;
        for (int i = 0; i < jSONArrayLIZIZ.length(); i++) {
            try {
                String string = JSONArrayProtectorUtils.getString(jSONArrayLIZIZ, i);
                if ("ack_count_type".equals(SharePrefHelper.getInstance().getPref(string, "ack_time_type"))) {
                    this.LJFF.remove(string);
                    z2 = true;
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.ta.AppActivateTimerManager", "uploadTime", "org/json/JSONException", ProfileManager.VERSION);
                LuckyDogLogger.e("AppActivateTimerManager", e2.getMessage());
            }
        }
        LuckyDogSchemaBean luckyDogSchemaBean = this.LJIIJ;
        if ((luckyDogSchemaBean != null && luckyDogSchemaBean.LJ == SchemaAckType.ACK_COUNT) || z2) {
            LuckyDogLogger.i("AppActivateTimerManager", "uploadTime() 为计次逻辑");
        }
        this.LIZJ = true;
        LuckyDogLogger.d("AppActivateTimerManager", "uploadTime() called");
        final JSONObject jSONObject2 = new JSONObject();
        LuckyDogApiConfigManager.INSTANCE.execute(new Runnable() { // from class: X.14xZ
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:24:0x00f4 A[Catch: all -> 0x012a, LOOP:0: B:22:0x00ee->B:24:0x00f4, LOOP_END, TryCatch #0 {all -> 0x012a, blocks: (B:21:0x00ea, B:22:0x00ee, B:24:0x00f4, B:25:0x0104, B:29:0x010b), top: B:46:0x00ea }] */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0108  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x010a  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x0174  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x0193  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 408
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC20476214xZ.run():void");
            }
        });
    }

    public final void LJFF(JSONObject jSONObject) {
        PendantModel pendantModelConvert;
        if (jSONObject == null) {
            return;
        }
        String strLIZ = C20465214vn.LIZ(this.LJFF);
        if (TextUtils.isEmpty(strLIZ)) {
            LuckyDogPendantManager luckyDogPendantManager = LuckyDogPendantManager.p;
            if (luckyDogPendantManager.isInit()) {
                luckyDogPendantManager.LIZLLL();
                LuckyDogLogger.d("AppActivateTimerManager", "updatePendantState crossTokenStr isEmpty");
                Context appContext = LuckyDogApiConfigManager.INSTANCE.getAppContext();
                if (appContext != null && LifecycleSDK.isAppForeground()) {
                    ToastUtil.showToast(appContext, appContext.getString(R.string.__res_0x7f11560b));
                }
            }
        }
        LuckyDogPendantManager luckyDogPendantManager2 = LuckyDogPendantManager.p;
        luckyDogPendantManager2.getClass();
        if (!LuckyDogPendantManager.LJIJJ(strLIZ) && (pendantModelConvert = PendantModel.Companion.convert(strLIZ, this.LJIIIZ, jSONObject)) != null) {
            if (!LuckyDogPendantManager.e) {
                LuckyDogPendantManager.e = true;
                if (LuckyDogPendantManager.i) {
                    LuckyDogPendantManager.i = false;
                    luckyDogPendantManager2.LIZIZ(LuckyDogPendantManager.j, LuckyDogPendantManager.k);
                }
            }
            if (LuckyDogPendantManager.LJIJJ(pendantModelConvert.getCrossToken())) {
                LuckyDogLogger.i("LuckyDogPendantManager", "initPendant isInit");
            } else {
                luckyDogPendantManager2.LIZLLL();
                if (!(!Intrinsics.areEqual(pendantModelConvert.getEnable(), Boolean.TRUE)) && pendantModelConvert.getAckedTs() < pendantModelConvert.getTargetTs()) {
                    LuckyDogPendantManager.a = pendantModelConvert;
                    RunnableC20484714yw runnableC20484714yw = LuckyDogPendantManager.d;
                    if (runnableC20484714yw != null) {
                        LuckyDogLogger.i("LuckyDogPendantManager", "initPendant pendingShowPendantRunnable");
                        LuckyDogPendantManager.c.post(runnableC20484714yw);
                    }
                    LuckyDogPendantManager.d = null;
                    LuckyDogLogger.i("LuckyDogPendantManager", "tryInit() LuckyDogPendantManager called; 触发内部init方法执行");
                    C1127650fLE.LIZIZ(InterfaceC20481514yQ.class, LuckyDogPendantManager.h);
                    InterfaceC20481514yQ interfaceC20481514yQ = (InterfaceC20481514yQ) C1127650fLE.LIZ(InterfaceC20481514yQ.class);
                    if (interfaceC20481514yQ != null) {
                        interfaceC20481514yQ.LIZIZ(luckyDogPendantManager2);
                    }
                    LuckyDogPendantManager.n.set(true);
                    if (LuckyDogPendantManager.f8135m) {
                        LuckyDogLogger.i("LuckyDogPendantManager", "registerPendantExclusionListener reShowPendant");
                        InterfaceC20483814yn interfaceC20483814yn = LuckyDogPendantManager.l;
                        if (interfaceC20483814yn != null) {
                            interfaceC20483814yn.LIZ();
                        }
                        LuckyDogPendantManager.f8135m = false;
                        LuckyDogPendantManager.l = null;
                    }
                    LuckyDogLogger.i("LuckyDogPendantManager", "initPendant return");
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initPendant enable = ");
                    sb.append(pendantModelConvert.getEnable());
                    sb.append(", leftTs = ");
                    sb.append(pendantModelConvert.getTargetTs() - pendantModelConvert.getAckedTs());
                    LuckyDogLogger.i("LuckyDogPendantManager", StringBuilderCache.release(sb));
                    LuckyDogPendantManager.e = false;
                }
            }
        }
        if (!LifecycleSDK.isAppForeground()) {
            Integer ackedTime = PendantModel.Companion.getAckedTime(jSONObject);
            if (ackedTime != null) {
                luckyDogPendantManager2.LJJIFFI(ackedTime.intValue());
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updatePendantState isAppForeground updatePendantAckedTime ");
            sb2.append(ackedTime);
            LuckyDogLogger.d("AppActivateTimerManager", StringBuilderCache.release(sb2));
        }
    }

    public final void LIZ(Map<String, Integer> map, JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        try {
            HashMap map2 = (HashMap) map;
            if (!map2.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                ILuckyDogCommonSettingsService iLuckyDogCommonSettingsService = (ILuckyDogCommonSettingsService) ABServiceManager.get(ILuckyDogSettingsService.class);
                List list = null;
                if (iLuckyDogCommonSettingsService != null) {
                    Object settingsByKey = iLuckyDogCommonSettingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.scene_time_infos");
                    if (settingsByKey instanceof JSONArray) {
                        JSONArray jSONArray2 = (JSONArray) settingsByKey;
                        for (int i = 0; i < jSONArray2.length(); i++) {
                            Object obj = jSONArray2.get(i);
                            if (obj instanceof JSONObject) {
                                JSONObject jSONObject2 = (JSONObject) obj;
                                if (jSONObject2.optInt(Constants.APP_ID) == LuckyDogApiConfigManager.INSTANCE.getAppId() && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("scenes")) != null) {
                                    list = (List) GsonProtectorUtils.fromJson(this.LJIIIIZZ, jSONArrayOptJSONArray.toString(), new TypeToken<List<String>>() { // from class: X.089k
                                    }.getType());
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("fusion settings replace mark: addScenesParams, scenes ");
                                    sb.append(list);
                                    LuckyDogLogger.d("AppActivateTimerManager", StringBuilderCache.release(sb));
                                }
                            }
                        }
                    }
                }
                for (Object obj2 : map2.keySet()) {
                    if (list == null || list.contains(obj2)) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("scene_id", obj2);
                        jSONObject3.put("scene_time", map2.get(obj2));
                        jSONArray.put(jSONObject3);
                    }
                }
                jSONObject.put("scenes", jSONArray);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.AppActivateTimerManager", "addScenesParams", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogLogger.e("AppActivateTimerManager", e.getMessage());
        }
    }

    public final void LIZIZ(int i, int i2, Map<String, Integer> map) {
        Integer num;
        int iIntValue;
        Integer num2;
        this.LIZ.getAndAdd(-i);
        this.LIZIZ.getAndAdd(-i2);
        if (this.LIZIZ.get() < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearUploadTime mHadReadDurationSec != null, duration = ");
            sb.append(this.LIZIZ.get());
            LuckyDogLogger.d("AppActivateTimerManager", StringBuilderCache.release(sb));
            this.LIZIZ.set(0);
        }
        if (this.LIZ.get() < 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("clearUploadTime mHadUsageDurationSec != null, duration = ");
            sb2.append(this.LIZ.get());
            LuckyDogLogger.d("AppActivateTimerManager", StringBuilderCache.release(sb2));
            this.LIZ.set(0);
        }
        HashMap map2 = (HashMap) map;
        for (String str : map2.keySet()) {
            if (!TextUtils.isEmpty(str) && (num = (Integer) map2.get(str)) != null && num.intValue() > 0) {
                if (this.LJII.containsKey(str) && (num2 = this.LJII.get(str)) != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
                }
                int iIntValue2 = iIntValue - num.intValue();
                if (iIntValue2 < 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("clearUploadTime sceneMap newDuration != null, scene =");
                    sb3.append(str);
                    sb3.append("duration = ");
                    sb3.append(iIntValue2);
                    LuckyDogLogger.d("AppActivateTimerManager", StringBuilderCache.release(sb3));
                    iIntValue2 = 0;
                }
                this.LJII.put(str, Integer.valueOf(iIntValue2));
            }
        }
    }

    public final void LJ(int i, int i2, Map<String, Integer> map, boolean z) {
        String sceneId;
        int ackedTs;
        Integer num;
        Integer num2;
        int iIntValue;
        Integer num3;
        this.LIZ.getAndAdd(i);
        this.LIZIZ.getAndAdd(i2);
        if (map != null) {
            for (String str : map.keySet()) {
                if (!TextUtils.isEmpty(str) && (num2 = map.get(str)) != null && num2.intValue() > 0) {
                    if (this.LJII.containsKey(str) && (num3 = this.LJII.get(str)) != null) {
                        iIntValue = num3.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    this.LJII.put(str, Integer.valueOf(iIntValue + num2.intValue()));
                }
            }
        }
        if (z) {
            LIZLLL();
        }
        checkUpload(true);
        LuckyDogPendantManager luckyDogPendantManager = LuckyDogPendantManager.p;
        if (luckyDogPendantManager.isInit()) {
            PendantModel pendantModel = LuckyDogPendantManager.a;
            if (pendantModel != null) {
                sceneId = pendantModel.getSceneId();
            } else {
                sceneId = null;
            }
            if (!TextUtils.isEmpty(sceneId)) {
                if (map != null && (num = map.get(sceneId)) != null) {
                    i2 = num.intValue();
                } else {
                    return;
                }
            }
            if (i2 != 0) {
                PendantModel pendantModel2 = LuckyDogPendantManager.a;
                if (pendantModel2 != null) {
                    ackedTs = pendantModel2.getAckedTs();
                } else {
                    ackedTs = -1;
                }
                luckyDogPendantManager.LJJIFFI(ackedTs + i2);
            }
        }
    }
}
