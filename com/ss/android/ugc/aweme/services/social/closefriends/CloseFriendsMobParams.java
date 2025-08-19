package com.ss.android.ugc.aweme.services.social.closefriends;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CloseFriendsMobParams {
    public final long enterCloseFriendsMills;
    public final String enterFrom;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.enterCloseFriendsMills), this.enterFrom};
    }

    public final CloseFriendsMobParams copy(long j, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new CloseFriendsMobParams(j, enterFrom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CloseFriendsMobParams) {
            return CheckNpe.checkEqual(((CloseFriendsMobParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CloseFriendsMobParams:%s,%s", getObjects());
    }

    public final long getEnterCloseFriendsMills() {
        return this.enterCloseFriendsMills;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public CloseFriendsMobParams() {
        this(0L, "");
    }

    public CloseFriendsMobParams(long j, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.enterCloseFriendsMills = j;
        this.enterFrom = enterFrom;
    }
}
