package com.ss.android.ugc.aweme.album.model;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes9.dex */
public final class FirstFrameState implements State {
    public final boolean autoTrigger;
    public final boolean hasFirstFrameLoaded;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.hasFirstFrameLoaded), Boolean.valueOf(this.autoTrigger)};
    }

    public final FirstFrameState copy(boolean z, boolean z2) {
        return new FirstFrameState(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FirstFrameState) {
            return CheckNpe.checkEqual(((FirstFrameState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FirstFrameState:%s,%s", getObjects());
    }

    public final boolean getAutoTrigger() {
        return this.autoTrigger;
    }

    public final boolean getHasFirstFrameLoaded() {
        return this.hasFirstFrameLoaded;
    }

    public FirstFrameState() {
        this(false, false);
    }

    public FirstFrameState(boolean z, boolean z2) {
        this.hasFirstFrameLoaded = z;
        this.autoTrigger = z2;
    }
}
