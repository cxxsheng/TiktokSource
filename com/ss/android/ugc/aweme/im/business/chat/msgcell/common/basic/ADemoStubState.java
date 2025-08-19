package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes23.dex */
public final class ADemoStubState extends C05I4 {
    public final boolean show;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.show)};
    }

    public final ADemoStubState copy(boolean z) {
        return new ADemoStubState(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ADemoStubState) {
            return CheckNpe.checkEqual(((ADemoStubState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ADemoStubState:%s", getObjects());
    }

    public final boolean getShow() {
        return this.show;
    }

    public ADemoStubState() {
        this(false);
    }

    public ADemoStubState(boolean z) {
        this.show = z;
    }
}
