package com.bytedance.ott.cast.entity.diagnosis;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class DiagnoseResult {
    public final ArrayList<DiagnoseInfo> LIZ = new ArrayList<>();
    public final ArrayList<DiagnoseInfo> LIZIZ = new ArrayList<>();

    public final ArrayList<DiagnoseInfo> getDiagnoseInfo() {
        return this.LIZ;
    }

    public final ArrayList<DiagnoseInfo> getSuspiciousNodes() {
        return this.LIZIZ;
    }
}
