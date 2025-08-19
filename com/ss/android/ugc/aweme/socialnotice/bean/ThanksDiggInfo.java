package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class ThanksDiggInfo implements Serializable {

    @SerializedName("thanks_digg_type")
    public int thanksDiggType = -1;

    @SerializedName("thanks_digg_content")
    public String thanksDiggContent = "";

    public final String getThanksDiggContent() {
        return this.thanksDiggContent;
    }

    public final int getThanksDiggType() {
        return this.thanksDiggType;
    }

    public final void setThanksDiggContent(String str) {
        this.thanksDiggContent = str;
    }

    public final void setThanksDiggType(int i) {
        this.thanksDiggType = i;
    }
}
