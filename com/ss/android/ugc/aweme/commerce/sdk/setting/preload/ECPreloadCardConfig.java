package com.ss.android.ugc.aweme.commerce.sdk.setting.preload;

import com.bytedance.android.ec.hybrid.data.entity.ECPreloadConfigItemV3;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECPreloadCardConfig implements Serializable {

    @SerializedName("preload_cards")
    public List<ECPreloadConfigItemV3> preloadTemplateConfig;

    public final ECPreloadCardConfig copy(List<ECPreloadConfigItemV3> list) {
        return new ECPreloadCardConfig(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ECPreloadCardConfig) && Intrinsics.areEqual(this.preloadTemplateConfig, ((ECPreloadCardConfig) obj).preloadTemplateConfig);
    }

    public int hashCode() {
        List<ECPreloadConfigItemV3> list = this.preloadTemplateConfig;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECPreloadCardConfig(preloadTemplateConfig=");
        sb.append(this.preloadTemplateConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ECPreloadConfigItemV3> getPreloadTemplateConfig() {
        return this.preloadTemplateConfig;
    }

    public ECPreloadCardConfig() {
        this(null);
    }

    public final void setPreloadTemplateConfig(List<ECPreloadConfigItemV3> list) {
        this.preloadTemplateConfig = list;
    }

    public ECPreloadCardConfig(List<ECPreloadConfigItemV3> list) {
        this.preloadTemplateConfig = list;
    }
}
