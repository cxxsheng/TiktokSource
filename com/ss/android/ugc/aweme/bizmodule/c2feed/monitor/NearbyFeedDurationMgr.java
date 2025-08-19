package com.ss.android.ugc.aweme.bizmodule.c2feed.monitor;

import X.C1002310c54;
import X.C2401111IsM;
import X.C564460LyD;
import X.C972830bJW;
import X.C975540bNt;
import X.C979860bUr;
import X.C980760bWJ;
import X.C987290bgq;
import X.C997300bwz;
import X.InterfaceC1254380idd;
import X.InterfaceC980900bWX;
import bytekn.foundation.logger.Log;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyClickRecordMgr;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyShowRecordMgr;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.GrouponTabFeedsSettings;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.monitor.NearbyFeedDurationMgr;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyFeedDurationMgr {
    public static final C972830bJW<NearbyFeedDurationMgr> LJIILL = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(129));
    public final NearbyPageType LIZ;
    public C980760bWJ LIZIZ;
    public InterfaceC980900bWX LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public boolean LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public Pair<String, ? extends List<C979860bUr>> LJIIJJI;
    public C979860bUr LJIIL;
    public int LJIILIIL;
    public final C975540bNt LJIILJJIL;

    public final void LJI() {
        int scrollOffset;
        int iIntValue;
        LIZLLL("onScrollStop...");
        if (this.LJFF > 0) {
            return;
        }
        InterfaceC980900bWX interfaceC980900bWX = this.LIZJ;
        if (interfaceC980900bWX != null) {
            scrollOffset = interfaceC980900bWX.getScrollOffset();
        } else {
            scrollOffset = 0;
        }
        int i = scrollOffset + this.LJIILIIL;
        GrouponTabFeedsSettings.LIZ.getClass();
        Integer numLIZJ = GrouponTabFeedsSettings.LIZ().LIZJ();
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 260;
        }
        if (i < DimensUtilKt.LIZIZ(Integer.valueOf(iIntValue))) {
            return;
        }
        this.LJFF = System.currentTimeMillis();
    }

    public final String LIZJ() {
        Pair<Integer, Integer> pairCy0;
        List<C979860bUr> second;
        Integer numValueOf;
        int iIntValue;
        String str;
        InterfaceC980900bWX interfaceC980900bWX = this.LIZJ;
        if (interfaceC980900bWX != null) {
            pairCy0 = interfaceC980900bWX.Cy0();
        } else {
            pairCy0 = null;
        }
        if (pairCy0 == null) {
            Log.INSTANCE.d("NearbyFeedDurationMgr", "generateCardInfo...visibleRange is null");
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Pair<String, ? extends List<C979860bUr>> pair = this.LJIIJJI;
        if (pair != null && (second = pair.getSecond()) != null) {
            for (C979860bUr c979860bUr : second) {
                try {
                    str = c979860bUr.LIZIZ;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.mon.nea58", "gecari", "java/lang/Exception", ProfileManager.VERSION);
                    Log.INSTANCE.d("NearbyFeedDurationMgr", "generateCardInfo...failed to parse lifeDualOrder");
                }
                if (str != null) {
                    numValueOf = Integer.valueOf(Integer.parseInt(str));
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = -1;
                }
                if (iIntValue >= pairCy0.getFirst().intValue() && iIntValue <= pairCy0.getSecond().intValue()) {
                    JSONObject jSONObject = new JSONObject();
                    LIZIZ(c979860bUr, new ALambdaS939S0100000_2(jSONObject, 21));
                    jSONArray.put(jSONObject);
                }
            }
        }
        return jSONArray.toString();
    }

    public final void LJ() {
        if (this.LJI) {
            return;
        }
        LIZLLL("onEnterGroupon...");
        this.LJI = true;
        this.LIZLLL = System.currentTimeMillis();
        String str = this.LJIIIIZZ;
        if (this.LJII) {
            if (StringUtilKt.isNotNullOrEmpty(str)) {
                LIZLLL("mobInnerDuration...");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                LIZ(eventMapBuilderNewBuilder);
                eventMapBuilderNewBuilder.appendParam("life_fresh_action_type", str);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LJ;
                long j = jCurrentTimeMillis - this.LJIIIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mobInnerDuration...validInnerTime = ");
                sb.append(j);
                sb.append(",totalInnerTime = ");
                sb.append(jCurrentTimeMillis);
                sb.append(", innerSearchDuration = ");
                sb.append(this.LJIIIZ);
                LIZLLL(StringBuilderCache.release(sb));
                eventMapBuilderNewBuilder.appendParam("stay_time", j);
                C979860bUr c979860bUr = this.LJIIL;
                if (c979860bUr != null) {
                    LIZIZ(c979860bUr, new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 18));
                }
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("feed_stay_time", mapBuilder);
            }
            this.LJII = false;
            this.LJIIIZ = 0L;
            this.LJFF = System.currentTimeMillis();
            EventBusWrapper.unregister(this);
        }
        RouteMonitor.LJJJJLL().LJJJJL(this.LJIILJJIL);
    }

    public final void LJFF() {
        if (!this.LJI) {
            return;
        }
        LIZLLL("onExitGroupon...");
        this.LJI = false;
        LIZLLL("mobFeedDuration...");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("life_fresh_action_type", "fresh_dual_outer");
        eventMapBuilderNewBuilder.appendParam("stay_time", System.currentTimeMillis() - this.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("card_info", LIZJ());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("feed_stay_time", mapBuilder);
        if (this.LJFF > 0) {
            LIZLLL("mobFeedEffectedDuration...");
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
            LIZ(eventMapBuilderNewBuilder2);
            eventMapBuilderNewBuilder2.appendParam("life_fresh_action_type", "fresh_dual_outer");
            eventMapBuilderNewBuilder2.appendParam("stay_time", System.currentTimeMillis() - this.LJFF);
            eventMapBuilderNewBuilder2.appendParam("card_info", LIZJ());
            Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            C1002310c54.LIZJ("feed_effect_stay_time", mapBuilder2);
            this.LJFF = 0L;
        }
        if (!Intrinsics.areEqual(this.LJIIIIZZ, "fresh_inner_feed")) {
            RouteMonitor.LJJJJLL().LJIIIZ(this.LJIILJJIL);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0bNt] */
    public NearbyFeedDurationMgr(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LJIILJJIL = new InterfaceC1254380idd() { // from class: X.0bNt
            public final Set<String> a = SetsKt__SetsKt.setOf((Object[]) new String[]{"fresh_client_show", "fresh_client_click", "enter_search"});

            @Override // X.InterfaceC1254380idd
            public final boolean LIZLLL(String str) {
                return CollectionsKt___CollectionsKt.contains(this.a, str);
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // X.InterfaceC1254380idd
            public void onEvent(String str, final JSONObject jSONObject, JSONObject jSONObject2) {
                Object objCreateFailure;
                if (Intrinsics.areEqual("fresh_client_show", str)) {
                    C972830bJW<NearbyShowRecordMgr> c972830bJW = NearbyShowRecordMgr.LIZIZ;
                    NearbyShowRecordMgr nearbyShowRecordMgrLIZ = C975220bNN.LIZ(this.b.LIZ);
                    if (nearbyShowRecordMgrLIZ != null) {
                        synchronized (nearbyShowRecordMgrLIZ) {
                            if (jSONObject != null) {
                                try {
                                    objCreateFailure = new JSONObject(jSONObject.optString("recommend_info"));
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.mon.nea130", "ocars", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                if (Result.m1872isFailureimpl(objCreateFailure)) {
                                    objCreateFailure = null;
                                }
                                JSONObject jSONObject3 = (JSONObject) objCreateFailure;
                                String strOptString = jSONObject.optString("feed_type");
                                if (strOptString != null) {
                                    switch (strOptString.hashCode()) {
                                        case -309474065:
                                            if (strOptString.equals("product")) {
                                                String strOptString2 = jSONObject.optString("product_id");
                                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                                nearbyShowRecordMgrLIZ.LIZ(strOptString, strOptString2, jSONObject3);
                                                break;
                                            }
                                            break;
                                        case 111178:
                                            if (strOptString.equals("poi")) {
                                                String strOptString3 = jSONObject.optString("poi_id");
                                                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                                nearbyShowRecordMgrLIZ.LIZ(strOptString, strOptString3, jSONObject3);
                                                break;
                                            }
                                            break;
                                        case 3322092:
                                            if (strOptString.equals("live")) {
                                                String strOptString4 = jSONObject.optString("room_id");
                                                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                                                nearbyShowRecordMgrLIZ.LIZ(strOptString, strOptString4, jSONObject3);
                                                break;
                                            }
                                            break;
                                        case 112202875:
                                            if (strOptString.equals(UGCMonitor.TYPE_VIDEO)) {
                                                String strOptString5 = jSONObject.optString("group_id");
                                                Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                                                nearbyShowRecordMgrLIZ.LIZ(strOptString, strOptString5, jSONObject3);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }
                        }
                    }
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    final NearbyFeedDurationMgr nearbyFeedDurationMgr = this.b;
                    schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0bNu
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String strOptString6;
                            String strOptString7;
                            List<C979860bUr> second;
                            NearbyFeedDurationMgr nearbyFeedDurationMgr2 = nearbyFeedDurationMgr;
                            JSONObject jSONObject4 = jSONObject;
                            nearbyFeedDurationMgr2.getClass();
                            if (jSONObject4 != null && (strOptString6 = jSONObject4.optString("feed_type")) != null && strOptString6.length() != 0 && (strOptString7 = jSONObject4.optString("feed_list_id")) != null && strOptString7.length() != 0) {
                                Pair<String, ? extends List<C979860bUr>> pair = nearbyFeedDurationMgr2.LJIIJJI;
                                if (pair == null || !Intrinsics.areEqual(pair.getFirst(), strOptString7)) {
                                    nearbyFeedDurationMgr2.LJIIJJI = new Pair<>(strOptString7, new ArrayList());
                                }
                                Pair<String, ? extends List<C979860bUr>> pair2 = nearbyFeedDurationMgr2.LJIIJJI;
                                if (pair2 != null && (second = pair2.getSecond()) != null) {
                                    second.add(C979850bUq.LIZ(jSONObject4));
                                }
                            }
                        }
                    });
                }
                if (Intrinsics.areEqual("fresh_client_click", str)) {
                    C972830bJW<NearbyClickRecordMgr> c972830bJW2 = NearbyClickRecordMgr.LIZIZ;
                    NearbyClickRecordMgr nearbyClickRecordMgrLIZ = C975210bNM.LIZ(this.b.LIZ);
                    if (nearbyClickRecordMgrLIZ != null) {
                        nearbyClickRecordMgrLIZ.LIZJ(jSONObject);
                    }
                    Scheduler schedulerMainThread2 = AndroidSchedulers.mainThread();
                    final NearbyFeedDurationMgr nearbyFeedDurationMgr2 = this.b;
                    schedulerMainThread2.scheduleDirect(new Runnable() { // from class: X.0bUp
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String strOptString6;
                            String strOptString7;
                            NearbyFeedDurationMgr nearbyFeedDurationMgr3 = nearbyFeedDurationMgr2;
                            JSONObject jSONObject4 = jSONObject;
                            nearbyFeedDurationMgr3.getClass();
                            if (jSONObject4 != null) {
                                nearbyFeedDurationMgr3.LJIIL = C979850bUq.LIZ(jSONObject4);
                            }
                            String str2 = null;
                            if (jSONObject4 != null) {
                                strOptString6 = jSONObject4.optString("group_id");
                            } else {
                                strOptString6 = null;
                            }
                            if (StringUtilKt.isNotNullOrEmpty(strOptString6)) {
                                str2 = "fresh_inner_feed";
                            } else {
                                if (jSONObject4 != null) {
                                    strOptString7 = jSONObject4.optString("room_id");
                                } else {
                                    strOptString7 = null;
                                }
                                if (StringUtilKt.isNotNullOrEmpty(strOptString7)) {
                                    str2 = "fresh_inner_live";
                                }
                            }
                            nearbyFeedDurationMgr3.LJIIIIZZ = str2;
                            nearbyFeedDurationMgr3.LIZLLL("onEnterInner...");
                            nearbyFeedDurationMgr3.LJII = true;
                            nearbyFeedDurationMgr3.LJ = System.currentTimeMillis();
                            EventBusWrapper.register(nearbyFeedDurationMgr3);
                        }
                    });
                }
                if (Intrinsics.areEqual(this.b.LJIIIIZZ, "fresh_inner_feed") && Intrinsics.areEqual("enter_search", str)) {
                    this.b.LJIIJ = System.currentTimeMillis();
                }
            }
        };
    }

    public final void LIZLLL(String str) {
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(' ');
        sb.append(str);
        log.d("NearbyFeedDurationMgr", StringBuilderCache.release(sb));
    }

    @Subscribe
    public final void onVideoDetailPageResumed(C564460LyD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZLLL("onVideoDetailPageResumed...");
        if (this.LJIIJ > 0) {
            this.LJIIIZ += System.currentTimeMillis() - this.LJIIJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVideoDetailPageResumed...innerSearchDuration = ");
            sb.append(this.LJIIIZ);
            LIZLLL(StringBuilderCache.release(sb));
            this.LJIIJ = 0L;
        }
    }

    public final void LIZ(EventMapBuilder eventMapBuilder) {
        String str;
        String str2;
        Object objCreateFailure;
        eventMapBuilder.appendParam("enter_from", this.LIZ.getEnterFrom());
        eventMapBuilder.appendParam("life_homepage_fresh_type", C997300bwz.LIZIZ(this.LIZ));
        eventMapBuilder.appendParam("tab_city", NearbyC2CardMobUtils.LJII(this.LIZ));
        C980760bWJ c980760bWJ = this.LIZIZ;
        String str3 = null;
        if (c980760bWJ != null) {
            str = c980760bWJ.c;
        } else {
            str = null;
        }
        eventMapBuilder.appendParam("groupon_session_id", str);
        C980760bWJ c980760bWJ2 = this.LIZIZ;
        if (c980760bWJ2 != null) {
            str2 = c980760bWJ2.b;
        } else {
            str2 = null;
        }
        eventMapBuilder.appendParam("fresh_session_id", str2);
        C980760bWJ c980760bWJ3 = this.LIZIZ;
        if (c980760bWJ3 != null) {
            str3 = c980760bWJ3.a;
        }
        eventMapBuilder.appendParam("feed_list_id", str3);
        Map<String, String> mapLJJIJ = C2401111IsM.LIZIZ.LJJIJ(this.LIZ.getEnterFrom());
        if (mapLJJIJ != null) {
            try {
                for (Map.Entry<String, String> entry : mapLJJIJ.entrySet()) {
                    eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.mon.nea58", "apcomdupar", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        NearbyPageType nearbyPageType = this.LIZ;
        if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
            eventMapBuilder.appendParam("life_extra_info", C987290bgq.LIZIZ(nearbyPageType));
        }
    }

    public static void LIZIZ(C979860bUr c979860bUr, Function2 function2) {
        function2.invoke("life_dual_order", c979860bUr.LIZIZ);
        function2.invoke("outer_card_id", c979860bUr.LIZJ);
        function2.invoke("recommend_info", c979860bUr.LIZLLL);
        function2.invoke("feed_type", c979860bUr.LIZ);
    }
}
