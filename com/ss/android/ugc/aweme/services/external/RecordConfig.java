package com.ss.android.ugc.aweme.services.external;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes5.dex */
public final class RecordConfig {
    public final boolean isShootPictureOnly;
    public final int maxDurationSeconds;
    public final boolean saveToAlbum;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.maxDurationSeconds), Boolean.valueOf(this.saveToAlbum), Boolean.valueOf(this.isShootPictureOnly)};
    }

    public final RecordConfig copy(int i, boolean z, boolean z2) {
        return new RecordConfig(i, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecordConfig) {
            return CheckNpe.checkEqual(((RecordConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RecordConfig:%s,%s,%s", getObjects());
    }

    public final int getMaxDurationSeconds() {
        return this.maxDurationSeconds;
    }

    public final boolean getSaveToAlbum() {
        return this.saveToAlbum;
    }

    public final boolean isShootPictureOnly() {
        return this.isShootPictureOnly;
    }

    public RecordConfig(int i, boolean z, boolean z2) {
        this.maxDurationSeconds = i;
        this.saveToAlbum = z;
        this.isShootPictureOnly = z2;
    }
}
