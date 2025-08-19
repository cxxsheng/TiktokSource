package com.bytedance.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UpdateConvResult {
    public final Conversation LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateConvResult)) {
            return false;
        }
        UpdateConvResult updateConvResult = (UpdateConvResult) obj;
        return Intrinsics.areEqual(this.LIZ, updateConvResult.LIZ) && this.LIZIZ == updateConvResult.LIZIZ && this.LIZJ == updateConvResult.LIZJ && this.LIZLLL == updateConvResult.LIZLLL;
    }

    public final int hashCode() {
        Conversation conversation = this.LIZ;
        return ((((((conversation == null ? 0 : conversation.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateConvResult(conversation=");
        sb.append(this.LIZ);
        sb.append(", doMarkRead=");
        sb.append(this.LIZIZ);
        sb.append(", doMarkStranger=");
        sb.append(this.LIZJ);
        sb.append(", doChangeLocalExt=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public UpdateConvResult(Conversation conversation, boolean z, boolean z2, boolean z3) {
        this.LIZ = conversation;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
    }
}
