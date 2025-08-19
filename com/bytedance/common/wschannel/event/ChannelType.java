package com.bytedance.common.wschannel.event;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public enum ChannelType {
    CHANNEL_SELF(1),
    CHANNEL_OK(2);

    public int mTypeValue;

    public int getVal() {
        return this.mTypeValue;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelType{Type=");
        sb.append(this.mTypeValue);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static ChannelType of(int i) {
        if (i == 1) {
            return CHANNEL_SELF;
        }
        return CHANNEL_OK;
    }

    ChannelType(int i) {
        this.mTypeValue = i;
    }
}
