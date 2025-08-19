package com.bytedance.android.shopping.mall.homepage.card.headercard.channel.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ImpressionRequestBody {

    @SerializedName("components_impression")
    public final List<Impression> componentsImpression;

    public final ImpressionRequestBody copy(List<Impression> list) {
        return new ImpressionRequestBody(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ImpressionRequestBody) && Intrinsics.areEqual(this.componentsImpression, ((ImpressionRequestBody) obj).componentsImpression);
    }

    public int hashCode() {
        List<Impression> list = this.componentsImpression;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImpressionRequestBody(componentsImpression=");
        sb.append(this.componentsImpression);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Impression> getComponentsImpression() {
        return this.componentsImpression;
    }

    public ImpressionRequestBody() {
        this(null);
    }

    public ImpressionRequestBody(List<Impression> list) {
        this.componentsImpression = list;
    }
}
