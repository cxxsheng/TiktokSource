package com.ss.android.ugc.aweme.payment.service;

import X.C1692470u2E;
import X.C1692510u2I;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1693630u46;
import X.C1693640u47;
import X.C1693650u48;
import X.C1695430u70;
import X.C1697090u9g;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.exp.PlayletPerfDegradeExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.payment.api.IPaymentMonitor;
import com.ss.android.ugc.aweme.payment.experiment.PaymentPlayMonitorEnable;
import com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor;
import com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes28.dex */
public final class PaymentMonitorService implements IPaymentMonitor {
    public static volatile PaymentMonitorService LIZ;

    public static PaymentMonitorService LJJ() {
        if (LIZ == null) {
            synchronized (PaymentMonitorService.class) {
                if (LIZ == null) {
                    LIZ = new PaymentMonitorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIILIIL(Aweme aweme, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        PaymentMonitor.LJIIJ(aweme, extra, true);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIL(C1693640u47 result, String source) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(source, "source");
        PaymentMonitor.LJIILIIL(result, source);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.feed.model.Aweme r5, com.ss.android.ugc.aweme.feed.model.VideoItemParams r6) {
        /*
            r4 = this;
            io.reactivex.disposables.Disposable r0 = com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor.LIZ
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            r2 = 0
            if (r0 != 0) goto L8
            r6 = r2
        L8:
            boolean r0 = com.ss.android.ugc.aweme.payment.experiment.PaymentPlayMonitorEnable.LIZ()
            if (r0 == 0) goto L5c
            boolean r0 = X.C1692510u2I.LIZJ(r5)
            if (r0 == 0) goto L5c
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            if (r6 == 0) goto L5d
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r6.LJJ()
            if (r0 == 0) goto L27
            java.lang.String r1 = r0.getEnterFrom()
            if (r1 != 0) goto L31
        L27:
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r6.LJJ()
            if (r0 == 0) goto L5d
            java.lang.String r1 = r0.getEventType()
        L31:
            java.lang.String r0 = "enter_from"
            r3.put(r0, r1)
            if (r6 == 0) goto L42
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r6.LJJ()
            if (r0 == 0) goto L42
            java.lang.String r2 = r0.getPreviousPage()
        L42:
            java.lang.String r0 = "previous_page"
            r3.put(r0, r2)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.String r0 = "auto_play_next"
            java.util.Map r0 = com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor.LJII(r5, r0)
            r2.putAll(r0)
            java.lang.String r1 = "payment_video_auto_play_next"
            java.lang.String r0 = "monitorAutoNext"
            X.C1695430u70.LJI(r5, r1, r0, r3, r2)
        L5c:
            return
        L5d:
            r1 = r2
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.service.PaymentMonitorService.LJ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIIJ(Aweme aweme, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Disposable disposable = PaymentMonitor.LIZ;
        if (PaymentPlayMonitorEnable.LIZ() && aweme != null && C1692510u2I.LIZJ(aweme)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : extra.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                value.toString();
                linkedHashMap.put(key, value);
            }
            PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
            String aid = aweme.getAid();
            String strLJIIIIZZ = PaymentMonitor.LJIIIIZZ(aweme);
            long jCurrentTimeMillis = System.currentTimeMillis();
            paidContentStatusMap.getClass();
            PaidContentStatusMap.LIZ(jCurrentTimeMillis, aid, strLJIIIIZZ, "single");
            linkedHashMap.putAll(PaymentMonitor.LJII(aweme, "load_new_data_success"));
            linkedHashMap.put("status", "success");
            C1695430u70.LJI(aweme, "payment_video_load_new_data_success", "monitorLoadNewAwemeSuccess", extra, linkedHashMap);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_video_load_new_data_status", linkedHashMap, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorLoadNewAwemeSuccess", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/util/Map;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIILJJIL(Aweme aweme, IBaseListFragmentPanel iBaseListFragmentPanel) {
        String enterFrom;
        FeedParam param;
        String previousPage;
        FeedParam param2;
        Disposable disposable = PaymentMonitor.LIZ;
        if (!(iBaseListFragmentPanel instanceof IBaseListFragmentPanel)) {
            iBaseListFragmentPanel = null;
        }
        if (PaymentPlayMonitorEnable.LIZ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = "";
            if (iBaseListFragmentPanel == null || (param2 = iBaseListFragmentPanel.getParam()) == null || (enterFrom = param2.getEnterFrom()) == null) {
                enterFrom = "";
            }
            linkedHashMap.put("enter_from", enterFrom);
            if (iBaseListFragmentPanel != null && (param = iBaseListFragmentPanel.getParam()) != null && (previousPage = param.getPreviousPage()) != null) {
                str = previousPage;
            }
            linkedHashMap.put("previous_page", str);
            PaymentMonitor.LJIILL(aweme, linkedHashMap, new LinkedHashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIJJ(Aweme aweme, IBaseListFragmentPanel iBaseListFragmentPanel) {
        String enterFrom;
        FeedParam param;
        FeedParam param2;
        Disposable disposable = PaymentMonitor.LIZ;
        String previousPage = null;
        if (!(iBaseListFragmentPanel instanceof IBaseListFragmentPanel)) {
            iBaseListFragmentPanel = null;
        }
        if (PaymentPlayMonitorEnable.LIZ() && aweme != null && C1692510u2I.LIZJ(aweme)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (iBaseListFragmentPanel != null && (param2 = iBaseListFragmentPanel.getParam()) != null) {
                enterFrom = param2.getEnterFrom();
            } else {
                enterFrom = null;
            }
            linkedHashMap.put("enter_from", enterFrom);
            if (iBaseListFragmentPanel != null && (param = iBaseListFragmentPanel.getParam()) != null) {
                previousPage = param.getPreviousPage();
            }
            linkedHashMap.put("previous_page", previousPage);
            linkedHashMap2.putAll(PaymentMonitor.LJII(aweme, "prepare_play"));
            C1695430u70.LJI(aweme, "payment_video_start_prepare", "monitorPreparePlay", linkedHashMap, linkedHashMap2);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIJI(Aweme aweme, Map<String, String> extraMap) {
        String str;
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        Disposable disposable = PaymentMonitor.LIZ;
        if (aweme != null) {
            if (C1693080u3D.LIZLLL(aweme) && aweme.isMixAweme()) {
                str = "payment_mix";
            } else if (C1693080u3D.LIZLLL(aweme) && aweme.isSeriesAweme()) {
                str = "payment_series";
            } else if (C1693080u3D.LIZJ(aweme) && aweme.isMixAweme()) {
                str = "ad_mix";
            } else if (C1693080u3D.LIZJ(aweme) && aweme.isSeriesAweme()) {
                str = "ad_series";
            } else if (C1693080u3D.LIZLLL(aweme) && !aweme.isCopyRightLongVideo()) {
                str = "payment_video";
            } else {
                str = "";
            }
            if (!TextUtils.isEmpty(str)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(extraMap);
                linkedHashMap.put("content_type", str);
                if (C1693090u3E.LJIIJ(aweme)) {
                    PaymentMonitor.LIZIZ(aweme, "paid", linkedHashMap, Boolean.TRUE);
                    return;
                }
                if (C1693090u3E.LJFF(aweme)) {
                    PaymentMonitor.LIZIZ(aweme, "unlocked", linkedHashMap, Boolean.TRUE);
                    return;
                }
                if (C1693080u3D.LJIIIZ(aweme)) {
                    PaymentMonitor.LIZIZ(aweme, "limited_free_unpaid", linkedHashMap, Boolean.TRUE);
                } else if (!C1693090u3E.LJIIIZ(aweme)) {
                    PaymentMonitor.LIZIZ(aweme, "no_preview_unpaid", linkedHashMap, Boolean.FALSE);
                } else {
                    if (!C1692470u2E.LJI(aweme)) {
                        return;
                    }
                    PaymentMonitor.LIZIZ(aweme, "no_preview_ad", linkedHashMap, Boolean.FALSE);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIIIIZZ(Aweme aweme, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Disposable disposable = PaymentMonitor.LIZ;
        if (PaymentPlayMonitorEnable.LIZ() && aweme != null && C1692510u2I.LIZJ(aweme)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : extra.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(PaymentMonitor.LJII(aweme, "load_new_data_error"));
            C1695430u70.LJI(aweme, "payment_video_load_new_data_fail", "monitorLoadNewAwemeFail", linkedHashMap, linkedHashMap2);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                linkedHashMap3.put(entry2.getKey(), String.valueOf(entry2.getValue()));
            }
            linkedHashMap3.putAll(linkedHashMap2);
            linkedHashMap3.put("status", "failed");
            PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
            String aid = aweme.getAid();
            String strLJIIIIZZ = PaymentMonitor.LJIIIIZZ(aweme);
            long jCurrentTimeMillis = System.currentTimeMillis();
            paidContentStatusMap.getClass();
            PaidContentStatusMap.LIZ(jCurrentTimeMillis, aid, strLJIIIIZZ, "single");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_video_load_new_data_status", linkedHashMap3, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorLoadNewAwemeFail", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/util/Map;)V", "0");
            C1693650u48 c1693650u48LJ = PaidContentStatusMap.LJ(aweme.getAid());
            if (c1693650u48LJ != null || (c1693650u48LJ = PaidContentStatusMap.LJFF(aweme.getSeriesId())) != null) {
                for (Map.Entry entry3 : ((LinkedHashMap) PaymentMonitor.LJFF(c1693650u48LJ.LIZ)).entrySet()) {
                    if (!linkedHashMap3.containsKey(entry3.getKey())) {
                        linkedHashMap3.put(entry3.getKey(), String.valueOf(entry3.getValue()));
                    }
                }
                linkedHashMap3.putAll(PaymentMonitor.LJ(c1693650u48LJ.LIZ));
                linkedHashMap3.put("error_name", "request_aweme_detail_error");
                linkedHashMap3.put("error_code", "301");
                linkedHashMap3.putAll(PaymentMonitor.LIZLLL(aweme.getAid(), PaymentMonitor.LJIIIIZZ(aweme)));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_after_pay_video_play_result", linkedHashMap3, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorLoadNewAwemeFail", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/util/Map;)V", "0");
                PaidContentStatusMap paidContentStatusMap2 = PaidContentStatusMap.INSTANCE;
                String aid2 = aweme.getAid();
                String seriesId = aweme.getSeriesId();
                paidContentStatusMap2.getClass();
                PaidContentStatusMap.LJIIIZ(aid2, seriesId);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final boolean LJIIJJI(Aweme aweme, FeedParam feedParam) {
        String enterFrom;
        Disposable disposable = PaymentMonitor.LIZ;
        if (PaymentPlayMonitorEnable.LIZ() && aweme != null && C1692510u2I.LIZJ(aweme) && !C1692510u2I.LIZIZ(aweme) && !PaymentStatusUtils.INSTANCE.isAwemeInLimitedFree(aweme)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String previousPage = null;
            if (feedParam != null) {
                enterFrom = feedParam.getEnterFrom();
                if (enterFrom == null) {
                    enterFrom = feedParam.getEventType();
                }
            } else {
                enterFrom = null;
            }
            linkedHashMap.put("enter_from", enterFrom);
            if (feedParam != null) {
                previousPage = feedParam.getPreviousPage();
            }
            linkedHashMap.put("previous_page", previousPage);
            linkedHashMap.put("error_name", "request_aweme_pay_status_error");
            linkedHashMap.put("error_code", "302");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(PaymentMonitor.LJII(aweme, "data_status_error"));
            String requestId = aweme.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            linkedHashMap2.put("request_id", requestId);
            C1695430u70.LJI(aweme, "payment_play_data_error", "monitorPaidDataStatus", linkedHashMap, linkedHashMap2);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                linkedHashMap3.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            linkedHashMap3.putAll(linkedHashMap2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_play_data_error", linkedHashMap3, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorPaidDataStatus", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/param/FeedParam;)Z", "0");
            PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
            String aid = aweme.getAid();
            paidContentStatusMap.getClass();
            C1693650u48 c1693650u48LJ = PaidContentStatusMap.LJ(aid);
            if (c1693650u48LJ != null || (c1693650u48LJ = PaidContentStatusMap.LJFF(PaymentMonitor.LJIIIIZZ(aweme))) != null) {
                for (Map.Entry entry2 : ((LinkedHashMap) PaymentMonitor.LJFF(c1693650u48LJ.LIZ)).entrySet()) {
                    if (!linkedHashMap3.containsKey(entry2.getKey())) {
                        linkedHashMap3.put(entry2.getKey(), String.valueOf(entry2.getValue()));
                    }
                }
                linkedHashMap3.putAll(PaymentMonitor.LJ(c1693650u48LJ.LIZ));
                linkedHashMap3.putAll(PaymentMonitor.LIZLLL(aweme.getAid(), PaymentMonitor.LJIIIIZZ(aweme)));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_after_pay_video_play_result", linkedHashMap3, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorPaidDataStatus", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/param/FeedParam;)Z", "0");
                PaidContentStatusMap paidContentStatusMap2 = PaidContentStatusMap.INSTANCE;
                String aid2 = aweme.getAid();
                String strLJIIIIZZ = PaymentMonitor.LJIIIIZZ(aweme);
                paidContentStatusMap2.getClass();
                PaidContentStatusMap.LJIIIZ(aid2, strLJIIIIZZ);
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJFF(Aweme aweme, C1693640u47 result, Map map) {
        Intrinsics.checkNotNullParameter(result, "result");
        PaymentMonitor.LJIIL(aweme, null, result, map);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJII(String str, String str2, Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        PaymentMonitor.LJIJ(str, str2, logMap);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final boolean LJIIL(Aweme aweme, FeedParam feedParam, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return PaymentMonitor.LJIILJJIL(aweme, feedParam, extra, true);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LIZLLL(final Aweme aweme, final String str, final String str2) {
        if (PlayletPerfDegradeExp.LIZ().LJFF()) {
            QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0u4U
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Disposable disposable = PaymentMonitor.LIZ;
                    PaymentMonitor.LJIILLIIL(aweme, str, str2);
                }
            });
        } else {
            PaymentMonitor.LJIILLIIL(aweme, str, str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LIZJ(String str, String str2, String str3) {
        Disposable disposable = PaymentMonitor.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("enter_from", str2);
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("previous_page", str3);
        Pair[] pairArr = new Pair[1];
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("series_id", str);
        C1695430u70.LJI(null, "playlet_inner_feed_did_load", "monitorEnterPlayletDetail", linkedHashMap, MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LIZIZ(String str, Aweme aweme, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Disposable disposable = PaymentMonitor.LIZ;
        if (PaymentPlayMonitorEnable.LIZ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : extra.entrySet()) {
                Object key = entry.getKey();
                String str2 = (String) entry.getValue();
                str2.toString();
                linkedHashMap.put(key, str2);
            }
            linkedHashMap.putAll(PaymentMonitor.LJII(aweme, "refresh_success"));
            linkedHashMap.put("status", "success");
            linkedHashMap.put(Scene.SCENE_SERVICE, "no_need_load");
            linkedHashMap.put("error_code", "0");
            C1695430u70.LJI(aweme, "payment_after_pay_video_play_success", "reportSuccessResult", linkedHashMap, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("charge_parent_id", str)));
            PaidContentStatusMap.INSTANCE.getClass();
            C1693650u48 c1693650u48LJFF = PaidContentStatusMap.LJFF(str);
            if (c1693650u48LJFF != null) {
                for (Map.Entry entry2 : ((LinkedHashMap) PaymentMonitor.LJFF(c1693650u48LJFF.LIZ)).entrySet()) {
                    if (!linkedHashMap.containsKey(entry2.getKey())) {
                        linkedHashMap.put(entry2.getKey(), String.valueOf(entry2.getValue()));
                    }
                }
                linkedHashMap.putAll(PaymentMonitor.LJ(c1693650u48LJFF.LIZ));
                linkedHashMap.putAll(PaymentMonitor.LIZLLL(null, str));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_after_pay_video_play_result", linkedHashMap, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "reportSuccessResult", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/util/Map;)V", "0");
                PaidContentStatusMap.INSTANCE.getClass();
                PaidContentStatusMap.LJIIIZ(null, str);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIJ(Aweme aweme, boolean z, boolean z2) {
        String str;
        Object obj;
        Disposable disposable = PaymentMonitor.LIZ;
        if (PaymentPlayMonitorEnable.LIZ() && aweme != null && C1692510u2I.LIZJ(aweme) && z) {
            String strLIZ = C1693630u46.LIZ(aweme);
            boolean z3 = false;
            if (TextUtils.isEmpty(strLIZ) || StringsKt__StringsJVMKt.startsWith$default(strLIZ, "[", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(strLIZ, "]", false, 2, null)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Video video = aweme.getVideo();
                if (video == null) {
                    str = "[video is null]";
                } else {
                    str = video.format;
                    if (str == null) {
                        str = "[unknown]";
                    }
                }
                linkedHashMap.put("format", str);
                linkedHashMap.put("access_key", strLIZ);
                if (C1693090u3E.LJIIJ(aweme)) {
                    z3 = true;
                }
                String str2 = ProfileManager.VERSION;
                if (!z3) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                linkedHashMap.put("has_paid", obj);
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                linkedHashMap.put("aid", aid);
                if (!z2) {
                    str2 = "0";
                }
                linkedHashMap.put("is_from_pay_success_refresh", str2);
                C1695430u70.LJI(aweme, "payment_check_access_key", "monitorCheckAccessKey", linkedHashMap, new LinkedHashMap());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_check_access_key", linkedHashMap, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorCheckAccessKey", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZZ)V", "0");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x019f  */
    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r15, java.lang.Object r16, long r17) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.service.PaymentMonitorService.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Object, long):void");
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIILLIIL(String str, String str2, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Disposable disposable = PaymentMonitor.LIZ;
        if (PaymentPlayMonitorEnable.LIZ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : extra.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            C1695430u70.LJI(null, "payment_video_load_new_data_fail", "monitorLoadNewAwemeFail", linkedHashMap, null);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                linkedHashMap2.put(entry2.getKey(), String.valueOf(entry2.getValue()));
            }
            linkedHashMap2.put("status", "failed");
            linkedHashMap2.put(Scene.SCENE_SERVICE, "load_multiple_series_video");
            PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
            long jCurrentTimeMillis = System.currentTimeMillis();
            paidContentStatusMap.getClass();
            PaidContentStatusMap.LIZ(jCurrentTimeMillis, str, str2, "multi");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_video_load_new_data_status", linkedHashMap2, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorLoadNewAwemeListFail", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
            C1693650u48 c1693650u48LJ = PaidContentStatusMap.LJ(str);
            if (c1693650u48LJ != null || (c1693650u48LJ = PaidContentStatusMap.LJFF(str2)) != null) {
                for (Map.Entry entry3 : ((LinkedHashMap) PaymentMonitor.LJFF(c1693650u48LJ.LIZ)).entrySet()) {
                    if (!linkedHashMap2.containsKey(entry3.getKey())) {
                        linkedHashMap2.put(entry3.getKey(), String.valueOf(entry3.getValue()));
                    }
                }
                linkedHashMap2.putAll(PaymentMonitor.LJ(c1693650u48LJ.LIZ));
                linkedHashMap2.put("error_name", "request_aweme_detail_error");
                linkedHashMap2.put("error_code", "301");
                linkedHashMap2.putAll(PaymentMonitor.LIZLLL(str, str2));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_after_pay_video_play_result", linkedHashMap2, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorLoadNewAwemeListFail", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
                PaidContentStatusMap.INSTANCE.getClass();
                PaidContentStatusMap.LJIIIZ(str, str2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJI(Aweme aweme, Object obj, String source, Map<String, String> map) {
        VideoItemParams videoItemParams;
        String eventType;
        String previousPage;
        String eventType2;
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(source, "source");
        Disposable disposable = PaymentMonitor.LIZ;
        if (obj instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) obj;
        } else {
            videoItemParams = null;
        }
        if (PaymentPlayMonitorEnable.LIZ() && aweme != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = "";
            if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
                eventType = "";
            }
            linkedHashMap.put("enter_from", eventType);
            if (videoItemParams == null || (feedParamLJJ = videoItemParams.LJJ()) == null || (previousPage = feedParamLJJ.getPreviousPage()) == null) {
                previousPage = "";
            }
            linkedHashMap.put("previous_page", previousPage);
            linkedHashMap.put("source", source);
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            Map mapLJII = PaymentMonitor.LJII(aweme, "order_buy_status");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(linkedHashMap);
            linkedHashMap2.putAll(mapLJII);
            C1695430u70.LJI(aweme, "payment_order_buy_status", "monitorOrderBuyStatus", linkedHashMap, mapLJII);
            if (videoItemParams != null && (eventType2 = videoItemParams.getEventType()) != null) {
                str = eventType2;
            }
            C1697090u9g.LJIILJJIL(str, "payment_order_buy_status", linkedHashMap2, aweme, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIIIZ(Aweme aweme, Object obj, String source, Map<String, String> map) {
        VideoItemParams videoItemParams;
        String eventType;
        String previousPage;
        String eventType2;
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(source, "source");
        Disposable disposable = PaymentMonitor.LIZ;
        if (obj instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) obj;
        } else {
            videoItemParams = null;
        }
        if (PaymentPlayMonitorEnable.LIZ() && aweme != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = "";
            if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
                eventType = "";
            }
            linkedHashMap.put("enter_from", eventType);
            if (videoItemParams == null || (feedParamLJJ = videoItemParams.LJJ()) == null || (previousPage = feedParamLJJ.getPreviousPage()) == null) {
                previousPage = "";
            }
            linkedHashMap.put("previous_page", previousPage);
            linkedHashMap.put("source", source);
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            Map mapLJII = PaymentMonitor.LJII(aweme, "silence_payment_status");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(linkedHashMap);
            linkedHashMap2.putAll(mapLJII);
            C1695430u70.LJI(aweme, "payment_silence_payment_status", "monitorSilencePaymentStatus", linkedHashMap, mapLJII);
            if (videoItemParams != null && (eventType2 = videoItemParams.getEventType()) != null) {
                str = eventType2;
            }
            C1697090u9g.LJIILJJIL(str, "payment_silence_payment_status", linkedHashMap2, aweme, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIIZILJ(Aweme aweme, String str, String str2, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Disposable disposable = PaymentMonitor.LIZ;
        if (PaymentPlayMonitorEnable.LIZ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : extra.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                value.toString();
                linkedHashMap.put(key, value);
            }
            linkedHashMap.putAll(PaymentMonitor.LJII(aweme, "load_new_data_success"));
            linkedHashMap.put("status", "success");
            PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
            String strLJIIIIZZ = PaymentMonitor.LJIIIIZZ(aweme);
            long jCurrentTimeMillis = System.currentTimeMillis();
            paidContentStatusMap.getClass();
            PaidContentStatusMap.LIZ(jCurrentTimeMillis, str, strLJIIIIZZ, "multi");
            C1695430u70.LJI(aweme, "payment_video_load_new_data_success", "monitorLoadNewAwemeListSuccess", extra, linkedHashMap);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_video_load_new_data_status", linkedHashMap, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorLoadNewAwemeListSuccess", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
            C1693650u48 c1693650u48LJFF = PaidContentStatusMap.LJFF(str2);
            if (c1693650u48LJFF != null) {
                for (Map.Entry entry2 : ((LinkedHashMap) PaymentMonitor.LJFF(c1693650u48LJFF.LIZ)).entrySet()) {
                    if (!linkedHashMap.containsKey(entry2.getKey())) {
                        linkedHashMap.put(entry2.getKey(), String.valueOf(entry2.getValue()));
                    }
                }
                linkedHashMap.putAll(PaymentMonitor.LJ(c1693650u48LJFF.LIZ));
                linkedHashMap.put("error_code", "0");
                linkedHashMap.putAll(PaymentMonitor.LIZJ(c1693650u48LJFF));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_after_pay_video_play_result", linkedHashMap, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorLoadNewAwemeListSuccess", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
                PaidContentStatusMap.INSTANCE.getClass();
                PaidContentStatusMap.LJIIIZ(null, str2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIJJLI(Aweme aweme, Object obj, String source, Map<String, String> map) {
        VideoItemParams videoItemParams;
        String eventType;
        String previousPage;
        String eventType2;
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(source, "source");
        Disposable disposable = PaymentMonitor.LIZ;
        if (obj instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) obj;
        } else {
            videoItemParams = null;
        }
        if (PaymentPlayMonitorEnable.LIZ() && aweme != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = "";
            if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
                eventType = "";
            }
            linkedHashMap.put("enter_from", eventType);
            if (videoItemParams == null || (feedParamLJJ = videoItemParams.LJJ()) == null || (previousPage = feedParamLJJ.getPreviousPage()) == null) {
                previousPage = "";
            }
            linkedHashMap.put("previous_page", previousPage);
            linkedHashMap.put("source", source);
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            Map mapLJII = PaymentMonitor.LJII(aweme, "order_buy_panel_status");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(linkedHashMap);
            linkedHashMap2.putAll(mapLJII);
            C1695430u70.LJI(aweme, "payment_order_buy_panel_status", "monitorOrderBuyPanelStatus", linkedHashMap, mapLJII);
            if (videoItemParams != null && (eventType2 = videoItemParams.getEventType()) != null) {
                str = eventType2;
            }
            C1697090u9g.LJIILJJIL(str, "payment_order_buy_panel_status", linkedHashMap2, aweme, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIILL(final Aweme aweme, final String str, final String str2, final Long l, final Long l2, final String str3) {
        if (PlayletPerfDegradeExp.LIZ().LJFF()) {
            QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0u4T
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Disposable disposable = PaymentMonitor.LIZ;
                    PaymentMonitor.LJIIZILJ(aweme, str, str2, l, l2, str3);
                }
            });
        } else {
            PaymentMonitor.LJIIZILJ(aweme, str, str2, l, l2, str3);
        }
    }
}
