package com.ss.android.ugc.aweme.applet.publish;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SyncToAweme implements Serializable {

    @SerializedName("can_sync_to_aweme")
    public final boolean canSyncToAweme;

    @SerializedName("is_sync_to_aweme")
    public final boolean isSynctoAweme;

    @SerializedName("no_sync_to_aweme_reason")
    public final String noSyncToAwemeReason;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.isSynctoAweme), Boolean.valueOf(this.canSyncToAweme), this.noSyncToAwemeReason};
    }

    public final SyncToAweme copy(boolean z, boolean z2, String noSyncToAwemeReason) {
        Intrinsics.checkNotNullParameter(noSyncToAwemeReason, "noSyncToAwemeReason");
        return new SyncToAweme(z, z2, noSyncToAwemeReason);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SyncToAweme) {
            return CheckNpe.checkEqual(((SyncToAweme) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SyncToAweme:%s,%s,%s", LIZ());
    }

    public final boolean getCanSyncToAweme() {
        return this.canSyncToAweme;
    }

    public final String getNoSyncToAwemeReason() {
        return this.noSyncToAwemeReason;
    }

    public final boolean isSynctoAweme() {
        return this.isSynctoAweme;
    }

    public SyncToAweme() {
        this(false, false, "");
    }

    public SyncToAweme(boolean z, boolean z2, String noSyncToAwemeReason) {
        Intrinsics.checkNotNullParameter(noSyncToAwemeReason, "noSyncToAwemeReason");
        this.isSynctoAweme = z;
        this.canSyncToAweme = z2;
        this.noSyncToAwemeReason = noSyncToAwemeReason;
    }
}
