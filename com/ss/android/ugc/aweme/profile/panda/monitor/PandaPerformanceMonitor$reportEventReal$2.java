package com.ss.android.ugc.aweme.profile.panda.monitor;

import X.C192232102h;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaFpsUtil;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.panda.monitor.PandaPerformanceMonitor$reportEventReal$2", f = "PandaPerformanceMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PandaPerformanceMonitor$reportEventReal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $costTime;
    public final /* synthetic */ Map<String, Long> $events;
    public final /* synthetic */ String $funcName;
    public final /* synthetic */ String $pageName;
    public int label;
    public final /* synthetic */ C192232102h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PandaPerformanceMonitor$reportEventReal$2(C192232102h c192232102h, String str, String str2, long j, Map<String, Long> map, Continuation<? super PandaPerformanceMonitor$reportEventReal$2> continuation) {
        super(2, continuation);
        this.this$0 = c192232102h;
        this.$funcName = str;
        this.$pageName = str2;
        this.$costTime = j;
        this.$events = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PandaPerformanceMonitor$reportEventReal$2(this.this$0, this.$funcName, this.$pageName, this.$costTime, this.$events, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Float f = this.this$0.LIZLLL.get(this.$funcName);
            if (f != null) {
                String str = this.$pageName;
                String str2 = this.$funcName;
                long j = this.$costTime;
                Map<String, Long> map = this.$events;
                float fFloatValue = f.floatValue();
                if (fFloatValue >= 0.0f) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("page", str);
                    eventMapBuilderNewBuilder.appendParam(str2, j);
                    eventMapBuilderNewBuilder.appendParam("panda_name", "Router");
                    if (Intrinsics.areEqual(str2, "panda_init_view")) {
                        eventMapBuilderNewBuilder.appendParam("device_score", Boxing.boxFloat(((Number) PandaFpsUtil.LIZ.getValue()).floatValue()));
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        eventMapBuilderNewBuilder.appendParam("device_font_scale", Boxing.boxFloat(ProfileLargeFontModeUtil.LJIJJ()));
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("panda_monitor_performance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.monitor.PandaPerformanceMonitor", "com.ss.android.ugc.aweme.profile.panda.monitor.PandaPerformanceMonitor$reportEventReal$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
                    int i = 0;
                    if (fFloatValue != 0.0f) {
                        int size = (int) (map.size() * fFloatValue);
                        List<Map.Entry> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(map.entrySet(), new Comparator() { // from class: X.02C4
                            @Override // java.util.Comparator
                            public final int compare(T t2, T t3) {
                                return ComparisonsKt__ComparisonsKt.compareValues((Long) ((Map.Entry) t3).getValue(), (Long) ((Map.Entry) t2).getValue());
                            }
                        });
                        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10)), 16));
                        for (Map.Entry entry : listSortedWith) {
                            linkedHashMap.put(entry.getKey(), Boxing.boxLong(((Number) entry.getValue()).longValue()));
                        }
                        for (Object obj2 : linkedHashMap.entrySet()) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Map.Entry entry2 = (Map.Entry) obj2;
                            if (i <= size && ((Number) entry2.getValue()).longValue() > 0) {
                                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder2.appendParam("page", str);
                                eventMapBuilderNewBuilder2.appendParam(str2, ((Number) entry2.getValue()).longValue());
                                eventMapBuilderNewBuilder2.appendParam("panda_name", (String) entry2.getKey());
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("panda_monitor_performance", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.monitor.PandaPerformanceMonitor", "com.ss.android.ugc.aweme.profile.panda.monitor.PandaPerformanceMonitor$reportEventReal$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
                            }
                            i = i2;
                        }
                        map.toString();
                        Lazy lazy = PandaLog.LIZ;
                    }
                }
                return Unit.INSTANCE;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
