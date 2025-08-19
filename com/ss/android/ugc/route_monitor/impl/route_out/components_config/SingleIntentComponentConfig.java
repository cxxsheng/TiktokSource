package com.ss.android.ugc.route_monitor.impl.route_out.components_config;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public final class SingleIntentComponentConfig {
    public final String componentName;
    public final String packageName;

    public final String getComponentName() {
        return this.componentName;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{packageName=");
        sb.append(this.packageName);
        sb.append(", componentName=");
        sb.append(this.componentName);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public SingleIntentComponentConfig(String str, String str2) {
        this.packageName = str;
        this.componentName = str2;
    }
}
