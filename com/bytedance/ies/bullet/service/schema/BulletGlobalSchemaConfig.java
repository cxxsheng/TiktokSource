package com.bytedance.ies.bullet.service.schema;

import X.C1512070pLG;
import com.bytedance.ies.bullet.service.schema.interceptor.BulletInterceptor;
import com.bytedance.ies.bullet.service.schema.interceptor.BulletPadAdapterInterceptor;
import com.bytedance.ies.bullet.service.schema.interceptor.FallbackUrlInterceptor;
import com.bytedance.ies.bullet.service.sdk.GlobalSchemaConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletGlobalSchemaConfig extends GlobalSchemaConfig {
    public BulletGlobalSchemaConfig() {
        this("default_bid");
    }

    public final void setPadConfig(double d) {
        addInterceptorAtFront(new BulletPadAdapterInterceptor(Double.valueOf(d)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletGlobalSchemaConfig(String bid) {
        super(new BulletSchemaMonitor(bid));
        Intrinsics.checkNotNullParameter(bid, "bid");
        addInterceptor(new C1512070pLG());
        addInterceptor(new BulletInterceptor(bid));
        addInterceptor(new FallbackUrlInterceptor());
    }
}
