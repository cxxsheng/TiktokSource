package com.ss.android.ugc.aweme.shortvideo.monitor.downgrade;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SampleMobs {

    @SerializedName("mobs")
    public final ArrayList<String> mobs;

    @SerializedName("sample")
    public final float sample;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.sample), this.mobs};
    }

    public final SampleMobs copy(float f, ArrayList<String> mobs) {
        Intrinsics.checkNotNullParameter(mobs, "mobs");
        return new SampleMobs(f, mobs);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SampleMobs) {
            return CheckNpe.checkEqual(((SampleMobs) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SampleMobs:%s,%s", getObjects());
    }

    public final ArrayList<String> getMobs() {
        return this.mobs;
    }

    public final float getSample() {
        return this.sample;
    }

    public SampleMobs() {
        this(1.0f, new ArrayList());
    }

    public SampleMobs(float f, ArrayList<String> mobs) {
        Intrinsics.checkNotNullParameter(mobs, "mobs");
        this.sample = f;
        this.mobs = mobs;
    }
}
