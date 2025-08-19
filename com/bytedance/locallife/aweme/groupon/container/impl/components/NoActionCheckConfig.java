package com.bytedance.locallife.aweme.groupon.container.impl.components;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class NoActionCheckConfig {

    @SerializedName("seconds")
    public final int seconds;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.seconds)};
    }

    public final NoActionCheckConfig copy(int i) {
        return new NoActionCheckConfig(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NoActionCheckConfig) {
            return CheckNpe.checkEqual(((NoActionCheckConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NoActionCheckConfig:%s", getObjects());
    }

    public final int getSeconds() {
        return this.seconds;
    }

    public NoActionCheckConfig() {
        this(0);
    }

    public NoActionCheckConfig(int i) {
        this.seconds = i;
    }
}
