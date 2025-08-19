package com.ss.ttvideoengine.utils;

/* loaded from: classes4.dex */
public class EngineException extends Exception {
    public final Error mError;

    public Error getError() {
        return this.mError;
    }

    public EngineException(Error error) {
        super(error.toString());
        this.mError = error;
    }

    public EngineException(Error error, Throwable th) {
        super(error.toString(), th);
        this.mError = error;
    }
}
