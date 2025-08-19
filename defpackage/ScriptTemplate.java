package defpackage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ScriptTemplate implements Serializable {

    @SerializedName("children")
    public final List<TextElement> children;

    @SerializedName("root")
    public final Root root;

    @SerializedName("type")
    public final String type;

    private Object[] getObjects() {
        return new Object[]{this.children, this.root, this.type};
    }

    public final ScriptTemplate copy(List<TextElement> children, Root root, String type) {
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(type, "type");
        return new ScriptTemplate(children, root, type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ScriptTemplate) {
            return CheckNpe.checkEqual(((ScriptTemplate) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ScriptTemplate:%s,%s,%s", getObjects());
    }

    public final List<TextElement> getChildren() {
        return this.children;
    }

    public final Root getRoot() {
        return this.root;
    }

    public final String getType() {
        return this.type;
    }

    public ScriptTemplate(List<TextElement> children, Root root, String type) {
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(type, "type");
        this.children = children;
        this.root = root;
        this.type = type;
    }
}
