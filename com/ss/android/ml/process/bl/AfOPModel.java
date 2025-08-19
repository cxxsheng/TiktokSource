package com.ss.android.ml.process.bl;

import X.InterfaceC20008013Ad;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ml.process.MultiTaskOneTask;
import java.util.List;

/* loaded from: classes36.dex */
public class AfOPModel implements InterfaceC20008013Ad {
    public List<String> args;
    public List<String> labels;
    public String op;
    public List<Float> opts;
    public List<List<String>> targets;
    public List<MultiTaskOneTask> tasks;

    @Override // X.C13B0
    public List<String> getArgs() {
        return this.args;
    }

    @Override // X.InterfaceC20008013Ad
    public List<String> getLabels() {
        return this.labels;
    }

    @Override // X.C13B0
    public List<Float> getOPTs() {
        return this.opts;
    }

    @Override // X.C13B0
    public String getOperator() {
        return this.op;
    }

    @Override // X.C13B0
    public List<List<String>> getTargets() {
        return this.targets;
    }

    @Override // X.InterfaceC20008013Ad
    public List<MultiTaskOneTask> getTasks() {
        return this.tasks;
    }

    public int getSize1D() {
        List<MultiTaskOneTask> list;
        if ("multi_task".equals(this.op) && (list = this.tasks) != null) {
            return list.size();
        }
        return 1;
    }

    public int getSize2D() {
        List<MultiTaskOneTask> list;
        List<String> list2;
        int size;
        if ("predict_multi".equals(this.op)) {
            List<String> list3 = this.labels;
            if (list3 != null) {
                return list3.size();
            }
        } else if ("multi_task".equals(this.op) && (list = this.tasks) != null) {
            int i = 1;
            for (MultiTaskOneTask multiTaskOneTask : list) {
                if ("predict_multi".equals(multiTaskOneTask.op) && (list2 = multiTaskOneTask.labels) != null && (size = list2.size()) > i) {
                    i = size;
                }
            }
            return i;
        }
        return 1;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AfOPModel{labels=");
        sb.append(this.labels);
        sb.append(", op='");
        sb.append(this.op);
        sb.append('\'');
        sb.append(", args=");
        sb.append(this.args);
        sb.append(", opts=");
        sb.append(this.opts);
        sb.append(", tasks=");
        sb.append(this.tasks);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
