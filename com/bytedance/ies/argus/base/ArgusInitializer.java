package com.bytedance.ies.argus.base;

import O.O;
import X.C1522490pc4;
import X.C1523800peB;
import X.C1524750pfi;
import X.C1524760pfj;
import X.C1524950pg2;
import X.C2323708wq;
import com.bytedance.ies.argus.repository.ArgusConfigManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ArgusInitializer {
    public final C1524750pfi LIZ;
    public List<? extends Pair<? extends TaskPriority, ? extends Deferred<Unit>>> LIZIZ;
    public final AtomicBoolean LIZJ;
    public final AtomicBoolean LIZLLL;
    public boolean LJ;

    public enum TaskPriority {
        HIGH,
        LOW
    }

    public enum ResourceType {
        TEMPLATE("template"),
        HTML("html"),
        IMAGE("img"),
        VIDEO(UGCMonitor.TYPE_VIDEO),
        FILE("file"),
        OTHER("other");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        ResourceType(String str) {
            this.value = str;
        }
    }

    public final void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1524950pg2.LIZJ("ArgusInitializer", "init");
        Lazy<ArgusEnv> lazy = ArgusEnv.LIZLLL;
        C1523800peB.LIZ().LIZ = this.LIZ;
        Lazy<ArgusConfigManager> lazy2 = ArgusConfigManager.LJIIJJI;
        C1522490pc4.LIZ().getClass();
        C1524950pg2.LIZ("ArgusConfigManager", "config manager setup. just for debug log");
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init cost ");
        sb.append(jCurrentTimeMillis2);
        sb.append(" ms");
        C1524950pg2.LIZ("ArgusInitializer", StringBuilderCache.release(sb));
    }

    public final void LIZLLL() {
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Function0[]{new ALambdaS862S0100000_31(this, 166), new ALambdaS862S0100000_31(this, 167)}).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        Lazy<ArgusEnv> lazy = ArgusEnv.LIZLLL;
        CoroutineScope coroutineScope = C1523800peB.LIZ().LIZJ;
        Iterator it2 = CollectionsKt__CollectionsJVMKt.listOf(new ALambdaS862S0100000_31(this, 168)).iterator();
        while (it2.hasNext()) {
            BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ArgusInitializer$syncExecuteSetupTask$2$1((Function0) it2.next(), null), 3, null);
        }
    }

    public final void LIZIZ() {
        if (this.LIZJ.compareAndSet(false, true)) {
            C1524950pg2.LIZJ("ArgusInitializer", "init async setup task");
            ArrayList arrayList = new ArrayList();
            Lazy<ArgusEnv> lazy = ArgusEnv.LIZLLL;
            CoroutineScope coroutineScope = C1523800peB.LIZ().LIZJ;
            Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Function0[]{new ALambdaS862S0100000_31(this, 166), new ALambdaS862S0100000_31(this, 167)}).iterator();
            while (it.hasNext()) {
                arrayList.add(new Pair(TaskPriority.HIGH, BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ArgusInitializer$initAsyncSetupTask$1$job$1((Function0) it.next(), null), 3, null)));
            }
            Iterator it2 = CollectionsKt__CollectionsJVMKt.listOf(new ALambdaS862S0100000_31(this, 168)).iterator();
            while (it2.hasNext()) {
                arrayList.add(new Pair(TaskPriority.LOW, BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ArgusInitializer$initAsyncSetupTask$2$job$1((Function0) it2.next(), null), 3, null)));
            }
            this.LIZIZ = CollectionsKt___CollectionsKt.toList(arrayList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ() throws JSONException {
        C2323708wq c2323708wq;
        C1524760pfj c1524760pfj;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LIZJ.compareAndSet(false, true)) {
            LIZLLL();
            objectRef.element = "sync execute setup task, hasn't init async setup task";
        } else {
            if (this.LIZIZ != null && (!r0.isEmpty())) {
                Lazy<ArgusEnv> lazy = ArgusEnv.LIZLLL;
                C1524750pfi c1524750pfi = C1523800peB.LIZ().LIZ;
                if (c1524750pfi == null || (c1524760pfj = c1524750pfi.LIZ) == null || (c2323708wq = c1524760pfj.LIZ) == null) {
                    c2323708wq = new C2323708wq(1500L, 0, 1500L);
                }
                BuildersKt__BuildersKt.runBlocking$default(null, new ArgusInitializer$innerEnsureExecuteSetupTask$time$1$1(c2323708wq.LIZ(), this, objectRef, booleanRef, null), 1, null);
            } else {
                objectRef.element = "async task is null";
            }
        }
        this.LJ = true;
        this.LIZIZ = null;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (booleanRef.element) {
            JSONObject data = new JSONObject().put("sec_event", "init").put("msg", objectRef.element).put("finish_setup_cost", jCurrentTimeMillis2);
            Lazy lazy2 = ArgusMonitor.LIZ;
            Intrinsics.checkNotNullExpressionValue(data, "data");
            ArgusMonitor.LIZLLL(data);
        }
        C1524950pg2.LIZJ("ArgusInitializer", O.C("finish setup: ", (String) objectRef.element, ", cost ", Long.valueOf(jCurrentTimeMillis2), " ms"));
    }

    public ArgusInitializer(C1524750pfi initConfig) {
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        this.LIZ = initConfig;
        this.LIZJ = new AtomicBoolean(false);
        this.LIZLLL = new AtomicBoolean(false);
    }
}
