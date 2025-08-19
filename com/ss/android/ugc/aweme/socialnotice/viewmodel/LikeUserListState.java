package com.ss.android.ugc.aweme.socialnotice.viewmodel;

import X.C0DWW;
import X.C16NA;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LikeUserListState implements State {
    public final ListState<User, C16NA> listState;
    public final long noticeId;
    public final int type;

    private Object[] getObjects() {
        return new Object[]{this.listState, Long.valueOf(this.noticeId), Integer.valueOf(this.type)};
    }

    public final LikeUserListState copy(ListState<User, C16NA> listState, long j, int i) {
        Intrinsics.checkNotNullParameter(listState, "listState");
        return new LikeUserListState(listState, j, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LikeUserListState) {
            return CheckNpe.checkEqual(((LikeUserListState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LikeUserListState:%s,%s,%s", getObjects());
    }

    public final ListState<User, C16NA> getListState() {
        return this.listState;
    }

    public final long getNoticeId() {
        return this.noticeId;
    }

    public final int getType() {
        return this.type;
    }

    public LikeUserListState() {
        this(new ListState(new C16NA(0L, 0L, false, 0L, null, 63), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)), 0L, 0);
    }

    public LikeUserListState(ListState<User, C16NA> listState, long j, int i) {
        Intrinsics.checkNotNullParameter(listState, "listState");
        this.listState = listState;
        this.noticeId = j;
        this.type = i;
    }
}
