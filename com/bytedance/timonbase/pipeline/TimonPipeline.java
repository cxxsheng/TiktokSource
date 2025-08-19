package com.bytedance.timonbase.pipeline;

import X.C0ITF;
import X.C1243490iM4;
import X.C837850Wn6;
import X.C837860Wn7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.foundation.interfaces.ILogger;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.TMEnv;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes14.dex */
public class TimonPipeline implements TimonSystem {
    public static final C837860Wn7 Companion = new Object() { // from class: X.0Wn7
    };
    public final String name;
    public final Map<String, TimonSystem> systemsWithName = new LinkedHashMap();
    public final Map<String, List<TimonSystem>> systemTree = new LinkedHashMap();
    public final AtomicBoolean initialed = new AtomicBoolean(false);

    public final AtomicBoolean getInitialed() {
        return this.initialed;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public String name() {
        return this.name;
    }

    public final boolean isInitialed() {
        return this.initialed.get();
    }

    public final void markInitialed() {
        this.initialed.set(true);
    }

    public final String buildSystemTreeString() {
        StringBuilder sb = new StringBuilder("[");
        Map<String, List<TimonSystem>> map = this.systemTree;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<TimonSystem>> entry : map.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(entry.getKey());
            sb2.append('(');
            sb2.append(CollectionsKt___CollectionsKt.joinToString$default(entry.getValue(), ", ", null, null, 0, null, AFLambdaS378S0000000_20.get$arr$(63), 30, null));
            sb2.append(')');
            arrayList.add(StringBuilderCache.release(sb2));
        }
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null));
        sb.append("]");
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder(\"[\").apply… }.append(\"]\").toString()");
        return string;
    }

    public TimonPipeline(String str) {
        this.name = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, X.0Wn6] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, X.0ITF, X.0Wn6] */
    @Override // com.bytedance.timon.pipeline.TimonSystem
    public boolean postInvoke(TimonEntity timonEntity) throws JSONException {
        if (!this.initialed.get()) {
            return false;
        }
        try {
            long jNanoTime = System.nanoTime();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C837850Wn6.class);
            if (!(c0itfLIZIZ instanceof C837850Wn6)) {
                c0itfLIZIZ = null;
            }
            ?? r1 = (C837850Wn6) c0itfLIZIZ;
            objectRef.element = r1;
            if (r1 == 0) {
                ?? c837850Wn6 = new C837850Wn6();
                objectRef.element = c837850Wn6;
                timonEntity.LIZ(C837850Wn6.class, c837850Wn6);
            }
            ((C837850Wn6) objectRef.element).put("pipeline_post_start_time", jNanoTime);
            ((C837850Wn6) objectRef.element).put("source", this.name);
            traverseSystem("pipeline_root", new ALambdaS243S0300000_20(this, timonEntity, objectRef, 4));
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.timonbase.pip1.TimonPipeline", "postInvoke", "java/lang/Exception", ProfileManager.VERSION);
            if (!TMEnv.LIZ) {
                C1243490iM4.LIZIZ().monitorThrowable(e, "TimonException-Pipeline", MapsKt__MapsKt.emptyMap());
                return false;
            }
            throw new Error(e);
        }
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public boolean preInvoke(TimonEntity timonEntity) throws JSONException {
        if (!this.initialed.get()) {
            return false;
        }
        try {
            long jNanoTime = System.nanoTime();
            C837850Wn6 c837850Wn6 = new C837850Wn6();
            timonEntity.getClass();
            timonEntity.LIZ(C837850Wn6.class, c837850Wn6);
            c837850Wn6.put("pipeline_pre_start_time", jNanoTime);
            c837850Wn6.put("source", this.name);
            traverseSystem("pipeline_root", new ALambdaS243S0300000_20(this, timonEntity, c837850Wn6, 5));
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.timonbase.pip1.TimonPipeline", "preInvoke", "java/lang/Exception", ProfileManager.VERSION);
            if (!TMEnv.LIZ) {
                C1243490iM4.LIZIZ().monitorThrowable(e, "TimonException-Pipeline", MapsKt__MapsKt.emptyMap());
                return false;
            }
            throw new Error(e);
        }
    }

    public final void validSystemAnnotation(TimonEntity timonEntity, TimonSystem timonSystem) {
        boolean z = TMEnv.LIZ;
        boolean z2 = TMEnv.LIZ;
    }

    public final void traverseSystem(String str, Function1<? super TimonSystem, Boolean> function1) {
        List<TimonSystem> list;
        Stack stack = new Stack();
        List<TimonSystem> list2 = this.systemTree.get(str);
        if (list2 != null && (!list2.isEmpty())) {
            for (int size = list2.size() - 1; size >= 0; size--) {
                stack.push(list2.get(size));
            }
        }
        while (!stack.isEmpty()) {
            TimonSystem system = (TimonSystem) stack.pop();
            Intrinsics.checkExpressionValueIsNotNull(system, "system");
            if (function1.invoke(system).booleanValue() && (list = this.systemTree.get(system.name())) != null && (!list.isEmpty())) {
                for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                    stack.push(list.get(size2));
                }
            }
        }
    }

    public final void addSystem(List<? extends TimonSystem> list, String str, boolean z, Function0<Boolean> function0) {
        ALambdaS895S0100000_11 aLambdaS895S0100000_11;
        if (function0 != null) {
            aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(function0, 62);
        } else {
            aLambdaS895S0100000_11 = null;
        }
        addSystem(list, str, z, aLambdaS895S0100000_11);
    }

    public final void addSystem(TimonSystem timonSystem, String str, boolean z, Function0<Boolean> function0) {
        ALambdaS895S0100000_11 aLambdaS895S0100000_11;
        if (function0 != null) {
            aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(function0, 61);
        } else {
            aLambdaS895S0100000_11 = null;
        }
        addSystem(CollectionsKt__CollectionsJVMKt.listOf(timonSystem), str, z, aLambdaS895S0100000_11);
    }

    public final void addSystem(List<? extends TimonSystem> list, String str, boolean z, final Function1<? super TimonEntity, Boolean> function1) {
        TimonSystem timonSystem;
        if (function1 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("condition_before_");
            sb.append(((TimonSystem) CollectionsKt___CollectionsKt.first((List) list)).name());
            final String strRelease = StringBuilderCache.release(sb);
            timonSystem = new TimonSystem(strRelease, function1, function1) { // from class: X.0IUG
                public final String LIZ;
                public final Function1<TimonEntity, Boolean> LIZIZ;
                public final Function1<TimonEntity, Boolean> LIZJ;

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return this.LIZ;
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) {
                    return this.LIZJ.invoke(timonEntity).booleanValue();
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean preInvoke(TimonEntity timonEntity) {
                    return this.LIZIZ.invoke(timonEntity).booleanValue();
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.LIZ = strRelease;
                    this.LIZIZ = function1;
                    this.LIZJ = function1;
                }
            };
        } else {
            timonSystem = null;
        }
        addSystem(list, str, z, timonSystem);
    }

    public final void addSystem(List<? extends TimonSystem> list, String str, boolean z, TimonSystem timonSystem) {
        TimonSystem timonSystem2;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (this.systemsWithName.containsKey(((TimonSystem) it.next()).name())) {
                    if (TMEnv.LIZ) {
                        StringBuilder sb = new StringBuilder("duplicate system added, please check ");
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(((TimonSystem) it2.next()).name());
                        }
                        sb.append(arrayList);
                        throw new IllegalArgumentException(sb.toString());
                    }
                    return;
                }
            }
        }
        for (TimonSystem timonSystem3 : list) {
            this.systemsWithName.put(timonSystem3.name(), timonSystem3);
        }
        if (timonSystem != null) {
            String strName = timonSystem.name();
            this.systemsWithName.put(strName, timonSystem);
            this.systemTree.put(strName, CollectionsKt___CollectionsKt.toMutableList((Collection) list));
            list = CollectionsKt__CollectionsJVMKt.listOf(timonSystem);
        }
        if (Intrinsics.areEqual(str, "pipeline_root")) {
            timonSystem2 = this;
        } else {
            timonSystem2 = this.systemsWithName.get(str);
        }
        if (timonSystem2 == null) {
            ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("parent system(");
            sb2.append(str);
            sb2.append(") not exist. please check.");
            iLoggerLIZLLL.e("TimonPipeline", StringBuilderCache.release(sb2), null);
            return;
        }
        List<TimonSystem> list2 = this.systemTree.get(str);
        if (list2 == null) {
            this.systemTree.put(str, CollectionsKt___CollectionsKt.toMutableList((Collection) list));
        } else if (z) {
            list2.addAll(0, list);
        } else {
            list2.addAll(list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addSystem$default(TimonPipeline timonPipeline, TimonSystem timonSystem, String str, boolean z, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                str = "pipeline_root";
            }
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                function0 = null;
            }
            timonPipeline.addSystem(timonSystem, str, z, (Function0<Boolean>) function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSystem");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addSystem$default(TimonPipeline timonPipeline, List list, String str, boolean z, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                str = "pipeline_root";
            }
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                function0 = null;
            }
            timonPipeline.addSystem((List<? extends TimonSystem>) list, str, z, (Function0<Boolean>) function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSystem");
    }
}
