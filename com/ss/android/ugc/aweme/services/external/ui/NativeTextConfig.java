package com.ss.android.ugc.aweme.services.external.ui;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NativeTextConfig implements Serializable {
    public final String templateId;

    public final NativeTextConfig copy(String str) {
        return new NativeTextConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NativeTextConfig) && Intrinsics.areEqual(this.templateId, ((NativeTextConfig) obj).templateId);
    }

    public int hashCode() {
        String str = this.templateId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeTextConfig(templateId=");
        sb.append(this.templateId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public NativeTextConfig() {
        this(null);
    }

    public NativeTextConfig(String str) {
        this.templateId = str;
    }
}
