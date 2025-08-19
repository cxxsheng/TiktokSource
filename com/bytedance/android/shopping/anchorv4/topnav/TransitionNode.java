package com.bytedance.android.shopping.anchorv4.topnav;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class TransitionNode implements Serializable {

    @SerializedName("end")
    public final float end;

    @SerializedName("end_edge")
    public final float endEdge;

    @SerializedName("reverse")
    public final boolean reverse;

    @SerializedName("slice_key")
    public final String sliceKey;

    @SerializedName("start")
    public final float start;

    @SerializedName("start_edge")
    public final float startEdge;

    public final float getEnd() {
        return this.end;
    }

    public final float getEndEdge() {
        return this.endEdge;
    }

    public final boolean getReverse() {
        return this.reverse;
    }

    public final String getSliceKey() {
        return this.sliceKey;
    }

    public final float getStart() {
        return this.start;
    }

    public final float getStartEdge() {
        return this.startEdge;
    }

    public TransitionNode() {
        this(null, false, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public TransitionNode(String str, boolean z, float f, float f2, float f3, float f4) {
        this.sliceKey = str;
        this.reverse = z;
        this.start = f;
        this.end = f2;
        this.startEdge = f3;
        this.endEdge = f4;
    }
}
