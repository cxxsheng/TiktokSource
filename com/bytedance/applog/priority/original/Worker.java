package com.bytedance.applog.priority.original;

import X.C21679319m8;
import X.C21679919mE;
import X.C21680319mI;
import X.C21680919mO;
import X.C21681019mP;
import X.InterfaceC21678919m4;
import X.InterfaceC21679819mD;
import X.InterfaceC21680119mG;
import X.InterfaceC21680819mN;
import X.RunnableC21680219mH;
import com.GlobalProxyLancet;
import com.bytedance.applog.priority.PriorityCallback;
import com.bytedance.applog.priority.PriorityHttpResponse;
import com.bytedance.applog.priority.original.Model$PriorityName;
import com.bytedance.applog.priority.original.Worker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS876S0100000_45;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class Worker implements Runnable {
    public static boolean h;
    public CallbackRunnable _d_p;
    public final Model$PriorityName a;
    public final C21679919mE b;
    public final Lazy c;
    public long d;
    public final C21680319mI e;
    public List<? extends InterfaceC21680119mG> f;
    public final Lazy g;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Worker-");
        sb.append(this.a.name());
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.LIZJ.LIZIZ("================ {} start run ===============", this);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (!this.b.LIZIZ.isNetworkAvailable()) {
            this.b.LIZJ.LIZIZ("{} run with no network, now will skip...", this);
            return;
        }
        C21679319m8 c21679319m8 = new C21679319m8(new InterfaceC21678919m4<JSONObject>() { // from class: X.19mB
            @Override // X.InterfaceC21678919m4
            public final JSONObject load() {
                boolean z;
                String headerJson = this.LIZ.b.LIZIZ.getHeaderJson();
                if (headerJson != null) {
                    if (headerJson.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        try {
                            return new JSONObject(headerJson);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.app1.pri7.original.Worker$run$header$1", "lo", "java/lang/Exception", ProfileManager.VERSION);
                            if (this.LIZ.b.LIZIZ.isMonitorEnabled()) {
                                this.LIZ.b.LIZIZ.monitorError("priority parse header error", e.toString());
                            }
                            this.LIZ.b.LIZJ.LIZ("{} header parse error!", this);
                            return null;
                        }
                    }
                }
                this.LIZ.b.LIZJ.LIZIZ("{} run blocked by header is not ready!", this);
                return null;
            }
        });
        List<? extends InterfaceC21680119mG> list = this.f;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC21680119mG) obj).LIZ(jCurrentTimeMillis)) {
                arrayList.add(obj);
            }
        }
        this.b.LIZJ.LIZIZ("{} start run {} groups...", this, Integer.valueOf(arrayList.size()));
        BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(arrayList, c21679319m8, jCurrentTimeMillis, null), 1, null);
    }

    @DebugMetadata(c = "com.bytedance.applog.priority.original.Worker$run$1", f = "Worker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.applog.priority.original.Worker$run$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
        public final /* synthetic */ C21679319m8<JSONObject> $header;
        public final /* synthetic */ long $runTimeSecs;
        public final /* synthetic */ List<InterfaceC21680119mG> $runs;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<? extends InterfaceC21680119mG> list, C21679319m8<JSONObject> c21679319m8, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$runs = list;
            this.$header = c21679319m8;
            this.$runTimeSecs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Worker.this.new AnonymousClass1(this.$runs, this.$header, this.$runTimeSecs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Job> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return BuildersKt__Builders_commonKt.launch$default((CoroutineScope) Worker.this.g.getValue(), null, null, new C00801(this.$runs, Worker.this, this.$header, this.$runTimeSecs, null), 3, null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @DebugMetadata(c = "com.bytedance.applog.priority.original.Worker$run$1$1", f = "Worker.kt", i = {}, l = {BalanceExecutionNormalLow.ID}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.applog.priority.original.Worker$run$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ C21679319m8<JSONObject> $header;
            public final /* synthetic */ long $runTimeSecs;
            public final /* synthetic */ List<InterfaceC21680119mG> $runs;
            public /* synthetic */ Object L$0;
            public int label;
            public final /* synthetic */ Worker this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00801(List<? extends InterfaceC21680119mG> list, Worker worker, C21679319m8<JSONObject> c21679319m8, long j, Continuation<? super C00801> continuation) {
                super(2, continuation);
                this.$runs = list;
                this.this$0 = worker;
                this.$header = c21679319m8;
                this.$runTimeSecs = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00801 c00801 = new C00801(this.$runs, this.this$0, this.$header, this.$runTimeSecs, continuation);
                c00801.L$0 = obj;
                return c00801;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    List<InterfaceC21680119mG> list = this.$runs;
                    Worker worker = this.this$0;
                    C21679319m8<JSONObject> c21679319m8 = this.$header;
                    long j = this.$runTimeSecs;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new Worker$run$1$1$1$1(worker, (InterfaceC21680119mG) it.next(), c21679319m8, j, null), 3, null));
                    }
                    this.label = 1;
                    if (AwaitKt.awaitAll(arrayList, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
        }
    }

    public final JSONObject LIZIZ(int i) throws InterruptedException {
        String headerJson = this.b.LIZIZ.getHeaderJson();
        if (headerJson != null && headerJson.length() != 0) {
            return new JSONObject(headerJson);
        }
        if (i > 0) {
            Thread.sleep(300L);
            return LIZIZ(i - 1);
        }
        return null;
    }

    public final void LIZ(List<C21680919mO> sourceGroups) {
        Intrinsics.checkNotNullParameter(sourceGroups, "sourceGroups");
        this.b.LIZJ.LIZIZ("{} upgrade by {} groups: {}...", this, Integer.valueOf(((ArrayList) sourceGroups).size()), sourceGroups);
        Iterator<T> it = this.f.iterator();
        while (it.hasNext()) {
            ((InterfaceC21680119mG) it.next()).destroy();
        }
        this.b.LIZJ.LIZIZ("{} old groups destroyed completed!", this);
        if (h) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sourceGroups, 10));
            for (C21680919mO c21680919mO : sourceGroups) {
                C21679919mE c21679919mE = this.b;
                arrayList.add(new RunnableC21680219mH(c21680919mO, c21679919mE.LIZJ, c21679919mE.LIZIZ));
            }
            this.f = CollectionsKt___CollectionsKt.toList(arrayList);
        } else {
            this.f = sourceGroups;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sourceGroups, 10));
            Iterator<C21680919mO> it2 = sourceGroups.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Long.valueOf(it2.next().LIZJ()));
            }
            long jLIZJ = C21681019mP.LIZJ(CollectionsKt___CollectionsKt.toList(arrayList2));
            this.d = jLIZJ;
            this.e.LIZIZ(jLIZJ);
            if (this.f.isEmpty()) {
                this.b.LIZJ.LIZ("{} no scheduler for no group!!!", this);
            }
        }
        Set<Integer> setLJ = this.b.LIZ.LIZ(this.a).LJ();
        List<? extends InterfaceC21680119mG> list = this.f;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Integer.valueOf(((InterfaceC21680119mG) it3.next()).LIZLLL()));
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : setLJ) {
            if (!set.contains(Integer.valueOf(((Number) obj).intValue()))) {
                arrayList4.add(obj);
            }
        }
        Set set2 = CollectionsKt___CollectionsKt.toSet(arrayList4);
        if (set2.isEmpty()) {
            this.b.LIZJ.LIZIZ("{} no any missed groups.", this);
        } else {
            InterfaceC21679819mD interfaceC21679819mD = this.b.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start to handle ");
            sb.append(set2.size());
            sb.append(" missed groups...");
            interfaceC21679819mD.LIZIZ(StringBuilderCache.release(sb), new Object[0]);
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(RangesKt___RangesKt.coerceAtMost(set2.size(), 3));
            Iterator it4 = set2.iterator();
            while (it4.hasNext()) {
                final int iIntValue = ((Number) it4.next()).intValue();
                final InterfaceC21680819mN interfaceC21680819mNLIZ = this.b.LIZ.LIZ(this.a);
                executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool.submit(new Runnable() { // from class: X.19mL
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        InterfaceC21680819mN db = interfaceC21680819mNLIZ;
                        int i = iIntValue;
                        Worker this$0 = this;
                        Intrinsics.checkNotNullParameter(db, "$db");
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Pair pairLJFF = db.LJFF(i, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 3145728L, 604800000L);
                        HashMap map = (HashMap) pairLJFF.getFirst();
                        boolean zBooleanValue = ((Boolean) pairLJFF.getSecond()).booleanValue();
                        this$0.b.LIZJ.LIZIZ("{} handle missed group: {} with {} events...", this$0, Integer.valueOf(i), Integer.valueOf(map.size()));
                        if (!map.isEmpty()) {
                            JSONArray jSONArray = new JSONArray();
                            JSONArray jSONArray2 = new JSONArray();
                            JSONArray jSONArray3 = new JSONArray();
                            for (Map.Entry entry : map.entrySet()) {
                                C21681819mX c21681819mX = (C21681819mX) entry.getKey();
                                Object value = entry.getValue();
                                int i2 = C21682219mb.LIZ[c21681819mX.LIZLLL.ordinal()];
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        if (i2 == 3) {
                                            jSONArray3.put(value);
                                        }
                                    } else {
                                        jSONArray2.put(value);
                                    }
                                } else {
                                    jSONArray.put(value);
                                }
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("header", this$0.LIZIZ(10));
                            if (jSONArray.length() > 0) {
                                jSONObject.put("event_v3", jSONArray);
                            }
                            if (jSONArray2.length() > 0) {
                                jSONObject.put("event", jSONArray2);
                            }
                            if (jSONArray3.length() > 0) {
                                jSONObject.put("log_data", jSONArray3);
                            }
                            this$0.b.LIZJ.LIZIZ("{} post missed group:{} log with {} v3、{} v1、{} log_data...", this$0, Integer.valueOf(i), Integer.valueOf(jSONArray.length()), Integer.valueOf(jSONArray2.length()), Integer.valueOf(jSONArray3.length()));
                            this$0.b.LIZIZ.monitorIncreaseStats("REPORT_REQUEST_COUNT", 1);
                            this$0.b.LIZIZ.monitorIncreaseStats("REPORT_REQUEST_MISS_GROUP_COUNT", 1);
                            C21679919mE c21679919mE2 = this$0.b;
                            String strLIZ = C21681019mP.LIZ(i, c21679919mE2.LIZLLL, c21679919mE2.LJ);
                            PriorityCallback priorityCallback = this$0.b.LIZIZ;
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "packJson.toString()");
                            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                            PriorityHttpResponse priorityHttpResponseDoHttpPost = priorityCallback.doHttpPost(strLIZ, bytes);
                            int code = priorityHttpResponseDoHttpPost.getCode();
                            if (200 <= code && code < 300) {
                                this$0.b.LIZJ.LIZIZ("{} missed group: {} upload {} events success and deleted locally, remaining {} events.", this$0, Integer.valueOf(i), Integer.valueOf(map.size()), Integer.valueOf(db.LIZ(i)));
                                Set setKeySet = map.keySet();
                                Intrinsics.checkNotNullExpressionValue(setKeySet, "events.keys");
                                db.LIZIZ(CollectionsKt___CollectionsKt.toList(setKeySet));
                                C21681019mP.LJFF(this$0.b.LIZIZ, "3F", map, Model$PriorityName.P2, i);
                                C21681019mP.LIZLLL(this$0.b.LIZIZ, i, map);
                                this$0.b.LIZIZ.monitorIncreaseStats("priority_request_success_cnt", 1);
                                if (!zBooleanValue) {
                                    db.destroy();
                                    return;
                                }
                                return;
                            }
                            InterfaceC21679819mD interfaceC21679819mD2 = this$0.b.LIZJ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("{} {} upload {} events failed for response is ");
                            sb2.append(priorityHttpResponseDoHttpPost);
                            sb2.append('.');
                            interfaceC21679819mD2.LIZ(StringBuilderCache.release(sb2), this$0, db, Integer.valueOf(map.size()));
                            C21681019mP.LJFF(this$0.b.LIZIZ, "3B", map, Model$PriorityName.P2, 0);
                            this$0.b.LIZIZ.monitorIncreaseStats("priority_request_failed_cnt", 1);
                        }
                    }
                });
            }
        }
        this.b.LIZJ.LIZIZ("{} upgrade completed!", this);
    }

    public Worker(Model$PriorityName priorityName, C21679919mE priorityContext, List<C21680919mO> sourceGroups) {
        C21680319mI c21680319mI;
        Intrinsics.checkNotNullParameter(priorityName, "priorityName");
        Intrinsics.checkNotNullParameter(priorityContext, "priorityContext");
        Intrinsics.checkNotNullParameter(sourceGroups, "sourceGroups");
        this.a = priorityName;
        this.b = priorityContext;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS876S0100000_45(this, 2));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sourceGroups, 10));
        Iterator<C21680919mO> it = sourceGroups.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(it.next().a.LIZJ));
        }
        this.d = C21681019mP.LIZJ(CollectionsKt___CollectionsKt.toList(arrayList));
        if (h) {
            c21680319mI = new C21680319mI() { // from class: X.19mJ
                @Override // X.C21680319mI
                public final void LIZ() {
                }

                @Override // X.C21680319mI
                public final void LIZIZ(long j) {
                }
            };
        } else {
            c21680319mI = new C21680319mI((ScheduledExecutorService) this.c.getValue(), this, this.d);
        }
        this.e = c21680319mI;
        this.f = CollectionsKt__CollectionsKt.emptyList();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 16));
        LIZ(sourceGroups);
    }
}
