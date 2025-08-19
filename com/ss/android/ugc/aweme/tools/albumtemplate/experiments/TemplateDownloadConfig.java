package com.ss.android.ugc.aweme.tools.albumtemplate.experiments;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class TemplateDownloadConfig implements Serializable {

    @SerializedName("zlink")
    public final String templateDownloadUrl;

    public final TemplateDownloadConfig copy(String str) {
        return new TemplateDownloadConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TemplateDownloadConfig) && Intrinsics.areEqual(this.templateDownloadUrl, ((TemplateDownloadConfig) obj).templateDownloadUrl);
    }

    public int hashCode() {
        String str = this.templateDownloadUrl;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateDownloadConfig(templateDownloadUrl=");
        sb.append(this.templateDownloadUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTemplateDownloadUrl() {
        return this.templateDownloadUrl;
    }

    public TemplateDownloadConfig() {
        this(null);
    }

    public TemplateDownloadConfig(String str) {
        this.templateDownloadUrl = str;
    }
}
