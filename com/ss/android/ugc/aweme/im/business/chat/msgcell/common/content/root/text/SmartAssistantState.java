package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05I4;
import X.C581480MkZ;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SmartAssistantState extends C05I4 {
    public final boolean canShow;
    public final C581480MkZ smartAssistantUsage;
    public final String type;

    public final SmartAssistantState copy(boolean z, String str, C581480MkZ c581480MkZ) {
        return new SmartAssistantState(z, str, c581480MkZ);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmartAssistantState)) {
            return false;
        }
        SmartAssistantState smartAssistantState = (SmartAssistantState) obj;
        return this.canShow == smartAssistantState.canShow && Intrinsics.areEqual(this.type, smartAssistantState.type) && Intrinsics.areEqual(this.smartAssistantUsage, smartAssistantState.smartAssistantUsage);
    }

    public int hashCode() {
        int i = (this.canShow ? 1231 : 1237) * 31;
        String str = this.type;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C581480MkZ c581480MkZ = this.smartAssistantUsage;
        return iHashCode + (c581480MkZ != null ? c581480MkZ.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartAssistantState(canShow=");
        sb.append(this.canShow);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", smartAssistantUsage=");
        sb.append(this.smartAssistantUsage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    public final C581480MkZ getSmartAssistantUsage() {
        return this.smartAssistantUsage;
    }

    public final String getType() {
        return this.type;
    }

    public SmartAssistantState() {
        this(false, null, null);
    }

    public SmartAssistantState(boolean z, String str, C581480MkZ c581480MkZ) {
        this.canShow = z;
        this.type = str;
        this.smartAssistantUsage = c581480MkZ;
    }
}
