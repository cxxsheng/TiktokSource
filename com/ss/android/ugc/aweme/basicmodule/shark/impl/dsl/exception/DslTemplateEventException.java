package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.exception;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DslTemplateEventException extends BaseDslException {
    public final String eventName;

    public final String getEventName() {
        return this.eventName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DslTemplateEventException(String msg, String eventName) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
    }
}
