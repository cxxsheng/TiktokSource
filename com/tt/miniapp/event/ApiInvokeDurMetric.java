package com.tt.miniapp.event;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.event.ApiInvokeDurMetric;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ApiInvokeDurMetric {
    public static final ApiInvokeDurMetric INSTANCE = new ApiInvokeDurMetric();
    public static final ConcurrentHashMap<String, ApiCalcInfo> apiInvokeMap = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<String> collectEndSet = new CopyOnWriteArrayList<>();

    public static final class ApiCalcInfo {
        public final ConcurrentLinkedQueue<ApiInvoke> apiInvokeList;
        public final AtomicLong jscAsyncApiHandleDur;
        public final AtomicLong jscAsyncApiParseParamDur;
        public final AtomicLong webAsyncApiHandleDur;
        public final AtomicLong webAsyncApiParseParamDur;

        private Object[] getObjects() {
            return new Object[]{this.apiInvokeList, this.jscAsyncApiParseParamDur, this.jscAsyncApiHandleDur, this.webAsyncApiParseParamDur, this.webAsyncApiHandleDur};
        }

        public final ApiCalcInfo copy(ConcurrentLinkedQueue<ApiInvoke> apiInvokeList, AtomicLong jscAsyncApiParseParamDur, AtomicLong jscAsyncApiHandleDur, AtomicLong webAsyncApiParseParamDur, AtomicLong webAsyncApiHandleDur) {
            Intrinsics.checkNotNullParameter(apiInvokeList, "apiInvokeList");
            Intrinsics.checkNotNullParameter(jscAsyncApiParseParamDur, "jscAsyncApiParseParamDur");
            Intrinsics.checkNotNullParameter(jscAsyncApiHandleDur, "jscAsyncApiHandleDur");
            Intrinsics.checkNotNullParameter(webAsyncApiParseParamDur, "webAsyncApiParseParamDur");
            Intrinsics.checkNotNullParameter(webAsyncApiHandleDur, "webAsyncApiHandleDur");
            return new ApiCalcInfo(apiInvokeList, jscAsyncApiParseParamDur, jscAsyncApiHandleDur, webAsyncApiParseParamDur, webAsyncApiHandleDur);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ApiCalcInfo) {
                return CheckNpe.checkEqual(((ApiCalcInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ApiInvokeDurMetric$ApiCalcInfo:%s,%s,%s,%s,%s", getObjects());
        }

        public final ConcurrentLinkedQueue<ApiInvoke> getApiInvokeList() {
            return this.apiInvokeList;
        }

        public final AtomicLong getJscAsyncApiHandleDur() {
            return this.jscAsyncApiHandleDur;
        }

        public final AtomicLong getJscAsyncApiParseParamDur() {
            return this.jscAsyncApiParseParamDur;
        }

        public final AtomicLong getWebAsyncApiHandleDur() {
            return this.webAsyncApiHandleDur;
        }

        public final AtomicLong getWebAsyncApiParseParamDur() {
            return this.webAsyncApiParseParamDur;
        }

        public ApiCalcInfo(ConcurrentLinkedQueue<ApiInvoke> apiInvokeList, AtomicLong jscAsyncApiParseParamDur, AtomicLong jscAsyncApiHandleDur, AtomicLong webAsyncApiParseParamDur, AtomicLong webAsyncApiHandleDur) {
            Intrinsics.checkNotNullParameter(apiInvokeList, "apiInvokeList");
            Intrinsics.checkNotNullParameter(jscAsyncApiParseParamDur, "jscAsyncApiParseParamDur");
            Intrinsics.checkNotNullParameter(jscAsyncApiHandleDur, "jscAsyncApiHandleDur");
            Intrinsics.checkNotNullParameter(webAsyncApiParseParamDur, "webAsyncApiParseParamDur");
            Intrinsics.checkNotNullParameter(webAsyncApiHandleDur, "webAsyncApiHandleDur");
            this.apiInvokeList = apiInvokeList;
            this.jscAsyncApiParseParamDur = jscAsyncApiParseParamDur;
            this.jscAsyncApiHandleDur = jscAsyncApiHandleDur;
            this.webAsyncApiParseParamDur = webAsyncApiParseParamDur;
            this.webAsyncApiHandleDur = webAsyncApiHandleDur;
        }
    }

    public static final class ApiInvoke {
        public final long backFgTs;
        public final long beginTs;
        public final long endTs;
        public final boolean isAsync;
        public final String method;

        private Object[] getObjects() {
            return new Object[]{this.method, Boolean.valueOf(this.isAsync), Long.valueOf(this.beginTs), Long.valueOf(this.backFgTs), Long.valueOf(this.endTs)};
        }

        public final ApiInvoke copy(String method, boolean z, long j, long j2, long j3) {
            Intrinsics.checkNotNullParameter(method, "method");
            return new ApiInvoke(method, z, j, j2, j3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ApiInvoke) {
                return CheckNpe.checkEqual(((ApiInvoke) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ApiInvokeDurMetric$ApiInvoke:%s,%s,%s,%s,%s", getObjects());
        }

        public final long getBackFgTs() {
            return this.backFgTs;
        }

        public final long getBeginTs() {
            return this.beginTs;
        }

        public final long getEndTs() {
            return this.endTs;
        }

        public final String getMethod() {
            return this.method;
        }

        public final boolean isAsync() {
            return this.isAsync;
        }

        public ApiInvoke(String method, boolean z, long j, long j2, long j3) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.method = method;
            this.isAsync = z;
            this.beginTs = j;
            this.backFgTs = j2;
            this.endTs = j3;
        }
    }

    public static final class ApiInvokeCalcResult {
        public final long asyncApiDurSum;
        public final long asyncApiTimes;
        public final AtomicLong jscAsyncApiHandleDur;
        public final AtomicLong jscAsyncApiParseParamDur;
        public final long syncApiDurSum;
        public final long syncApiTimes;
        public final List<ApiInvokeResult> topAsyncApiList;
        public final List<ApiInvokeResult> topSyncApiList;
        public final AtomicLong webAsyncApiHandleDur;
        public final AtomicLong webAsyncApiParseParamDur;

        private Object[] getObjects() {
            return new Object[]{this.jscAsyncApiParseParamDur, this.jscAsyncApiHandleDur, this.webAsyncApiParseParamDur, this.webAsyncApiHandleDur, Long.valueOf(this.syncApiTimes), Long.valueOf(this.asyncApiTimes), Long.valueOf(this.syncApiDurSum), Long.valueOf(this.asyncApiDurSum), this.topSyncApiList, this.topAsyncApiList};
        }

        public final ApiInvokeCalcResult copy(AtomicLong jscAsyncApiParseParamDur, AtomicLong jscAsyncApiHandleDur, AtomicLong webAsyncApiParseParamDur, AtomicLong webAsyncApiHandleDur, long j, long j2, long j3, long j4, List<ApiInvokeResult> topSyncApiList, List<ApiInvokeResult> topAsyncApiList) {
            Intrinsics.checkNotNullParameter(jscAsyncApiParseParamDur, "jscAsyncApiParseParamDur");
            Intrinsics.checkNotNullParameter(jscAsyncApiHandleDur, "jscAsyncApiHandleDur");
            Intrinsics.checkNotNullParameter(webAsyncApiParseParamDur, "webAsyncApiParseParamDur");
            Intrinsics.checkNotNullParameter(webAsyncApiHandleDur, "webAsyncApiHandleDur");
            Intrinsics.checkNotNullParameter(topSyncApiList, "topSyncApiList");
            Intrinsics.checkNotNullParameter(topAsyncApiList, "topAsyncApiList");
            return new ApiInvokeCalcResult(jscAsyncApiParseParamDur, jscAsyncApiHandleDur, webAsyncApiParseParamDur, webAsyncApiHandleDur, j, j2, j3, j4, topSyncApiList, topAsyncApiList);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ApiInvokeCalcResult) {
                return CheckNpe.checkEqual(((ApiInvokeCalcResult) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ApiInvokeDurMetric$ApiInvokeCalcResult:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final long getAsyncApiDurSum() {
            return this.asyncApiDurSum;
        }

        public final long getAsyncApiTimes() {
            return this.asyncApiTimes;
        }

        public final AtomicLong getJscAsyncApiHandleDur() {
            return this.jscAsyncApiHandleDur;
        }

        public final AtomicLong getJscAsyncApiParseParamDur() {
            return this.jscAsyncApiParseParamDur;
        }

        public final long getSyncApiDurSum() {
            return this.syncApiDurSum;
        }

        public final long getSyncApiTimes() {
            return this.syncApiTimes;
        }

        public final List<ApiInvokeResult> getTopAsyncApiList() {
            return this.topAsyncApiList;
        }

        public final List<ApiInvokeResult> getTopSyncApiList() {
            return this.topSyncApiList;
        }

        public final AtomicLong getWebAsyncApiHandleDur() {
            return this.webAsyncApiHandleDur;
        }

        public final AtomicLong getWebAsyncApiParseParamDur() {
            return this.webAsyncApiParseParamDur;
        }

        public ApiInvokeCalcResult(AtomicLong jscAsyncApiParseParamDur, AtomicLong jscAsyncApiHandleDur, AtomicLong webAsyncApiParseParamDur, AtomicLong webAsyncApiHandleDur, long j, long j2, long j3, long j4, List<ApiInvokeResult> topSyncApiList, List<ApiInvokeResult> topAsyncApiList) {
            Intrinsics.checkNotNullParameter(jscAsyncApiParseParamDur, "jscAsyncApiParseParamDur");
            Intrinsics.checkNotNullParameter(jscAsyncApiHandleDur, "jscAsyncApiHandleDur");
            Intrinsics.checkNotNullParameter(webAsyncApiParseParamDur, "webAsyncApiParseParamDur");
            Intrinsics.checkNotNullParameter(webAsyncApiHandleDur, "webAsyncApiHandleDur");
            Intrinsics.checkNotNullParameter(topSyncApiList, "topSyncApiList");
            Intrinsics.checkNotNullParameter(topAsyncApiList, "topAsyncApiList");
            this.jscAsyncApiParseParamDur = jscAsyncApiParseParamDur;
            this.jscAsyncApiHandleDur = jscAsyncApiHandleDur;
            this.webAsyncApiParseParamDur = webAsyncApiParseParamDur;
            this.webAsyncApiHandleDur = webAsyncApiHandleDur;
            this.syncApiTimes = j;
            this.asyncApiTimes = j2;
            this.syncApiDurSum = j3;
            this.asyncApiDurSum = j4;
            this.topSyncApiList = topSyncApiList;
            this.topAsyncApiList = topAsyncApiList;
        }
    }

    public static final class ApiInvokeResult {
        public final long beginTs;
        public long blockDurSum;
        public long blockTimes;
        public final long dur;
        public long durSum;
        public final String method;
        public int times;

        private Object[] getObjects() {
            return new Object[]{this.method, Long.valueOf(this.beginTs), Long.valueOf(this.dur), Long.valueOf(this.durSum), Long.valueOf(this.blockDurSum), Integer.valueOf(this.times), Long.valueOf(this.blockTimes)};
        }

        public final ApiInvokeResult copy(String method, long j, long j2, long j3, long j4, int i, long j5) {
            Intrinsics.checkNotNullParameter(method, "method");
            return new ApiInvokeResult(method, j, j2, j3, j4, i, j5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ApiInvokeResult) {
                return CheckNpe.checkEqual(((ApiInvokeResult) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ApiInvokeDurMetric$ApiInvokeResult:%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final long getBeginTs() {
            return this.beginTs;
        }

        public final long getBlockDurSum() {
            return this.blockDurSum;
        }

        public final long getBlockTimes() {
            return this.blockTimes;
        }

        public final long getDur() {
            return this.dur;
        }

        public final long getDurSum() {
            return this.durSum;
        }

        public final String getMethod() {
            return this.method;
        }

        public final int getTimes() {
            return this.times;
        }

        public final void setBlockDurSum(long j) {
            this.blockDurSum = j;
        }

        public final void setBlockTimes(long j) {
            this.blockTimes = j;
        }

        public final void setDurSum(long j) {
            this.durSum = j;
        }

        public final void setTimes(int i) {
            this.times = i;
        }

        public ApiInvokeResult(String method, long j, long j2, long j3, long j4, int i, long j5) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.method = method;
            this.beginTs = j;
            this.dur = j2;
            this.durSum = j3;
            this.blockDurSum = j4;
            this.times = i;
            this.blockTimes = j5;
        }
    }

    public final void markCollectEnd(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        collectEndSet.addIfAbsent(appContext.getUniqueId());
    }

    public final void clearApiInvokeInfo(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        String uniqueId = bdpAppContext.getUniqueId();
        apiInvokeMap.remove(uniqueId);
        collectEndSet.remove(uniqueId);
    }

    public final AtomicLong getJscAsyncApiHandleDur(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String uniqueId = appContext.getUniqueId();
        if (collectEndSet.contains(uniqueId)) {
            return null;
        }
        return getOrCreateApiCalcInfo(uniqueId).getJscAsyncApiHandleDur();
    }

    public final AtomicLong getJscAsyncApiParseParamDur(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String uniqueId = appContext.getUniqueId();
        if (collectEndSet.contains(uniqueId)) {
            return null;
        }
        return getOrCreateApiCalcInfo(uniqueId).getJscAsyncApiParseParamDur();
    }

    public final AtomicLong getWebAsyncApiHandleDur(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String uniqueId = appContext.getUniqueId();
        if (collectEndSet.contains(uniqueId)) {
            return null;
        }
        return getOrCreateApiCalcInfo(uniqueId).getWebAsyncApiHandleDur();
    }

    public final AtomicLong getWebAsyncApiParseParamDur(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String uniqueId = appContext.getUniqueId();
        if (collectEndSet.contains(uniqueId)) {
            return null;
        }
        return getOrCreateApiCalcInfo(uniqueId).getWebAsyncApiParseParamDur();
    }

    private final ApiCalcInfo getOrCreateApiCalcInfo(String str) {
        ApiCalcInfo apiCalcInfoPutIfAbsent;
        ConcurrentHashMap<String, ApiCalcInfo> concurrentHashMap = apiInvokeMap;
        ApiCalcInfo apiCalcInfo = concurrentHashMap.get(str);
        if (apiCalcInfo == null && (apiCalcInfoPutIfAbsent = concurrentHashMap.putIfAbsent(str, (apiCalcInfo = new ApiCalcInfo(new ConcurrentLinkedQueue(), new AtomicLong(), new AtomicLong(), new AtomicLong(), new AtomicLong())))) != null) {
            apiCalcInfo = apiCalcInfoPutIfAbsent;
        }
        return apiCalcInfo;
    }

    public final ApiInvokeCalcResult calcTopApiInvokeList(BdpAppContext appContext, long j, int i) {
        long j2;
        long j3;
        HashMap map;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        ApiCalcInfo apiCalcInfoRemove = apiInvokeMap.remove(appContext.getUniqueId());
        if (apiCalcInfoRemove == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        List list = CollectionsKt___CollectionsKt.toList(apiCalcInfoRemove.getApiInvokeList());
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ApiInvoke) obj).getBeginTs() < j) {
                arrayList.add(obj);
            }
        }
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        for (ApiInvoke apiInvoke : CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.tt.miniapp.event.ApiInvokeDurMetric$calcTopApiInvokeList$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((ApiInvokeDurMetric.ApiInvoke) t2).getBeginTs()), Long.valueOf(((ApiInvokeDurMetric.ApiInvoke) t3).getBeginTs()));
            }
        })) {
            String method = apiInvoke.getMethod();
            long backFgTs = apiInvoke.getBackFgTs();
            long endTs = apiInvoke.getEndTs();
            long beginTs = apiInvoke.getBeginTs();
            if (backFgTs > j4) {
                j2 = endTs - backFgTs;
            } else {
                j2 = endTs - beginTs;
            }
            if (backFgTs > j4) {
                j3 = backFgTs - beginTs;
            } else {
                j3 = 0;
            }
            boolean zIsAsync = apiInvoke.isAsync();
            if (zIsAsync) {
                map = map3;
            } else {
                map = map2;
            }
            Object apiInvokeResult = map.get(method);
            if (apiInvokeResult == null) {
                apiInvokeResult = new ApiInvokeResult(method, apiInvoke.getBeginTs(), j2, 0L, 0L, 0, 0L);
                map.put(method, apiInvokeResult);
            }
            ApiInvokeResult apiInvokeResult2 = (ApiInvokeResult) apiInvokeResult;
            apiInvokeResult2.setTimes(apiInvokeResult2.getTimes() + 1);
            apiInvokeResult2.setDurSum(apiInvokeResult2.getDurSum() + j2);
            if (backFgTs > j4) {
                apiInvokeResult2.setBlockTimes(apiInvokeResult2.getBlockTimes() + 1);
                apiInvokeResult2.setBlockDurSum(apiInvokeResult2.getBlockDurSum() + j3);
            }
            if (zIsAsync) {
                j6++;
                j8 += j2;
            } else {
                j5++;
                j7 += j2;
            }
            j4 = 0;
        }
        AtomicLong jscAsyncApiParseParamDur = apiCalcInfoRemove.getJscAsyncApiParseParamDur();
        AtomicLong jscAsyncApiHandleDur = apiCalcInfoRemove.getJscAsyncApiHandleDur();
        AtomicLong webAsyncApiParseParamDur = apiCalcInfoRemove.getWebAsyncApiParseParamDur();
        AtomicLong webAsyncApiHandleDur = apiCalcInfoRemove.getWebAsyncApiHandleDur();
        Collection collectionValues = map2.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "syncApiMap.values");
        List listTake = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(collectionValues, new Comparator() { // from class: com.tt.miniapp.event.ApiInvokeDurMetric$calcTopApiInvokeList$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((ApiInvokeDurMetric.ApiInvokeResult) t3).getDurSum()), Long.valueOf(((ApiInvokeDurMetric.ApiInvokeResult) t2).getDurSum()));
            }
        }), i);
        Collection collectionValues2 = map3.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "asyncApiMap.values");
        return new ApiInvokeCalcResult(jscAsyncApiParseParamDur, jscAsyncApiHandleDur, webAsyncApiParseParamDur, webAsyncApiHandleDur, j5, j6, j7, j8, listTake, CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(collectionValues2, new Comparator() { // from class: com.tt.miniapp.event.ApiInvokeDurMetric$calcTopApiInvokeList$$inlined$sortedByDescending$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((ApiInvokeDurMetric.ApiInvokeResult) t3).getDurSum()), Long.valueOf(((ApiInvokeDurMetric.ApiInvokeResult) t2).getDurSum()));
            }
        }), i));
    }

    public final void addApiInvokeInfo(BdpAppContext appContext, String method, boolean z, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(method, "method");
        String uniqueId = appContext.getUniqueId();
        if (collectEndSet.contains(uniqueId)) {
            return;
        }
        ConcurrentLinkedQueue<ApiInvoke> apiInvokeList = getOrCreateApiCalcInfo(uniqueId).getApiInvokeList();
        if (apiInvokeList.size() < 10000) {
            apiInvokeList.offer(new ApiInvoke(method, z, j, j2, j3));
        }
    }
}
