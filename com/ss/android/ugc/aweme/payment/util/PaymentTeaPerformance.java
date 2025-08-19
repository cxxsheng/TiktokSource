package com.ss.android.ugc.aweme.payment.util;

import X.C1692800u2l;
import X.C1694510u5W;
import X.C1694530u5Y;
import X.C1694610u5g;
import X.C1697090u9g;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.entertainment.api.IEntertainmentPerformanceApi;
import com.ss.android.ugc.aweme.entertainment.basement.apm.ApmOpState;
import com.ss.android.ugc.aweme.entertainment.basement.apm.EntertainmentPerformanceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieCardStep;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieXCardMonitor;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS160S1200000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes28.dex */
public final class PaymentTeaPerformance {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(671));

    public static void LJFF(String str) {
        String eventType;
        Map mapEmptyMap;
        String str2;
        Set set;
        long j;
        C1694530u5Y c1694530u5YLIZ;
        C1694510u5W c1694510u5W = (C1694510u5W) ((Map) LIZ.getValue()).get(str);
        if (c1694510u5W == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportEntBillVisit for ");
            sb.append(str);
            sb.append(" error, not contains");
            ALog.e("PaymentTeaPerformance", StringBuilderCache.release(sb));
            return;
        }
        if (c1694510u5W.LJIIIIZZ == 1) {
            Job job = c1694510u5W.LJIIIZ;
            if (job != null) {
                job.cancel(new CancellationException("cancel by report success"));
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - c1694510u5W.LJII;
            FeedParam feedParam = c1694510u5W.LIZLLL;
            if (feedParam != null) {
                eventType = feedParam.getEventType();
            } else {
                eventType = null;
            }
            EventMapBuilder eventMapBuilderLIZ = c1694510u5W.LIZ();
            eventMapBuilderLIZ.appendParam("ticket_entrance", c1694510u5W.LIZIZ.getType());
            eventMapBuilderLIZ.appendParam("client_session_id", c1694510u5W.LIZ);
            eventMapBuilderLIZ.appendParam("show_status", 1);
            eventMapBuilderLIZ.appendParam("show_duration", jCurrentTimeMillis);
            eventMapBuilderLIZ.appendParam("error_code", 0);
            eventMapBuilderLIZ.appendParam("error_msg", "");
            eventMapBuilderLIZ.appendParam("is_live_init", Boolean.valueOf(c1694510u5W.LJFF));
            eventMapBuilderLIZ.appendParam("page_name", c1694510u5W.LJ);
            String str3 = c1694510u5W.LIZ;
            if (str3 != null && str3.length() != 0 && (str2 = (String) ((LinkedHashMap) AutoOpenAnnieXCardMonitor.LIZ).get(str3)) != null && str2.length() != 0 && (set = (Set) ((LinkedHashMap) AutoOpenAnnieXCardMonitor.LIZIZ).get(str2)) != null && !set.isEmpty()) {
                HashMap map = new HashMap();
                AutoOpenAnnieCardStep autoOpenAnnieCardStep = AutoOpenAnnieCardStep.BEFORE_CHECK_AUTO_OPEN;
                AutoOpenAnnieCardStep autoOpenAnnieCardStep2 = AutoOpenAnnieCardStep.START_CHECK_AUTO_OPEN;
                C1694530u5Y c1694530u5YLIZ2 = AutoOpenAnnieXCardMonitor.LIZ(autoOpenAnnieCardStep, set);
                if (c1694530u5YLIZ2 != null && (c1694530u5YLIZ = AutoOpenAnnieXCardMonitor.LIZ(autoOpenAnnieCardStep2, set)) != null) {
                    j = c1694530u5YLIZ.LIZIZ - c1694530u5YLIZ2.LIZIZ;
                } else {
                    j = Long.MIN_VALUE;
                }
                if (j != Long.MIN_VALUE) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    Locale locale = Locale.ROOT;
                    String lowerCase = "BEFORE_CHECK_AUTO_OPEN".toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    sb2.append(lowerCase);
                    sb2.append("_to_");
                    String lowerCase2 = "START_CHECK_AUTO_OPEN".toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    sb2.append(lowerCase2);
                    map.put(StringBuilderCache.release(sb2), String.valueOf(j));
                }
                AutoOpenAnnieCardStep autoOpenAnnieCardStep3 = AutoOpenAnnieCardStep.RECEIVE_ENT_BILL_RECALL;
                C1694530u5Y c1694530u5YLIZ3 = AutoOpenAnnieXCardMonitor.LIZ(autoOpenAnnieCardStep, set);
                mapEmptyMap = map;
                if (c1694530u5YLIZ3 != null) {
                    C1694530u5Y c1694530u5YLIZ4 = AutoOpenAnnieXCardMonitor.LIZ(autoOpenAnnieCardStep3, set);
                    mapEmptyMap = map;
                    if (c1694530u5YLIZ4 != null) {
                        long j2 = c1694530u5YLIZ4.LIZIZ - c1694530u5YLIZ3.LIZIZ;
                        mapEmptyMap = map;
                        if (j2 != Long.MIN_VALUE) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            Locale locale2 = Locale.ROOT;
                            String lowerCase3 = "BEFORE_CHECK_AUTO_OPEN".toLowerCase(locale2);
                            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                            sb3.append(lowerCase3);
                            sb3.append("_to_");
                            String lowerCase4 = "RECEIVE_ENT_BILL_RECALL".toLowerCase(locale2);
                            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                            sb3.append(lowerCase4);
                            map.put(StringBuilderCache.release(sb3), String.valueOf(j2));
                            mapEmptyMap = map;
                        }
                    }
                }
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                eventMapBuilderLIZ.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
            C1697090u9g.LJIILJJIL(eventType, "ce_paidcontent_click_orderpage_status", eventMapBuilderLIZ.builder(), c1694510u5W.LIZJ, null);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("reportBillVisitSuccess[");
            sb4.append(c1694510u5W.LIZ);
            sb4.append("] show_duration=");
            sb4.append(jCurrentTimeMillis);
            ALog.i("PaymentTeaPerformance", StringBuilderCache.release(sb4));
            c1694510u5W.LJIIIIZZ = 3;
        }
    }

    public static void LIZLLL(Aweme aweme, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        String eventType = feedParam.getEventType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
        eventMapBuilderNewBuilder.appendParam(c1694610u5g.LJIILL(aweme));
        eventMapBuilderNewBuilder.appendParam(c1694610u5g.LJIJI(feedParam));
        eventMapBuilderNewBuilder.appendParam("enter_from", feedParam.getEventType());
        eventMapBuilderNewBuilder.appendParam("previous_page", feedParam.getPreviousPage());
        String playletFromGroupId = aweme.getPlayletFromGroupId();
        if (playletFromGroupId == null) {
            playletFromGroupId = feedParam.getFromGroupId();
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", playletFromGroupId);
        eventMapBuilderNewBuilder.appendParam("is_have_coupon", C1692800u2l.LIZ(aweme) ? 1 : 0);
        C1697090u9g.LJIILJJIL(eventType, "ce_paidcontent_block_orderpage_ready", eventMapBuilderNewBuilder.builder(), aweme, null);
    }

    public static void LIZ(Aweme aweme, FeedParam feedParam, String reason) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(reason, "reason");
        String eventType = feedParam.getEventType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
        eventMapBuilderNewBuilder.appendParam(c1694610u5g.LJIILL(aweme));
        eventMapBuilderNewBuilder.appendParam(c1694610u5g.LJIJI(feedParam));
        eventMapBuilderNewBuilder.appendParam("enter_from", feedParam.getEventType());
        eventMapBuilderNewBuilder.appendParam("previous_page", feedParam.getPreviousPage());
        String playletFromGroupId = aweme.getPlayletFromGroupId();
        if (playletFromGroupId == null) {
            playletFromGroupId = feedParam.getFromGroupId();
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", playletFromGroupId);
        eventMapBuilderNewBuilder.appendParam("is_have_coupon", C1692800u2l.LIZ(aweme) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("fail_reason", reason);
        eventMapBuilderNewBuilder.appendParam("error_extra", reason);
        C1697090u9g.LJIILJJIL(eventType, "ce_paidcontent_orderpage_pull_up_repeatedly", eventMapBuilderNewBuilder.builder(), aweme, null);
    }

    public static void LIZIZ(Aweme aweme, FeedParam feedParam, String reason) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(reason, "reason");
        String eventType = feedParam.getEventType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
        eventMapBuilderNewBuilder.appendParam(c1694610u5g.LJIILL(aweme));
        eventMapBuilderNewBuilder.appendParam(c1694610u5g.LJIJI(feedParam));
        eventMapBuilderNewBuilder.appendParam("enter_from", feedParam.getEventType());
        eventMapBuilderNewBuilder.appendParam("previous_page", feedParam.getPreviousPage());
        String playletFromGroupId = aweme.getPlayletFromGroupId();
        if (playletFromGroupId == null) {
            playletFromGroupId = feedParam.getFromGroupId();
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", playletFromGroupId);
        eventMapBuilderNewBuilder.appendParam("is_have_coupon", C1692800u2l.LIZ(aweme) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("fail_reason", reason);
        eventMapBuilderNewBuilder.appendParam("error_extra", reason);
        C1697090u9g.LJIILJJIL(eventType, "ce_paidcontent_auto_open_orderpage_fail", eventMapBuilderNewBuilder.builder(), aweme, null);
    }

    public static void LJ(int i, String str, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (str == null) {
            return;
        }
        C1694510u5W c1694510u5W = (C1694510u5W) ((Map) LIZ.getValue()).get(str);
        if (c1694510u5W == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportEntBillClientError for ");
            sb.append(str);
            sb.append(" error, not contains");
            ALog.e("PaymentTeaPerformance", StringBuilderCache.release(sb));
            return;
        }
        if (c1694510u5W.LJIIIIZZ == 1) {
            Job job = c1694510u5W.LJIIIZ;
            if (job != null) {
                job.cancel(new CancellationException("cancel by report fail"));
            }
            c1694510u5W.LIZIZ(i, errorMsg);
            c1694510u5W.LJIIIIZZ = 2;
        }
    }

    public static void LIZJ(Aweme aweme, FeedParam feedParam, String reason, String errorExtra) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(errorExtra, "errorExtra");
        String eventType = feedParam.getEventType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
        eventMapBuilderNewBuilder.appendParam(c1694610u5g.LJIILL(aweme));
        eventMapBuilderNewBuilder.appendParam(c1694610u5g.LJIJI(feedParam));
        eventMapBuilderNewBuilder.appendParam("enter_from", feedParam.getEventType());
        eventMapBuilderNewBuilder.appendParam("previous_page", feedParam.getPreviousPage());
        String playletFromGroupId = aweme.getPlayletFromGroupId();
        if (playletFromGroupId == null) {
            playletFromGroupId = feedParam.getFromGroupId();
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", playletFromGroupId);
        eventMapBuilderNewBuilder.appendParam("is_have_coupon", C1692800u2l.LIZ(aweme) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("fail_reason", reason);
        eventMapBuilderNewBuilder.appendParam("error_extra", errorExtra);
        C1697090u9g.LJIILJJIL(eventType, "ce_paidcontent_block_orderpage_fail", eventMapBuilderNewBuilder.builder(), aweme, null);
    }

    public static String LJI(TicketEntrance ticketEntrance, Aweme aweme, FeedParam feedParam, String pageName, String str) {
        String eventType;
        boolean z;
        C1694510u5W c1694510u5W;
        String eventType2;
        String strRelease = str;
        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        String str2 = "";
        if (aweme == null) {
            return "";
        }
        IEntertainmentPerformanceApi iEntertainmentPerformanceApiLJFF = EntertainmentPerformanceImpl.LJFF();
        if (feedParam == null || (eventType = feedParam.getEventType()) == null) {
            eventType = "";
        }
        ApmOpState apmOpState = ApmOpState.OPEN_LYNX_VIEW;
        iEntertainmentPerformanceApiLJFF.LJ(eventType, apmOpState, new ALambdaS160S1200000_33(pageName, feedParam, aweme, 2));
        if (feedParam != null && (eventType2 = feedParam.getEventType()) != null) {
            str2 = eventType2;
        }
        new ALambdaS160S1200000_33(pageName, feedParam, aweme, 3);
        iEntertainmentPerformanceApiLJFF.LIZIZ(str2, apmOpState);
        if (strRelease == null || strRelease.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cs_");
            sb.append(System.currentTimeMillis());
            sb.append('_');
            sb.append(aweme.getAid());
            strRelease = StringBuilderCache.release(sb);
        }
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        Lazy lazy = LIZ;
        if (((Map) lazy.getValue()).containsKey(strRelease) && (c1694510u5W = (C1694510u5W) ((Map) lazy.getValue()).get(strRelease)) != null) {
            Job job = c1694510u5W.LJIIIZ;
            if (job != null) {
                job.cancel(new CancellationException("cancel by manual"));
            }
            c1694510u5W.LJIIIIZZ = 0;
        }
        C1694510u5W c1694510u5W2 = new C1694510u5W(strRelease, ticketEntrance, aweme, feedParam, pageName, z);
        ((Map) lazy.getValue()).put(strRelease, c1694510u5W2);
        Job job2 = c1694510u5W2.LJIIIZ;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        c1694510u5W2.LJII = System.currentTimeMillis();
        c1694510u5W2.LJIIIIZZ = 1;
        c1694510u5W2.LJIIIZ = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new EntBillVisitReportTask$click$1(c1694510u5W2, null), 3, null);
        return strRelease;
    }
}
