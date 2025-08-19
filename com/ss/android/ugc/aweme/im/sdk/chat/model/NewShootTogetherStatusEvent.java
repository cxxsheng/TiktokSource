package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NewShootTogetherStatusEvent {
    public final NewShootTogetherContent content;
    public final boolean isSelf;
    public final long msgId;

    private Object[] getObjects() {
        return new Object[]{this.content, Long.valueOf(this.msgId), Boolean.valueOf(this.isSelf)};
    }

    public final NewShootTogetherStatusEvent copy(NewShootTogetherContent content, long j, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new NewShootTogetherStatusEvent(content, j, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewShootTogetherStatusEvent) {
            return CheckNpe.checkEqual(((NewShootTogetherStatusEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NewShootTogetherStatusEvent:%s,%s,%s", getObjects());
    }

    public final NewShootTogetherContent getContent() {
        return this.content;
    }

    public final long getMsgId() {
        return this.msgId;
    }

    public final boolean isSelf() {
        return this.isSelf;
    }

    public NewShootTogetherStatusEvent(NewShootTogetherContent content, long j, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
        this.msgId = j;
        this.isSelf = z;
    }
}
