package com.ss.android.ugc.aweme.im.group.impl.business.join.config.settings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class ApplyToGroupCardPageConfig implements Serializable {

    @SerializedName("group_with_question_content")
    public String groupWithQuestionContent;

    public final String getGroupWithQuestionContent() {
        return this.groupWithQuestionContent;
    }

    public final void setGroupWithQuestionContent(String str) {
        this.groupWithQuestionContent = str;
    }
}
