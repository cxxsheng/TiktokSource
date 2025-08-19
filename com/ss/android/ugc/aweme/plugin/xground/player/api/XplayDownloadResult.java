package com.ss.android.ugc.aweme.plugin.xground.player.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class XplayDownloadResult {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof XplayDownloadResult) {
            return CheckNpe.checkEqual(((XplayDownloadResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XplayDownloadResult:%s,%s,%s", LIZ());
    }

    public XplayDownloadResult(String downloadURL, String path, boolean z) {
        Intrinsics.checkNotNullParameter(downloadURL, "downloadURL");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = downloadURL;
        this.LIZIZ = path;
        this.LIZJ = z;
    }
}
