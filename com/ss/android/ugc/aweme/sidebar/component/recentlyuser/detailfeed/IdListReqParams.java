package com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class IdListReqParams {
    public final String id;
    public final int type;

    public final IdListReqParams copy(int i, String str) {
        return new IdListReqParams(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IdListReqParams)) {
            return false;
        }
        IdListReqParams idListReqParams = (IdListReqParams) obj;
        return this.type == idListReqParams.type && Intrinsics.areEqual(this.id, idListReqParams.id);
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.id;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IdListReqParams(type=");
        sb.append(this.type);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final int getType() {
        return this.type;
    }

    public IdListReqParams(int i, String str) {
        this.type = i;
        this.id = str;
    }
}
