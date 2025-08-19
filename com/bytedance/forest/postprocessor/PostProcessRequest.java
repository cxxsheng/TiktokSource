package com.bytedance.forest.postprocessor;

import com.bytedance.forest.Forest;
import com.bytedance.forest.model.Request;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* loaded from: classes26.dex */
public final class PostProcessRequest<T> extends Request {
    public final ForestPostProcessor<T> postProcessor;

    public final ForestPostProcessor<T> getPostProcessor$forest_release() {
        return this.postProcessor;
    }

    @Override // com.bytedance.forest.model.Request
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{request: ");
        sb.append(super.toString());
        sb.append(", processor: ");
        sb.append(this.postProcessor);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public PostProcessRequest(PostProcessRequest<T> postProcessRequest) {
        super(postProcessRequest);
        this.postProcessor = postProcessRequest.postProcessor;
    }

    public PostProcessRequest(Request request, ForestPostProcessor<T> forestPostProcessor) {
        super(request);
        this.postProcessor = forestPostProcessor;
    }

    public PostProcessRequest(String str, Forest forest, Map<String, Object> map, ForestPostProcessor<T> forestPostProcessor) {
        super(str, forest, map, null, false, false, false, false, false, false, false, false, false, false, 0, null, false, null, false, false, false, null, false, false, false, null, null, false, false, 0, false, null, null, false, false, null, -8, 15, null);
        this.postProcessor = forestPostProcessor;
    }
}
