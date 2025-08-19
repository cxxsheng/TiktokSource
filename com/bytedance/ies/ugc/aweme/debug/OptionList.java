package com.bytedance.ies.ugc.aweme.debug;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OptionList {

    @SerializedName("options_list")
    public final List<FeedbackOption> optionList;

    public final OptionList copy(List<FeedbackOption> list) {
        return new OptionList(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OptionList) && Intrinsics.areEqual(this.optionList, ((OptionList) obj).optionList);
    }

    public int hashCode() {
        List<FeedbackOption> list = this.optionList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OptionList(optionList=");
        sb.append(this.optionList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<FeedbackOption> getOptionList() {
        return this.optionList;
    }

    public OptionList() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public OptionList(List<FeedbackOption> list) {
        this.optionList = list;
    }
}
