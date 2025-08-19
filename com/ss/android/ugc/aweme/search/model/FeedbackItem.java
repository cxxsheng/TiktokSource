package com.ss.android.ugc.aweme.search.model;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FeedbackItem implements Serializable {

    @SerializedName("id")
    public final int id;

    @SerializedName("text")
    public final String text;

    public final FeedbackItem copy(int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new FeedbackItem(i, text);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedbackItem)) {
            return false;
        }
        FeedbackItem feedbackItem = (FeedbackItem) obj;
        return this.id == feedbackItem.id && Intrinsics.areEqual(this.text, feedbackItem.text);
    }

    public int hashCode() {
        return (this.id * 31) + this.text.hashCode();
    }

    public final int getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public FeedbackItem(int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.id = i;
        this.text = text;
    }
}
