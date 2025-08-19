package com.bytedance.android.ug.expore.lowmau.ab;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LowActiveWidgetAutoInstallConfig {
    public final boolean enable;
    public final int maxIdleExistsDays;
    public final int minExistsClickCount;
    public final String widgetName;

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getMaxIdleExistsDays() {
        return this.maxIdleExistsDays;
    }

    public final int getMinExistsClickCount() {
        return this.minExistsClickCount;
    }

    public final String getWidgetName() {
        return this.widgetName;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{enable = ");
        sb.append(this.enable);
        sb.append(", widgetName = ");
        sb.append(this.widgetName);
        sb.append(", maxIdleExistsDays = ");
        sb.append(this.maxIdleExistsDays);
        sb.append(", minExistsClickCount = ");
        sb.append(this.minExistsClickCount);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public LowActiveWidgetAutoInstallConfig(boolean z, String widgetName, int i, int i2) {
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        this.enable = z;
        this.widgetName = widgetName;
        this.maxIdleExistsDays = i;
        this.minExistsClickCount = i2;
    }
}
