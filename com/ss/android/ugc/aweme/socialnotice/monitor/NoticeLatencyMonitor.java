package com.ss.android.ugc.aweme.socialnotice.monitor;

import X.C03QN;
import X.C157B;
import X.C158T;
import X.C158Z;
import X.C20461914vG;
import X.C205160159n;
import X.C2242301Cin;
import X.InterfaceC20462214vJ;
import Y.AConsumerS128S0100000_41;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeLatencyMonitorExp;
import com.ss.android.ugc.aweme.utils.SocialExtentionsKt;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NoticeLatencyMonitor {
    public static final NoticeLatencyMonitor LIZ = new NoticeLatencyMonitor();
    public static final ConcurrentHashMap<Long, List<C20461914vG>> LIZIZ = new ConcurrentHashMap<>();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public static void LIZIZ(BaseNotice baseNotice) {
        ConcurrentHashMap<Long, List<C20461914vG>> concurrentHashMap;
        int iLJJIIZ;
        if (!((Boolean) NoticeLatencyMonitorExp.LIZ.getValue()).booleanValue() || baseNotice == null || (concurrentHashMap = LIZIZ) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Set<Map.Entry<Long, List<C20461914vG>>> setEntrySet = concurrentHashMap.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            if (C03QN.LIZ((List) value, new ALambdaS925S0100000_41(baseNotice, 108))) {
                long serverTimeMs = NetworkUtils.getServerTimeMs();
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                long jLongValue = serverTimeMs - ((Number) key).longValue();
                NoticeLatencyMonitor noticeLatencyMonitor = LIZ;
                String nid = baseNotice.getNid();
                if (nid == null) {
                    nid = "";
                }
                int type = baseNotice.getType();
                C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
                if (c2242301Cin != null) {
                    iLJJIIZ = c2242301Cin.LJJIIZ();
                } else {
                    iLJJIIZ = 0;
                }
                noticeLatencyMonitor.getClass();
                LIZ(type, iLJJIIZ, jLongValue, nid);
                SocialLog socialLog = SocialLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on session updated ");
                sb.append(baseNotice.getNid());
                socialLog.LIZLLL("Notice_Latency", StringBuilderCache.release(sb));
            }
            if (((List) entry.getValue()).isEmpty()) {
                Object key2 = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                arrayList.add(key2);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            concurrentHashMap.remove(Long.valueOf(((Number) it2.next()).longValue()));
        }
    }

    public static void LIZJ(Integer num) {
        if (((Boolean) NoticeLatencyMonitorExp.LIZ.getValue()).booleanValue() && num != null) {
            num.intValue();
            ConcurrentHashMap<Long, List<C20461914vG>> concurrentHashMap = LIZIZ;
            if (concurrentHashMap == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Set<Map.Entry<Long, List<C20461914vG>>> setEntrySet = concurrentHashMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                ArrayList arrayList2 = new ArrayList();
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                for (C20461914vG c20461914vG : (Iterable) value) {
                    long serverTimeMs = NetworkUtils.getServerTimeMs();
                    Object key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    long jLongValue = serverTimeMs - ((Number) key).longValue();
                    List<Integer> listLIZLLL = c20461914vG.LIZLLL();
                    if (listLIZLLL != null && listLIZLLL.contains(num)) {
                        String strLJFF = c20461914vG.LJFF();
                        String str = "";
                        if (strLJFF == null) {
                            strLJFF = "";
                        }
                        arrayList2.add(strLJFF);
                        NoticeLatencyMonitor noticeLatencyMonitor = LIZ;
                        String strLJFF2 = c20461914vG.LJFF();
                        if (strLJFF2 != null) {
                            str = strLJFF2;
                        }
                        int iLJI = c20461914vG.LJI();
                        int iLJIIIIZZ = c20461914vG.LJIIIIZZ();
                        noticeLatencyMonitor.getClass();
                        LIZ(iLJI, iLJIIIIZZ, jLongValue, str);
                        SocialLog socialLog = SocialLog.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("on Unread Count updated ");
                        sb.append(c20461914vG.LJFF());
                        socialLog.LIZLLL("Notice_Latency", StringBuilderCache.release(sb));
                    }
                }
                Object value2 = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "<get-value>(...)");
                C03QN.LIZ((List) value2, new ALambdaS925S0100000_41(arrayList2, (List<String>) 109));
                if (((List) entry.getValue()).isEmpty()) {
                    Object key2 = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                    arrayList.add(key2);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                concurrentHashMap.remove(Long.valueOf(((Number) it2.next()).longValue()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.03OL] */
    public static void LIZLLL(InterfaceC20462214vJ interfaceC20462214vJ) {
        final int i;
        Observable<BaseResponse> observableError;
        Long lLIZIZ;
        Long lLIZIZ2;
        if (!((Boolean) NoticeLatencyMonitorExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        String strJoinToString$default = null;
        if ((interfaceC20462214vJ instanceof C157B) && interfaceC20462214vJ != null) {
            C157B c157b = (C157B) interfaceC20462214vJ;
            List<C20461914vG> list = c157b.LJIL;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (true) {
                    i = 1;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    C20461914vG c20461914vG = (C20461914vG) next;
                    if (StringExtKt.isNotNullOrEmpty(c20461914vG.LJFF()) && !c20461914vG.LJIIJ() && (lLIZIZ2 = c20461914vG.LIZIZ()) != null && lLIZIZ2.longValue() > 0) {
                        arrayList.add(next);
                    }
                }
                if (!arrayList.isEmpty()) {
                    long serverTimeMs = NetworkUtils.getServerTimeMs();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C20461914vG c20461914vG2 = (C20461914vG) it2.next();
                        LIZ.getClass();
                        if (c20461914vG2 != null && (lLIZIZ = c20461914vG2.LIZIZ()) != null) {
                            long jLongValue = lLIZIZ.longValue();
                            String strLJFF = c20461914vG2.LJFF();
                            if (strLJFF != null) {
                                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                                eventMapBuilder.appendParam("id", strLJFF);
                                eventMapBuilder.appendParam("end_to_end_lag", serverTimeMs - jLongValue);
                                eventMapBuilder.appendParam("notice_type", c20461914vG2.LJI());
                                eventMapBuilder.appendParam("sub_type", c20461914vG2.LJIIIIZZ());
                                eventMapBuilder.appendParam(Scene.SCENE_SERVICE, 1);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("send_notice_lag_message_client", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.monitor.NoticeLatencyMonitor", "com.ss.android.ugc.aweme.socialnotice.monitor.NoticeLatencyMonitor", "mobNoticeWebSocketLag", "(Lcom/ss/android/ugc/aweme/notice/api/bean/PushNoticeMessage;J)V", "0");
                            }
                        }
                    }
                    final ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        C20461914vG c20461914vG3 = (C20461914vG) it3.next();
                        final String strLJFF2 = c20461914vG3.LJFF();
                        if (strLJFF2 == null) {
                            strLJFF2 = "";
                        }
                        final String strValueOf = String.valueOf(c20461914vG3.LJI());
                        final String strValueOf2 = String.valueOf(c20461914vG3.LJIIIIZZ());
                        arrayList2.add(new Object(strLJFF2, strValueOf, strValueOf2, i) { // from class: X.14vH

                            @SerializedName("notice_id")
                            public String LIZ;

                            @SerializedName("notice_type")
                            public String LIZIZ;

                            @SerializedName("sub_type")
                            public String LIZJ;

                            @SerializedName(Scene.SCENE_SERVICE)
                            public int LIZLLL;

                            public final boolean equals(Object obj) {
                                if (this == obj) {
                                    return true;
                                }
                                if (!(obj instanceof C20462014vH)) {
                                    return false;
                                }
                                C20462014vH c20462014vH = (C20462014vH) obj;
                                return Intrinsics.areEqual(this.LIZ, c20462014vH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20462014vH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20462014vH.LIZJ) && this.LIZLLL == c20462014vH.LIZLLL;
                            }

                            public final int hashCode() {
                                int iHashCode = this.LIZ.hashCode() * 31;
                                String str = this.LIZIZ;
                                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                                String str2 = this.LIZJ;
                                return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL;
                            }

                            public final String toString() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("NoticeTraceInfo(noticeId=");
                                sb.append(this.LIZ);
                                sb.append(", noticeType=");
                                sb.append(this.LIZIZ);
                                sb.append(", noticeSubType=");
                                sb.append(this.LIZJ);
                                sb.append(", scene=");
                                sb.append(this.LIZLLL);
                                sb.append(')');
                                return StringBuilderCache.release(sb);
                            }

                            {
                                Intrinsics.checkNotNullParameter(strLJFF2, "noticeId");
                                this.LIZ = strLJFF2;
                                this.LIZIZ = strValueOf;
                                this.LIZJ = strValueOf2;
                                this.LIZLLL = i;
                            }
                        });
                    }
                    LIZ.getClass();
                    try {
                        observableError = C158T.b.reportNoticeArrive(new Object(arrayList2) { // from class: X.03OL

                            @SerializedName("notice_trace_list")
                            public List<C20462014vH> LIZ;

                            public final int hashCode() {
                                return Objects.hash(this.LIZ);
                            }

                            public final String toString() {
                                return CheckNpe.toStringFormat("NoticeTraceRequest:%s", this.LIZ);
                            }

                            {
                                Intrinsics.checkNotNullParameter(arrayList2, "noticeTraceInfos");
                                this.LIZ = arrayList2;
                            }

                            public final boolean equals(Object obj) {
                                if (this == obj) {
                                    return true;
                                }
                                if (!(obj instanceof C03OL)) {
                                    return false;
                                }
                                return CheckNpe.checkEqual(new Object[]{((C03OL) obj).LIZ}, new Object[]{this.LIZ});
                            }
                        });
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.api.not4", "reportNoticeArrive", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.catchException(e);
                        observableError = Observable.error(e);
                    }
                    Intrinsics.checkNotNullExpressionValue(Single.fromObservable(observableError).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS885S0100000_1(arrayList2, (List<Long>) 276), 56), new AConsumerS128S0100000_41((Function1) new ALambdaS885S0100000_1(arrayList2, (List<Long>) 277), 56)), "subscribe(...)");
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        arrayList3.add(C20461914vG.LIZ((C20461914vG) it4.next()));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it5 = arrayList3.iterator();
                    while (it5.hasNext()) {
                        Object next2 = it5.next();
                        if (!Intrinsics.areEqual(((C20461914vG) next2).LJFF(), "0")) {
                            arrayList4.add(next2);
                        }
                    }
                    if (C158Z.LIZIZ.LIZJ()) {
                        LIZIZ.put(Long.valueOf(serverTimeMs), CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4));
                    }
                    LIZ.getClass();
                    if (LIZJ.compareAndSet(false, true)) {
                        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(91), 56));
                        return;
                    }
                    return;
                }
            }
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" no valid notices, ");
            List<C20461914vG> list2 = c157b.LJIL;
            if (list2 != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list2, null, null, null, 0, null, null, 63, null);
            }
            sb.append(strJoinToString$default);
            socialLog.LIZLLL("Notice_Latency", StringBuilderCache.release(sb));
        }
    }

    public static void LIZ(int i, int i2, long j, String str) {
        if (j > 0) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("id", str);
            eventMapBuilder.appendParam("notice_type", i);
            eventMapBuilder.appendParam("sub_type", i2);
            eventMapBuilder.appendParam("ws_ui_lag", j);
            eventMapBuilder.appendParam("is_high_fans", SocialExtentionsKt.LIZIZ(Boolean.valueOf(C205160159n.LIZLLL())));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("send_notice_lag_message_ui", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.monitor.NoticeLatencyMonitor", "com.ss.android.ugc.aweme.socialnotice.monitor.NoticeLatencyMonitor", "mobWebSocketToUILag", "(Ljava/lang/String;IIJ)V", "0");
        }
    }
}
