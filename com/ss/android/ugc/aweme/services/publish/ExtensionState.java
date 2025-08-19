package com.ss.android.ugc.aweme.services.publish;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ExtensionState {
    public static final Companion Companion = new Companion();
    public static final ExtensionState Empty = new ExtensionState(Object.class, false, false, true);
    public final Class<?> identity;
    public final boolean isAvailable;
    public final boolean isEnable;
    public final boolean isSelected;

    private Object[] getObjects() {
        return new Object[]{this.identity, Boolean.valueOf(this.isAvailable), Boolean.valueOf(this.isSelected), Boolean.valueOf(this.isEnable)};
    }

    public final ExtensionState copy(Class<?> identity, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        return new ExtensionState(identity, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ExtensionState) {
            return CheckNpe.checkEqual(((ExtensionState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ExtensionState:%s,%s,%s,%s", getObjects());
    }

    public static final class Companion {
        public final ExtensionState getEmpty() {
            return ExtensionState.Empty;
        }
    }

    public final Class<?> getIdentity() {
        return this.identity;
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public ExtensionState(Class<?> identity, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        this.identity = identity;
        this.isAvailable = z;
        this.isSelected = z2;
        this.isEnable = z3;
    }
}
