package com.ss.android.ugc.aweme.commercialize.feed.exp;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LokiButtonClickAreaConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("expand_bottom")
    public int expandBottom;

    @SerializedName("expand_left")
    public int expandLeft;

    @SerializedName("expand_right")
    public int expandRight;

    @SerializedName("expand_top")
    public int expandTop;

    @SerializedName("force_need_hit_ids")
    public boolean forceNeedHitIds;

    @SerializedName("support_ids")
    public List<String> supportComponentIds;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), this.supportComponentIds, Boolean.valueOf(this.forceNeedHitIds), Integer.valueOf(this.expandLeft), Integer.valueOf(this.expandRight), Integer.valueOf(this.expandTop), Integer.valueOf(this.expandBottom)};
    }

    public final LokiButtonClickAreaConfig copy(boolean z, List<String> supportComponentIds, boolean z2, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(supportComponentIds, "supportComponentIds");
        return new LokiButtonClickAreaConfig(z, supportComponentIds, z2, i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LokiButtonClickAreaConfig) {
            return CheckNpe.checkEqual(((LokiButtonClickAreaConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LokiButtonClickAreaConfig:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getExpandBottom() {
        return this.expandBottom;
    }

    public final int getExpandLeft() {
        return this.expandLeft;
    }

    public final int getExpandRight() {
        return this.expandRight;
    }

    public final int getExpandTop() {
        return this.expandTop;
    }

    public final boolean getForceNeedHitIds() {
        return this.forceNeedHitIds;
    }

    public final List<String> getSupportComponentIds() {
        return this.supportComponentIds;
    }

    public LokiButtonClickAreaConfig() {
        this(false, new ArrayList(), true, 0, 0, 0, 0);
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setExpandBottom(int i) {
        this.expandBottom = i;
    }

    public final void setExpandLeft(int i) {
        this.expandLeft = i;
    }

    public final void setExpandRight(int i) {
        this.expandRight = i;
    }

    public final void setExpandTop(int i) {
        this.expandTop = i;
    }

    public final void setForceNeedHitIds(boolean z) {
        this.forceNeedHitIds = z;
    }

    public final void setSupportComponentIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.supportComponentIds = list;
    }

    public LokiButtonClickAreaConfig(boolean z, List<String> supportComponentIds, boolean z2, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(supportComponentIds, "supportComponentIds");
        this.enable = z;
        this.supportComponentIds = supportComponentIds;
        this.forceNeedHitIds = z2;
        this.expandLeft = i;
        this.expandRight = i2;
        this.expandTop = i3;
        this.expandBottom = i4;
    }
}
