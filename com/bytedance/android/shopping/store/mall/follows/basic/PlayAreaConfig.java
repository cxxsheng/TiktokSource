package com.bytedance.android.shopping.store.mall.follows.basic;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class PlayAreaConfig {
    public final int endPlay;
    public final int playableHeight;
    public final int startPlay;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.startPlay), Integer.valueOf(this.endPlay), Integer.valueOf(this.playableHeight)};
    }

    public final PlayAreaConfig copy(int i, int i2, int i3) {
        return new PlayAreaConfig(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayAreaConfig) {
            return CheckNpe.checkEqual(((PlayAreaConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PlayAreaConfig:%s,%s,%s", getObjects());
    }

    public final int getEndPlay() {
        return this.endPlay;
    }

    public final int getPlayableHeight() {
        return this.playableHeight;
    }

    public final int getStartPlay() {
        return this.startPlay;
    }

    public PlayAreaConfig(int i, int i2, int i3) {
        this.startPlay = i;
        this.endPlay = i2;
        this.playableHeight = i3;
    }
}
