package com.bytedance.android.shopping.model;

import android.os.Bundle;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductDetailGoodShareParams {
    public final Bundle LIZ;
    public final Map<String, String> LIZIZ;

    public ProductDetailGoodShareParams(Bundle bundle, Map<String, String> eventParams) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        this.LIZ = bundle;
        this.LIZIZ = eventParams;
    }
}
