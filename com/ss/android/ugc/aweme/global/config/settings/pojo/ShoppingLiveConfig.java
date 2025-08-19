package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class ShoppingLiveConfig {

    @SerializedName("compatible_with_old_version")
    public Boolean compatibleWithOldVersion;

    @SerializedName("disable_taobao")
    public Integer disableTaobao;

    public Boolean getCompatibleWithOldVersion() throws NullValueException {
        Boolean bool = this.compatibleWithOldVersion;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Integer getDisableTaobao() throws NullValueException {
        Integer num = this.disableTaobao;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }
}
