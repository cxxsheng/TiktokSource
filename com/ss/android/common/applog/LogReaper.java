package com.ss.android.common.applog;

import X.AbstractC21653119hu;
import X.C0HTH;
import X.C0I8S;
import X.C20469114wQ;
import X.C20469814wX;
import X.C20470014wZ;
import X.C21650519hU;
import X.C21650819hX;
import X.C21651919hi;
import X.C21652019hj;
import X.C21654219i5;
import X.C21654319i6;
import X.C21654419i7;
import X.C21654819iB;
import X.C21654919iC;
import X.C21655019iD;
import X.C21657219iZ;
import X.C21657319ia;
import X.C21660719j8;
import X.C21661019jB;
import X.C21667519kE;
import X.C446830HXi;
import X.C465930I8u;
import X.C466210I9w;
import X.C823290WBg;
import X.InterfaceC21654719iA;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.applog.monitor.exception.ExceptionScene;
import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class LogReaper extends TransmitThread {
    public static volatile long K = 5;
    public static boolean L = true;
    public static final CopyOnWriteArrayList<InterfaceC21654719iA> M = new CopyOnWriteArrayList<>();
    public C21650819hX A;
    public volatile long B;
    public long C;
    public final AtomicLong D;
    public volatile long E;
    public int F;
    public volatile JSONObject G;
    public final ConcurrentHashMap<String, String> H;
    public final ConcurrentHashMap<String, String> I;

    /* renamed from: J, reason: collision with root package name */
    public final C21654219i5 f8340J;
    public CallbackRunnable _d_p;
    public final LinkedList<AbstractC21653119hu> mQueue;
    public final SimpleDateFormat u;
    public final Context v;
    public final C823290WBg w;
    public final AtomicBoolean x;
    public long y;
    public long z;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LJFF();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final synchronized void LJII() {
        C466210I9w.LIZIZ(this.w);
    }

    public final boolean LJI() {
        try {
            return !StringUtils.isEmpty(this.w.optString("device_id", ""));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.log2", "exi1did", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        r0 = r19.D.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        if (r0 >= com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings.DEFAULT) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (r0 > 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        r11 = r19.A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        if (r11 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        if (r11.LJII != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        r4 = r11.LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005b, code lost:
    
        r2 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        if (r0 <= 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        if (r4 <= 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
    
        if ((r2 - r19.C) <= r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0075, code lost:
    
        if (com.bytedance.common.utility.NetworkUtils.isNetworkAvailable(r19.v) == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        r19.C = r2;
        LJIILL(r11, null, true, 0, false, com.ss.android.common.applog.AppLog.isBatchEventFlushEnabled(), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0089, code lost:
    
        if (LJIIL() == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008f, code lost:
    
        if (com.ss.android.common.applog.AppLog.getLogRecoverySwitch() == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0098, code lost:
    
        if (r7 < com.ss.android.common.applog.LogReaper.K) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009a, code lost:
    
        r19.y = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a2, code lost:
    
        X.C21657319ia.LIZ.LJ(com.bytedance.applog.monitor.v3.StatsCountKeys.NO_NETWORK_COUNT, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00aa, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ad, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b0, code lost:
    
        r0 = com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings.DEFAULT;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.LogReaper.LJFF():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIL() {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.LogReaper.LJIIL():boolean");
    }

    public void setBatchEventInterval(long j) {
        this.E = j;
        this.D.set(j);
    }

    public static List<String> LJIIIZ(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("terminate");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String strOptString = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i).optString("session_id", "");
                        if (!TextUtils.isEmpty(strOptString)) {
                            arrayList.add(strOptString);
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.log2", "gtersesidfd", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return arrayList;
    }

    public final synchronized void LJIIZILJ(JSONObject jSONObject) {
        try {
            for (String str : C465930I8u.LIZ) {
                this.w.put(str, jSONObject.opt(str));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.log2", "uhea", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJIJ(C21650819hX c21650819hX) {
        if (AppLog.isFixSessionLost() && c21650819hX == null) {
            return;
        }
        this.A = c21650819hX;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.v, C0I8S.LIZ, 0);
        this.B = sharedPreferences.getLong("latest_forground_session_time", 0L);
        if (c21650819hX != null && !c21650819hX.LJII) {
            this.B = c21650819hX.LIZJ;
            sharedPreferences.edit().putLong("latest_forground_session_time", this.B).apply();
        }
    }

    public static List<Long> LJIIIIZZ(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("event_v3");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        arrayList.add(Long.valueOf(JSONObjectProtectorUtils.getLong(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i), "tea_event_index")));
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("event");
                if (jSONArrayOptJSONArray2 != null) {
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        arrayList.add(Long.valueOf(JSONObjectProtectorUtils.getLong(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, i2), "tea_event_index")));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.log2", "gtea1eindfd", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return arrayList;
    }

    public final synchronized void LJIIJJI(AbstractC21653119hu abstractC21653119hu) {
        C21661019jB c21661019jB;
        if (AppLog.isTouristMode() && !AppLog.isEnableEventInTouristMode()) {
            C20469814wX.LIZJ.LJI(ExceptionScene.DataUpload);
            return;
        }
        if (abstractC21653119hu instanceof C21652019hj) {
            C21652019hj c21652019hj = (C21652019hj) abstractC21653119hu;
            if (c21652019hj.LJI) {
                return;
            }
            DBHelper.getInstance(this.v).insertEventWithCache(null);
            DBHelper.getInstance(this.v).insertMiscLogWithCache(null);
            if (c21652019hj.LJ) {
                LJIILL(c21652019hj.LIZ, null, true, c21652019hj.LIZLLL, false, true, c21652019hj.LJFF);
            } else {
                LJIILL(c21652019hj.LIZ, c21652019hj.LIZIZ, c21652019hj.LIZJ, c21652019hj.LIZLLL, true, false, false);
                LJIJ(c21652019hj.LIZIZ);
                this.C = System.currentTimeMillis();
            }
        } else if (abstractC21653119hu instanceof C21651919hi) {
            C21651919hi c21651919hi = (C21651919hi) abstractC21653119hu;
            LIZLLL(c21651919hi.LIZIZ, c21651919hi.LIZ);
        } else if ((abstractC21653119hu instanceof C21654819iB) && (c21661019jB = ((C21654819iB) abstractC21653119hu).LIZ) != null) {
            JSONObject jSONObject = new JSONObject();
            C466210I9w.LIZ(this.w, jSONObject);
            Pair<Long, String> pairLIZIZ = C21660719j8.LIZ(this.v).LIZIZ(c21661019jB, jSONObject);
            if (pairLIZIZ != null) {
                long jLongValue = ((Long) pairLIZIZ.first).longValue();
                String str = (String) pairLIZIZ.second;
                if (jLongValue > 0) {
                    LJIILLIIL(jLongValue, str);
                }
            }
        }
    }

    public final boolean LJ(C21654919iC c21654919iC) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        long time;
        Date date;
        try {
            C0HTH.LIZ("TerminateEventReport", "[checkHistoryTerminate]");
            try {
                JSONObject jSONObject = new JSONObject(new C21655019iD(c21654919iC).LIZ.LIZIZ);
                if (!jSONObject.isNull("terminate")) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("terminate");
                    C0HTH.LIZ("TerminateEventReport", "[checkHistoryTerminate]find terminate event:" + jSONArrayOptJSONArray2);
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    if (jSONArrayOptJSONArray2 != null) {
                        long j = -1;
                        for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                            try {
                                String string = JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, i), "datetime");
                                if (!TextUtils.isEmpty(string) && (date = simpleDateFormat.parse(string)) != null) {
                                    long time2 = date.getTime();
                                    if (time2 > j) {
                                        j = time2;
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.log2", "com_ss_android_common_applog_LogReaper_com_bytedance_alliance_lancet_AllianceTerminateEventReportLancet_checkHistoryTerminate", "java/lang/Throwable", ProfileManager.VERSION);
                                C0HTH.LIZIZ("TerminateEventReport", "[checkHistoryTerminate]error when parse terminate timestamp:" + th.getLocalizedMessage());
                            }
                        }
                        if (j != -1) {
                            C0HTH.LIZ("TerminateEventReport", "[checkHistoryTerminate]terminateEventTimeStamp:" + j);
                            if (!ExploreServiceImpl.LJIIJ().LIZ(j)) {
                                C0HTH.LIZ("TerminateEventReport", "[checkHistoryTerminate] not intercept terminate event because pre launch");
                                return true;
                            }
                        }
                    }
                }
                if (C446830HXi.LIZ()) {
                    if (jSONObject.isNull("terminate")) {
                        C0HTH.LIZ("TerminateEventReport", "[checkHistoryTerminate] cur pack is not terminate,return true");
                        return true;
                    }
                    C0HTH.LIZ("TerminateEventReport", "[checkHistoryTerminate]find terminate event:" + jSONObject);
                    JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("terminate");
                    if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                        if (jSONArrayOptJSONArray3.optJSONObject(0) == null) {
                            C0HTH.LIZ("TerminateEventReport", "[checkHistoryTerminate] cur terminate pack is null,return true");
                            return true;
                        }
                        C0HTH.LIZ("TerminateEventReport", "[checkHistoryTerminate]disableReportAppLogEvent is true,return false to disable terminate event");
                        return false;
                    }
                    C0HTH.LIZ("TerminateEventReport", "[checkHistoryTerminate] cur terminate pack is empty,return true");
                    return true;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.log2", "com_ss_android_common_applog_LogReaper_com_bytedance_alliance_lancet_AllianceTerminateEventReportLancet_checkHistoryTerminate", "org/json/JSONException", ProfileManager.VERSION);
                return true;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.com.app1.log2", "com_ss_android_common_applog_LogReaper_com_bytedance_alliance_lancet_AllianceTerminateEventReportLancet_checkHistoryTerminate", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("TerminateEventReport", "checkHistoryTerminate ", th2);
        }
        C0HTH.LIZ("TerminateEventReport", "[checkHistoryTerminate]disableReportAppLogEvent is false,return Origin.call()");
        String str = this.u.format(new Date(System.currentTimeMillis()));
        if (!str.equals(this.u.format(Long.valueOf(this.B))) && !TextUtils.isEmpty(c21654919iC.LIZIZ)) {
            try {
                JSONObject jSONObject2 = new JSONObject(c21654919iC.LIZIZ);
                if (!jSONObject2.isNull("terminate") && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("terminate")) != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("datetime");
                    if (!TextUtils.isEmpty(strOptString) && !strOptString.startsWith(str)) {
                        try {
                            time = AppLog.sDateFormat.parse(strOptString).getTime() + (jSONObjectOptJSONObject.optInt("duration") * 1000);
                        } catch (ParseException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.log2", "com_ss_android_common_applog_LogReaper__checkHistoryTerminate$___twin___", "java/text/ParseException", ProfileManager.VERSION);
                            time = 0;
                        }
                        if (!str.equals(this.u.format(new Date(time)))) {
                            if (jSONObject2.isNull("event") && jSONObject2.isNull("event_v3") && jSONObject2.isNull("log_data") && jSONObject2.isNull("item_impression") && jSONObject2.isNull("launch")) {
                                return false;
                            }
                            try {
                                DBHelper dBHelper = DBHelper.getInstance(this.v);
                                jSONObject2.remove("terminate");
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                                c21654919iC.LIZIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                dBHelper.updateLogData(c21654919iC.LIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("terminate", jSONArrayOptJSONArray);
                                jSONObject3.put("magic_tag", "ss_app_log");
                                if (!jSONObject2.isNull("time_sync")) {
                                    jSONObject3.put("time_sync", jSONObject2.optJSONObject("time_sync"));
                                }
                                jSONObject3.put("header", jSONObject2.optJSONObject("header"));
                                jSONObject3.put("_gen_time", jSONObject2.optLong("_gen_time"));
                                dBHelper.insertLog(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                                return true;
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.s.a.com.app1.log2", "com_ss_android_common_applog_LogReaper__checkHistoryTerminate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                                return true;
                            }
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.s.a.com.app1.log2", "com_ss_android_common_applog_LogReaper__checkHistoryTerminate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                return true;
            }
        }
        return true;
    }

    public static void LJIIJ(JSONObject jSONObject, boolean z) {
        EventStage eventStage;
        StatsCountKeys statsCountKeys;
        StatsCountKeys statsCountKeys2;
        StatsCountKeys statsCountKeys3;
        if (jSONObject != null) {
            C20469114wQ c20469114wQ = C21657319ia.LIZ;
            if (c20469114wQ.a.LIZIZ) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("event_v3");
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("event");
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("log_data");
                JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("launch");
                JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("terminate");
                if (z) {
                    eventStage = EventStage.REPORT_END;
                    statsCountKeys = StatsCountKeys.REPORT_SUCCESS_LAUNCH_COUNT;
                } else {
                    eventStage = EventStage.POST_FAILED;
                    statsCountKeys = StatsCountKeys.REPORT_FAILED_LAUNCH_COUNT;
                }
                c20469114wQ.LJ(statsCountKeys, LJIILJJIL(jSONArrayOptJSONArray4, StageEventType.LAUNCH, eventStage));
                if (z) {
                    statsCountKeys2 = StatsCountKeys.REPORT_SUCCESS_TERMINATE_COUNT;
                } else {
                    statsCountKeys2 = StatsCountKeys.REPORT_FAILED_TERMINATE_COUNT;
                }
                c20469114wQ.LJ(statsCountKeys2, LJIILJJIL(jSONArrayOptJSONArray5, StageEventType.TERMINATE, eventStage));
                int iLJIILJJIL = LJIILJJIL(jSONArrayOptJSONArray, StageEventType.V3_EVENT, eventStage) + LJIILJJIL(jSONArrayOptJSONArray2, StageEventType.V1_EVENT, eventStage) + LJIILJJIL(jSONArrayOptJSONArray3, StageEventType.LOG_DATA, eventStage);
                if (z) {
                    statsCountKeys3 = StatsCountKeys.REPORT_SUCCESS_EVENT_COUNT;
                } else {
                    statsCountKeys3 = StatsCountKeys.REPORT_FAILED_EVENT_COUNT;
                }
                c20469114wQ.LJ(statsCountKeys3, iLJIILJJIL);
            }
        }
    }

    public final void LIZLLL(int i, long j) {
        if (j <= 0) {
            return;
        }
        C21650819hX session = DBHelper.getInstance(this.v).getSession(j);
        if (session != null) {
            LJIILL(session, null, false, 0L, true, false, false);
            C21651919hi c21651919hi = new C21651919hi();
            c21651919hi.LIZ = session.LIZ;
            c21651919hi.LIZIZ = i;
            synchronized (this.mQueue) {
                this.mQueue.add(c21651919hi);
            }
            return;
        }
        Iterator<InterfaceC21654719iA> it = M.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    public final void LJIILLIIL(long j, String str) {
        boolean z;
        JSONObject jSONObject;
        int iLJIILIIL;
        DBHelper dBHelper = DBHelper.getInstance(this.v);
        if (NetworkUtils.isNetworkAvailable(this.v)) {
            try {
                iLJIILIIL = LJIILIIL(AppLog.APPLOG_URL(), str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.log2", "trsenl", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (iLJIILIIL == -1) {
                return;
            }
            if (iLJIILIIL != 200) {
                z = false;
            } else {
                z = true;
            }
            if (C21657219iZ.LIZJ && !C21657319ia.LIZ.a.LIZIZ && C21667519kE.LIZIZ()) {
                return;
            }
            try {
                jSONObject = new JSONObject(str);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.com.app1.log2", "trsenl", "java/lang/Throwable", ProfileManager.VERSION);
                C21657319ia.LIZ.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
                jSONObject = null;
            }
            LJIIJ(jSONObject, z);
            C21650519hU.LIZIZ(jSONObject, false);
            dBHelper.getLog(j - 1, 3);
            boolean zOnLogSent = dBHelper.onLogSent(j, z);
            if (!z && zOnLogSent) {
                DBHelper.monitorPackJsonCleanUp(jSONObject);
                return;
            }
            return;
        }
        C21657319ia.LIZ.LJ(StatsCountKeys.NO_NETWORK_COUNT, 1);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:214|56)|57|(3:231|58|(1:60))|220|66|227|67) */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x033a, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x033b, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        if (new java.util.Random().nextInt(10000) >= r7.LIZIZ) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x011f, code lost:
    
        r6 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0121, code lost:
    
        r6 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0122, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.s.a.com.app1.log2", "senl", "java/lang/RuntimeException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        X.C21655719iK.LIZIZ("sendLog with encrypt exception", r6);
        r4 = X.C21657319ia.LIZ;
        r4.LJ(com.bytedance.applog.monitor.v3.StatsCountKeys.REQUEST_ERROR_COUNT, 1);
        r4.LJIIJJI("sendLog with encrypt exception", r6, true);
        r4 = com.ss.android.common.applog.NetUtil.doPost(r11, r20, true, "application/octet-stream;tt-data=b", false, r16, false, true);
     */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0313 A[Catch: all -> 0x0340, TryCatch #1 {all -> 0x0340, blocks: (B:170:0x0332, B:161:0x030f, B:162:0x0313), top: B:216:0x0332 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x036f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x030b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x032e A[EDGE_INSN: B:236:0x032e->B:167:0x032e BREAK  A[LOOP:0: B:31:0x006a->B:237:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0163 A[Catch: all -> 0x033a, TryCatch #7 {all -> 0x033a, blocks: (B:67:0x0114, B:74:0x0163, B:76:0x0169, B:78:0x017f, B:87:0x01a7, B:89:0x01b1, B:92:0x01d4, B:94:0x01da, B:95:0x01fa, B:97:0x0207, B:98:0x020c, B:100:0x0210, B:101:0x0214, B:103:0x0220, B:91:0x01c9, B:81:0x018e, B:83:0x019a, B:71:0x0122, B:72:0x0151), top: B:227:0x0114, inners: #6 }] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIILIIL(java.lang.String[] r28, java.lang.String r29) throws com.bytedance.common.utility.CommonHttpException {
        /*
            Method dump skipped, instructions count: 1148
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.LogReaper.LJIILIIL(java.lang.String[], java.lang.String):int");
    }

    public static int LJIILJJIL(JSONArray jSONArray, StageEventType stageEventType, EventStage eventStage) {
        String strOptString;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return 0;
        }
        if (C21657319ia.LIZ.LJIIIIZZ()) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt("event_stained") > 0) {
                    int i2 = C20470014wZ.LIZ[stageEventType.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        strOptString = "";
                                    } else {
                                        strOptString = jSONObjectOptJSONObject.optString("event");
                                    }
                                } else {
                                    strOptString = jSONObjectOptJSONObject.optString("tag");
                                }
                            } else {
                                strOptString = jSONObjectOptJSONObject.optString("log_type");
                            }
                        } else {
                            strOptString = "terminate";
                        }
                    } else {
                        strOptString = "launch";
                    }
                    C21657319ia.LIZ.LJIILLIIL(eventStage, strOptString, jSONObjectOptJSONObject.optString("monitor_id"), jSONObjectOptJSONObject.optLong("local_time_ms"), stageEventType);
                }
            }
        }
        return jSONArray.length();
    }

    public LogReaper(Context context, C823290WBg c823290WBg, LinkedList<AbstractC21653119hu> linkedList, AtomicBoolean atomicBoolean, C21650819hX c21650819hX, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        super("LogReaper");
        this.u = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        this.y = 0L;
        this.z = 0L;
        this.C = 0L;
        this.D = new AtomicLong();
        this.E = 60000L;
        this.F = 1;
        this.G = null;
        this.v = context;
        this.w = c823290WBg;
        this.mQueue = linkedList;
        this.x = atomicBoolean;
        LJIJ(c21650819hX);
        this.H = concurrentHashMap;
        this.I = concurrentHashMap2;
        this.f8340J = new C21654219i5(context);
        for (String str : AppLog.APPLOG_URL()) {
            C21654319i6 c21654319i6 = this.f8340J.LIZIZ;
            synchronized (c21654319i6) {
                if (!StringUtils.isEmpty(str) && !((HashMap) c21654319i6.LIZIZ).containsKey(str)) {
                    C21654419i7 c21654419i7 = new C21654419i7();
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(c21654319i6.LIZJ.LIZ, C0I8S.LIZ, 0);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("_downgrade_time");
                    if (System.currentTimeMillis() - sharedPreferences.getLong(StringBuilderCache.release(sb), 0L) < 10800000) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append("_downgrade_index");
                        c21654419i7.LIZ = sharedPreferences.getInt(StringBuilderCache.release(sb2), 0);
                    } else {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str);
                        sb3.append("_downgrade_time");
                        SharedPreferences.Editor editorRemove = editorEdit.remove(StringBuilderCache.release(sb3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(str);
                        sb4.append("_downgrade_index");
                        editorRemove.remove(StringBuilderCache.release(sb4)).commit();
                    }
                    ((HashMap) c21654319i6.LIZIZ).put(str, c21654419i7);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0236  */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.C21650819hX r33, X.C21650819hX r34, boolean r35, long r36, boolean r38, boolean r39, boolean r40) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.LogReaper.LJIILL(X.19hX, X.19hX, boolean, long, boolean, boolean, boolean):void");
    }
}
