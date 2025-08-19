package kotlinx.coroutines.scheduling;

/* loaded from: classes6.dex */
public final class TaskContextImpl implements TaskContext {
    public final int taskMode;

    @Override // kotlinx.coroutines.scheduling.TaskContext
    public void afterTask() {
    }

    @Override // kotlinx.coroutines.scheduling.TaskContext
    public int getTaskMode() {
        return this.taskMode;
    }

    public TaskContextImpl(int i) {
        this.taskMode = i;
    }
}
