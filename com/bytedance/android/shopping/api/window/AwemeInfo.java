package com.bytedance.android.shopping.api.window;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class AwemeInfo {
    public static final /* synthetic */ int LIZLLL = 0;
    public final JsonObject LIZ;
    public final Lazy LIZIZ;
    public Object LIZJ;

    public final String getAwemeId() {
        return (String) this.LIZIZ.getValue();
    }

    public final int hashCode() {
        return getAwemeId().hashCode();
    }

    public AwemeInfo(JsonObject aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 218));
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(AwemeInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.shopping.api.window.AwemeInfo");
        if (Intrinsics.areEqual(getAwemeId(), ((AwemeInfo) obj).getAwemeId())) {
            return true;
        }
        return false;
    }

    public final synchronized <T> T LIZ(Gson gson, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        T t2 = (T) this.LIZJ;
        if (t2 != null) {
            return t2;
        }
        T t3 = (T) GsonProtectorUtils.fromJson(gson, (JsonElement) this.LIZ, (Class) clazz);
        this.LIZJ = t3;
        return t3;
    }
}
