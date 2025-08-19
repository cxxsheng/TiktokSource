package com.bytedance.ies.ugc.aweme.dito.utils;

import com.google.gson.JsonElement;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DiffResult {
    public final String a;
    public final Object actual;
    public final Object expect;
    public final JsonElement pa;
    public final String path;
    public final JsonElement pe;

    public DiffResult(String a, Object obj, Object obj2, String path, JsonElement jsonElement, JsonElement jsonElement2) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(path, "path");
        this.a = a;
        this.expect = obj;
        this.actual = obj2;
        this.path = path;
        this.pe = jsonElement;
        this.pa = jsonElement2;
    }
}
