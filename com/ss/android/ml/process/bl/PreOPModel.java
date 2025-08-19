package com.ss.android.ml.process.bl;

import X.InterfaceC20010213Az;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes35.dex */
public class PreOPModel implements InterfaceC20010213Az {
    public List<String> args;
    public String feature;
    public List<String> labels;
    public List<String> lables;
    public int length;
    public String op;
    public List<Float> opts;
    public List<List<String>> targets;
    public String type;
    public int vector_length;
    public int vector_num;

    @Override // X.C13B0
    public List<String> getArgs() {
        return this.args;
    }

    @Override // X.InterfaceC20010213Az
    public String getFeature() {
        return this.feature;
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

    @Override // X.InterfaceC20010213Az
    public String getType() {
        return this.type;
    }

    @Override // X.InterfaceC20010213Az
    public int getVectorLength() {
        return this.vector_length;
    }

    @Override // X.InterfaceC20010213Az
    public int getVectorNum() {
        return this.vector_num;
    }

    @Override // X.InterfaceC20010213Az
    public List<String> getLabels() {
        List<String> list = this.labels;
        if (list != null) {
            return list;
        }
        return this.lables;
    }

    @Override // X.InterfaceC20010213Az
    public int getLength() {
        if (getVectorLength() > 0 && getVectorNum() > 0) {
            return getVectorLength() * getVectorNum();
        }
        return this.length;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreOPModel{feature='");
        sb.append(this.feature);
        sb.append('\'');
        sb.append(", op='");
        sb.append(this.op);
        sb.append('\'');
        sb.append(", args=");
        sb.append(this.args);
        sb.append(", opts=");
        sb.append(this.opts);
        sb.append(", labels=");
        sb.append(getLabels());
        sb.append(", length=");
        sb.append(this.length);
        sb.append(", type='");
        sb.append(this.type);
        sb.append('\'');
        sb.append(", vector_length=");
        sb.append(this.vector_length);
        sb.append(", vector_num=");
        sb.append(this.vector_num);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
