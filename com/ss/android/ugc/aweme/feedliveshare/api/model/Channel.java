package com.ss.android.ugc.aweme.feedliveshare.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Channel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Channel[] $VALUES;
    public static final Channel IM;
    public static final Channel SEI;
    public static final Channel SERVER;

    public static EnumEntries<Channel> getEntries() {
        return $ENTRIES;
    }

    public static Channel[] values() {
        return (Channel[]) $VALUES.clone();
    }

    static {
        Channel channel = new Channel("SEI", 0);
        SEI = channel;
        Channel channel2 = new Channel("IM", 1);
        IM = channel2;
        Channel channel3 = new Channel("SERVER", 2);
        SERVER = channel3;
        Channel[] channelArr = {channel, channel2, channel3};
        $VALUES = channelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(channelArr);
    }

    public static Channel valueOf(String str) {
        return (Channel) Enum.valueOf(Channel.class, str);
    }

    public Channel(String str, int i) {
    }
}
