package com.bytedance.bdp.appbase.netapi.base;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class NetResult<T> {
    public final T data;
    public final ErrorInfo errInfo;
    public final Map<String, String> headers;
    public final JSONObject origin;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetResult(T t2, ErrorInfo errInfo) {
        this(t2, null, null, errInfo);
        Intrinsics.checkNotNullParameter(errInfo, "errInfo");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetResult(T t2, Map<String, String> map, ErrorInfo errInfo) {
        this(t2, null, map, errInfo);
        Intrinsics.checkNotNullParameter(errInfo, "errInfo");
    }

    public NetResult(T t2, JSONObject jSONObject, Map<String, String> map, ErrorInfo errInfo) {
        Intrinsics.checkNotNullParameter(errInfo, "errInfo");
        this.data = t2;
        this.origin = jSONObject;
        this.headers = map;
        this.errInfo = errInfo;
    }
}
