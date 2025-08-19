package com.facebook.imagepipeline.backends.okhttp3;

import android.content.Context;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import okhttp3.OkHttpClient;

/* loaded from: classes32.dex */
public class OkHttpImagePipelineConfigFactory {
    public static ImagePipelineConfig.Builder newBuilder(Context context, OkHttpClient okHttpClient) {
        ImagePipelineConfig.Builder builderNewBuilder = ImagePipelineConfig.newBuilder(context);
        builderNewBuilder.setNetworkFetcher(new OkHttpNetworkFetcher(okHttpClient));
        return builderNewBuilder;
    }
}
