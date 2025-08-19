package com.ss.ugc.android.editor.preview.defaultmaterial.brush.data;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BrushParam {
    public final int base_resolution;
    public List<Float> brush_color;
    public final int brush_hardness;
    public int brush_size;
    public final int brush_size_mode;
    public final int rotation_angle;
    public final List<Float> stroke_circle_color;
    public final boolean stroke_circle_enable;
    public final float stroke_circle_radius;
    public final float stroke_circle_width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.base_resolution), this.brush_color, Integer.valueOf(this.brush_hardness), Integer.valueOf(this.brush_size), Integer.valueOf(this.brush_size_mode), Integer.valueOf(this.rotation_angle), this.stroke_circle_color, Boolean.valueOf(this.stroke_circle_enable), Float.valueOf(this.stroke_circle_radius), Float.valueOf(this.stroke_circle_width)};
    }

    public final BrushParam copy(int i, List<Float> brush_color, int i2, int i3, int i4, int i5, List<Float> stroke_circle_color, boolean z, float f, float f2) {
        Intrinsics.checkNotNullParameter(brush_color, "brush_color");
        Intrinsics.checkNotNullParameter(stroke_circle_color, "stroke_circle_color");
        return new BrushParam(i, brush_color, i2, i3, i4, i5, stroke_circle_color, z, f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BrushParam) {
            return CheckNpe.checkEqual(((BrushParam) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BrushParam:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getBase_resolution() {
        return this.base_resolution;
    }

    public final List<Float> getBrush_color() {
        return this.brush_color;
    }

    public final int getBrush_hardness() {
        return this.brush_hardness;
    }

    public final int getBrush_size() {
        return this.brush_size;
    }

    public final int getBrush_size_mode() {
        return this.brush_size_mode;
    }

    public final int getRotation_angle() {
        return this.rotation_angle;
    }

    public final List<Float> getStroke_circle_color() {
        return this.stroke_circle_color;
    }

    public final boolean getStroke_circle_enable() {
        return this.stroke_circle_enable;
    }

    public final float getStroke_circle_radius() {
        return this.stroke_circle_radius;
    }

    public final float getStroke_circle_width() {
        return this.stroke_circle_width;
    }

    public final void setBrush_size(int i) {
        this.brush_size = i;
    }

    public final void setBrush_color(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.brush_color = list;
    }

    public BrushParam(int i, List<Float> brush_color, int i2, int i3, int i4, int i5, List<Float> stroke_circle_color, boolean z, float f, float f2) {
        Intrinsics.checkNotNullParameter(brush_color, "brush_color");
        Intrinsics.checkNotNullParameter(stroke_circle_color, "stroke_circle_color");
        this.base_resolution = i;
        this.brush_color = brush_color;
        this.brush_hardness = i2;
        this.brush_size = i3;
        this.brush_size_mode = i4;
        this.rotation_angle = i5;
        this.stroke_circle_color = stroke_circle_color;
        this.stroke_circle_enable = z;
        this.stroke_circle_radius = f;
        this.stroke_circle_width = f2;
    }
}
