package com.bytedance.ies.bullet.service.base;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PreloadStrategy {
    public int priority = 1;
    public String session = "";
    public int templateStrategy;

    public static /* synthetic */ void getPriority$annotations() {
    }

    public static /* synthetic */ void getTemplateStrategy$annotations() {
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getSession() {
        return this.session;
    }

    public final int getTemplateStrategy() {
        return this.templateStrategy;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[priority:");
        sb.append(this.priority);
        sb.append(",session:");
        sb.append(this.session);
        sb.append(",templateStrategy:");
        sb.append(this.templateStrategy);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setTemplateStrategy(int i) {
        this.templateStrategy = i;
    }

    public final void setSession(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.session = str;
    }
}
