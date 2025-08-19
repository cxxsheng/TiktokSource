package com.bytedance.frameworks.baselib.netx.chunk;

import com.google.gson.Gson;
import java.io.InputStream;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public abstract class NetXChunk {
    public InputStream LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final Map<String, Object> LJFF;

    public final String getCharset() {
        return (String) this.LIZIZ.getValue();
    }

    public final String getContentType() {
        return (String) this.LIZJ.getValue();
    }

    public abstract Gson getDefaultGson();

    public abstract <R> R gsonConvert(Gson gson, Class<R> cls);

    public abstract <R> R pbConvert(Class<R> cls);

    public final InputStream getData() {
        return this.LIZ;
    }

    public final Map<String, Object> getExtra() {
        return this.LJFF;
    }

    public final int getIndex() {
        return this.LIZLLL;
    }

    public final String getMimeType() {
        return this.LJ;
    }

    public final /* synthetic */ <R> R pbConvert() {
        Intrinsics.reifiedOperationMarker(4, "R");
        return (R) pbConvert(Object.class);
    }

    public final /* synthetic */ <R> R autoConvert() {
        Gson gson = getDefaultGson();
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.reifiedOperationMarker(4, "R");
        return (R) autoConvert(gson, Object.class);
    }

    public final void setData(InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "<set-?>");
        this.LIZ = inputStream;
    }

    public final <R> R autoConvert(Class<R> cls) {
        return (R) autoConvert(getDefaultGson(), cls);
    }

    public final /* synthetic */ <R> R autoConvert(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.reifiedOperationMarker(4, "R");
        return (R) autoConvert(gson, Object.class);
    }

    public final /* synthetic */ <R> R gsonConvert(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.reifiedOperationMarker(4, "R");
        return (R) gsonConvert(gson, Object.class);
    }

    public <R> R autoConvert(Gson gson, Class<R> clazz) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (StringsKt__StringsKt.contains$default((CharSequence) getContentType(), (CharSequence) "application/x-protobuf", false, 2, (Object) null)) {
            return (R) pbConvert(clazz);
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) getContentType(), (CharSequence) "application/json", false, 2, (Object) null)) {
            return null;
        }
        return (R) gsonConvert(gson, clazz);
    }

    public NetXChunk(int i, InputStream originStream, String str, Map<String, Object> extra) {
        Intrinsics.checkNotNullParameter(originStream, "originStream");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZLLL = i;
        this.LJ = str;
        this.LJFF = extra;
        this.LIZ = originStream;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS858S0100000_27(this, 14));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS858S0100000_27(this, 15));
    }
}
