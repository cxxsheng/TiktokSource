package com.ss.android.ugc.aweme.familiar.notice;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.message.model.SimpleUser;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FTDSimpleUser extends SimpleUser {
    public final String itemId;

    public final FTDSimpleUser copy(String str) {
        return new FTDSimpleUser(str);
    }

    @Override // com.ss.android.ugc.aweme.message.model.SimpleUser
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FTDSimpleUser) && Intrinsics.areEqual(this.itemId, ((FTDSimpleUser) obj).itemId);
    }

    @Override // com.ss.android.ugc.aweme.message.model.SimpleUser
    public int hashCode() {
        String str = this.itemId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.message.model.SimpleUser
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FTDSimpleUser(itemId=");
        sb.append(this.itemId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getItemId() {
        return this.itemId;
    }

    public FTDSimpleUser() {
        this(null);
    }

    public FTDSimpleUser(String str) {
        this.itemId = str;
    }
}
