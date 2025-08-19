package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class LiveCnySetting {

    @SerializedName("force_update_room")
    public Boolean forceUpdateRoom = Boolean.TRUE;

    public Boolean getForceUpdateRoom() throws NullValueException {
        Boolean bool = this.forceUpdateRoom;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }
}
