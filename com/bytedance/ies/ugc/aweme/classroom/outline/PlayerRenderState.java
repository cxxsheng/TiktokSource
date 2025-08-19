package com.bytedance.ies.ugc.aweme.classroom.outline;

import com.bytedance.ies.ugc.aweme.classroom.utils.VideoSizeUtil;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class PlayerRenderState implements Serializable {
    public final boolean hasBindVideoInfo;
    public final int videoMinHeight;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.videoMinHeight), Boolean.valueOf(this.hasBindVideoInfo)};
    }

    public final PlayerRenderState copy(int i, boolean z) {
        return new PlayerRenderState(i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayerRenderState) {
            return CheckNpe.checkEqual(((PlayerRenderState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PlayerRenderState:%s,%s", getObjects());
    }

    public final boolean getHasBindVideoInfo() {
        return this.hasBindVideoInfo;
    }

    public final int getVideoMinHeight() {
        return this.videoMinHeight;
    }

    public PlayerRenderState() {
        this((int) VideoSizeUtil.LIZ(), false);
    }

    public PlayerRenderState(int i, boolean z) {
        this.videoMinHeight = i;
        this.hasBindVideoInfo = z;
    }
}
