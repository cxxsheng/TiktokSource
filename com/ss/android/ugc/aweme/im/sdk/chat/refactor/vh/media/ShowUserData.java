package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ShowUserData {
    public final long msg_id;
    public final List<String> sec_user_id;
    public final List<Long> user_id;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.msg_id), this.user_id, this.sec_user_id};
    }

    public final ShowUserData copy(long j, List<Long> user_id, List<String> sec_user_id) {
        Intrinsics.checkNotNullParameter(user_id, "user_id");
        Intrinsics.checkNotNullParameter(sec_user_id, "sec_user_id");
        return new ShowUserData(j, user_id, sec_user_id);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShowUserData) {
            return CheckNpe.checkEqual(((ShowUserData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShowUserData:%s,%s,%s", getObjects());
    }

    public final long getMsg_id() {
        return this.msg_id;
    }

    public final List<String> getSec_user_id() {
        return this.sec_user_id;
    }

    public final List<Long> getUser_id() {
        return this.user_id;
    }

    public ShowUserData() {
        this(0L, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public ShowUserData(long j, List<Long> user_id, List<String> sec_user_id) {
        Intrinsics.checkNotNullParameter(user_id, "user_id");
        Intrinsics.checkNotNullParameter(sec_user_id, "sec_user_id");
        this.msg_id = j;
        this.user_id = user_id;
        this.sec_user_id = sec_user_id;
    }
}
