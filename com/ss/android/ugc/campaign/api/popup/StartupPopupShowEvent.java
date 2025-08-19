package com.ss.android.ugc.campaign.api.popup;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class StartupPopupShowEvent {
    public final boolean hasShow;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.hasShow)};
    }

    public final StartupPopupShowEvent copy(boolean z) {
        return new StartupPopupShowEvent(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StartupPopupShowEvent) {
            return CheckNpe.checkEqual(((StartupPopupShowEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StartupPopupShowEvent:%s", getObjects());
    }

    public final boolean getHasShow() {
        return this.hasShow;
    }

    public StartupPopupShowEvent() {
        this(false);
    }

    public StartupPopupShowEvent(boolean z) {
        this.hasShow = z;
    }
}
