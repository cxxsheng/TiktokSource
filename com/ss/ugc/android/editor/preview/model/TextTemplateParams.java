package com.ss.ugc.android.editor.preview.model;

import android.graphics.RectF;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TextTemplateParams {
    public final List<Double> bounding_box;
    public final double duration;
    public final int order_in_layer;
    public final List<Float> position;
    public final double rotation;
    public final List<Double> scale;
    public final float start_time;
    public final List<TextContent> text_list;

    private Object[] getObjects() {
        return new Object[]{this.position, Double.valueOf(this.rotation), this.scale, Integer.valueOf(this.order_in_layer), Float.valueOf(this.start_time), Double.valueOf(this.duration), this.bounding_box, this.text_list};
    }

    public final TextTemplateParams copy(List<Float> position, double d, List<Double> scale, int i, float f, double d2, List<Double> bounding_box, List<TextContent> text_list) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(scale, "scale");
        Intrinsics.checkNotNullParameter(bounding_box, "bounding_box");
        Intrinsics.checkNotNullParameter(text_list, "text_list");
        return new TextTemplateParams(position, d, scale, i, f, d2, bounding_box, text_list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextTemplateParams) {
            return CheckNpe.checkEqual(((TextTemplateParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TextTemplateParams:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final List<Double> getBounding_box() {
        return this.bounding_box;
    }

    public final double getDuration() {
        return this.duration;
    }

    public final int getOrder_in_layer() {
        return this.order_in_layer;
    }

    public final List<Float> getPosition() {
        return this.position;
    }

    public final double getRotation() {
        return this.rotation;
    }

    public final List<Double> getScale() {
        return this.scale;
    }

    public final float getStart_time() {
        return this.start_time;
    }

    public final List<TextContent> getText_list() {
        return this.text_list;
    }

    public final Pair<Float, Float> boundingBox() {
        if (this.bounding_box.size() != 4) {
            return null;
        }
        return new Pair<>(Float.valueOf((float) (this.bounding_box.get(2).doubleValue() - this.bounding_box.get(0).doubleValue())), Float.valueOf((float) (this.bounding_box.get(3).doubleValue() - this.bounding_box.get(1).doubleValue())));
    }

    public final List<RectF> textsBounds() {
        List<TextContent> list = this.text_list;
        ArrayList arrayList = new ArrayList();
        for (TextContent textContent : list) {
            if (textContent.getBounding_box().size() == 4) {
                arrayList.add(new RectF((((float) textContent.getBounding_box().get(0).doubleValue()) / 2.0f) + 0.5f, 0.5f - (((float) textContent.getBounding_box().get(3).doubleValue()) / 2.0f), (((float) textContent.getBounding_box().get(2).doubleValue()) / 2.0f) + 0.5f, 0.5f - (((float) textContent.getBounding_box().get(1).doubleValue()) / 2.0f)));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextTemplateParams() {
        Float fValueOf = Float.valueOf(0.0f);
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf}), 0.0d, CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(0.0d), Double.valueOf(0.0d)}), 0, 0.0f, 0.0d, CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d)}), CollectionsKt__CollectionsKt.listOf((Object[]) new TextContent[]{new TextContent(0, "", 0.0f, 0.0d, CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d)})), new TextContent(0, "", 0.0f, 0.0d, CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d)}))}));
    }

    public final String textContent(int i) {
        if (i >= 0 && i <= this.text_list.size()) {
            for (TextContent textContent : this.text_list) {
                if (textContent.getIndex() == i) {
                    return textContent.getValue();
                }
            }
        }
        return "";
    }

    public TextTemplateParams(List<Float> position, double d, List<Double> scale, int i, float f, double d2, List<Double> bounding_box, List<TextContent> text_list) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(scale, "scale");
        Intrinsics.checkNotNullParameter(bounding_box, "bounding_box");
        Intrinsics.checkNotNullParameter(text_list, "text_list");
        this.position = position;
        this.rotation = d;
        this.scale = scale;
        this.order_in_layer = i;
        this.start_time = f;
        this.duration = d2;
        this.bounding_box = bounding_box;
        this.text_list = text_list;
    }
}
