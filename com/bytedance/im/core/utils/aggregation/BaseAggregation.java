package com.bytedance.im.core.utils.aggregation;

import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BaseAggregation extends MultiInstanceBaseObject {
    public final HashMap<AggregationTrigger, List<BaseAggregationTask>> a;
    public final Lazy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAggregation(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = new HashMap<>();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 104));
    }

    public final synchronized void h3(BaseAggregationTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        List<BaseAggregationTask> arrayList = this.a.get(task.LIZ());
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.a.put(task.LIZ(), arrayList);
        }
        arrayList.add(task);
    }

    public final synchronized List<?> i3(AggregationTrigger trigger) {
        boolean z;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        List<BaseAggregationTask> list = this.a.get(trigger);
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<BaseAggregationTask> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public final synchronized void g3(AggregationTrigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        AggregationManager aggregationManager = getAggregationManager();
        aggregationManager.getClass();
        final AggregationTaskProcessor aggregationTaskProcessor = (AggregationTaskProcessor) ((Map) aggregationManager.c.getValue()).get(trigger);
        if (aggregationTaskProcessor == null) {
            return;
        }
        final List<?> listI3 = i3(trigger);
        if (((ArrayList) listI3).isEmpty()) {
            return;
        }
        execute("BaseAggregation_emitByTrigger", new ITaskRunnable() { // from class: com.bytedance.im.core.utils.aggregation.BaseAggregation$emitByTrigger$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                List<?> list = listI3;
                if ((list instanceof List) && list != null) {
                    aggregationTaskProcessor.L0(list);
                }
                return Unit.INSTANCE;
            }
        });
        List<BaseAggregationTask> list = this.a.get(trigger);
        if (list != null) {
            list.clear();
        }
    }
}
