package com.google.android.material.shape;

/* loaded from: classes43.dex */
public class TriangleEdgeTreatment extends EdgeTreatment {
    public final boolean inside;
    public final float size;

    public TriangleEdgeTreatment(float f, boolean z) {
        this.size = f;
        this.inside = z;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public void getEdgePath(float f, float f2, ShapePath shapePath) {
        float f3;
        float f4 = f / 2.0f;
        shapePath.lineTo(f4 - (this.size * f2), 0.0f);
        if (this.inside) {
            f3 = this.size;
        } else {
            f3 = -this.size;
        }
        shapePath.lineTo(f4, f3 * f2);
        shapePath.lineTo(f4 + (this.size * f2), 0.0f);
        shapePath.lineTo(f, 0.0f);
    }
}
