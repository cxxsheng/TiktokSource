package com.bytedance.ies.xbridge.exception;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class XBridgeException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XBridgeException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
