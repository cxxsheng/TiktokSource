package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class LiveFEConfigs {

    @SerializedName("honor_level")
    public HonorLevel honorLevel;

    public HonorLevel getHonorLevel() throws NullValueException {
        HonorLevel honorLevel = this.honorLevel;
        if (honorLevel != null) {
            return honorLevel;
        }
        throw new NullValueException();
    }
}
