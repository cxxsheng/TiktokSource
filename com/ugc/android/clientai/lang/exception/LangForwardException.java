package com.ugc.android.clientai.lang.exception;

import com.ugc.android.clientai.lang.model.engine.EngineState;
import com.ugc.android.clientai.lang.request.ChatCompletionRequest;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LangForwardException extends LangException {
    public final long duration;
    public final Throwable error;
    public final String message;
    public final ChatCompletionRequest request;
    public final EngineState status;

    public final long getDuration() {
        return this.duration;
    }

    public final Throwable getError() {
        return this.error;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public final ChatCompletionRequest getRequest() {
        return this.request;
    }

    public final EngineState getStatus() {
        return this.status;
    }

    public LangForwardException() {
        this(null, -1L, null, "", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LangForwardException(EngineState engineState, long j, ChatCompletionRequest chatCompletionRequest, String message, Throwable th) {
        super(engineState, message, th);
        Intrinsics.checkNotNullParameter(message, "message");
        this.status = engineState;
        this.duration = j;
        this.request = chatCompletionRequest;
        this.message = message;
        this.error = th;
    }
}
