package com.bytedance.android.shopping.api;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HookSchemaResult {
    public final String LIZ;
    public final HashMap<String, String> LIZIZ;

    public final HashMap<String, String> getEditParams() {
        return this.LIZIZ;
    }

    public final String getNewSchema() {
        return this.LIZ;
    }

    public HookSchemaResult(String newSchema, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(newSchema, "newSchema");
        this.LIZ = newSchema;
        this.LIZIZ = map;
    }
}
