package com.facebook.imagepipeline.producers;

import X.InterfaceC1885640z3n;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.request.ImageRequest;

/* loaded from: classes32.dex */
public interface ProducerContext {
    void addCallbacks(InterfaceC1885640z3n interfaceC1885640z3n);

    Object getCallerContext();

    String getId();

    ImageRequest getImageRequest();

    ProducerListener getListener();

    ImageRequest.RequestLevel getLowestPermittedRequestLevel();

    Priority getPriority();

    boolean isIntermediateResultExpected();

    boolean isPrefetch();
}
