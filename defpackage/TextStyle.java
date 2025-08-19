package defpackage;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TextStyle implements Serializable {

    @SerializedName("fill")
    public final Fill fill;

    @SerializedName("font")
    public final Font font;

    @SerializedName("range")
    public final List<Integer> range;

    @SerializedName("shadows")
    public final List<Shadow> shadows;

    @SerializedName("size")
    public final int size;

    @SerializedName("strokes")
    public final List<Stroke> strokes;

    public final TextStyle copy(Fill fill, Font font, List<Integer> range, int i, List<Stroke> list, List<Shadow> list2) {
        Intrinsics.checkNotNullParameter(fill, "fill");
        Intrinsics.checkNotNullParameter(font, "font");
        Intrinsics.checkNotNullParameter(range, "range");
        return new TextStyle(fill, font, range, i, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStyle)) {
            return false;
        }
        TextStyle textStyle = (TextStyle) obj;
        return Intrinsics.areEqual(this.fill, textStyle.fill) && Intrinsics.areEqual(this.font, textStyle.font) && Intrinsics.areEqual(this.range, textStyle.range) && this.size == textStyle.size && Intrinsics.areEqual(this.strokes, textStyle.strokes) && Intrinsics.areEqual(this.shadows, textStyle.shadows);
    }

    public int hashCode() {
        int iHashCode = ((((((this.fill.hashCode() * 31) + this.font.hashCode()) * 31) + this.range.hashCode()) * 31) + this.size) * 31;
        List<Stroke> list = this.strokes;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Shadow> list2 = this.shadows;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStyle(fill=");
        sb.append(this.fill);
        sb.append(", font=");
        sb.append(this.font);
        sb.append(", range=");
        sb.append(this.range);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", strokes=");
        sb.append(this.strokes);
        sb.append(", shadows=");
        sb.append(this.shadows);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Fill getFill() {
        return this.fill;
    }

    public final Font getFont() {
        return this.font;
    }

    public final List<Integer> getRange() {
        return this.range;
    }

    public final List<Shadow> getShadows() {
        return this.shadows;
    }

    public final int getSize() {
        return this.size;
    }

    public final List<Stroke> getStrokes() {
        return this.strokes;
    }

    public TextStyle(Fill fill, Font font, List<Integer> range, int i, List<Stroke> list, List<Shadow> list2) {
        Intrinsics.checkNotNullParameter(fill, "fill");
        Intrinsics.checkNotNullParameter(font, "font");
        Intrinsics.checkNotNullParameter(range, "range");
        this.fill = fill;
        this.font = font;
        this.range = range;
        this.size = i;
        this.strokes = list;
        this.shadows = list2;
    }
}
