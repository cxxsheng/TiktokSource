package com.ss.android.ugc.aweme.tools.mvtemplate.net;

import com.google.gson.JsonObject;
import com.ss.android.ugc.effectmanager.common.model.BaseNetResponse;

/* loaded from: classes9.dex */
public class MvBaseResponse extends BaseNetResponse {
    public JsonObject extra;
    public Throwable throwable;

    public MvBaseResponse() {
    }

    public final JsonObject getExtra() {
        return this.extra;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final void setExtra(JsonObject jsonObject) {
        this.extra = jsonObject;
    }

    public final void setThrowable(Throwable th) {
        this.throwable = th;
    }

    public MvBaseResponse(int i, String str, Throwable th) {
        this();
        setStatus_code(i);
        setMessage(str);
        this.throwable = th;
    }
}
