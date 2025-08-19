package com.ss.android.ugc.aweme.plugin.xground.player.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class XplayDownloadInfo {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XplayDownloadInfo)) {
            return false;
        }
        obj.getClass();
        return CheckNpe.checkEqual(new Object[]{null, null}, new Object[]{null, null});
    }

    public final String getDownloadURL() {
        return null;
    }

    public final String getTargetName() {
        return null;
    }

    public final int hashCode() {
        return Objects.hash(null, null);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XplayDownloadInfo:%s,%s", null, null);
    }
}
