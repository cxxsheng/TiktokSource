package com.ss.android.ugc.aweme.challenge.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes44.dex */
public class Segment {

    @SerializedName("begin")
    public int begin;

    @SerializedName("end")
    public int end;

    public final int LIZ() {
        return this.begin;
    }

    public final int LIZIZ() {
        return this.end;
    }
}
