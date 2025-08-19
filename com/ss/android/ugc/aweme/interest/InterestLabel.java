package com.ss.android.ugc.aweme.interest;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class InterestLabel implements Serializable {
    public final List<String> initItems;
    public final String tabType;
    public final String text;

    public final List<String> getInitItems() {
        return this.initItems;
    }

    public final String getTabType() {
        return this.tabType;
    }

    public final String getText() {
        return this.text;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("text:");
        sb.append(this.text);
        sb.append(", tabType:");
        sb.append(this.tabType);
        sb.append(", initItems:");
        sb.append(this.initItems);
        sb.append(", ");
        return StringBuilderCache.release(sb);
    }

    public InterestLabel(String text, String tabType, List<String> initItems) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(initItems, "initItems");
        this.text = text;
        this.tabType = tabType;
        this.initItems = initItems;
    }
}
