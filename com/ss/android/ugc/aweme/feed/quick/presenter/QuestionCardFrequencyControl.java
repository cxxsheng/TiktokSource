package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C1679590thS;
import X.C704302iE;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.ugc.aweme.QuestionnaireStruct;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes28.dex */
public final class QuestionCardFrequencyControl {
    public static final QuestionCardFrequencyControl LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final Lazy LIZJ;
    public static final Set<String> LIZLLL;
    public static final Set<String> LJ;
    public static final C704302iE LJFF;
    public static final Set<String> LJI;
    public static final C704302iE LJII;
    public static final C704302iE LJIIIIZZ;
    public static boolean LJIIIZ;

    public static String[] LJ() {
        return (String[]) LJII.LIZ(LIZIZ[1]);
    }

    public static Keva LJFF() {
        return (Keva) LIZJ.getValue();
    }

    public static String[] LJI() {
        return (String[]) LJIIIIZZ.LIZ(LIZIZ[2]);
    }

    public static String LIZLLL() {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static void LJIIIZ() {
        if (LJIIIZ) {
            return;
        }
        LJIIIZ = true;
        Set<String> stringSet = LJFF().getStringSet("showing_records", LJI);
        if (stringSet != null) {
            int size = stringSet.size();
            for (int i = 0; i < size; i++) {
                LIZ.LJIIIIZZ();
            }
        }
        LJFF().storeStringSet("showing_records", LJI);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(QuestionCardFrequencyControl.class, "earliestAvailableTS", "getEarliestAvailableTS()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(QuestionCardFrequencyControl.class, "ignoreRecords", "getIgnoreRecords()[Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(QuestionCardFrequencyControl.class, "showRecords", "getShowRecords()[Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        LIZ = new QuestionCardFrequencyControl();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(392));
        LIZLLL = new LinkedHashSet();
        LJ = SetsKt__SetsKt.mutableSetOf(null, "");
        Keva kevaLJFF = LJFF();
        Intrinsics.checkNotNullExpressionValue(kevaLJFF, "<get-keva>(...)");
        LJFF = new C704302iE(kevaLJFF, Long.TYPE, "earliest_ts", 0L);
        LJI = new LinkedHashSet();
        Keva kevaLJFF2 = LJFF();
        Intrinsics.checkNotNullExpressionValue(kevaLJFF2, "<get-keva>(...)");
        LJII = new C704302iE(kevaLJFF2, String[].class, "ignore_records", null);
        Keva kevaLJFF3 = LJFF();
        Intrinsics.checkNotNullExpressionValue(kevaLJFF3, "<get-keva>(...)");
        LJIIIIZZ = new C704302iE(kevaLJFF3, String[].class, "show_records", null);
    }

    public static boolean LIZIZ() {
        long jLongValue;
        if (System.currentTimeMillis() < ((Number) LJFF.LIZ(LIZIZ[0])).longValue()) {
            return false;
        }
        String[] strArrLJI = LJI();
        int length = strArrLJI.length;
        int i = 0;
        while (true) {
            if (i < length) {
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strArrLJI[i]);
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                if ((r9 - jLongValue) / 8.64E7f < C1679590thS.LIZ.LIZLLL()) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i < 0) {
            QuestionCardFrequencyControl questionCardFrequencyControl = LIZ;
            questionCardFrequencyControl.getClass();
            LJIIIIZZ.LIZIZ(questionCardFrequencyControl, LIZIZ[2], new String[0]);
        } else if (1 <= i) {
            LIZ.getClass();
            if (i < LJI().length) {
                QuestionCardFrequencyControl questionCardFrequencyControl2 = LIZ;
                questionCardFrequencyControl2.getClass();
                LJIIIIZZ.LIZIZ(questionCardFrequencyControl2, LIZIZ[2], ArraysKt___ArraysJvmKt.copyOfRange(LJI(), i, LJI().length));
            }
        }
        LIZ.getClass();
        if (ArraysKt___ArraysKt.toMutableList(LJI()).size() >= C1679590thS.LIZ.LJ()) {
            return false;
        }
        return true;
    }

    public final void LJIIIIZZ() {
        Object[] objArrLJ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < ((Number) LJFF.LIZ(LIZIZ[0])).longValue()) {
            return;
        }
        int length = LJ().length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if ((jCurrentTimeMillis - IMExtKt.LJIIZILJ(0, r9[i])) / 86400000 < 20) {
                if (1 <= i) {
                    LIZ.getClass();
                    if (i < LJ().length) {
                        LIZ.getClass();
                        objArrLJ = ArraysKt___ArraysJvmKt.copyOfRange(LJ(), i, LJ().length);
                    }
                }
            } else {
                i++;
            }
        }
        LIZ.getClass();
        objArrLJ = LJ();
        List mutableList = ArraysKt___ArraysKt.toMutableList(objArrLJ);
        mutableList.add(String.valueOf(jCurrentTimeMillis));
        if (mutableList.size() >= C1679590thS.LIZ.LIZJ()) {
            mutableList.clear();
            C704302iE c704302iE = LJIIIIZZ;
            KProperty<?>[] kPropertyArr = LIZIZ;
            c704302iE.LIZIZ(this, kPropertyArr[2], new String[0]);
            LJFF.LIZIZ(this, kPropertyArr[0], Long.valueOf(jCurrentTimeMillis + (r7.LIZIZ() * 86400000)));
        }
        LJII.LIZIZ(this, LIZIZ[1], mutableList.toArray(new String[0]));
    }

    public static void LJII(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Set<String> set = LJI;
        set.remove(aid);
        LJFF().storeStringSet("showing_records", set);
    }

    public static void LJIILIIL(QuestionnaireStruct questionnaireStruct) {
        if (!LJIIJ(questionnaireStruct)) {
            return;
        }
        Keva kevaLJFF = LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("daily_show_count_");
        sb.append(LIZLLL());
        int i = kevaLJFF.getInt(StringBuilderCache.release(sb), 0) + 1;
        Keva kevaLJFF2 = LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("daily_show_count_");
        sb2.append(LIZLLL());
        kevaLJFF2.storeInt(StringBuilderCache.release(sb2), i);
    }

    public final void LJIIJJI(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Set<String> set = LJI;
        set.add(aid);
        List mutableList = ArraysKt___ArraysKt.toMutableList(LJI());
        mutableList.add(String.valueOf(System.currentTimeMillis()));
        LJIIIIZZ.LIZIZ(this, LIZIZ[2], mutableList.toArray(new String[0]));
        LJFF().storeStringSet("showing_records", set);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0005  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.ugc.aweme.QuestionnaireStruct r6) {
        /*
            r5 = 0
            r0 = 0
            if (r6 == 0) goto L5
            goto L8
        L5:
            r2 = r0
        L6:
            r1 = r0
            goto L1f
        L8:
            java.lang.String r2 = r6.extra     // Catch: java.lang.Exception -> L4a
            if (r2 == 0) goto L5
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L4a
            r1.<init>(r2)     // Catch: java.lang.Exception -> L4a
            java.util.HashMap r2 = X.C400001aF.LIZ(r1)     // Catch: java.lang.Exception -> L4a
            if (r2 == 0) goto L6
            java.lang.String r1 = "ug_token"
            java.lang.Object r1 = r2.get(r1)     // Catch: java.lang.Exception -> L4a
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L4a
        L1f:
            boolean r1 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r1)     // Catch: java.lang.Exception -> L4a
            if (r1 == 0) goto L49
            if (r2 == 0) goto L28
            goto L2a
        L28:
            r1 = r0
            goto L32
        L2a:
            java.lang.String r1 = "ug_id"
            java.lang.Object r1 = r2.get(r1)     // Catch: java.lang.Exception -> L4a
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L4a
        L32:
            boolean r1 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r1)     // Catch: java.lang.Exception -> L4a
            if (r1 == 0) goto L49
            if (r2 == 0) goto L42
            java.lang.String r0 = "ug_title"
            java.lang.Object r0 = r2.get(r0)     // Catch: java.lang.Exception -> L4a
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L4a
        L42:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L49
            r5 = 1
        L49:
            return r5
        L4a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.q.pre.que2"
            java.lang.String r2 = "cansugque1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl.LIZ(com.ss.ugc.aweme.QuestionnaireStruct):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0005  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIJ(com.ss.ugc.aweme.QuestionnaireStruct r6) {
        /*
            r5 = 0
            r3 = 0
            if (r6 == 0) goto L5
            goto L7
        L5:
            r2 = r3
            goto L1e
        L7:
            java.lang.String r0 = r6.feData     // Catch: java.lang.Exception -> L3c
            if (r0 == 0) goto L5
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L3c
            r1.<init>(r0)     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = "questionnaire_extra"
            org.json.JSONObject r1 = r1.optJSONObject(r0)     // Catch: java.lang.Exception -> L3c
            if (r1 == 0) goto L5
            java.lang.String r0 = "ug_scene"
            java.lang.String r2 = r1.optString(r0)     // Catch: java.lang.Exception -> L3c
        L1e:
            java.lang.String r1 = "ug"
            r0 = 2
            boolean r3 = kotlin.text.StringsKt.equals$default(r2, r1, r5, r0, r3)     // Catch: java.lang.Exception -> L3c
            java.lang.String r2 = "QuestionCardFrequencyControl"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = "isUGScene: "
            r1.append(r0)     // Catch: java.lang.Exception -> L3c
            r1.append(r3)     // Catch: java.lang.Exception -> L3c
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L3c
            r0 = 4
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r2, r1)     // Catch: java.lang.Exception -> L3c
            return r3
        L3c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.q.pre.que2"
            java.lang.String r2 = "isugsce"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl.LJIIJ(com.ss.ugc.aweme.QuestionnaireStruct):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIL(com.ss.ugc.aweme.QuestionnaireStruct r5) {
        /*
            java.lang.String r4 = "daily_close_count_"
            boolean r0 = LJIIJ(r5)
            if (r0 != 0) goto L9
            return
        L9:
            if (r5 == 0) goto Lc
            goto Le
        Lc:
            r3 = 2
            goto L25
        Le:
            java.lang.String r0 = r5.feData     // Catch: java.lang.Exception -> L64
            if (r0 == 0) goto Lc
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L64
            r1.<init>(r0)     // Catch: java.lang.Exception -> L64
            java.lang.String r0 = "questionnaire_extra"
            org.json.JSONObject r1 = r1.optJSONObject(r0)     // Catch: java.lang.Exception -> L64
            if (r1 == 0) goto Lc
            java.lang.String r0 = "ug_daily_close_cnt"
            int r3 = r1.optInt(r0)     // Catch: java.lang.Exception -> L64
        L25:
            com.bytedance.keva.Keva r2 = LJFF()     // Catch: java.lang.Exception -> L64
            java.lang.String r0 = LIZLLL()     // Catch: java.lang.Exception -> L64
            java.lang.String r1 = O.O.C(r4, r0)     // Catch: java.lang.Exception -> L64
            r0 = 0
            int r0 = r2.getInt(r1, r0)     // Catch: java.lang.Exception -> L64
            int r2 = r0 + 1
            com.bytedance.keva.Keva r1 = LJFF()     // Catch: java.lang.Exception -> L64
            java.lang.String r0 = LIZLLL()     // Catch: java.lang.Exception -> L64
            java.lang.String r0 = O.O.C(r4, r0)     // Catch: java.lang.Exception -> L64
            r1.storeInt(r0, r2)     // Catch: java.lang.Exception -> L64
            if (r2 < r3) goto L70
            com.bytedance.keva.Keva r3 = LJFF()     // Catch: java.lang.Exception -> L64
            java.lang.String r2 = "daily_exit_date"
            java.util.Calendar r1 = java.util.Calendar.getInstance()     // Catch: java.lang.Exception -> L64
            r0 = 6
            int r0 = r1.get(r0)     // Catch: java.lang.Exception -> L64
            r3.storeInt(r2, r0)     // Catch: java.lang.Exception -> L64
            java.lang.String r2 = "QuestionCardFrequencyControl"
            java.lang.String r1 = "updateDailyCloseCount: add daily_exit_date"
            r0 = 4
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r2, r1)     // Catch: java.lang.Exception -> L64
            return
        L64:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.q.pre.que2"
            java.lang.String r2 = "udaiclocou"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl.LJIIL(com.ss.ugc.aweme.QuestionnaireStruct):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(com.ss.ugc.aweme.QuestionnaireStruct r8) {
        /*
            java.lang.String r5 = "checkDailyShowCount: canShowForDailyControl: "
            java.lang.String r3 = "daily_show_count_"
            boolean r0 = LJIIJ(r8)
            r7 = 1
            if (r0 != 0) goto Lc
            return r7
        Lc:
            if (r8 == 0) goto Lf
            goto L12
        Lf:
            r6 = 14
            goto L29
        L12:
            java.lang.String r0 = r8.feData     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto Lf
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L86
            r1.<init>(r0)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "questionnaire_extra"
            org.json.JSONObject r1 = r1.optJSONObject(r0)     // Catch: java.lang.Exception -> L86
            if (r1 == 0) goto Lf
            java.lang.String r0 = "ug_exit_days"
            int r6 = r1.optInt(r0)     // Catch: java.lang.Exception -> L86
        L29:
            com.bytedance.keva.Keva r2 = LJFF()     // Catch: java.lang.Exception -> L86
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L86
            r1.<init>(r3)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = LIZLLL()     // Catch: java.lang.Exception -> L86
            r1.append(r0)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L86
            r3 = 0
            int r1 = r2.getInt(r0, r3)     // Catch: java.lang.Exception -> L86
            r0 = 5
            if (r1 >= r0) goto L47
            r4 = 1
            goto L48
        L47:
            r4 = 0
        L48:
            java.util.Calendar r1 = java.util.Calendar.getInstance()     // Catch: java.lang.Exception -> L86
            r0 = 6
            int r2 = r1.get(r0)     // Catch: java.lang.Exception -> L86
            com.bytedance.keva.Keva r1 = LJFF()     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "daily_exit_date"
            int r0 = r1.getInt(r0, r3)     // Catch: java.lang.Exception -> L86
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)     // Catch: java.lang.Exception -> L86
            if (r0 <= r6) goto L64
            r3 = 1
            goto L65
        L64:
            r3 = 0
        L65:
            java.lang.String r2 = "QuestionCardFrequencyControl"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L86
            r1.<init>(r5)     // Catch: java.lang.Exception -> L86
            r1.append(r4)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = ", canShowForExitControl: "
            r1.append(r0)     // Catch: java.lang.Exception -> L86
            r1.append(r3)     // Catch: java.lang.Exception -> L86
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L86
            r0 = 4
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r2, r1)     // Catch: java.lang.Exception -> L86
            if (r4 == 0) goto L84
            if (r3 == 0) goto L84
            return r7
        L84:
            r7 = 0
            return r7
        L86:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.q.pre.que2"
            java.lang.String r2 = "chdaiscou"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl.LIZJ(com.ss.ugc.aweme.QuestionnaireStruct):boolean");
    }
}
