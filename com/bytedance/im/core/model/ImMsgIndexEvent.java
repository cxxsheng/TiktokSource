package com.bytedance.im.core.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImMsgIndexEvent {
    public final Message LIZ;

    public ImMsgIndexEvent(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
    }
}
