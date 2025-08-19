package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;

/* loaded from: classes17.dex */
public class IMXPlanUrlModel {

    @SerializedName("high")
    public UrlModel high;

    @SerializedName(LiveAudienceAvatarConfig.DEFAULT)
    public UrlModel normal;

    public UrlModel getHigh() throws NullValueException {
        UrlModel urlModel = this.high;
        if (urlModel != null) {
            return urlModel;
        }
        throw new NullValueException();
    }

    public UrlModel getNormal() throws NullValueException {
        UrlModel urlModel = this.normal;
        if (urlModel != null) {
            return urlModel;
        }
        throw new NullValueException();
    }
}
