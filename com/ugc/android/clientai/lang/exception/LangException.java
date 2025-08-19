package com.ugc.android.clientai.lang.exception;

import com.ugc.android.clientai.lang.model.engine.EngineState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class LangException extends RuntimeException {
    public LangException() {
        this(null, "", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LangException(EngineState engineState, String message, Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
