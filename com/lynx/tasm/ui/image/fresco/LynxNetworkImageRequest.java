package com.lynx.tasm.ui.image.fresco;

import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.lynx.react.bridge.ReadableMap;

/* loaded from: classes32.dex */
public class LynxNetworkImageRequest extends ImageRequest {
    public final ReadableMap mHeaders;

    public ReadableMap getHeaders() {
        return this.mHeaders;
    }

    public LynxNetworkImageRequest(ImageRequestBuilder imageRequestBuilder, ReadableMap readableMap) {
        super(imageRequestBuilder);
        this.mHeaders = readableMap;
    }

    public static LynxNetworkImageRequest fromBuilderWithHeaders(ImageRequestBuilder imageRequestBuilder, ReadableMap readableMap) {
        return new LynxNetworkImageRequest(imageRequestBuilder, readableMap);
    }
}
