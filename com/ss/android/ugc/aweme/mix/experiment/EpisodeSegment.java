package com.ss.android.ugc.aweme.mix.experiment;

import X.C1699870uEA;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class EpisodeSegment implements Serializable {
    public static final C1699870uEA Companion = new C1699870uEA();

    @SerializedName("count")
    public int count;

    @SerializedName("max")
    public int max;

    @SerializedName("min")
    public int min;

    public final int getCount() {
        return this.count;
    }

    public final int getMax() {
        return this.max;
    }

    public final int getMin() {
        return this.min;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setMax(int i) {
        this.max = i;
    }

    public final void setMin(int i) {
        this.min = i;
    }
}
