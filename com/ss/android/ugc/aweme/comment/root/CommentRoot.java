package com.ss.android.ugc.aweme.comment.root;

import X.InterfaceC1049890dJo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentRoot<T> {
    public final String LIZ;
    public final String LIZIZ;
    public T LIZJ;
    public long LIZLLL;
    public InterfaceC1049890dJo LJ;
    public GroupDataAccessor<T> LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommentRoot) {
            return CheckNpe.checkEqual(((CommentRoot) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentRoot:%s,%s", LIZLLL());
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final GroupDataAccessor<T> getGroupDataAccessor() {
        return this.LJFF;
    }

    public final User LIZIZ() {
        GroupDataAccessor<T> groupDataAccessor = this.LJFF;
        if (groupDataAccessor != null) {
            return groupDataAccessor.getGroupAuthor();
        }
        return null;
    }

    public final boolean LJ() {
        GroupDataAccessor<T> groupDataAccessor = this.LJFF;
        if (groupDataAccessor != null) {
            return groupDataAccessor.isSelf();
        }
        return false;
    }

    public final void setGroupData(T t2) {
        this.LIZJ = t2;
    }

    public final void setGroupDataAccessor(GroupDataAccessor<T> groupDataAccessor) {
        this.LJFF = groupDataAccessor;
    }

    public static long LIZ(CommentRoot commentRoot) {
        GroupDataAccessor<T> groupDataAccessor = commentRoot.LJFF;
        if (groupDataAccessor == null) {
            return 0L;
        }
        return groupDataAccessor.getCommentCount(0L);
    }

    public CommentRoot(String groupId, String serviceId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        this.LIZ = groupId;
        this.LIZIZ = serviceId;
    }
}
