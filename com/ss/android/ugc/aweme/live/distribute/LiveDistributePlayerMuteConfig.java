package com.ss.android.ugc.aweme.live.distribute;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes16.dex */
public final class LiveDistributePlayerMuteConfig {
    public final boolean enable;
    public final int locate;
    public final int margin;
    public final int size;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.size), Integer.valueOf(this.margin), Integer.valueOf(this.locate)};
    }

    public final LiveDistributePlayerMuteConfig copy(boolean z, int i, int i2, int i3) {
        return new LiveDistributePlayerMuteConfig(z, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveDistributePlayerMuteConfig) {
            return CheckNpe.checkEqual(((LiveDistributePlayerMuteConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveDistributePlayerMuteConfig:%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getLocate() {
        return this.locate;
    }

    public final int getMargin() {
        return this.margin;
    }

    public final int getSize() {
        return this.size;
    }

    public LiveDistributePlayerMuteConfig(boolean z, int i, int i2, int i3) {
        this.enable = z;
        this.size = i;
        this.margin = i2;
        this.locate = i3;
    }
}
