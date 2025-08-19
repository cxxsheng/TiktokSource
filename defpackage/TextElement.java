package defpackage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class TextElement implements Serializable {

    @SerializedName("anims")
    public final List<String> anims;

    @SerializedName("duration")
    public final double duration;

    @SerializedName("layout_params")
    public final LayoutParams layoutParams;

    @SerializedName("lineFeedKind")
    public final int lineFeedKind;

    @SerializedName("name")
    public final String name;

    @SerializedName("order_in_layer")
    public final int orderInLayer;

    @SerializedName("position")
    public final List<Double> position;

    @SerializedName("rotation")
    public final List<Double> rotation;

    @SerializedName("scale")
    public final List<Double> scale;

    @SerializedName("start_time")
    public final double startTime;

    @SerializedName("text_params")
    public final TextParams textParams;

    @SerializedName("type")
    public final String type;

    @SerializedName("visible")
    public final boolean visible;

    private Object[] getObjects() {
        return new Object[]{this.anims, Double.valueOf(this.duration), this.layoutParams, Integer.valueOf(this.lineFeedKind), this.name, Integer.valueOf(this.orderInLayer), this.position, this.rotation, this.scale, Double.valueOf(this.startTime), this.textParams, this.type, Boolean.valueOf(this.visible)};
    }

    public final TextElement copy(List<String> anims, double d, LayoutParams layoutParams, int i, String name, int i2, List<Double> position, List<Double> rotation, List<Double> scale, double d2, TextParams textParams, String type, boolean z) {
        Intrinsics.checkNotNullParameter(anims, "anims");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(scale, "scale");
        Intrinsics.checkNotNullParameter(textParams, "textParams");
        Intrinsics.checkNotNullParameter(type, "type");
        return new TextElement(anims, d, layoutParams, i, name, i2, position, rotation, scale, d2, textParams, type, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextElement) {
            return CheckNpe.checkEqual(((TextElement) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TextElement:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final List<String> getAnims() {
        return this.anims;
    }

    public final double getDuration() {
        return this.duration;
    }

    public final LayoutParams getLayoutParams() {
        return this.layoutParams;
    }

    public final int getLineFeedKind() {
        return this.lineFeedKind;
    }

    public final String getName() {
        return this.name;
    }

    public final int getOrderInLayer() {
        return this.orderInLayer;
    }

    public final List<Double> getPosition() {
        return this.position;
    }

    public final List<Double> getRotation() {
        return this.rotation;
    }

    public final List<Double> getScale() {
        return this.scale;
    }

    public final double getStartTime() {
        return this.startTime;
    }

    public final TextParams getTextParams() {
        return this.textParams;
    }

    public final String getType() {
        return this.type;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public TextElement(List<String> anims, double d, LayoutParams layoutParams, int i, String name, int i2, List<Double> position, List<Double> rotation, List<Double> scale, double d2, TextParams textParams, String type, boolean z) {
        Intrinsics.checkNotNullParameter(anims, "anims");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(scale, "scale");
        Intrinsics.checkNotNullParameter(textParams, "textParams");
        Intrinsics.checkNotNullParameter(type, "type");
        this.anims = anims;
        this.duration = d;
        this.layoutParams = layoutParams;
        this.lineFeedKind = i;
        this.name = name;
        this.orderInLayer = i2;
        this.position = position;
        this.rotation = rotation;
        this.scale = scale;
        this.startTime = d2;
        this.textParams = textParams;
        this.type = type;
        this.visible = z;
    }
}
