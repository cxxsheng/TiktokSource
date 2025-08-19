package com.ss.android.ugc.awemepushapi.dynamic;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class PushDynamicShadowInfo implements Serializable {

    @SerializedName("position")
    public ArrayList<Integer> position = new ArrayList<>();

    @SerializedName("size")
    public ArrayList<Integer> size = new ArrayList<>();

    @SerializedName("background_color")
    public String background = "";

    @SerializedName("alpha")
    public Float alpha = Float.valueOf(0.0f);

    public final Float getAlpha() {
        return this.alpha;
    }

    public final String getBackground() {
        return this.background;
    }

    public final ArrayList<Integer> getPosition() {
        return this.position;
    }

    public final ArrayList<Integer> getSize() {
        return this.size;
    }

    public final void setAlpha(Float f) {
        this.alpha = f;
    }

    public final void setBackground(String str) {
        this.background = str;
    }

    public final void setPosition(ArrayList<Integer> arrayList) {
        this.position = arrayList;
    }

    public final void setSize(ArrayList<Integer> arrayList) {
        this.size = arrayList;
    }
}
