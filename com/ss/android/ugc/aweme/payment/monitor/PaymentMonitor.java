package com.ss.android.ugc.aweme.payment.monitor;

import X.C03O8;
import X.C1692510u2I;
import X.C1692870u2s;
import X.C1692920u2x;
import X.C1692960u31;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1693460u3p;
import X.C1693640u47;
import X.C1693650u48;
import X.C1693890u4W;
import X.C1693930u4a;
import X.C1693940u4b;
import X.C1694250u56;
import X.C1695430u70;
import X.C1695730u7U;
import X.C1697090u9g;
import X.C470580IQr;
import X.C8203032g;
import Y.AConsumerS120S0100000_33;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.experiment.IAARefreshTimeOptimize;
import com.ss.android.ugc.aweme.payment.experiment.PaymentPlayMonitorEnable;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus;
import com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.aweme.EntVideoDetailStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PaymentMonitor {
    public static Disposable LIZ;
    public static C1693650u48 LIZIZ;
    public static final LruCache<String, Boolean> LIZJ = new LruCache<>(100);
    public static final List<C470580IQr> LIZLLL = new ArrayList();
    public static final Map<String, Set<String>> LJ = new LinkedHashMap();

    public static String LJI() {
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        StringBuilder sb = new StringBuilder();
        Iterator it = ArrayIteratorKt.iterator(stackTrace);
        while (it.hasNext()) {
            StackTraceElement stackTraceElement = (StackTraceElement) it.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(stackTraceElement.getClassName());
            sb2.append('.');
            sb2.append(stackTraceElement.getMethodName());
            sb2.append('(');
            sb2.append(stackTraceElement.getFileName());
            sb2.append(':');
            sb2.append(stackTraceElement.getLineNumber());
            sb2.append(')');
            sb.append(StringBuilderCache.release(sb2));
            sb.append("\n");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static boolean LJIJJLI(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        EntVideoDetailStruct entVideoDetailStruct = aweme.entVideoDetail;
        if (entVideoDetailStruct != null && !entVideoDetailStruct.isEntEncryptVideo) {
            return false;
        }
        if (!C1692510u2I.LIZIZ(aweme) && !C1693080u3D.LJIIIZ(aweme)) {
            C1692510u2I.LIZ(aweme);
            return false;
        }
        return true;
    }

    public static Map LJ(C1693640u47 c1693640u47) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!(c1693640u47 instanceof C1693890u4W)) {
            linkedHashMap.put("unlock_episode", c1693640u47.LJFF.toString());
        }
        linkedHashMap.put("event_id", String.valueOf(c1693640u47.LJIILIIL));
        linkedHashMap.put("container_id", String.valueOf(c1693640u47.LJ));
        return linkedHashMap;
    }

    public static String LJIIIIZZ(Aweme aweme) {
        if (aweme != null) {
            if (aweme.isSeriesAweme()) {
                return aweme.getSeriesId();
            }
            if (aweme.isMixAweme()) {
                return aweme.getMixId();
            }
            if (aweme.isCopyRightLongVideo()) {
                return C1695730u7U.LJIIZILJ(aweme);
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01a5 A[PHI: r5
      0x01a5: PHI (r5v12 long) = (r5v10 long), (r5v19 long) binds: [B:64:0x019a, B:39:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ca A[PHI: r5
      0x01ca: PHI (r5v3 long) = (r5v1 long), (r5v23 long) binds: [B:75:0x01bf, B:13:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZJ(X.C1693650u48 r12) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor.LIZJ(X.0u48):java.util.Map");
    }

    public static Map LJFF(C1693640u47 c1693640u47) {
        Object obj;
        Object obj2;
        HashMap map;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("status", Integer.valueOf(c1693640u47.LIZ));
        linkedHashMap.put("a_id", c1693640u47.LIZIZ);
        linkedHashMap.put("order_id", c1693640u47.LJIILLIIL);
        linkedHashMap.put("video_type", Integer.valueOf(c1693640u47.LIZJ));
        linkedHashMap.put("order_type", Integer.valueOf(c1693640u47.LIZLLL));
        Boolean bool = c1693640u47.LJIIIIZZ;
        Boolean bool2 = Boolean.TRUE;
        String str = "0";
        if (!Intrinsics.areEqual(bool, bool2)) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("from_purchase", obj);
        if (!Intrinsics.areEqual(c1693640u47.LJI, bool2)) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("from_ad", obj2);
        if (Intrinsics.areEqual(c1693640u47.LJIIIZ, bool2)) {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("from_recharge", str);
        linkedHashMap.put("source", c1693640u47.LJIIJJI);
        if (c1693640u47 instanceof C1693890u4W) {
            linkedHashMap.put("content_id", ((C1693890u4W) c1693640u47).LJIIZILJ);
        } else if (c1693640u47 instanceof C1693940u4b) {
            linkedHashMap.put("content_id", ((C1693940u4b) c1693640u47).LJIIZILJ);
        } else if (c1693640u47 instanceof C1693930u4a) {
            linkedHashMap.put("content_id", ((C1693930u4a) c1693640u47).LJIIZILJ);
        }
        try {
            if (!TextUtils.isEmpty(c1693640u47.LJIILJJIL) && (map = (HashMap) GsonUtil.fromJson(c1693640u47.LJIILJJIL, (Class) new HashMap().getClass())) != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (Intrinsics.areEqual(entry.getKey(), "enter_from")) {
                        linkedHashMap.put("pay_enter_from", entry.getValue());
                    }
                    if (Intrinsics.areEqual(entry.getKey(), "previous_page")) {
                        linkedHashMap.put("pay_previous_page", entry.getValue());
                    }
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.mon.PaymentMonitor", "generatePayResultParams", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
        return linkedHashMap;
    }

    public static Map LIZLLL(String str, String str2) {
        PaidContentStatusMap.INSTANCE.getClass();
        C1693650u48 c1693650u48LIZLLL = PaidContentStatusMap.LIZLLL(str, str2);
        if (c1693650u48LIZLLL == null) {
            return new LinkedHashMap();
        }
        return LIZJ(c1693650u48LIZLLL);
    }

    public static Map LJII(Aweme aweme, String str) {
        C03O8 c03o8 = new C03O8();
        c03o8.LIZ(new C1692870u2s(aweme, str));
        c03o8.LIZ(new C8203032g(str));
        c03o8.LIZ(new C1692920u2x(aweme, str));
        c03o8.LIZ(new C1692960u31(str, aweme));
        Map<String, String> mapLIZIZ = c03o8.LIZIZ();
        Map<String, String> mapLJII = C1697090u9g.LJII(null, null, null, aweme, null, Boolean.FALSE);
        if (mapLJII != null) {
            mapLIZIZ.putAll(mapLJII);
        }
        return mapLIZIZ;
    }

    public static void LJIIJJI(VideoItemParams videoItemParams, Map extra) {
        FeedParam feedParamLJJ;
        String eventType;
        String previousPage;
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!PaymentPlayMonitorEnable.LIZ() || videoItemParams == null || videoItemParams.getAweme() == null || !C1692510u2I.LIZJ(videoItemParams.getAweme())) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FeedParam feedParamLJJ2 = videoItemParams.LJJ();
        String str = "";
        if ((feedParamLJJ2 == null || (eventType = feedParamLJJ2.getEnterFrom()) == null) && ((feedParamLJJ = videoItemParams.LJJ()) == null || (eventType = feedParamLJJ.getEventType()) == null)) {
            eventType = "";
        }
        linkedHashMap.put("enter_from", eventType);
        FeedParam feedParamLJJ3 = videoItemParams.LJJ();
        if (feedParamLJJ3 != null && (previousPage = feedParamLJJ3.getPreviousPage()) != null) {
            str = previousPage;
        }
        linkedHashMap.put("previous_page", str);
        for (Map.Entry entry : extra.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        LJIIJ(videoItemParams.getAweme(), linkedHashMap, false);
    }

    public static void LJIILIIL(C1693640u47 result, final String source) {
        C1693650u48 c1693650u48LJI;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!PaymentPlayMonitorEnable.LIZ()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) LJFF(result)).entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        linkedHashMap.put("source", source);
        for (Map.Entry entry2 : ((LinkedHashMap) LJ(result)).entrySet()) {
            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
        }
        C1693650u48 c1693650u48 = null;
        C1695430u70.LJI(null, "payment_receive_pay_message", "monitorPaymentEventReceived", linkedHashMap, linkedHashMap2);
        PaidContentStatusMap.INSTANCE.getClass();
        LruCache<String, Boolean> lruCache = PaidContentStatusMap.LJIIIZ;
        String str = result.LJIILLIIL;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!Intrinsics.areEqual(lruCache.get(str), Boolean.TRUE)) {
            if (result.LIZ == PayStatus.SUCCESS.getType()) {
                Disposable disposable = LIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                C1693650u48 c1693650u482 = LIZIZ;
                if (c1693650u482 != null) {
                    C1693640u47 c1693640u47 = c1693650u482.LIZ;
                    if (PaymentPlayMonitorEnable.LIZ() && c1693640u47 != null && (c1693650u48LJI = PaidContentStatusMap.LJI(c1693640u47)) != null) {
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        for (Map.Entry entry3 : ((LinkedHashMap) LJFF(c1693650u48LJI.LIZ)).entrySet()) {
                            if (!linkedHashMap3.containsKey(entry3.getKey())) {
                                linkedHashMap3.put(entry3.getKey(), String.valueOf(entry3.getValue()));
                            }
                        }
                        linkedHashMap3.put("source", source);
                        linkedHashMap3.put("error_code", "407");
                        linkedHashMap3.put("error_name", "receive_new_pay_success");
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        linkedHashMap4.putAll(LJ(c1693650u48LJI.LIZ));
                        linkedHashMap4.putAll(LIZJ(c1693650u48LJI));
                        linkedHashMap4.put("new_a_id", String.valueOf(result.LIZIZ));
                        String strLIZ = result.LIZ();
                        strLIZ.toString();
                        linkedHashMap4.put("new_content_id", strLIZ);
                        if (!(result instanceof C1693890u4W)) {
                            linkedHashMap4.put("new_unlock_episode", result.LJFF.toString());
                        }
                        linkedHashMap4.put("new_event_id", String.valueOf(result.LJIILIIL));
                        C1695430u70.LJI(null, "payment_received_new_pay_success", "monitorTimeOut", linkedHashMap3, linkedHashMap4);
                        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                        linkedHashMap5.putAll(linkedHashMap3);
                        linkedHashMap5.putAll(linkedHashMap4);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_after_pay_video_play_result", linkedHashMap5, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorNewResultArrive", "(Lcom/ss/android/ugc/aweme/payment/feedrefresh/base/BaseRefreshPayResult;Lcom/ss/android/ugc/aweme/payment/feedrefresh/base/BaseRefreshPayResult;Ljava/lang/String;)V", "0");
                        PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
                        C1693640u47 c1693640u472 = c1693650u48LJI.LIZ;
                        paidContentStatusMap.getClass();
                        PaidContentStatusMap.LJIIIIZZ(c1693640u472);
                    }
                }
                PaidContentStatusMap paidContentStatusMap2 = PaidContentStatusMap.INSTANCE;
                long jCurrentTimeMillis = System.currentTimeMillis();
                paidContentStatusMap2.getClass();
                C1693650u48 c1693650u483 = new C1693650u48(result, jCurrentTimeMillis);
                if (!TextUtils.isEmpty(result.LIZIZ) && !Intrinsics.areEqual(result.LIZIZ, "0")) {
                    Map<String, C1693650u48> map = PaidContentStatusMap.LJII;
                    String str3 = result.LIZIZ;
                    if (str3 == null) {
                        str3 = "";
                    }
                    map.put(str3, c1693650u483);
                    c1693650u48 = c1693650u483;
                } else {
                    String strLIZJ = PaidContentStatusMap.LIZJ(result);
                    if (!TextUtils.isEmpty(strLIZJ)) {
                        PaidContentStatusMap.LJII.put(strLIZJ, c1693650u483);
                    }
                }
                LIZIZ = c1693650u48;
                LIZ = Observable.timer(180L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new Function1<Long, Unit>() { // from class: com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor$monitorPaymentEventReceived$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                        C1693640u47 c1693640u473;
                        C1693650u48 c1693650u484 = PaymentMonitor.LIZIZ;
                        if (c1693650u484 != null) {
                            c1693640u473 = c1693650u484.LIZ;
                        } else {
                            c1693640u473 = null;
                        }
                        String source2 = source;
                        Intrinsics.checkNotNullParameter(source2, "source");
                        if (PaymentPlayMonitorEnable.LIZ() && c1693640u473 != null) {
                            PaidContentStatusMap.INSTANCE.getClass();
                            C1693650u48 c1693650u48LJI2 = PaidContentStatusMap.LJI(c1693640u473);
                            if (c1693650u48LJI2 != null) {
                                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                                for (Map.Entry entry4 : ((LinkedHashMap) PaymentMonitor.LJFF(c1693650u48LJI2.LIZ)).entrySet()) {
                                    if (!linkedHashMap6.containsKey(entry4.getKey())) {
                                        linkedHashMap6.put(entry4.getKey(), String.valueOf(entry4.getValue()));
                                    }
                                }
                                linkedHashMap6.put("source", source2);
                                linkedHashMap6.put("error_code", "406");
                                linkedHashMap6.put("error_name", "time_out");
                                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                                linkedHashMap7.putAll(PaymentMonitor.LJ(c1693650u48LJI2.LIZ));
                                linkedHashMap7.putAll(PaymentMonitor.LIZJ(c1693650u48LJI2));
                                C1695430u70.LJI(null, "payment_play_time_out", "monitorTimeOut", linkedHashMap6, linkedHashMap7);
                                LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                                linkedHashMap8.putAll(linkedHashMap6);
                                linkedHashMap8.putAll(linkedHashMap7);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_after_pay_video_play_result", linkedHashMap8, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorTimeOut", "(Lcom/ss/android/ugc/aweme/payment/feedrefresh/base/BaseRefreshPayResult;Ljava/lang/String;)V", "0");
                                PaidContentStatusMap paidContentStatusMap3 = PaidContentStatusMap.INSTANCE;
                                C1693640u47 c1693640u474 = c1693650u48LJI2.LIZ;
                                paidContentStatusMap3.getClass();
                                PaidContentStatusMap.LJIIIIZZ(c1693640u474);
                            }
                        }
                        PaymentMonitor.LIZIZ = null;
                        return Unit.INSTANCE;
                    }
                }, 64));
            }
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                linkedHashMap6.put(entry4.getKey(), String.valueOf(entry4.getValue()));
            }
            for (Map.Entry entry5 : linkedHashMap2.entrySet()) {
                Object key = entry5.getKey();
                String str4 = (String) entry5.getValue();
                str4.toString();
                linkedHashMap6.put(key, str4);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_receive_pay_message", linkedHashMap6, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorPaymentEventReceived", "(Lcom/ss/android/ugc/aweme/payment/feedrefresh/base/BaseRefreshPayResult;Ljava/lang/String;)V", "0");
            PaidContentStatusMap.INSTANCE.getClass();
            LruCache<String, Boolean> lruCache2 = PaidContentStatusMap.LJIIIZ;
            String str5 = result.LJIILLIIL;
            if (str5 != null) {
                str2 = str5;
            }
            lruCache2.put(str2, Boolean.TRUE);
        }
    }

    public static String LIZ(UrlModel urlModel, String str, boolean z) {
        if (urlModel == null || TextUtils.isEmpty(urlModel.getaK()) != z) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": ");
        sb.append(urlModel);
        return StringBuilderCache.release(sb);
    }

    public static void LJIILLIIL(Aweme aweme, String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("previous_page", str2);
        C1695430u70.LJI(aweme, "playlet_inner_feed_initial_data", "monitorPlayletDetailInitialData", linkedHashMap, LJII(aweme, "playlet_detail_initial_data"));
    }

    public static void LJIIIZ(Aweme aweme, VideoItemParams videoItemParams, String exitAction) {
        String eventType;
        FeedParam feedParamLJJ;
        String previousPage;
        FeedParam feedParamLJJ2;
        FeedParam feedParamLJJ3;
        Intrinsics.checkNotNullParameter(exitAction, "exitAction");
        if (!PaymentPlayMonitorEnable.LIZ() || aweme == null) {
            return;
        }
        PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
        String aid = aweme.getAid();
        paidContentStatusMap.getClass();
        C1693650u48 c1693650u48LJ = PaidContentStatusMap.LJ(aid);
        if (c1693650u48LJ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = "";
            if (videoItemParams == null || (((feedParamLJJ2 = videoItemParams.LJJ()) == null || (eventType = feedParamLJJ2.getEnterFrom()) == null) && ((feedParamLJJ3 = videoItemParams.LJJ()) == null || (eventType = feedParamLJJ3.getEventType()) == null))) {
                eventType = "";
            }
            linkedHashMap.put("enter_from", eventType);
            if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null && (previousPage = feedParamLJJ.getPreviousPage()) != null) {
                str = previousPage;
            }
            linkedHashMap.put("previous_page", str);
            linkedHashMap.put("exit_action", exitAction);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(LJII(aweme, "leave"));
            c1693650u48LJ.LJII = Long.valueOf(System.currentTimeMillis());
            C1695430u70.LJI(aweme, "payment_leave_video_after_pay", "monitorPlay", linkedHashMap, linkedHashMap2);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.putAll(linkedHashMap);
            linkedHashMap3.putAll(linkedHashMap2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_leave_video_after_pay", linkedHashMap3, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorLeavePaymentVideo", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Ljava/lang/String;)V", "0");
        }
    }

    public static void LJIIJ(Aweme aweme, Map extra, boolean z) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!PaymentPlayMonitorEnable.LIZ()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LJII(aweme, "start_load_new_data"));
        C1695430u70.LJI(aweme, "payment_video_load_new_data_start", "monitorLoadNewAweme", extra, linkedHashMap);
        String aid = null;
        if (z) {
            PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            String strLJIIIIZZ = LJIIIIZZ(aweme);
            long jCurrentTimeMillis = System.currentTimeMillis();
            paidContentStatusMap.getClass();
            C1693650u48 c1693650u48LIZLLL = PaidContentStatusMap.LIZLLL(aid, strLJIIIIZZ);
            if (c1693650u48LIZLLL != null) {
                c1693650u48LIZLLL.LIZLLL = Long.valueOf(jCurrentTimeMillis);
            }
        } else {
            PaidContentStatusMap paidContentStatusMap2 = PaidContentStatusMap.INSTANCE;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            String strLJIIIIZZ2 = LJIIIIZZ(aweme);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            paidContentStatusMap2.getClass();
            C1693650u48 c1693650u48LIZLLL2 = PaidContentStatusMap.LIZLLL(aid, strLJIIIIZZ2);
            if (c1693650u48LIZLLL2 != null) {
                c1693650u48LIZLLL2.LIZJ = Long.valueOf(jCurrentTimeMillis2);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : extra.entrySet()) {
            linkedHashMap2.put(entry.getKey(), entry.getValue());
        }
        linkedHashMap2.putAll(linkedHashMap);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_video_load_new_data_start", linkedHashMap2, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorLoadNewAweme", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/util/Map;Z)V", "0");
    }

    public static void LJIILL(Aweme aweme, Map category, Map extra) {
        String uri;
        VideoUrlModel playAddr;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!PaymentPlayMonitorEnable.LIZ() || aweme == null || !C1692510u2I.LIZJ(aweme)) {
            return;
        }
        PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
        String aid = aweme.getAid();
        paidContentStatusMap.getClass();
        if (PaidContentStatusMap.LJ(aid) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Video video = aweme.getVideo();
            if (video == null || (playAddr = video.getPlayAddr()) == null || (uri = playAddr.getUri()) == null) {
                uri = "";
            }
            linkedHashMap.put("video_id", uri);
            linkedHashMap.putAll(extra);
            linkedHashMap.putAll(LJII(aweme, "try_play"));
            C1695430u70.LJI(aweme, "payment_try_play_after_pay", "monitorPlay", category, linkedHashMap);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : category.entrySet()) {
                Object key = entry.getKey();
                String str = (String) entry.getValue();
                str.toString();
                linkedHashMap2.put(key, str);
            }
            PaidContentStatusMap paidContentStatusMap2 = PaidContentStatusMap.INSTANCE;
            String aid2 = aweme.getAid();
            long jCurrentTimeMillis = System.currentTimeMillis();
            paidContentStatusMap2.getClass();
            C1693650u48 c1693650u48LIZLLL = PaidContentStatusMap.LIZLLL(aid2, null);
            if (c1693650u48LIZLLL != null) {
                c1693650u48LIZLLL.LJI = Long.valueOf(jCurrentTimeMillis);
            }
            linkedHashMap2.putAll(linkedHashMap);
            linkedHashMap2.putAll(LIZLLL(aweme.getAid(), null));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_try_play_after_pay", linkedHashMap2, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorPlay", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/util/Map;Ljava/util/Map;)V", "0");
        }
    }

    public static void LJIJI(String str, String str2, Map map) {
        Map<String, C1693460u3p> map2;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            List<C470580IQr> list = LIZLLL;
            if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
                ((ArrayList) LIZLLL).add(new C470580IQr(str));
            } else {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((C470580IQr) it.next()).LIZ, str)) {
                        C470580IQr c470580IQr = (C470580IQr) CollectionsKt___CollectionsKt.lastOrNull((List) LIZLLL);
                        while (c470580IQr != null && !Intrinsics.areEqual(c470580IQr.LIZ, str)) {
                            List<C470580IQr> list2 = LIZLLL;
                            CollectionsKt__MutableCollectionsKt.removeLast(list2);
                            c470580IQr = (C470580IQr) CollectionsKt___CollectionsKt.lastOrNull((List) list2);
                        }
                    }
                }
                ((ArrayList) LIZLLL).add(new C470580IQr(str));
            }
            List<C470580IQr> list3 = LIZLLL;
            C470580IQr c470580IQr2 = (C470580IQr) CollectionsKt___CollectionsKt.lastOrNull((List) list3);
            if (c470580IQr2 != null && (map2 = c470580IQr2.LIZIZ) != null) {
                if (map2.containsKey(str2)) {
                    C1693460u3p c1693460u3p = map2.get(str2);
                    if (c1693460u3p != null) {
                        c1693460u3p.LIZJ = Long.valueOf(System.currentTimeMillis());
                    }
                } else {
                    map2.put(str2, new C1693460u3p(null, null, Long.valueOf(System.currentTimeMillis()), null, null, map, 59));
                }
            }
            ALog.i("PaymentMonitor", "recordIaaPreloadOrPrepareTime, aid: " + str2 + ", stack: " + list3);
        }
    }

    public static void LJIJ(String str, String str2, Map logMap) {
        Map<String, C1693460u3p> map;
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            List<C470580IQr> list = LIZLLL;
            if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
                ((ArrayList) LIZLLL).add(new C470580IQr(str));
            } else {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((C470580IQr) it.next()).LIZ, str)) {
                        C470580IQr c470580IQr = (C470580IQr) CollectionsKt___CollectionsKt.lastOrNull((List) LIZLLL);
                        while (c470580IQr != null && !Intrinsics.areEqual(c470580IQr.LIZ, str)) {
                            List<C470580IQr> list2 = LIZLLL;
                            CollectionsKt__MutableCollectionsKt.removeLast(list2);
                            c470580IQr = (C470580IQr) CollectionsKt___CollectionsKt.lastOrNull((List) list2);
                        }
                    }
                }
                ((ArrayList) LIZLLL).add(new C470580IQr(str));
            }
            C470580IQr c470580IQr2 = (C470580IQr) CollectionsKt___CollectionsKt.lastOrNull((List) LIZLLL);
            if (c470580IQr2 != null && (map = c470580IQr2.LIZIZ) != null) {
                if (map.containsKey(str2)) {
                    C1693460u3p c1693460u3p = map.get(str2);
                    if (c1693460u3p != null && c1693460u3p.LIZIZ != null) {
                        C1693460u3p c1693460u3pRemove = map.remove(str2);
                        if (c1693460u3pRemove != null) {
                            Long l = c1693460u3pRemove.LIZIZ;
                            long jLongValue3 = 0;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            Long l2 = c1693460u3pRemove.LIZLLL;
                            if (l2 != null) {
                                jLongValue2 = l2.longValue();
                            } else {
                                jLongValue2 = 0;
                            }
                            long j = jLongValue - jLongValue2;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Long l3 = c1693460u3pRemove.LIZJ;
                            if (l3 != null) {
                                jLongValue3 = l3.longValue();
                            }
                            long j2 = jCurrentTimeMillis - jLongValue3;
                            String str3 = c1693460u3pRemove.LJ;
                            if (str3 == null) {
                                str3 = "";
                            }
                            LJIJJ(0L, j2, j, str3, c1693460u3pRemove.LJFF, logMap, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_same_page", ProfileManager.VERSION)));
                            return;
                        }
                        return;
                    }
                    C1693460u3p c1693460u3p2 = map.get(str2);
                    if (c1693460u3p2 == null) {
                        return;
                    }
                    c1693460u3p2.LIZ = Long.valueOf(System.currentTimeMillis());
                    return;
                }
                map.put(str2, new C1693460u3p(Long.valueOf(System.currentTimeMillis()), null, null, null, null, logMap, 62));
            }
        }
    }

    public static void LIZIZ(Aweme aweme, String str, Map map, Boolean bool) {
        String aKVar;
        String str2;
        Object obj;
        String str3;
        VideoUrlModel playAddrOrigin;
        Video video = aweme.getVideo();
        VideoUrlModel playAddrOrigin2 = null;
        if (video != null && (playAddrOrigin = video.getPlayAddrOrigin()) != null) {
            aKVar = playAddrOrigin.getaK();
        } else {
            aKVar = null;
        }
        if (!Intrinsics.areEqual(Boolean.valueOf(!TextUtils.isEmpty(aKVar)), bool)) {
            map.put("content_id", String.valueOf(aweme.getAid()));
            Video video2 = aweme.getVideo();
            if (video2 != null) {
                playAddrOrigin2 = video2.getPlayAddrOrigin();
            }
            map.put("play_url", String.valueOf(playAddrOrigin2));
            map.put("payment_status", str);
            EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
            String str4 = "";
            if (entertainmentProductStruct == null || (str2 = entertainmentProductStruct.productIdStr) == null) {
                str2 = "";
            }
            map.put("spu_id", str2);
            EntertainmentProductStruct entertainmentProductStruct2 = aweme.entertainmentProductInfo;
            if (entertainmentProductStruct2 != null && (str3 = entertainmentProductStruct2.skuIdStr) != null) {
                str4 = str3;
            }
            map.put("sku_id", str4);
            boolean zLJIIIZ = C1693090u3E.LJIIIZ(aweme);
            String str5 = ProfileManager.VERSION;
            if (!zLJIIIZ || (C1693080u3D.LIZJ(aweme) && !C1693090u3E.LJ(aweme))) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("can_preview", obj);
            if (!C1693080u3D.LJIIIZ(aweme)) {
                str5 = "0";
            }
            map.put("is_limited_free", str5);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_play_url_invalid", (Map<String, String>) map, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "checkUrlStatus", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;)V", "0");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02d3 A[PHI: r17
      0x02d3: PHI (r17v1 com.ss.android.ugc.aweme.feed.model.Aweme) = (r17v0 com.ss.android.ugc.aweme.feed.model.Aweme), (r17v5 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:96:0x02c9, B:99:0x02d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme r17, com.ss.android.ugc.aweme.feed.model.VideoItemParams r18, X.C1693640u47 r19, java.util.Map r20) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor.LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.VideoItemParams, X.0u47, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme r14, com.ss.android.ugc.aweme.feed.param.FeedParam r15, java.util.Map r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor.LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.param.FeedParam, java.util.Map, boolean):boolean");
    }

    public static void LJIIZILJ(Aweme aweme, String str, String str2, Long l, Long l2, String str3) {
        String string;
        String string2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("previous_page", str2);
        if (l == null || (string = l.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("enter_episode", string);
        if (l2 == null || (string2 = l2.toString()) == null) {
            string2 = "";
        }
        linkedHashMap.put("current_episode", string2);
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("series_id", str3);
        linkedHashMap.put("msg", "进入短剧内流onPageSelected的剧集集数不匹配, 不自动拉起提单页");
        C1695430u70.LJI(aweme, "playlet_inner_first_in_select_episode_wrong", "monitorPlayletInnerFirstInSelectEpisodeWrong", linkedHashMap, LJII(aweme, "playlet_inner_first_in_select_episode_wrong"));
    }

    public static void LJIJJ(long j, long j2, long j3, String str, Aweme aweme, Map map, Map map2) {
        boolean z;
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (map2 != null) {
            for (Map.Entry entry2 : map2.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        eventMapBuilderNewBuilder.appendParam("prepare_time", j2);
        eventMapBuilderNewBuilder.appendParam("refresh_time", j);
        C1694250u56 c1694250u56LIZ = IAARefreshTimeOptimize.LIZ();
        if (c1694250u56LIZ != null && c1694250u56LIZ.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_preload_open", str2);
        C1694250u56 c1694250u56LIZ2 = IAARefreshTimeOptimize.LIZ();
        if (c1694250u56LIZ2 == null || !c1694250u56LIZ2.LIZJ()) {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_prepare_open", str3);
        eventMapBuilderNewBuilder.appendParam("first_frame_duration", j3);
        C1697090u9g.LJIILJJIL(str, "iaa_resume_after_unlock", eventMapBuilderNewBuilder.builder(), aweme, null);
    }
}
