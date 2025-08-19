package com.ss.android.ugc.aweme.minigame_api.merge.feed;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes44.dex */
public final class CardExpireTimeConfig {
    public int endHour;
    public boolean expireCtr;
    public int startHour;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.expireCtr), Integer.valueOf(this.startHour), Integer.valueOf(this.endHour)};
    }

    public final CardExpireTimeConfig copy(boolean z, int i, int i2) {
        return new CardExpireTimeConfig(z, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CardExpireTimeConfig) {
            return CheckNpe.checkEqual(((CardExpireTimeConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CardExpireTimeConfig:%s,%s,%s", getObjects());
    }

    public final int getEndHour() {
        return this.endHour;
    }

    public final boolean getExpireCtr() {
        return this.expireCtr;
    }

    public final int getStartHour() {
        return this.startHour;
    }

    public CardExpireTimeConfig() {
        this(true, 0, 7);
    }

    public final void setEndHour(int i) {
        this.endHour = i;
    }

    public final void setExpireCtr(boolean z) {
        this.expireCtr = z;
    }

    public final void setStartHour(int i) {
        this.startHour = i;
    }

    public CardExpireTimeConfig(boolean z, int i, int i2) {
        this.expireCtr = z;
        this.startHour = i;
        this.endHour = i2;
    }
}
