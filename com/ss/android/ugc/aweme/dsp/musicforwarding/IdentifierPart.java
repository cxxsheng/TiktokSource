package com.ss.android.ugc.aweme.dsp.musicforwarding;

import X.C02HA;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class IdentifierPart implements C02HA {
    public final String identifier;

    private Object[] getObjects() {
        return new Object[]{this.identifier};
    }

    public final IdentifierPart copy(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return new IdentifierPart(identifier);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IdentifierPart) {
            return CheckNpe.checkEqual(((IdentifierPart) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("IdentifierPart:%s", getObjects());
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public IdentifierPart(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.identifier = identifier;
    }
}
