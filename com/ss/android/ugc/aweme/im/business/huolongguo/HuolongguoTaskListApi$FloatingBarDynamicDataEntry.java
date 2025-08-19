package com.ss.android.ugc.aweme.im.business.huolongguo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;

/* loaded from: classes.dex */
public final class HuolongguoTaskListApi$FloatingBarDynamicDataEntry {

    @SerializedName("score")
    public final Float score;

    @SerializedName("show")
    public final Boolean show;

    public final Float getScore() {
        return this.score;
    }

    public final Boolean getShow() {
        return this.show;
    }

    public String toString() {
        return FormatExtensionKtKt.toJSONString(this);
    }
}
