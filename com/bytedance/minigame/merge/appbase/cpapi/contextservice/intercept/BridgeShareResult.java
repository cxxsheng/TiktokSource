package com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BridgeShareResult<DATA> {
    public final BaseBridgeShareContext<DATA> context;
    public String result;
    public boolean sync;

    public final BaseBridgeShareContext<DATA> getContext() {
        return this.context;
    }

    public final String getResult() {
        return this.result;
    }

    public final boolean getSync() {
        return this.sync;
    }

    public final void setSync(boolean z) {
        this.sync = z;
    }

    public final void setResult(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.result = str;
    }

    public BridgeShareResult(BaseBridgeShareContext<DATA> context, boolean z, String result) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(result, "result");
        this.context = context;
        this.sync = z;
        this.result = result;
    }
}
