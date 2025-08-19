package com.bytedance.ies.ugc.aweme.dito.request;

import com.google.gson.Gson;
import java.io.InputStream;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public abstract class ChunkData {
    public final Lazy charset$delegate;
    public Object data;
    public final Map<String, Object> extra;
    public final int index;
    public final InputStream inputStream;
    public final String mimeType;
    public final InputStream originStream;

    public abstract <T> T covert(Gson gson, Class<T> cls);

    public final Object getData$poi_service_release() {
        return this.data;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final int getIndex() {
        return this.index;
    }

    public final InputStream getInputStream() {
        return this.inputStream;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final InputStream getOriginStream() {
        return this.originStream;
    }

    public final String getCharset() {
        Object value = this.charset$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final void setData$poi_service_release(Object obj) {
        this.data = obj;
    }

    public final /* synthetic */ <R> R autoConvert(Gson gson) {
        Intrinsics.reifiedOperationMarker(4, "R");
        return (R) covert(gson, Object.class);
    }

    public ChunkData(int i, InputStream originStream, String str, Map<String, Object> extra) {
        Intrinsics.checkNotNullParameter(originStream, "originStream");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.index = i;
        this.originStream = originStream;
        this.mimeType = str;
        this.extra = extra;
        this.inputStream = originStream;
        this.charset$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS858S0100000_27(this, 28));
    }
}
