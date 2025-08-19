package com.bytedance.ies.bullet.service.sdk;

import com.bytedance.ies.bullet.service.schema.ISchemaInterceptor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class SchemaConfig {
    public List<ISchemaInterceptor> _interceptors = new ArrayList();

    public final List<ISchemaInterceptor> getInterceptors() {
        return this._interceptors;
    }

    public final void addInterceptor(ISchemaInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this._interceptors.add(interceptor);
    }

    public final void addInterceptorAtFront(ISchemaInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this._interceptors.add(0, interceptor);
    }

    public final void addInterceptors(List<? extends ISchemaInterceptor> interceptors) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this._interceptors.addAll(interceptors);
    }
}
