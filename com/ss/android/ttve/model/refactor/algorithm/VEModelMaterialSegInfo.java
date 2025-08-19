package com.ss.android.ttve.model.refactor.algorithm;

import java.io.Serializable;

/* loaded from: classes53.dex */
public class VEModelMaterialSegInfo implements Serializable {
    public VEModelMomentBoundingBox clip;
    public float end_time;
    public String fragment_id;
    public int material_id;
    public float start_time;

    public VEModelMaterialSegInfo(int i, float f, float f2, String str, VEModelMomentBoundingBox vEModelMomentBoundingBox) {
        this.material_id = i;
        this.start_time = f;
        this.end_time = f2;
        this.fragment_id = str;
        this.clip = vEModelMomentBoundingBox;
    }
}
