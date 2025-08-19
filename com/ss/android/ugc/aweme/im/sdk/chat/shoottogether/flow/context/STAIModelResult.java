package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.context;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class STAIModelResult implements Serializable {
    public Function0<Unit> handler;
    public final String modelId;

    public final STAIModelResult copy(String str, Function0<Unit> function0) {
        return new STAIModelResult(str, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof STAIModelResult)) {
            return false;
        }
        STAIModelResult sTAIModelResult = (STAIModelResult) obj;
        return Intrinsics.areEqual(this.modelId, sTAIModelResult.modelId) && Intrinsics.areEqual(this.handler, sTAIModelResult.handler);
    }

    public int hashCode() {
        String str = this.modelId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Function0<Unit> function0 = this.handler;
        return iHashCode + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("STAIModelResult(modelId=");
        sb.append(this.modelId);
        sb.append(", handler=");
        sb.append(this.handler);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Function0<Unit> getHandler() {
        return this.handler;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final void setHandler(Function0<Unit> function0) {
        this.handler = function0;
    }

    public STAIModelResult(String str, Function0<Unit> function0) {
        this.modelId = str;
        this.handler = function0;
    }
}
