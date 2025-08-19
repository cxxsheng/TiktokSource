package com.ss.android.ugc.aweme.discover.hitrank;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.message.model.SimpleUser;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class HitNotice extends BaseResponse {

    @SerializedName("user_list")
    public ArrayList<SimpleUser> userList;

    public final HitNotice copy(ArrayList<SimpleUser> arrayList) {
        return new HitNotice(arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HitNotice) && Intrinsics.areEqual(this.userList, ((HitNotice) obj).userList);
    }

    public int hashCode() {
        ArrayList<SimpleUser> arrayList = this.userList;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HitNotice(userList=");
        sb.append(this.userList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<SimpleUser> getUserList() {
        return this.userList;
    }

    public HitNotice() {
        this(new ArrayList());
    }

    public final void setUserList(ArrayList<SimpleUser> arrayList) {
        this.userList = arrayList;
    }

    public HitNotice(ArrayList<SimpleUser> arrayList) {
        this.userList = arrayList;
    }
}
