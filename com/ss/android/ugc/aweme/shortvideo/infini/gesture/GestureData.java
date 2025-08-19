package com.ss.android.ugc.aweme.shortvideo.infini.gesture;

import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class GestureData implements Serializable {

    @CCG(draftName = "enable_move", owner = "wangzheng.hz")
    public final boolean enableMove;

    @CCG(draftName = "enable_rotate", owner = "wangzheng.hz")
    public final boolean enableRotate;

    @CCG(draftName = "enable_scale", owner = "wangzheng.hz")
    public final boolean enableScale;

    @CCG(draftName = "finger_count_for_move", owner = "wangzheng.hz")
    public final int fingerCountForMove;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enableMove), Boolean.valueOf(this.enableScale), Boolean.valueOf(this.enableRotate), Integer.valueOf(this.fingerCountForMove)};
    }

    public final GestureData copy(boolean z, boolean z2, boolean z3, int i) {
        return new GestureData(z, z2, z3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GestureData) {
            return CheckNpe.checkEqual(((GestureData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GestureData:%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnableMove() {
        return this.enableMove;
    }

    public final boolean getEnableRotate() {
        return this.enableRotate;
    }

    public final boolean getEnableScale() {
        return this.enableScale;
    }

    public final int getFingerCountForMove() {
        return this.fingerCountForMove;
    }

    public GestureData() {
        this(true, true, true, 2);
    }

    public GestureData(boolean z, boolean z2, boolean z3, int i) {
        this.enableMove = z;
        this.enableScale = z2;
        this.enableRotate = z3;
        this.fingerCountForMove = i;
    }
}
