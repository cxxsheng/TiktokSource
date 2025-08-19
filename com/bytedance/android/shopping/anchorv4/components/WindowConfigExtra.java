package com.bytedance.android.shopping.anchorv4.components;

import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class WindowConfigExtra implements Serializable {
    public final String entranceInfoString;
    public final String liveWindowRoomId;
    public final ECLogExtraData logExtraData;

    public final String getEntranceInfoString() {
        return this.entranceInfoString;
    }

    public final String getLiveWindowRoomId() {
        return this.liveWindowRoomId;
    }

    public final ECLogExtraData getLogExtraData() {
        return this.logExtraData;
    }

    public WindowConfigExtra() {
        this(null, null, null);
    }

    public WindowConfigExtra(String str, ECLogExtraData eCLogExtraData, String str2) {
        this.liveWindowRoomId = str;
        this.logExtraData = eCLogExtraData;
        this.entranceInfoString = str2;
    }
}
