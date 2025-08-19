package com.bytedance.ies.ugc.aweme.cube.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class CubeLynxError extends Throwable {
    public static final Companion Companion = new Companion();
    public final int errorCode;
    public final String errorMsg;
    public final JSONObject errorObj;

    public static final class Companion {
    }

    public final CubeLynxError copy(int i, String str, JSONObject jSONObject) {
        return new CubeLynxError(i, str, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CubeLynxError)) {
            return false;
        }
        CubeLynxError cubeLynxError = (CubeLynxError) obj;
        return this.errorCode == cubeLynxError.errorCode && Intrinsics.areEqual(this.errorMsg, cubeLynxError.errorMsg) && Intrinsics.areEqual(this.errorObj, cubeLynxError.errorObj);
    }

    public int hashCode() {
        int i = this.errorCode * 31;
        String str = this.errorMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.errorObj;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final JSONObject getErrorObj() {
        return this.errorObj;
    }

    public final boolean isFatalError() {
        int i = this.errorCode;
        if (1 > i || i >= 200) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CubeLynxError(errorCode=");
        sb.append(this.errorCode);
        sb.append(", errorMsg=");
        sb.append(this.errorMsg);
        sb.append(", errorObj=");
        sb.append(this.errorObj);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CubeLynxError(int i, String str, JSONObject jSONObject) {
        super(str);
        this.errorCode = i;
        this.errorMsg = str;
        this.errorObj = jSONObject;
    }
}
