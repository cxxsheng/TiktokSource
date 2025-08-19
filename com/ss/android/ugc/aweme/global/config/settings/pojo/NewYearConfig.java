package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes13.dex */
public class NewYearConfig {

    @SerializedName("auto_fold_vv_count")
    public Integer autoFoldVvCount;

    @SerializedName("disabled")
    public Boolean disabled;

    @SerializedName("max_amount")
    public Integer maxAmount;

    @SerializedName("newyear_test_domain")
    public String newyearTestDomain;

    @SerializedName("newyear_test_switch")
    public Boolean newyearTestSwitch;

    @SerializedName("show_newyear_fresh_button")
    public Boolean showNewyearFreshButton;

    @SerializedName("token")
    public String token;

    public Integer getAutoFoldVvCount() throws NullValueException {
        Integer num = this.autoFoldVvCount;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Boolean getDisabled() throws NullValueException {
        Boolean bool = this.disabled;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Integer getMaxAmount() throws NullValueException {
        Integer num = this.maxAmount;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public String getNewyearTestDomain() throws NullValueException {
        String str = this.newyearTestDomain;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Boolean getNewyearTestSwitch() throws NullValueException {
        Boolean bool = this.newyearTestSwitch;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getShowNewyearFreshButton() throws NullValueException {
        Boolean bool = this.showNewyearFreshButton;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public String getToken() throws NullValueException {
        String str = this.token;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
