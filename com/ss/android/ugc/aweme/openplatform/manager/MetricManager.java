package com.ss.android.ugc.aweme.openplatform.manager;

import X.C1GL0;
import X.C2334781GKr;
import X.C2334791GKs;
import X.C473740IbB;
import X.C535900KtF;
import X.RunnableC470840IRr;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.openplatform.manager.MetricManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class MetricManager {
    public static final Lazy<Keva> LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(717));
    public static final SimpleDateFormat LJIJI = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    public static final AtomicBoolean LJIJJ = new AtomicBoolean(false);
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Function1<JSONObject, Unit> LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public int LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final CopyOnWriteArrayList<String> LJIILL;
    public final HashMap<String, C2334791GKs> LJIILLIIL;
    public C1GL0 LJIIZILJ;

    public final EventJsonBuilder LJI() {
        Object value = this.LJIIJJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (EventJsonBuilder) value;
    }

    public final ConcurrentHashMap<String, C2334781GKr> LJIIIIZZ() {
        return (ConcurrentHashMap) this.LJIIL.getValue();
    }

    public final void LJIIL() {
        if (this.LJI >= 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append(" already has start");
            C535900KtF.LIZJ("MetricManager", StringBuilderCache.release(sb), null);
            return;
        }
        AtomicBoolean atomicBoolean = LJIJJ;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.1GKi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    Lazy<Keva> lazy = MetricManager.LJIJ;
                    try {
                        JSONObject jSONObject = new JSONObject(C473740IbB.LIZIZ().getString(this.a.LIZIZ, null));
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        MetricManager metricManager = this.a;
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                            if (jSONObjectOptJSONObject != null) {
                                try {
                                    jSONObjectOptJSONObject.putOpt("is_normal_end", "0");
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.man.MetricManager$checkMobCacheData$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                metricManager.LJIIIZ(jSONObjectOptJSONObject);
                                C535900KtF.LIZJ("MetricManager", "event=" + metricManager.LIZIZ + " actionId=" + next + "  has not report,param=" + jSONObjectOptJSONObject, null);
                            }
                        }
                        Lazy<Keva> lazy2 = MetricManager.LJIJ;
                        String str = this.a.LIZIZ;
                        try {
                            if (C473740IbB.LIZIZ().contains(str)) {
                                C473740IbB.LIZIZ().storeString(str, null);
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.man.met8", "cle", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.o.man.met8", "gca", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        this.LJI = 1;
        this.LJII = System.currentTimeMillis();
        LJI().addValuePair("action_date", C473740IbB.LIZ(this.LJII));
        LJIIJ(this.LJ, true, StageType.TOTAL);
    }

    public final void LJIILJJIL() {
        long j;
        String str = (String) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJIILL);
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJ);
            sb.append("_end");
            if (!Intrinsics.areEqual(StringBuilderCache.release(sb), str)) {
                LJI().addValuePair("last_stage", str);
            }
        }
        LJI().addValuePair("total_login_duration", LJII("login"));
        LJI().addValuePair("stages", CollectionsKt___CollectionsKt.joinToString$default(this.LJIILL, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        EventJsonBuilder eventJsonBuilderLJI = LJI();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.LJIILL.iterator();
        while (it.hasNext()) {
            C2334781GKr c2334781GKr = LJIIIIZZ().get(it.next());
            if (c2334781GKr != null) {
                j = c2334781GKr.LJ;
            } else {
                j = 0;
            }
            arrayList.add(Long.valueOf(j));
        }
        eventJsonBuilderLJI.addValuePair("stages_timestamp", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        LJI().addValuePair("total_duration", Long.valueOf(System.currentTimeMillis() - this.LJII));
        LJI().addValuePair("local_action_id", this.LIZ);
        if (this.LJI < 2) {
            ThreadPlus.submitRunnable(new RunnableC470840IRr(this.LIZIZ, this.LIZ, LJI().build()));
        }
    }

    public final void LJ(String stageName) {
        Intrinsics.checkNotNullParameter(stageName, "stageName");
        LJIIJ(stageName, false, StageType.Normal);
    }

    public final Long LJII(String stageName) {
        long j;
        Intrinsics.checkNotNullParameter(stageName, "stageName");
        C2334791GKs c2334791GKs = this.LJIILLIIL.get(stageName);
        if (c2334791GKs != null) {
            j = c2334791GKs.LJ;
        } else {
            j = 0;
        }
        return Long.valueOf(j);
    }

    public final void LIZIZ(Object value) throws JSONException {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            ((JSONObject) this.LJIILJJIL.getValue()).put("copy_media_file_cost_time", value);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.man.met12", "addCustomMetric$openplatform_impl_release", "org/json/JSONException", ProfileManager.VERSION);
            C535900KtF.LIZLLL("MetricManager", e);
        }
    }

    public final void LJIILLIIL(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((ConcurrentHashMap) this.LJIILIIL.getValue()).put("skip_request_check_permission", value);
        LJI().addValuePair("skip_request_check_permission", value);
        ThreadPlus.submitRunnable(new RunnableC470840IRr(this.LIZIZ, this.LIZ, LJI().build()));
    }

    public final void LJIIIZ(JSONObject jSONObject) {
        if (this.LJFF && jSONObject != null) {
            LJI().addValuePair("is_today", Boolean.valueOf(Intrinsics.areEqual(C473740IbB.LIZ(System.currentTimeMillis()), jSONObject.optString("action_date"))));
            JSONObject jSONObjectBuild = LJI().build();
            Function1<JSONObject, Unit> function1 = this.LIZLLL;
            if (function1 != null) {
                function1.invoke(jSONObjectBuild);
            }
            C535900KtF.LIZ("MetricManager", "mobEvent=" + this.LIZIZ + " params=" + jSONObjectBuild);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(this.LIZIZ, jSONObjectBuild, "com.ss.android.ugc.aweme.openplatform.manager.MetricManager", "com.ss.android.ugc.aweme.openplatform.manager.MetricManager", "mobAction", "(Lorg/json/JSONObject;)V", "0");
        }
    }

    public final void LJIILL(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt instanceof Integer) {
                        LJI().addValuePair(next, (Integer) objOpt);
                    } else if (objOpt instanceof Long) {
                        LJI().addValuePair(next, (Long) objOpt);
                    } else if (objOpt instanceof String) {
                        LJI().addValuePair(next, (String) objOpt);
                    } else if (objOpt instanceof Double) {
                        LJI().addValuePair(next, (Double) objOpt);
                    } else if (objOpt instanceof Boolean) {
                        LJI().addValuePair(next, (Boolean) objOpt);
                    } else if (objOpt instanceof Float) {
                        LJI().addValuePair(next, (Float) objOpt);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.man.met12", "uepar", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }
        ThreadPlus.submitRunnable(new RunnableC470840IRr(this.LIZIZ, this.LIZ, LJI().build()));
    }

    public final void LJIILIIL(String stageName, StageType type) {
        Intrinsics.checkNotNullParameter(stageName, "stageName");
        Intrinsics.checkNotNullParameter(type, "type");
        LJIIJ(stageName, true, type);
    }

    public final void LIZ(String category, String value) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(value, "value");
        ((ConcurrentHashMap) this.LJIILIIL.getValue()).put(category, value);
    }

    public final Long LJFF(String firstStageName, String secondStageName) {
        Intrinsics.checkNotNullParameter(firstStageName, "firstStageName");
        Intrinsics.checkNotNullParameter(secondStageName, "secondStageName");
        C2334781GKr c2334781GKr = LJIIIIZZ().get(firstStageName);
        C2334781GKr c2334781GKr2 = LJIIIIZZ().get(secondStageName);
        if (c2334781GKr != null && c2334781GKr2 != null) {
            return Long.valueOf(c2334781GKr2.LIZIZ - c2334781GKr.LIZIZ);
        }
        return 0L;
    }

    public final void LIZLLL(final String str, final JSONObject category) {
        Intrinsics.checkNotNullParameter(category, "category");
        LJIIJ(this.LJ, false, StageType.Normal);
        this.LJI = 2;
        LJIILJJIL();
        LJI().addValuePair("is_normal_end", ProfileManager.VERSION);
        Iterator<Map.Entry<String, C2334791GKs>> it = this.LJIILLIIL.entrySet().iterator();
        while (it.hasNext()) {
            C2334791GKs value = it.next().getValue();
            StageType stageType = value.LIZIZ.LIZLLL;
            if (stageType == StageType.Net) {
                this.LJIIIIZZ += value.LJ;
            } else if (stageType == StageType.UI) {
                this.LJIIIZ += value.LJ;
            } else if (stageType == StageType.Normal) {
                this.LJIIJ += value.LJ;
            }
        }
        LJI().addValuePair("total_net_duration", Long.valueOf(this.LJIIIIZZ));
        LJI().addValuePair("total_ui_duration", Long.valueOf(this.LJIIIZ));
        LJI().addValuePair("total_normal_duration", Long.valueOf(this.LJIIJ));
        LJIIIZ(LJI().build());
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.1GKh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Long lValueOf;
                Long lValueOf2;
                C2334781GKr c2334781GKr;
                Long lValueOf3;
                Long lValueOf4;
                Long lValueOf5;
                C2334781GKr c2334781GKr2;
                C2334781GKr c2334781GKr3;
                C2334781GKr c2334781GKr4;
                Lazy<Keva> lazy = MetricManager.LJIJ;
                MetricManager metricManager = this.a;
                String str2 = metricManager.LIZIZ;
                String str3 = metricManager.LIZ;
                Long lValueOf6 = null;
                try {
                    String string = C473740IbB.LIZIZ().getString(str2, null);
                    if (string != null && string.length() != 0) {
                        JSONObject jSONObject = new JSONObject(string);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("open_action_data_");
                        sb.append(str3);
                        jSONObject.remove(StringBuilderCache.release(sb));
                        C473740IbB.LIZIZ().storeString(str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.man.met8", "cle", "java/lang/Exception", ProfileManager.VERSION);
                }
                MetricManager metricManager2 = this.a;
                String str4 = metricManager2.LIZJ;
                JSONObject jSONObject2 = category;
                if (metricManager2.LJI != 2) {
                    C535900KtF.LIZJ("MetricManager", "reportDuration need after end", null);
                } else {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        for (C2334791GKs c2334791GKs : metricManager2.LJIILLIIL.values()) {
                            Intrinsics.checkNotNullExpressionValue(c2334791GKs, "next(...)");
                            C2334791GKs c2334791GKs2 = c2334791GKs;
                            if (c2334791GKs2.LIZLLL) {
                                jSONObject3.putOpt(c2334791GKs2.LIZ, Long.valueOf(c2334791GKs2.LJ));
                            }
                        }
                        for (Map.Entry entry : ((ConcurrentHashMap) metricManager2.LJIILIIL.getValue()).entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                        Iterator<String> itKeys = ((JSONObject) metricManager2.LJIILJJIL.getValue()).keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject3.put(next, ((JSONObject) metricManager2.LJIILJJIL.getValue()).opt(next));
                        }
                        MonitorUtils.monitorEvent(str4, jSONObject2, jSONObject3, null);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.man.met12", "rdu", "java/lang/Exception", ProfileManager.VERSION);
                        C535900KtF.LIZLLL("MetricManager", e2);
                    }
                }
                MetricManager metricManager3 = this.a;
                String str5 = str;
                C2334791GKs c2334791GKs3 = metricManager3.LJIILLIIL.get(metricManager3.LJ);
                StringBuilder sb2 = new StringBuilder("\n=======Metric Start=======\nSTART time=");
                if (c2334791GKs3 != null && (c2334781GKr4 = c2334791GKs3.LIZIZ) != null) {
                    lValueOf = Long.valueOf(c2334781GKr4.LIZIZ);
                } else {
                    lValueOf = null;
                }
                sb2.append(lValueOf);
                sb2.append("\n");
                Iterator<String> it2 = metricManager3.LJIILL.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    String next2 = it2.next();
                    C2334781GKr c2334781GKr5 = metricManager3.LJIIIIZZ().get(next2);
                    if (c2334781GKr5 != null) {
                        if (!c2334781GKr5.LJFF) {
                            sb2.append(next2);
                            sb2.append(" type=");
                            sb2.append(c2334781GKr5.LIZLLL);
                            sb2.append(" time=");
                            sb2.append(c2334781GKr5.LJ);
                            sb2.append("\n");
                        } else if (StringsKt__StringsJVMKt.endsWith$default(c2334781GKr5.LIZ, "_start", false, 2, null)) {
                            Intrinsics.checkNotNull(next2);
                            C2334791GKs c2334791GKs4 = metricManager3.LJIILLIIL.get(StringsKt__StringsKt.removeSuffix(next2, (CharSequence) "_start"));
                            sb2.append(next2);
                            sb2.append(" type=");
                            sb2.append(c2334781GKr5.LIZLLL);
                            sb2.append(" startTime=");
                            if (c2334791GKs4 != null && (c2334781GKr3 = c2334791GKs4.LIZIZ) != null) {
                                lValueOf3 = Long.valueOf(c2334781GKr3.LJ);
                            } else {
                                lValueOf3 = null;
                            }
                            sb2.append(lValueOf3);
                            sb2.append(" endTime=");
                            if (c2334791GKs4 != null && (c2334781GKr2 = c2334791GKs4.LIZJ) != null) {
                                lValueOf4 = Long.valueOf(c2334781GKr2.LJ);
                            } else {
                                lValueOf4 = null;
                            }
                            sb2.append(lValueOf4);
                            sb2.append(" stageDuration=");
                            if (c2334791GKs4 != null) {
                                lValueOf5 = Long.valueOf(c2334791GKs4.LJ);
                            } else {
                                lValueOf5 = null;
                            }
                            sb2.append(lValueOf5);
                            sb2.append("\n");
                        } else if (c2334781GKr5.LJFF) {
                            StringsKt__StringsJVMKt.endsWith$default(c2334781GKr5.LIZ, "_end", false, 2, null);
                        }
                    }
                }
                sb2.append("END time=");
                if (c2334791GKs3 != null && (c2334781GKr = c2334791GKs3.LIZJ) != null) {
                    lValueOf2 = Long.valueOf(c2334781GKr.LIZIZ);
                } else {
                    lValueOf2 = null;
                }
                sb2.append(lValueOf2);
                sb2.append(" duration=");
                if (c2334791GKs3 != null) {
                    lValueOf6 = Long.valueOf(c2334791GKs3.LJ);
                }
                sb2.append(lValueOf6);
                sb2.append(" message=");
                sb2.append(str5);
                sb2.append("=======Metric END=======\n");
                for (Map.Entry entry2 : ((ConcurrentHashMap) metricManager3.LJIILIIL.getValue()).entrySet()) {
                    sb2.append("custom category ");
                    sb2.append((String) entry2.getKey());
                    sb2.append("=");
                    sb2.append((String) entry2.getValue());
                    sb2.append("\n");
                }
                Iterator<String> itKeys2 = ((JSONObject) metricManager3.LJIILJJIL.getValue()).keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next3 = itKeys2.next();
                    sb2.append("custom metric ");
                    sb2.append(next3);
                    sb2.append("=");
                    sb2.append(((JSONObject) metricManager3.LJIILJJIL.getValue()).optString(next3));
                    sb2.append("\n");
                }
                String string2 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                C535900KtF.LJ("MetricManager", string2);
            }
        });
    }

    public final void LJIIJ(String str, boolean z, StageType stageType) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_start");
            LIZJ(StringBuilderCache.release(sb), stageType, null);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("_end");
        LIZJ(StringBuilderCache.release(sb2), stageType, null);
    }

    public final void LIZJ(String str, StageType stageType, JSONObject jSONObject) {
        if (this.LJI != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(this.LIZ);
            sb.append(" has not started yet, stageName=");
            sb.append(str);
            C535900KtF.LIZJ("MetricManager", StringBuilderCache.release(sb), null);
            return;
        }
        try {
            LJIIIIZZ().put(str, new C2334781GKr(str, System.currentTimeMillis(), this.LJII, stageType));
            this.LJIILL.add(str);
            C1GL0 c1gl0 = this.LJIIZILJ;
            if (c1gl0 != null) {
                c1gl0.LIZ(str, LJI(), jSONObject);
            }
            if (StringsKt__StringsJVMKt.endsWith$default(str, "_end", false, 2, null)) {
                String strRemoveSuffix = StringsKt__StringsKt.removeSuffix(str, (CharSequence) "_end");
                ConcurrentHashMap<String, C2334781GKr> concurrentHashMapLJIIIIZZ = LJIIIIZZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRemoveSuffix);
                sb2.append("_start");
                C2334781GKr c2334781GKr = concurrentHashMapLJIIIIZZ.get(StringBuilderCache.release(sb2));
                C2334781GKr c2334781GKr2 = LJIIIIZZ().get(str);
                if (c2334781GKr == null || c2334781GKr2 == null) {
                    return;
                }
                c2334781GKr.LJFF = true;
                c2334781GKr2.LJFF = true;
                C2334791GKs c2334791GKs = new C2334791GKs(strRemoveSuffix, c2334781GKr, c2334781GKr2);
                EventJsonBuilder eventJsonBuilderLJI = LJI();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRemoveSuffix);
                sb3.append("_duration");
                eventJsonBuilderLJI.addValuePair(StringBuilderCache.release(sb3), Long.valueOf(c2334791GKs.LJ));
                this.LJIILLIIL.put(strRemoveSuffix, c2334791GKs);
            }
            LJIILJJIL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.man.met12", "addStagePoint", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZLLL("MetricManager", e);
        }
    }

    public static void LJIIJJI(MetricManager metricManager, String stageName, StageType type, int i) {
        if ((i & 2) != 0) {
            type = StageType.Normal;
        }
        metricManager.getClass();
        Intrinsics.checkNotNullParameter(stageName, "stageName");
        Intrinsics.checkNotNullParameter(type, "type");
        metricManager.LIZJ(stageName, type, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MetricManager(String actionId, String mobEvent, String serviceName, Function1<? super JSONObject, Unit> function1, String actionName, boolean z) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(mobEvent, "mobEvent");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        this.LIZ = actionId;
        this.LIZIZ = mobEvent;
        this.LIZJ = serviceName;
        this.LIZLLL = function1;
        this.LJ = actionName;
        this.LJFF = z;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(405));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(453));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(444));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(180));
        this.LJIILL = new CopyOnWriteArrayList<>();
        this.LJIILLIIL = new HashMap<>();
    }
}
