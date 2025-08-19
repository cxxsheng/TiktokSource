package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class NewTopBarData implements Serializable {

    @SerializedName("classify_tabs")
    public final ClassifyTabData classifyTabs;

    public final NewTopBarData copy(ClassifyTabData classifyTabData) {
        return new NewTopBarData(classifyTabData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NewTopBarData) && Intrinsics.areEqual(this.classifyTabs, ((NewTopBarData) obj).classifyTabs);
    }

    public int hashCode() {
        ClassifyTabData classifyTabData = this.classifyTabs;
        if (classifyTabData == null) {
            return 0;
        }
        return classifyTabData.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewTopBarData(classifyTabs=");
        sb.append(this.classifyTabs);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ClassifyTabData getClassifyTabs() {
        return this.classifyTabs;
    }

    public NewTopBarData() {
        this(null);
    }

    public NewTopBarData(ClassifyTabData classifyTabData) {
        this.classifyTabs = classifyTabData;
    }
}
