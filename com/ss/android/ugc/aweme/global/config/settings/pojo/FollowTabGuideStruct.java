package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public class FollowTabGuideStruct {

    @SerializedName("follow_tab_guide_times")
    public Integer followTabGuideTimes;

    @SerializedName("follow_tab_guide_word")
    public String followTabGuideWord;

    public Integer getFollowTabGuideTimes() throws NullValueException {
        Integer num = this.followTabGuideTimes;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public String getFollowTabGuideWord() throws NullValueException {
        String str = this.followTabGuideWord;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
