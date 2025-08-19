package com.ss.android.ugc.aweme.minigame_api.merge.feed;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes44.dex */
public final class CardShowConfig {
    public boolean showDisableAd;
    public boolean showDisableCustomCard;
    public int showNum;
    public int showPage;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.showPage), Integer.valueOf(this.showNum), Boolean.valueOf(this.showDisableAd), Boolean.valueOf(this.showDisableCustomCard)};
    }

    public final CardShowConfig copy(int i, int i2, boolean z, boolean z2) {
        return new CardShowConfig(i, i2, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CardShowConfig) {
            return CheckNpe.checkEqual(((CardShowConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CardShowConfig:%s,%s,%s,%s", getObjects());
    }

    public final boolean getShowDisableAd() {
        return this.showDisableAd;
    }

    public final boolean getShowDisableCustomCard() {
        return this.showDisableCustomCard;
    }

    public final int getShowNum() {
        return this.showNum;
    }

    public final int getShowPage() {
        return this.showPage;
    }

    public CardShowConfig() {
        this(3, 3, true, true);
    }

    public final void setShowDisableAd(boolean z) {
        this.showDisableAd = z;
    }

    public final void setShowDisableCustomCard(boolean z) {
        this.showDisableCustomCard = z;
    }

    public final void setShowNum(int i) {
        this.showNum = i;
    }

    public final void setShowPage(int i) {
        this.showPage = i;
    }

    public CardShowConfig(int i, int i2, boolean z, boolean z2) {
        this.showPage = i;
        this.showNum = i2;
        this.showDisableAd = z;
        this.showDisableCustomCard = z2;
    }
}
