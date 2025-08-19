package com.bytedance.android.shopping.anchorv4.params;

import X.C335030Cy2;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4Param implements Serializable {
    public static final C335030Cy2 Companion = new C335030Cy2();
    public final V4NativeParams nativeParams;
    public final String sessionId;

    public final Object[] LIZ() {
        return new Object[]{this.sessionId, this.nativeParams};
    }

    public final AnchorV4Param copy(String sessionId, V4NativeParams nativeParams) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(nativeParams, "nativeParams");
        return new AnchorV4Param(sessionId, nativeParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnchorV4Param) {
            return CheckNpe.checkEqual(((AnchorV4Param) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AnchorV4Param:%s,%s", LIZ());
    }

    public final V4NativeParams getNativeParams() {
        return this.nativeParams;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public AnchorV4Param(String sessionId, V4NativeParams nativeParams) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(nativeParams, "nativeParams");
        this.sessionId = sessionId;
        this.nativeParams = nativeParams;
    }
}
