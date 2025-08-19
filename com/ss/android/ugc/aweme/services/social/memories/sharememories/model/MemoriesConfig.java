package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class MemoriesConfig {
    public final boolean isMemoriesPlayer;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isMemoriesPlayer)};
    }

    public final MemoriesConfig copy(boolean z) {
        return new MemoriesConfig(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MemoriesConfig) {
            return CheckNpe.checkEqual(((MemoriesConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MemoriesConfig:%s", getObjects());
    }

    public final boolean isMemoriesPlayer() {
        return this.isMemoriesPlayer;
    }

    public MemoriesConfig() {
        this(false);
    }

    public MemoriesConfig(boolean z) {
        this.isMemoriesPlayer = z;
    }
}
