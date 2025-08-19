package com.bytedance.ies.bullet.service.page;

import android.app.Activity;
import com.bytedance.ies.bullet.service.base.IPageConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PageConfig implements IPageConfig {
    public final Class<? extends Activity> activityCls;

    public final PageConfig copy(Class<? extends Activity> cls) {
        return new PageConfig(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PageConfig) && Intrinsics.areEqual(this.activityCls, ((PageConfig) obj).activityCls);
    }

    public int hashCode() {
        Class<? extends Activity> cls = this.activityCls;
        if (cls == null) {
            return 0;
        }
        return cls.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageConfig(activityCls=");
        sb.append(this.activityCls);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.bullet.service.base.IPageConfig
    public Class<? extends Activity> getActivityClazz() {
        return this.activityCls;
    }

    public final Class<? extends Activity> getActivityCls() {
        return this.activityCls;
    }

    public PageConfig(Class<? extends Activity> cls) {
        this.activityCls = cls;
    }
}
