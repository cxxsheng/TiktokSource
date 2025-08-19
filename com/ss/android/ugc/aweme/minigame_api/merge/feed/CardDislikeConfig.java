package com.ss.android.ugc.aweme.minigame_api.merge.feed;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes44.dex */
public final class CardDislikeConfig {
    public int disableCurrentShowCardCount;
    public boolean disableCurrentShowCardCtr;
    public int disableShowCardDislikeCountCount;
    public boolean disableShowCardDislikeCountCtr;
    public boolean disableShowCardDislikeCtr;
    public int disableShowCardSevenDayDislikeCount;
    public boolean disableShowCardSevenDayDislikeCtr;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.disableCurrentShowCardCtr), Integer.valueOf(this.disableCurrentShowCardCount), Boolean.valueOf(this.disableShowCardDislikeCtr), Boolean.valueOf(this.disableShowCardSevenDayDislikeCtr), Integer.valueOf(this.disableShowCardSevenDayDislikeCount), Boolean.valueOf(this.disableShowCardDislikeCountCtr), Integer.valueOf(this.disableShowCardDislikeCountCount)};
    }

    public final CardDislikeConfig copy(boolean z, int i, boolean z2, boolean z3, int i2, boolean z4, int i3) {
        return new CardDislikeConfig(z, i, z2, z3, i2, z4, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CardDislikeConfig) {
            return CheckNpe.checkEqual(((CardDislikeConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CardDislikeConfig:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getDisableCurrentShowCardCount() {
        return this.disableCurrentShowCardCount;
    }

    public final boolean getDisableCurrentShowCardCtr() {
        return this.disableCurrentShowCardCtr;
    }

    public final int getDisableShowCardDislikeCountCount() {
        return this.disableShowCardDislikeCountCount;
    }

    public final boolean getDisableShowCardDislikeCountCtr() {
        return this.disableShowCardDislikeCountCtr;
    }

    public final boolean getDisableShowCardDislikeCtr() {
        return this.disableShowCardDislikeCtr;
    }

    public final int getDisableShowCardSevenDayDislikeCount() {
        return this.disableShowCardSevenDayDislikeCount;
    }

    public final boolean getDisableShowCardSevenDayDislikeCtr() {
        return this.disableShowCardSevenDayDislikeCtr;
    }

    public CardDislikeConfig() {
        this(true, 2, true, true, 3, true, 5);
    }

    public final void setDisableCurrentShowCardCount(int i) {
        this.disableCurrentShowCardCount = i;
    }

    public final void setDisableCurrentShowCardCtr(boolean z) {
        this.disableCurrentShowCardCtr = z;
    }

    public final void setDisableShowCardDislikeCountCount(int i) {
        this.disableShowCardDislikeCountCount = i;
    }

    public final void setDisableShowCardDislikeCountCtr(boolean z) {
        this.disableShowCardDislikeCountCtr = z;
    }

    public final void setDisableShowCardDislikeCtr(boolean z) {
        this.disableShowCardDislikeCtr = z;
    }

    public final void setDisableShowCardSevenDayDislikeCount(int i) {
        this.disableShowCardSevenDayDislikeCount = i;
    }

    public final void setDisableShowCardSevenDayDislikeCtr(boolean z) {
        this.disableShowCardSevenDayDislikeCtr = z;
    }

    public CardDislikeConfig(boolean z, int i, boolean z2, boolean z3, int i2, boolean z4, int i3) {
        this.disableCurrentShowCardCtr = z;
        this.disableCurrentShowCardCount = i;
        this.disableShowCardDislikeCtr = z2;
        this.disableShowCardSevenDayDislikeCtr = z3;
        this.disableShowCardSevenDayDislikeCount = i2;
        this.disableShowCardDislikeCountCtr = z4;
        this.disableShowCardDislikeCountCount = i3;
    }
}
