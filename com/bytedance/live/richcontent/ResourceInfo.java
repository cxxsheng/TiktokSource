package com.bytedance.live.richcontent;

import X.C039O;
import X.InterfaceC1589480rM7;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ResourceInfo {
    public final C039O LIZ;
    public final InterfaceC1589480rM7 LIZIZ;
    public State LIZJ;

    public enum State {
        READY,
        SUCCESS,
        FAILED
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ResourceInfo) {
            return CheckNpe.checkEqual(((ResourceInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResourceInfo:%s,%s,%s", LIZ());
    }

    public ResourceInfo(C039O resource, InterfaceC1589480rM7 content) {
        State state = State.READY;
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = resource;
        this.LIZIZ = content;
        this.LIZJ = state;
    }
}
