package com.bytedance.im.core.utils.aggregation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS315S0300000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConvKvWriteAggregationTaskProcessor extends MultiInstanceBaseObject implements AggregationTaskProcessor<ConvKvWriteTask> {
    @Override // com.bytedance.im.core.utils.aggregation.AggregationTaskProcessor
    public final long LLLLLLIL(BaseAggregationTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return 1000L;
    }

    @Override // com.bytedance.im.core.utils.aggregation.AggregationTaskProcessor
    public final AggregationType k0() {
        return AggregationType.CUSTOMIZE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConvKvWriteAggregationTaskProcessor(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.utils.aggregation.AggregationTaskProcessor
    public final void L0(List taskList) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        final ALambdaS315S0300000_41 aLambdaS315S0300000_41 = new ALambdaS315S0300000_41(this, (ConvKvWriteAggregationTaskProcessor) taskList, (List<ConvKvWriteTask>) null, (IRequestListener<Boolean>) 9);
        if (enableKVSplit()) {
            writeKvDB("ConvKvWriteAggregationTaskProcessor.processTasks", DbExePriority.NORMAL, new ITaskRunnable(aLambdaS315S0300000_41) { // from class: com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS315S0300000_41, "function");
                    this.a = aLambdaS315S0300000_41;
                }

                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final /* synthetic */ Object LJLJLLL() {
                    return this.a.invoke();
                }
            });
        } else {
            executeWrite("ConvKvWriteAggregationTaskProcessor.processTasks", DbType.CONV, DbExePriority.NORMAL, new ITaskRunnable(aLambdaS315S0300000_41) { // from class: com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS315S0300000_41, "function");
                    this.a = aLambdaS315S0300000_41;
                }

                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final /* synthetic */ Object LJLJLLL() {
                    return this.a.invoke();
                }
            });
        }
    }

    @Override // com.bytedance.im.core.utils.aggregation.AggregationTaskProcessor
    public final boolean y(List<? extends ConvKvWriteTask> taskList) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        if (((ArrayList) taskList).size() < 50) {
            if (!taskList.isEmpty()) {
                Iterator<? extends ConvKvWriteTask> it = taskList.iterator();
                while (it.hasNext()) {
                    if (it.next().LJFF != null) {
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void g3(List<ConvKvWriteTask> list, Map<String, List<ConvKvWriteTask>> map) {
        String str;
        for (ConvKvWriteTask convKvWriteTask : list) {
            String str2 = convKvWriteTask.LIZ;
            if (str2 != null && (str = convKvWriteTask.LIZIZ) != null) {
                String str3 = convKvWriteTask.LIZJ;
                if (str3 == null) {
                    str3 = "";
                }
                if (convKvWriteTask.LJI) {
                    getIMConversationKvDaoDelegate().delete(str2, str);
                } else {
                    getIMConversationKvDaoDelegate().insertOrUpdateKV(str2, str, str3);
                }
                List<ConvKvWriteTask> arrayList = (List) ((LinkedHashMap) map).get(str2);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(str2, arrayList);
                }
                arrayList.add(convKvWriteTask);
            }
        }
    }
}
