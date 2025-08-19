package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes33.dex */
public class FreeFlowCard {

    @SerializedName("entry_url")
    public String entryUrl;

    @SerializedName("entry_url_text")
    public String entryUrlText;

    @SerializedName("toast_slogan")
    public String toastSlogan;

    @SerializedName("toast_title")
    public String toastTitle;

    @SerializedName("toast_type")
    public Integer toastType;

    @SerializedName("toast_url")
    public String toastUrl;

    @SerializedName("toast_url_text")
    public String toastUrlText;

    public String getEntryUrl() throws NullValueException {
        String str = this.entryUrl;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getEntryUrlText() throws NullValueException {
        String str = this.entryUrlText;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getToastSlogan() throws NullValueException {
        String str = this.toastSlogan;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getToastTitle() throws NullValueException {
        String str = this.toastTitle;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Integer getToastType() throws NullValueException {
        Integer num = this.toastType;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public String getToastUrl() throws NullValueException {
        String str = this.toastUrl;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getToastUrlText() throws NullValueException {
        String str = this.toastUrlText;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
