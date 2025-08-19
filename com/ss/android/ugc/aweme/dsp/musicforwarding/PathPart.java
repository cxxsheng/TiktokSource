package com.ss.android.ugc.aweme.dsp.musicforwarding;

import X.C02HA;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PathPart implements C02HA {
    public final String path;

    private Object[] getObjects() {
        return new Object[]{this.path};
    }

    public final PathPart copy(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new PathPart(path);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PathPart) {
            return CheckNpe.checkEqual(((PathPart) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PathPart:%s", getObjects());
    }

    public final String getPath() {
        return this.path;
    }

    public PathPart(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
    }
}
