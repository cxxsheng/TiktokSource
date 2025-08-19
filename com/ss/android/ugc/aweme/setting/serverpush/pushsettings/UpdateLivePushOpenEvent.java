package com.ss.android.ugc.aweme.setting.serverpush.pushsettings;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class UpdateLivePushOpenEvent {
    public final boolean isLivePushOpen;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isLivePushOpen)};
    }

    public final UpdateLivePushOpenEvent copy(boolean z) {
        return new UpdateLivePushOpenEvent(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UpdateLivePushOpenEvent) {
            return CheckNpe.checkEqual(((UpdateLivePushOpenEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UpdateLivePushOpenEvent:%s", getObjects());
    }

    public final boolean isLivePushOpen() {
        return this.isLivePushOpen;
    }

    public UpdateLivePushOpenEvent(boolean z) {
        this.isLivePushOpen = z;
    }
}
