package defpackage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Stroke implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final Content content;

    @SerializedName("width")
    public final double width;

    private Object[] getObjects() {
        return new Object[]{this.content, Double.valueOf(this.width)};
    }

    public final Stroke copy(Content content, double d) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new Stroke(content, d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Stroke) {
            return CheckNpe.checkEqual(((Stroke) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Stroke:%s,%s", getObjects());
    }

    public final Content getContent() {
        return this.content;
    }

    public final double getWidth() {
        return this.width;
    }

    public Stroke(Content content, double d) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
        this.width = d;
    }
}
