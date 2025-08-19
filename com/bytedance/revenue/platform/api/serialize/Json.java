package com.bytedance.revenue.platform.api.serialize;

import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class Json {
    public static final Json INSTANCE = new Json();
    public static Gson LIZ = new Gson();

    public static final Gson getGson() {
        return LIZ;
    }

    public static final void setGson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "<set-?>");
        LIZ = gson;
    }
}
