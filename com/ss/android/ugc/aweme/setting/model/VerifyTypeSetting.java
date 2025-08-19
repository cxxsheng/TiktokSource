package com.ss.android.ugc.aweme.setting.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VerifyTypeSetting {

    @SerializedName("action")
    public final Map<String, VerifyTypeAction> action;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VerifyTypeSetting) && Intrinsics.areEqual(this.action, ((VerifyTypeSetting) obj).action);
    }

    public final int hashCode() {
        Map<String, VerifyTypeAction> map = this.action;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerifyTypeSetting(action=");
        sb.append(this.action);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public VerifyTypeSetting(Map<String, VerifyTypeAction> map) {
        this.action = map;
    }
}
