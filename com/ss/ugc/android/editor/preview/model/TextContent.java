package com.ss.ugc.android.editor.preview.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TextContent {
    public final List<Double> bounding_box;
    public final double duration;
    public final int index;
    public final float start_time;
    public final String value;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.index), this.value, Float.valueOf(this.start_time), Double.valueOf(this.duration), this.bounding_box};
    }

    public final TextContent copy(int i, String value, float f, double d, List<Double> bounding_box) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(bounding_box, "bounding_box");
        return new TextContent(i, value, f, d, bounding_box);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextContent) {
            return CheckNpe.checkEqual(((TextContent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TextContent:%s,%s,%s,%s,%s", getObjects());
    }

    public final List<Double> getBounding_box() {
        return this.bounding_box;
    }

    public final double getDuration() {
        return this.duration;
    }

    public final int getIndex() {
        return this.index;
    }

    public final float getStart_time() {
        return this.start_time;
    }

    public final String getValue() {
        return this.value;
    }

    public TextContent() {
        this(0, "", 0.0f, 0.0d, CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d)}));
    }

    public TextContent(int i, String value, float f, double d, List<Double> bounding_box) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(bounding_box, "bounding_box");
        this.index = i;
        this.value = value;
        this.start_time = f;
        this.duration = d;
        this.bounding_box = bounding_box;
    }
}
