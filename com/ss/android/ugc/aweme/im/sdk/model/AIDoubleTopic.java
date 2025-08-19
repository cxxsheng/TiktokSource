package com.ss.android.ugc.aweme.im.sdk.model;

import X.C20853116cA;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class AIDoubleTopic extends C20853116cA implements Serializable {

    @SerializedName("is_selected")
    public boolean isSelected;

    @SerializedName("text")
    public String text;

    public final String getText() {
        return this.text;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public int hashCode() {
        int i;
        if (this.isSelected) {
            i = 1231;
        } else {
            i = 1237;
        }
        long topicId = getTopicId();
        return (i * 31) + ((int) (topicId ^ (topicId >>> 32)));
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIDoubleTopic)) {
            return false;
        }
        AIDoubleTopic aIDoubleTopic = (AIDoubleTopic) obj;
        if (getTopicId() == aIDoubleTopic.getTopicId() && this.isSelected == aIDoubleTopic.isSelected) {
            return true;
        }
        return false;
    }
}
