package io.noties.markwon.ext.tasklist;

import X.AbstractC2328581Fyf;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes47.dex */
public class TaskListItem extends AbstractC2328581Fyf {
    public final boolean LIZLLL;

    @Override // org.commonmark.node.Node
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskListItem{isDone=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public TaskListItem(boolean z) {
        this.LIZLLL = z;
    }
}
