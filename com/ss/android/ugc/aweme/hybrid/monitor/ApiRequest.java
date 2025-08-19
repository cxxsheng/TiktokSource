package com.ss.android.ugc.aweme.hybrid.monitor;

import X.C1GZJ;
import android.net.Uri;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class ApiRequest implements C1GZJ {
    public final String a;
    public final String b;
    public final String c;
    public final Lazy d;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ApiRequest) {
            return CheckNpe.checkEqual(((ApiRequest) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApiRequest:%s,%s,%s", LIZ());
    }

    public final Uri LIZIZ() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Uri) value;
    }

    @Override // X.C1GZJ
    public final JSONObject getFormatData() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("host", new Uri.Builder().scheme(LIZIZ().getScheme()).authority(LIZIZ().getAuthority()).build());
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, LIZIZ().getPath());
        jSONObject.put("url", new Uri.Builder().scheme(LIZIZ().getScheme()).authority(LIZIZ().getAuthority()).path(LIZIZ().getPath()).build());
        jSONObject.put("method", this.b);
        return jSONObject;
    }

    public ApiRequest(String url, String method, String body) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(body, "body");
        this.a = url;
        this.b = method;
        this.c = body;
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS856S0100000_25(this, CameraPositionSearchWaitTime.DEFAULT));
    }
}
