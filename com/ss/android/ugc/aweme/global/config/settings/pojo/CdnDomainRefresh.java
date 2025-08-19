package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public class CdnDomainRefresh {

    @SerializedName("keepalive_timeout")
    public Integer keepaliveTimeout;

    @SerializedName("refresh_interval")
    public Integer refreshInterval;

    @SerializedName("refresh_switch")
    public Boolean refreshSwitch;

    public Integer getKeepaliveTimeout() throws NullValueException {
        Integer num = this.keepaliveTimeout;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Integer getRefreshInterval() throws NullValueException {
        Integer num = this.refreshInterval;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Boolean getRefreshSwitch() throws NullValueException {
        Boolean bool = this.refreshSwitch;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }
}
