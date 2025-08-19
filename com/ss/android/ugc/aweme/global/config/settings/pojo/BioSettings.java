package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class BioSettings {

    @SerializedName("enable_bio_email")
    public Boolean enableBioEmail;

    @SerializedName("enable_bio_url")
    public Boolean enableBioUrl;

    public Boolean getEnableBioEmail() throws NullValueException {
        Boolean bool = this.enableBioEmail;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getEnableBioUrl() throws NullValueException {
        Boolean bool = this.enableBioUrl;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }
}
