package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class AnchorTypeConfig {

    @SerializedName("app")
    public final int appOpen;

    @SerializedName("poi")
    public final int poiOpen;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.appOpen), Integer.valueOf(this.poiOpen)};
    }

    public final AnchorTypeConfig copy(int i, int i2) {
        return new AnchorTypeConfig(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnchorTypeConfig) {
            return CheckNpe.checkEqual(((AnchorTypeConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AnchorTypeConfig:%s,%s", getObjects());
    }

    public final int getAppOpen() {
        return this.appOpen;
    }

    public final int getPoiOpen() {
        return this.poiOpen;
    }

    public AnchorTypeConfig() {
        this(1, 1);
    }

    public AnchorTypeConfig(int i, int i2) {
        this.appOpen = i;
        this.poiOpen = i2;
    }
}
