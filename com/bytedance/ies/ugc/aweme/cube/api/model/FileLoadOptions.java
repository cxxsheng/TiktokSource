package com.bytedance.ies.ugc.aweme.cube.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes26.dex */
public final class FileLoadOptions {
    public final boolean checkUpdate;
    public final boolean waitGeckoUpdate;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.checkUpdate), Boolean.valueOf(this.waitGeckoUpdate)};
    }

    public final FileLoadOptions copy(boolean z, boolean z2) {
        return new FileLoadOptions(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FileLoadOptions) {
            return CheckNpe.checkEqual(((FileLoadOptions) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FileLoadOptions:%s,%s", getObjects());
    }

    public final boolean getCheckUpdate() {
        return this.checkUpdate;
    }

    public final boolean getWaitGeckoUpdate() {
        return this.waitGeckoUpdate;
    }

    public FileLoadOptions() {
        this(false, false);
    }

    public FileLoadOptions(boolean z, boolean z2) {
        this.checkUpdate = z;
        this.waitGeckoUpdate = z2;
    }
}
