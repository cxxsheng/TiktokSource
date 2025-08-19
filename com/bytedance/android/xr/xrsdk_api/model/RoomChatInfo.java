package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes17.dex */
public final class RoomChatInfo {
    public final Long conv_id;
    public final String im_conv_id;

    public final Long getConv_id() {
        return this.conv_id;
    }

    public final Long getConversationId() {
        return this.conv_id;
    }

    public final String getIMConversationId() {
        return this.im_conv_id;
    }

    public final String getIm_conv_id() {
        return this.im_conv_id;
    }

    public RoomChatInfo() {
        this(-1L, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conv_id=");
        sb.append(this.conv_id);
        sb.append(", im_conv_id = ");
        sb.append(this.im_conv_id);
        return StringBuilderCache.release(sb);
    }

    public RoomChatInfo(Long l, String str) {
        this.conv_id = l;
        this.im_conv_id = str;
    }
}
