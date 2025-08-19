package com.ss.android.ugc.closefriends.camera.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentPublishPermissionDialogResult {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final List<User> LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MomentPublishPermissionDialogResult)) {
            return false;
        }
        MomentPublishPermissionDialogResult momentPublishPermissionDialogResult = (MomentPublishPermissionDialogResult) obj;
        return this.LIZ == momentPublishPermissionDialogResult.LIZ && Intrinsics.areEqual(this.LIZIZ, momentPublishPermissionDialogResult.LIZIZ) && this.LIZJ == momentPublishPermissionDialogResult.LIZJ && Intrinsics.areEqual(this.LIZLLL, momentPublishPermissionDialogResult.LIZLLL) && Intrinsics.areEqual(this.LJ, momentPublishPermissionDialogResult.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        List<User> list = this.LIZLLL;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentPublishPermissionDialogResult(permission=");
        sb.append(this.LIZ);
        sb.append(", exitMethod=");
        sb.append(this.LIZIZ);
        sb.append(", fromPermission=");
        sb.append(this.LIZJ);
        sb.append(", partSeeUserList=");
        sb.append(this.LIZLLL);
        sb.append(", selectMethod=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSelectMethod() {
        return this.LJ;
    }

    public MomentPublishPermissionDialogResult(String exitMethod, int i, String selectMethod) {
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        Intrinsics.checkNotNullParameter(selectMethod, "selectMethod");
        this.LIZ = i;
        this.LIZIZ = exitMethod;
        this.LIZJ = 0;
        this.LIZLLL = null;
        this.LJ = selectMethod;
    }
}
