package com.ss.android.ugc.aweme.innerpush.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class AVInnerPushMessage {
    public final InnerPushMessage message;
    public final Map<String, String> mob;

    public final AVInnerPushMessage copy(InnerPushMessage message, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new AVInnerPushMessage(message, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVInnerPushMessage)) {
            return false;
        }
        AVInnerPushMessage aVInnerPushMessage = (AVInnerPushMessage) obj;
        return Intrinsics.areEqual(this.message, aVInnerPushMessage.message) && Intrinsics.areEqual(this.mob, aVInnerPushMessage.mob);
    }

    public int hashCode() {
        int iHashCode = this.message.hashCode() * 31;
        Map<String, String> map = this.mob;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVInnerPushMessage(message=");
        sb.append(this.message);
        sb.append(", mob=");
        sb.append(this.mob);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final InnerPushMessage getMessage() {
        return this.message;
    }

    public final Map<String, String> getMob() {
        return this.mob;
    }

    public AVInnerPushMessage(InnerPushMessage message, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
        this.mob = map;
    }
}
