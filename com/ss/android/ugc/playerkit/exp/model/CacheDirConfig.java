package com.ss.android.ugc.playerkit.exp.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CacheDirConfig {
    public String path;
    public final int type;

    private Object[] getObjects() {
        return new Object[]{this.path, Integer.valueOf(this.type)};
    }

    public final CacheDirConfig copy(String path, int i) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new CacheDirConfig(path, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CacheDirConfig) {
            return CheckNpe.checkEqual(((CacheDirConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CacheDirConfig:%s,%s", getObjects());
    }

    public final String getPath() {
        return this.path;
    }

    public final int getType() {
        return this.type;
    }

    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    public CacheDirConfig(String path, int i) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.type = i;
    }
}
