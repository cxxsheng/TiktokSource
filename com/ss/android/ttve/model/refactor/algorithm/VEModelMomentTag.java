package com.ss.android.ttve.model.refactor.algorithm;

import java.io.Serializable;

/* loaded from: classes.dex */
public class VEModelMomentTag implements Serializable {
    public float confidence;
    public String name;
    public long tag_id;
    public int type;

    public VEModelMomentTag() {
    }

    public VEModelMomentTag(long j, String str, int i, float f) {
        this.tag_id = j;
        this.name = str;
        this.type = i;
        this.confidence = f;
    }
}
