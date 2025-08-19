package kotlin.jvm.internal;

import cn.ever.cloud.android.services.task.TaskService;
import cn.ever.cloud.android.services.task.entity.PauseReason;
import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.android.services.task.entity.TaskItemProcessListener;
import cn.ever.cloud.android.services.task.entity.TaskState;
import cn.ever.cloud.android.services.upload.UploadEventBag;
import cn.ever.cloud.android.services.upload.UploadService;
import cn.ever.cloud.utils.LogHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS11S0300100_13 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S0300100_13 aLambdaS11S0300100_13, Object obj) {
        PauseReason reason;
        TaskItem taskItem = (TaskItem) obj;
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        int i = TaskService.WhenMappings.$EnumSwitchMapping$3[taskItem.getState().ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3 || (reason = taskItem.getReason()) == null || !reason.isAbleToResumeBy((PauseReason) aLambdaS11S0300100_13.l1)) {
                return null;
            }
            return taskItem.copy(taskItem.id, taskItem.kind, taskItem.itemKey, taskItem.providerKey, taskItem.groupId, taskItem.groupKey, taskItem.params, taskItem.cost, taskItem.state, (PauseReason) aLambdaS11S0300100_13.l1, taskItem.error, taskItem.dependencies);
        }
        return taskItem.copy(taskItem.id, taskItem.kind, taskItem.itemKey, taskItem.providerKey, taskItem.groupId, taskItem.groupKey, taskItem.params, taskItem.cost, TaskState.Pause, (PauseReason) aLambdaS11S0300100_13.l1, null, taskItem.dependencies);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S0300100_13 aLambdaS11S0300100_13, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof CancellationException) {
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("item has been cancelled, item=");
            sb.append((TaskItem) aLambdaS11S0300100_13.l1);
            logHelper.d("UploadService", StringBuilderCache.release(sb));
            ((TaskItemProcessListener) aLambdaS11S0300100_13.l0).onCancelled(UploadEventBag.Companion.cancel((TaskItem) aLambdaS11S0300100_13.l1));
        } else if (th != null) {
            ((UploadService) aLambdaS11S0300100_13.l2).onError((TaskItemProcessListener) aLambdaS11S0300100_13.l0, th, (TaskItem) aLambdaS11S0300100_13.l1);
        }
        ((UploadService) aLambdaS11S0300100_13.l2).uploadingItems.remove(Long.valueOf(aLambdaS11S0300100_13.j3));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0300100_13(TaskService taskService, long j, PauseReason pauseReason, Pair pair, int i) {
        super(1);
        this.$t = i;
        this.l2 = taskService;
        this.j3 = j;
        this.l1 = pauseReason;
        this.l0 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0300100_13(UploadService uploadService, TaskItem taskItem, TaskItemProcessListener taskItemProcessListener, long j, int i) {
        super(1);
        this.$t = i;
        this.l2 = uploadService;
        this.l1 = taskItem;
        this.l0 = taskItemProcessListener;
        this.j3 = j;
    }
}
