package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes47.dex */
public class UgProfileTabGuide {

    @SerializedName("bubble")
    public UgBubble bubble;

    public UgBubble getBubble() throws NullValueException {
        UgBubble ugBubble = this.bubble;
        if (ugBubble != null) {
            return ugBubble;
        }
        throw new NullValueException();
    }
}
