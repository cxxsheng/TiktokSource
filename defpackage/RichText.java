package defpackage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RichText implements Serializable {

    @SerializedName("styles")
    public final List<TextStyle> styles;

    @SerializedName("text")
    public final String text;

    private Object[] getObjects() {
        return new Object[]{this.styles, this.text};
    }

    public final RichText copy(List<TextStyle> styles, String text) {
        Intrinsics.checkNotNullParameter(styles, "styles");
        Intrinsics.checkNotNullParameter(text, "text");
        return new RichText(styles, text);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RichText) {
            return CheckNpe.checkEqual(((RichText) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RichText:%s,%s", getObjects());
    }

    public final List<TextStyle> getStyles() {
        return this.styles;
    }

    public final String getText() {
        return this.text;
    }

    public RichText(List<TextStyle> styles, String text) {
        Intrinsics.checkNotNullParameter(styles, "styles");
        Intrinsics.checkNotNullParameter(text, "text");
        this.styles = styles;
        this.text = text;
    }
}
