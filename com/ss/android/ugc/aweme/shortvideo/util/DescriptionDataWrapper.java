package com.ss.android.ugc.aweme.shortvideo.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class DescriptionDataWrapper implements Serializable {

    @SerializedName("data")
    public DescriptionData data;

    public final DescriptionDataWrapper copy(DescriptionData descriptionData) {
        return new DescriptionDataWrapper(descriptionData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DescriptionDataWrapper) && Intrinsics.areEqual(this.data, ((DescriptionDataWrapper) obj).data);
    }

    public int hashCode() {
        DescriptionData descriptionData = this.data;
        if (descriptionData == null) {
            return 0;
        }
        return descriptionData.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DescriptionDataWrapper(data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DescriptionData getData() {
        return this.data;
    }

    public DescriptionDataWrapper() {
        this(null);
    }

    public final void setData(DescriptionData descriptionData) {
        this.data = descriptionData;
    }

    public DescriptionDataWrapper(DescriptionData descriptionData) {
        this.data = descriptionData;
    }
}
