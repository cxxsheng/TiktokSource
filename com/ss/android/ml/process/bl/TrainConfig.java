package com.ss.android.ml.process.bl;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes13.dex */
public class TrainConfig {
    public List<String> input_names;
    public float learning_rate;
    public List<String> output_names;
    public List<String> train_layers;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrainInfo{input_names='");
        sb.append(this.input_names);
        sb.append('\'');
        sb.append(", output_names='");
        sb.append(this.output_names);
        sb.append('\'');
        sb.append(", train_layers=");
        sb.append(this.train_layers);
        sb.append(", learning_rate=");
        sb.append(this.learning_rate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
