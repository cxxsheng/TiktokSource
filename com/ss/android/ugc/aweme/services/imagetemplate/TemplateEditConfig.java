package com.ss.android.ugc.aweme.services.imagetemplate;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TemplateEditConfig {
    public final String originImagePath;
    public final String templateId;
    public final Map<String, String> textReplaceMap;
    public final long timeout;

    public final TemplateEditConfig copy(String templateId, String originImagePath, long j, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(originImagePath, "originImagePath");
        return new TemplateEditConfig(templateId, originImagePath, j, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemplateEditConfig)) {
            return false;
        }
        TemplateEditConfig templateEditConfig = (TemplateEditConfig) obj;
        return Intrinsics.areEqual(this.templateId, templateEditConfig.templateId) && Intrinsics.areEqual(this.originImagePath, templateEditConfig.originImagePath) && this.timeout == templateEditConfig.timeout && Intrinsics.areEqual(this.textReplaceMap, templateEditConfig.textReplaceMap);
    }

    public int hashCode() {
        int iHashCode = ((this.templateId.hashCode() * 31) + this.originImagePath.hashCode()) * 31;
        long j = this.timeout;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, String> map = this.textReplaceMap;
        return i + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateEditConfig(templateId=");
        sb.append(this.templateId);
        sb.append(", originImagePath=");
        sb.append(this.originImagePath);
        sb.append(", timeout=");
        sb.append(this.timeout);
        sb.append(", textReplaceMap=");
        sb.append(this.textReplaceMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getOriginImagePath() {
        return this.originImagePath;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final Map<String, String> getTextReplaceMap() {
        return this.textReplaceMap;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public TemplateEditConfig(String templateId, String originImagePath, long j, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(originImagePath, "originImagePath");
        this.templateId = templateId;
        this.originImagePath = originImagePath;
        this.timeout = j;
        this.textReplaceMap = map;
    }
}
