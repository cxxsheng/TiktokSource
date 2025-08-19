package com.ss.android.ugc.aweme.publish;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes10.dex */
public final class SkipExtractCoverConfig {

    @SerializedName("is_open")
    public final boolean isOpen;

    @SerializedName("multi_video_switch")
    public final boolean multiVideoSwitch;

    @SerializedName("mv_switch")
    public final boolean mvSwitch;

    @SerializedName("other_type_switch")
    public final boolean otherTypeSwitch;

    @SerializedName("single_image_switch")
    public final boolean singleImageSwitch;

    @SerializedName("support_ve")
    public final boolean supportVe;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isOpen), Boolean.valueOf(this.singleImageSwitch), Boolean.valueOf(this.multiVideoSwitch), Boolean.valueOf(this.mvSwitch), Boolean.valueOf(this.otherTypeSwitch), Boolean.valueOf(this.supportVe)};
    }

    public final SkipExtractCoverConfig copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        return new SkipExtractCoverConfig(z, z2, z3, z4, z5, z6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SkipExtractCoverConfig) {
            return CheckNpe.checkEqual(((SkipExtractCoverConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SkipExtractCoverConfig:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getMultiVideoSwitch() {
        return this.multiVideoSwitch;
    }

    public final boolean getMvSwitch() {
        return this.mvSwitch;
    }

    public final boolean getOtherTypeSwitch() {
        return this.otherTypeSwitch;
    }

    public final boolean getSingleImageSwitch() {
        return this.singleImageSwitch;
    }

    public final boolean getSupportVe() {
        return this.supportVe;
    }

    public final boolean isOpen() {
        return this.isOpen;
    }

    public SkipExtractCoverConfig() {
        this(false, false, false, false, false, false);
    }

    public SkipExtractCoverConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.isOpen = z;
        this.singleImageSwitch = z2;
        this.multiVideoSwitch = z3;
        this.mvSwitch = z4;
        this.otherTypeSwitch = z5;
        this.supportVe = z6;
    }
}
