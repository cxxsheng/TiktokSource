package com.ss.android.ugc.aweme.friends.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class RecommendSayHelloFriend extends User {
    public final String userSecUid;

    @Override // com.ss.android.ugc.aweme.profile.model.User, X.InterfaceC1844670xzi
    public String getSecUid() {
        return this.userSecUid;
    }

    public RecommendSayHelloFriend() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.profile.model.User
    public int hashCode() {
        String secUid = getSecUid();
        if (secUid != null) {
            return secUid.hashCode();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.profile.model.User, X.InterfaceC1844670xzi
    public String getUid() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendSayHelloFriend");
        String str = this.userSecUid;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public RecommendSayHelloFriend(String str) {
        this.userSecUid = str;
    }

    @Override // com.ss.android.ugc.aweme.profile.model.User
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof RecommendSayHelloFriend) && Intrinsics.areEqual(this.userSecUid, ((User) obj).getSecUid())) {
            return true;
        }
        return false;
    }
}
