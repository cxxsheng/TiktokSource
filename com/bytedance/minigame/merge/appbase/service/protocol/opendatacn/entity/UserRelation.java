package com.bytedance.minigame.merge.appbase.service.protocol.opendatacn.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UserRelation {
    public final String extra;
    public final String type;

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.extra;
    }

    public final UserRelation copy(String type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new UserRelation(type, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserRelation)) {
            return false;
        }
        UserRelation userRelation = (UserRelation) obj;
        return Intrinsics.areEqual(this.type, userRelation.type) && Intrinsics.areEqual(this.extra, userRelation.extra);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.extra;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserRelation(type=");
        sb.append(this.type);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public UserRelation(String type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.extra = str;
    }
}
