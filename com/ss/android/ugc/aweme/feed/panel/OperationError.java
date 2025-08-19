package com.ss.android.ugc.aweme.feed.panel;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class OperationError {
    public final String message;
    public final OperationName name;

    private Object[] getObjects() {
        return new Object[]{this.name, this.message};
    }

    public final OperationError copy(OperationName name, String message) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(message, "message");
        return new OperationError(name, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OperationError) {
            return CheckNpe.checkEqual(((OperationError) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OperationError:%s,%s", getObjects());
    }

    public final String getMessage() {
        return this.message;
    }

    public final OperationName getName() {
        return this.name;
    }

    public OperationError(OperationName name, String message) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(message, "message");
        this.name = name;
        this.message = message;
    }
}
