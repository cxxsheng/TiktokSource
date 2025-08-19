package com.ss.android.ugc.aweme.net.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class UnexpectedNetworkMonitorConfig {
    public final UnexpectedConfig[] responses;
    public final UnexpectedConfig[] urls;

    public final UnexpectedNetworkMonitorConfig copy(UnexpectedConfig[] urls, UnexpectedConfig[] responses) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(responses, "responses");
        return new UnexpectedNetworkMonitorConfig(urls, responses);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnexpectedNetworkMonitorConfig(urls=");
        sb.append(Arrays.toString(this.urls));
        sb.append(", responses=");
        sb.append(Arrays.toString(this.responses));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UnexpectedConfig[] getResponses() {
        return this.responses;
    }

    public final UnexpectedConfig[] getUrls() {
        return this.urls;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.responses) * 31) + Arrays.hashCode(this.urls);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(UnexpectedNetworkMonitorConfig.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.net.model.UnexpectedNetworkMonitorConfig");
        UnexpectedNetworkMonitorConfig unexpectedNetworkMonitorConfig = (UnexpectedNetworkMonitorConfig) obj;
        if (Arrays.equals(this.responses, unexpectedNetworkMonitorConfig.responses) && Arrays.equals(this.urls, unexpectedNetworkMonitorConfig.urls)) {
            return true;
        }
        return false;
    }

    public UnexpectedNetworkMonitorConfig(UnexpectedConfig[] urls, UnexpectedConfig[] responses) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(responses, "responses");
        this.urls = urls;
        this.responses = responses;
    }
}
