package com.ugc.android.clientai.lang.exception;

import com.ugc.android.clientai.lang.model.engine.EngineState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LangModelException extends LangException {
    public final long duration;
    public final Throwable error;
    public final String message;
    public final String modelName;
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

    public final String getModelName() {
        return this.modelName;
    }

    public final EngineState getStatus() {
        return this.status;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LangModelException(String modelName, EngineState engineState, long j, String message, Throwable th) {
        super(engineState, message, th);
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(message, "message");
        this.modelName = modelName;
        this.status = engineState;
        this.duration = j;
        this.message = message;
        this.error = th;
    }
}
