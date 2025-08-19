package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.coremedia.iso.boxes.AuthorBox;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes13.dex */
public class VideoAuth {

    @SerializedName(AuthorBox.TYPE)
    public String auth;

    @SerializedName("code")
    public String code;

    public String getAuth() throws NullValueException {
        String str = this.auth;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getCode() throws NullValueException {
        String str = this.code;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
