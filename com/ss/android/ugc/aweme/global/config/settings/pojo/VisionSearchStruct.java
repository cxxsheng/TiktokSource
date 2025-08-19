package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class VisionSearchStruct {

    @SerializedName("privacy")
    public VisionSearchPrivacy privacy;

    public VisionSearchPrivacy getPrivacy() throws NullValueException {
        VisionSearchPrivacy visionSearchPrivacy = this.privacy;
        if (visionSearchPrivacy != null) {
            return visionSearchPrivacy;
        }
        throw new NullValueException();
    }
}
