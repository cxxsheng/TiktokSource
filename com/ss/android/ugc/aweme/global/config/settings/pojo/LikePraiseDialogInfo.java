package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public class LikePraiseDialogInfo {

    @SerializedName("new_like_num")
    public Integer newLikeNum;

    @SerializedName("two_dialog_interval")
    public Integer twoDialogInterval;

    public Integer getNewLikeNum() throws NullValueException {
        Integer num = this.newLikeNum;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Integer getTwoDialogInterval() throws NullValueException {
        Integer num = this.twoDialogInterval;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }
}
