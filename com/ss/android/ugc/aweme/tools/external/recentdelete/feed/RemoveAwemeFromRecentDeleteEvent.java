package com.ss.android.ugc.aweme.tools.external.recentdelete.feed;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class RemoveAwemeFromRecentDeleteEvent {
    public final int action;
    public final List<String> aid;

    private Object[] getObjects() {
        return new Object[]{this.aid, Integer.valueOf(this.action)};
    }

    public final RemoveAwemeFromRecentDeleteEvent copy(List<String> aid, int i) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return new RemoveAwemeFromRecentDeleteEvent(aid, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RemoveAwemeFromRecentDeleteEvent) {
            return CheckNpe.checkEqual(((RemoveAwemeFromRecentDeleteEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RemoveAwemeFromRecentDeleteEvent:%s,%s", getObjects());
    }

    public final int getAction() {
        return this.action;
    }

    public final List<String> getAid() {
        return this.aid;
    }

    public RemoveAwemeFromRecentDeleteEvent(List<String> aid, int i) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.aid = aid;
        this.action = i;
    }
}
