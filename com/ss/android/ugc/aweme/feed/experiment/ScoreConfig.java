package com.ss.android.ugc.aweme.feed.experiment;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes33.dex */
public final class ScoreConfig {
    public final boolean enable;
    public final boolean preventPlayerReSize;
    public final double scoreLimit;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Double.valueOf(this.scoreLimit), Boolean.valueOf(this.preventPlayerReSize)};
    }

    public final ScoreConfig copy(boolean z, double d, boolean z2) {
        return new ScoreConfig(z, d, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ScoreConfig) {
            return CheckNpe.checkEqual(((ScoreConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ScoreConfig:%s,%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getPreventPlayerReSize() {
        return this.preventPlayerReSize;
    }

    public final double getScoreLimit() {
        return this.scoreLimit;
    }

    public ScoreConfig() {
        this(false, 0.0d, false);
    }

    public ScoreConfig(boolean z, double d, boolean z2) {
        this.enable = z;
        this.scoreLimit = d;
        this.preventPlayerReSize = z2;
    }
}
