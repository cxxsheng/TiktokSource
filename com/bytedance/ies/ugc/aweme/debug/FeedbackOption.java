package com.bytedance.ies.ugc.aweme.debug;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FeedbackOption {

    @SerializedName("must_select")
    public final boolean mustSelect;

    @SerializedName("options")
    public final List<SubOption> optionList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final FeedbackOption copy(String str, List<SubOption> list, boolean z) {
        return new FeedbackOption(str, list, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedbackOption)) {
            return false;
        }
        FeedbackOption feedbackOption = (FeedbackOption) obj;
        return Intrinsics.areEqual(this.title, feedbackOption.title) && Intrinsics.areEqual(this.optionList, feedbackOption.optionList) && this.mustSelect == feedbackOption.mustSelect;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<SubOption> list = this.optionList;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + (this.mustSelect ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackOption(title=");
        sb.append(this.title);
        sb.append(", optionList=");
        sb.append(this.optionList);
        sb.append(", mustSelect=");
        sb.append(this.mustSelect);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getMustSelect() {
        return this.mustSelect;
    }

    public final List<SubOption> getOptionList() {
        return this.optionList;
    }

    public final String getTitle() {
        return this.title;
    }

    public FeedbackOption() {
        this("", CollectionsKt__CollectionsKt.emptyList(), false);
    }

    public FeedbackOption(String str, List<SubOption> list, boolean z) {
        this.title = str;
        this.optionList = list;
        this.mustSelect = z;
    }
}
