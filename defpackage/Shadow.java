package defpackage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Shadow implements Serializable {

    @SerializedName("angle")
    public final int angle;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final Content content;

    @SerializedName("diffuse")
    public final int diffuse;

    @SerializedName("distance")
    public final int distance;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.angle), this.content, Integer.valueOf(this.diffuse), Integer.valueOf(this.distance)};
    }

    public final Shadow copy(int i, Content content, int i2, int i3) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new Shadow(i, content, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Shadow) {
            return CheckNpe.checkEqual(((Shadow) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Shadow:%s,%s,%s,%s", getObjects());
    }

    public final int getAngle() {
        return this.angle;
    }

    public final Content getContent() {
        return this.content;
    }

    public final int getDiffuse() {
        return this.diffuse;
    }

    public final int getDistance() {
        return this.distance;
    }

    public Shadow(int i, Content content, int i2, int i3) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.angle = i;
        this.content = content;
        this.diffuse = i2;
        this.distance = i3;
    }
}
