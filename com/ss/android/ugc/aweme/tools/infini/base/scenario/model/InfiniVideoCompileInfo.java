package com.ss.android.ugc.aweme.tools.infini.base.scenario.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes10.dex */
public final class InfiniVideoCompileInfo implements Serializable {
    public final int bitrate;
    public final int codec;
    public final int fps;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.fps), Integer.valueOf(this.codec), Integer.valueOf(this.bitrate)};
    }

    public final InfiniVideoCompileInfo copy(int i, int i2, int i3) {
        return new InfiniVideoCompileInfo(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InfiniVideoCompileInfo) {
            return CheckNpe.checkEqual(((InfiniVideoCompileInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InfiniVideoCompileInfo:%s,%s,%s", LIZ());
    }

    public final int getBitrate() {
        return this.bitrate;
    }

    public final int getCodec() {
        return this.codec;
    }

    public final int getFps() {
        return this.fps;
    }

    public InfiniVideoCompileInfo() {
        this(0, 0, 0);
    }

    public InfiniVideoCompileInfo(int i, int i2, int i3) {
        this.fps = i;
        this.codec = i2;
        this.bitrate = i3;
    }
}
