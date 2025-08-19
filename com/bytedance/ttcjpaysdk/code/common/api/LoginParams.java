package com.bytedance.ttcjpaysdk.code.common.api;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LoginParams {
    public final Bundle LIZ;
    public final String desc;
    public final String source;
    public final String triggerFrom;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginParams)) {
            return false;
        }
        LoginParams loginParams = (LoginParams) obj;
        return Intrinsics.areEqual(this.source, loginParams.source) && Intrinsics.areEqual(this.triggerFrom, loginParams.triggerFrom) && Intrinsics.areEqual(this.desc, loginParams.desc) && Intrinsics.areEqual(this.LIZ, loginParams.LIZ);
    }

    public final int hashCode() {
        String str = this.source;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.triggerFrom.hashCode()) * 31;
        String str2 = this.desc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Bundle bundle = this.LIZ;
        return iHashCode2 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoginParams(source=");
        sb.append(this.source);
        sb.append(", triggerFrom=");
        sb.append(this.triggerFrom);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", bundle=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTriggerFrom() {
        return this.triggerFrom;
    }

    public LoginParams(String str, String triggerFrom, String str2, Bundle bundle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str2 = (i & 4) != 0 ? null : str2;
        bundle = (i & 8) != 0 ? null : bundle;
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        this.source = str;
        this.triggerFrom = triggerFrom;
        this.desc = str2;
        this.LIZ = bundle;
    }
}
