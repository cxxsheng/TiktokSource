package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class UserInfo implements Serializable {

    @SerializedName("text")
    public CommonText text;

    public final CommonText getText() {
        return this.text;
    }

    public final void setText(CommonText commonText) {
        this.text = commonText;
    }
}
