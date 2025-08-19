package com.bytedance.android.shopping.anchorv4.schemav2;

import android.net.Uri;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public abstract class PdpSchemaParam {
    public final Lazy LIZ;
    public final Lazy LIZIZ;

    public abstract String LIZLLL();

    public final JSONArray LIZIZ() {
        return (JSONArray) this.LIZIZ.getValue();
    }

    public final JSONObject LIZJ() {
        return (JSONObject) this.LIZ.getValue();
    }

    public PdpSchemaParam(Uri schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS532S0200000_7(this, schema, 83));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS532S0200000_7(this, schema, 82));
    }

    public final void LIZ(Object value, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZJ().put(key, value);
    }
}
