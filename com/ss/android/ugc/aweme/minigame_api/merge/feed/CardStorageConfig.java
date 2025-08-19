package com.ss.android.ugc.aweme.minigame_api.merge.feed;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class CardStorageConfig {
    public boolean clearTargetUserTimestamp;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.clearTargetUserTimestamp)};
    }

    public final CardStorageConfig copy(boolean z) {
        return new CardStorageConfig(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CardStorageConfig) {
            return CheckNpe.checkEqual(((CardStorageConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CardStorageConfig:%s", getObjects());
    }

    public final boolean getClearTargetUserTimestamp() {
        return this.clearTargetUserTimestamp;
    }

    public CardStorageConfig() {
        this(true);
    }

    public final void setClearTargetUserTimestamp(boolean z) {
        this.clearTargetUserTimestamp = z;
    }

    public CardStorageConfig(boolean z) {
        this.clearTargetUserTimestamp = z;
    }
}
