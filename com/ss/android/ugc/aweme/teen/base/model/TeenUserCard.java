package com.ss.android.ugc.aweme.teen.base.model;

import X.C404590Fmw;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TeenUserCard extends C404590Fmw {

    @SerializedName("user_list")
    public final List<User> userList;

    public final TeenUserCard copy(List<? extends User> list) {
        return new TeenUserCard(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TeenUserCard) && Intrinsics.areEqual(this.userList, ((TeenUserCard) obj).userList);
    }

    public int hashCode() {
        List<User> list = this.userList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenUserCard(userList=");
        sb.append(this.userList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<User> getUserList() {
        return this.userList;
    }

    public TeenUserCard() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TeenUserCard(List<? extends User> list) {
        this.userList = list;
    }
}
