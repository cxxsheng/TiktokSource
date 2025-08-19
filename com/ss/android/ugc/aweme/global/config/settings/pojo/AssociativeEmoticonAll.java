package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class AssociativeEmoticonAll {

    @SerializedName("show")
    public Integer show;

    @SerializedName("sourceMessage")
    public String sourceMessage;

    public Integer getShow() {
        return this.show;
    }

    public String getSourceMessage() {
        return this.sourceMessage;
    }

    public AssociativeEmoticonAll(Integer num, String str) {
        this.show = num;
        this.sourceMessage = str;
    }
}
