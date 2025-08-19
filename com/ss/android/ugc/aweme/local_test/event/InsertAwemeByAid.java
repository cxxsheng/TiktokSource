package com.ss.android.ugc.aweme.local_test.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class InsertAwemeByAid {
    public final String aid;
    public final int type;

    private Object[] getObjects() {
        return new Object[]{this.aid, Integer.valueOf(this.type)};
    }

    public final InsertAwemeByAid copy(String aid, int i) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return new InsertAwemeByAid(aid, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InsertAwemeByAid) {
            return CheckNpe.checkEqual(((InsertAwemeByAid) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InsertAwemeByAid:%s,%s", getObjects());
    }

    public final String getAid() {
        return this.aid;
    }

    public final int getType() {
        return this.type;
    }

    public InsertAwemeByAid(String aid, int i) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.aid = aid;
        this.type = i;
    }
}
