package com.ss.android.ugc.aweme.discover.commodity.absettings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class VerifyConfig {

    @SerializedName("inhouse_enable")
    public final int inhouseEnable;

    @SerializedName("prompt_enable")
    public final int promptEnable;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.inhouseEnable), Integer.valueOf(this.promptEnable)};
    }

    public final VerifyConfig copy(int i, int i2) {
        return new VerifyConfig(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VerifyConfig) {
            return CheckNpe.checkEqual(((VerifyConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VerifyConfig:%s,%s", getObjects());
    }

    public final int getInhouseEnable() {
        return this.inhouseEnable;
    }

    public final int getPromptEnable() {
        return this.promptEnable;
    }

    public VerifyConfig() {
        this(1, 0);
    }

    public VerifyConfig(int i, int i2) {
        this.inhouseEnable = i;
        this.promptEnable = i2;
    }
}
