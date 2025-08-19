package com.ss.android.ml.process.bl;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes36.dex */
public class MLConfigModel {
    public String bytenn_forward_type;
    public boolean enable_gpu;
    public boolean enable_nn_api;
    public List<String> feature_list;
    public List<PreOPModel> input;
    public List<String> input_names;
    public String input_type;
    public List<PreOPModel> intput;
    public String model_type;
    public int num_threads;
    public AfOPModel output;
    public List<String> output_names;
    public TrainConfig train;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MLConfigModel{model_type=");
        sb.append(this.model_type);
        sb.append(", input_type=");
        sb.append(this.input_type);
        sb.append(", input_names=");
        sb.append(this.input_names);
        sb.append(", output_names=");
        sb.append(this.output_names);
        sb.append(", intput=");
        sb.append(this.intput);
        sb.append(", input=");
        sb.append(this.input);
        sb.append(", output=");
        sb.append(this.output);
        sb.append(", feature_list=");
        sb.append(this.feature_list);
        sb.append(", enable_nn_api=");
        sb.append(this.enable_nn_api);
        sb.append(", enable_gpu=");
        sb.append(this.enable_gpu);
        sb.append(", bytenn_forward_type=");
        sb.append(this.bytenn_forward_type);
        sb.append(", num_threads=");
        sb.append(this.num_threads);
        sb.append(", train=");
        sb.append(this.train);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
