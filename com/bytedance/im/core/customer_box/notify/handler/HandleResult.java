package com.bytedance.im.core.customer_box.notify.handler;

import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class HandleResult {
    public final ResultCase LIZ;
    public final CSBConversationModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HandleResult)) {
            return false;
        }
        HandleResult handleResult = (HandleResult) obj;
        return this.LIZ == handleResult.LIZ && Intrinsics.areEqual(this.LIZIZ, handleResult.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        CSBConversationModel cSBConversationModel = this.LIZIZ;
        return iHashCode + (cSBConversationModel == null ? 0 : cSBConversationModel.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HandleResult(case=");
        sb.append(this.LIZ);
        sb.append(", conversation=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public HandleResult(ResultCase resultCase, CSBConversationModel cSBConversationModel) {
        Intrinsics.checkNotNullParameter(resultCase, "case");
        this.LIZ = resultCase;
        this.LIZIZ = cSBConversationModel;
    }
}
