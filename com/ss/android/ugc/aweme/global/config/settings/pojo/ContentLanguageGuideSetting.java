package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes13.dex */
public class ContentLanguageGuideSetting {

    @SerializedName("code")
    public String code;

    @SerializedName("en_name")
    public String enName;

    @SerializedName("highlight_color")
    public String highlightColor;

    @SerializedName("icon")
    public String icon;

    @SerializedName("local_name")
    public String localName;

    public String getCode() throws NullValueException {
        String str = this.code;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getEnName() throws NullValueException {
        String str = this.enName;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getHighlightColor() throws NullValueException {
        String str = this.highlightColor;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getIcon() throws NullValueException {
        String str = this.icon;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getLocalName() throws NullValueException {
        String str = this.localName;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
