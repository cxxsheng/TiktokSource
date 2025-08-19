package com.ss.android.excitingvideo.video;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoBusinessContext {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoBusinessContext) {
            return CheckNpe.checkEqual(((VideoBusinessContext) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoBusinessContext:%s,%s,%s", LIZ());
    }

    public VideoBusinessContext() {
        this("", true, 1);
    }

    public VideoBusinessContext(String subTag, boolean z, int i) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        this.LIZ = subTag;
        this.LIZIZ = z;
        this.LIZJ = i;
    }
}
