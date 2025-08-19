package com.bytedance.ies.bullet.service.schema.interceptor;

import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.param.DoubleParam;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletPadAdapterInterceptor extends SchemaInterceptor {
    public final Double LIZ;

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public final String getName() {
        return "padAdapter";
    }

    public BulletPadAdapterInterceptor(Double d) {
        this.LIZ = d;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public final boolean convert(ISchemaMutableData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        Double d = this.LIZ;
        if (d != null) {
            schemaData.addParam("pad_ratio", new DoubleParam(Double.valueOf(d.doubleValue())), false);
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadAdapterInterceptor convert scheme.add param padRatio:");
        sb.append(this.LIZ);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
        return true;
    }
}
