package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NameState extends C05I4 {
    public final String name;
    public final boolean visible;

    private Object[] getObjects() {
        return new Object[]{this.name, Boolean.valueOf(this.visible)};
    }

    public final NameState copy(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new NameState(name, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NameState) {
            return CheckNpe.checkEqual(((NameState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NameState:%s,%s", getObjects());
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public NameState() {
        this("", false);
    }

    public NameState(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.visible = z;
    }
}
