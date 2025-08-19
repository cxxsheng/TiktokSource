package com.ss.android.ugc.aweme.feed.danmaku.ab;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class DanmakuPriority {
    public final int priority;
    public final int type;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.type), Integer.valueOf(this.priority)};
    }

    public final DanmakuPriority copy(int i, int i2) {
        return new DanmakuPriority(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DanmakuPriority) {
            return CheckNpe.checkEqual(((DanmakuPriority) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DanmakuPriority:%s,%s", getObjects());
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getType() {
        return this.type;
    }

    public DanmakuPriority(int i, int i2) {
        this.type = i;
        this.priority = i2;
    }
}
