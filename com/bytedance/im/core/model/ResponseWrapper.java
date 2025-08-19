package com.bytedance.im.core.model;

import com.bytedance.im.core.proto.Response;

/* loaded from: classes37.dex */
public class ResponseWrapper {
    public final Response LIZ;
    public final TraceStruct LIZIZ;
    public final long LIZJ;

    public static ResponseWrapper LIZ(Response response, TraceStruct traceStruct, long j) {
        return new ResponseWrapper(response, traceStruct, j);
    }

    public ResponseWrapper(Response response, TraceStruct traceStruct, long j) {
        this.LIZ = response;
        this.LIZIZ = traceStruct;
        this.LIZJ = j;
    }
}
