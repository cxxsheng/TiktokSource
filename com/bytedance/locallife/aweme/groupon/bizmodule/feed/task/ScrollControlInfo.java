package com.bytedance.locallife.aweme.groupon.bizmodule.feed.task;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class ScrollControlInfo {

    @SerializedName("top_card_idx")
    public final int topCardIdx;

    @SerializedName("top_card_type")
    public final int topCardType;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.topCardIdx), Integer.valueOf(this.topCardType)};
    }

    public final ScrollControlInfo copy(int i, int i2) {
        return new ScrollControlInfo(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ScrollControlInfo) {
            return CheckNpe.checkEqual(((ScrollControlInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ScrollControlInfo:%s,%s", getObjects());
    }

    public final int getTopCardIdx() {
        return this.topCardIdx;
    }

    public final int getTopCardType() {
        return this.topCardType;
    }

    public ScrollControlInfo() {
        this(-1, -1);
    }

    public ScrollControlInfo(int i, int i2) {
        this.topCardIdx = i;
        this.topCardType = i2;
    }
}
