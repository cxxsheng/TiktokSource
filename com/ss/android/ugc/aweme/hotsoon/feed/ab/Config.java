package com.ss.android.ugc.aweme.hotsoon.feed.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Config {

    @SerializedName("count")
    public final int count;

    @SerializedName("type")
    public final int type;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.type), Integer.valueOf(this.count)};
    }

    public final Config copy(int i, int i2) {
        return new Config(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Config) {
            return CheckNpe.checkEqual(((Config) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Config:%s,%s", getObjects());
    }

    public final int getCount() {
        return this.count;
    }

    public final int getType() {
        return this.type;
    }

    public Config() {
        this(1, 6);
    }

    public Config(int i, int i2) {
        this.type = i;
        this.count = i2;
    }
}
