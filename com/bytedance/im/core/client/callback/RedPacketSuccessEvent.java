package com.bytedance.im.core.client.callback;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RedPacketSuccessEvent {
    public static final Companion Companion = new Companion();
    public Map<String, String> extra;
    public final String type;

    public static final class Companion {
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final String getType() {
        return this.type;
    }

    public RedPacketSuccessEvent(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RedPacketSuccessEvent(String type, Map<String, String> extra) {
        this(type);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.extra = extra;
    }
}
