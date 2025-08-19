package com.bytedance.ies.bullet.service.sdk;

import com.bytedance.ies.bullet.service.schema.ISchemaMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class GlobalSchemaConfig extends SchemaConfig {
    public ISchemaMonitor monitor;

    public final ISchemaMonitor getMonitor() {
        return this.monitor;
    }

    public final void setMonitor(ISchemaMonitor iSchemaMonitor) {
        Intrinsics.checkNotNullParameter(iSchemaMonitor, "<set-?>");
        this.monitor = iSchemaMonitor;
    }

    public GlobalSchemaConfig(ISchemaMonitor monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.monitor = monitor;
    }
}
