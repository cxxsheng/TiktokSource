package defpackage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Fill implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final Content content;

    private Object[] getObjects() {
        return new Object[]{this.content};
    }

    public final Fill copy(Content content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new Fill(content);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Fill) {
            return CheckNpe.checkEqual(((Fill) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Fill:%s", getObjects());
    }

    public final Content getContent() {
        return this.content;
    }

    public Fill(Content content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
    }
}
