package com.ss.android.ugc.aweme.hybrid.monitor;

import X.C1GZJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class ApiResultException extends Exception implements C1GZJ {
    public final String type;

    public final String getType() {
        return this.type;
    }

    @Override // X.C1GZJ
    public JSONObject getFormatData() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(PushMessageHelper.ERROR_TYPE, this.type);
        StringBuilder sb = StringBuilderCache.get();
        Throwable cause = getCause();
        Intrinsics.checkNotNull(cause);
        sb.append(cause.getClass().getSimpleName());
        sb.append(": ");
        Throwable cause2 = getCause();
        Intrinsics.checkNotNull(cause2);
        sb.append(cause2.getMessage());
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, StringBuilderCache.release(sb));
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiResultException(String type, Throwable cause) {
        super(type, cause);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.type = type;
    }
}
