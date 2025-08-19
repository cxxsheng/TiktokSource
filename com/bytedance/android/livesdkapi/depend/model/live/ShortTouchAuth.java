package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.ShortTouchAuth")
/* loaded from: classes51.dex */
public class ShortTouchAuth {

    @SerializedName("commerce_lottery")
    public int commerceLottery;

    public boolean hasCommerceLottery() {
        if (this.commerceLottery == 1) {
            return true;
        }
        return false;
    }
}
