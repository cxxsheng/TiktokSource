package com.tt.miniapp.reader.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class NovelDataApiResult {
    public static final Companion Companion = new Companion();
    public final int code;
    public final JSONObject data;
    public final String errMsg;

    public static final class Companion {
    }

    public final NovelDataApiResult copy(int i, String errMsg, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        return new NovelDataApiResult(i, errMsg, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NovelDataApiResult)) {
            return false;
        }
        NovelDataApiResult novelDataApiResult = (NovelDataApiResult) obj;
        return this.code == novelDataApiResult.code && Intrinsics.areEqual(this.errMsg, novelDataApiResult.errMsg) && Intrinsics.areEqual(this.data, novelDataApiResult.data);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.errMsg.hashCode()) * 31;
        JSONObject jSONObject = this.data;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NovelDataApiResult(code=");
        sb.append(this.code);
        sb.append(", errMsg=");
        sb.append(this.errMsg);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCode() {
        return this.code;
    }

    public final JSONObject getData() {
        return this.data;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public NovelDataApiResult(int i, String errMsg, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.code = i;
        this.errMsg = errMsg;
        this.data = jSONObject;
    }
}
