package com.bytedance.ies.ugc.aweme.cube.api.config;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LynxLoadConfig {
    public Map<String, Object> customGlobalProps;
    public boolean enableAsyncRequestImage;
    public boolean enablePreFetchImage;
    public Map<String, Object> initData;
    public Map<String, String> monitorContext;
    public boolean readResOnMainThread;
    public boolean renderTemplateOnMainThread;

    public final LynxLoadConfig copy(boolean z, boolean z2, Map<String, Object> map, Map<String, Object> map2, Map<String, String> map3, boolean z3, boolean z4) {
        return new LynxLoadConfig(z, z2, map, map2, map3, z3, z4);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxLoadConfig(readResOnMainThread=");
        sb.append(this.readResOnMainThread);
        sb.append(", renderTemplateOnMainThread=");
        sb.append(this.renderTemplateOnMainThread);
        sb.append(", initData=");
        sb.append(this.initData);
        sb.append(", customGlobalProps=");
        sb.append(this.customGlobalProps);
        sb.append(", monitorContext=");
        sb.append(this.monitorContext);
        sb.append(", enablePreFetchImage=");
        sb.append(this.enablePreFetchImage);
        sb.append(", enableAsyncRequestImage=");
        sb.append(this.enableAsyncRequestImage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getCustomGlobalProps() {
        return this.customGlobalProps;
    }

    public final boolean getEnableAsyncRequestImage() {
        return this.enableAsyncRequestImage;
    }

    public final boolean getEnablePreFetchImage() {
        return this.enablePreFetchImage;
    }

    public final Map<String, Object> getInitData() {
        return this.initData;
    }

    public final Map<String, String> getMonitorContext() {
        return this.monitorContext;
    }

    public final boolean getReadResOnMainThread() {
        return this.readResOnMainThread;
    }

    public final boolean getRenderTemplateOnMainThread() {
        return this.renderTemplateOnMainThread;
    }

    public LynxLoadConfig() {
        this(false, false, null, null, null, false, false);
    }

    public int hashCode() {
        int i;
        int iHashCode;
        int i2 = 1231;
        if (this.readResOnMainThread) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i3 = i * 31;
        if (!this.renderTemplateOnMainThread) {
            i2 = 1237;
        }
        int i4 = (i3 + i2) * 31;
        Map<String, Object> map = this.initData;
        int iHashCode2 = 0;
        if (map != null) {
            iHashCode = map.hashCode();
        } else {
            iHashCode = 0;
        }
        int i5 = (i4 + iHashCode) * 31;
        Map<String, Object> map2 = this.customGlobalProps;
        if (map2 != null) {
            iHashCode2 = map2.hashCode();
        }
        return i5 + iHashCode2;
    }

    public final void setCustomGlobalProps(Map<String, Object> map) {
        this.customGlobalProps = map;
    }

    public final void setEnableAsyncRequestImage(boolean z) {
        this.enableAsyncRequestImage = z;
    }

    public final void setEnablePreFetchImage(boolean z) {
        this.enablePreFetchImage = z;
    }

    public final void setInitData(Map<String, Object> map) {
        this.initData = map;
    }

    public final void setMonitorContext(Map<String, String> map) {
        this.monitorContext = map;
    }

    public final void setReadResOnMainThread(boolean z) {
        this.readResOnMainThread = z;
    }

    public final void setRenderTemplateOnMainThread(boolean z) {
        this.renderTemplateOnMainThread = z;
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
        if (!Intrinsics.areEqual(LynxLoadConfig.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig");
        LynxLoadConfig lynxLoadConfig = (LynxLoadConfig) obj;
        if (this.readResOnMainThread == lynxLoadConfig.readResOnMainThread && this.renderTemplateOnMainThread == lynxLoadConfig.renderTemplateOnMainThread && Intrinsics.areEqual(this.initData, lynxLoadConfig.initData) && Intrinsics.areEqual(this.customGlobalProps, lynxLoadConfig.customGlobalProps)) {
            return true;
        }
        return false;
    }

    public LynxLoadConfig(boolean z, boolean z2, Map<String, Object> map, Map<String, Object> map2, Map<String, String> map3, boolean z3, boolean z4) {
        this.readResOnMainThread = z;
        this.renderTemplateOnMainThread = z2;
        this.initData = map;
        this.customGlobalProps = map2;
        this.monitorContext = map3;
        this.enablePreFetchImage = z3;
        this.enableAsyncRequestImage = z4;
    }
}
