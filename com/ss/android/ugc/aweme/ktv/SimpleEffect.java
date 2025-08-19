package com.ss.android.ugc.aweme.ktv;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SimpleEffect implements Serializable {
    public String defaultColor;
    public final String id;
    public boolean isItalic;
    public final String name;
    public final String path;
    public final String resId;

    public final SimpleEffect copy(String id, String resId, String str, String path, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(resId, "resId");
        Intrinsics.checkNotNullParameter(path, "path");
        return new SimpleEffect(id, resId, str, path, z, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimpleEffect)) {
            return false;
        }
        SimpleEffect simpleEffect = (SimpleEffect) obj;
        return Intrinsics.areEqual(this.id, simpleEffect.id) && Intrinsics.areEqual(this.resId, simpleEffect.resId) && Intrinsics.areEqual(this.name, simpleEffect.name) && Intrinsics.areEqual(this.path, simpleEffect.path) && this.isItalic == simpleEffect.isItalic && Intrinsics.areEqual(this.defaultColor, simpleEffect.defaultColor);
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.resId.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.path.hashCode()) * 31) + (this.isItalic ? 1231 : 1237)) * 31;
        String str2 = this.defaultColor;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleEffect(id=");
        sb.append(this.id);
        sb.append(", resId=");
        sb.append(this.resId);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", isItalic=");
        sb.append(this.isItalic);
        sb.append(", defaultColor=");
        sb.append(this.defaultColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDefaultColor() {
        return this.defaultColor;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getResId() {
        return this.resId;
    }

    public final boolean isItalic() {
        return this.isItalic;
    }

    public final void setDefaultColor(String str) {
        this.defaultColor = str;
    }

    public final void setItalic(boolean z) {
        this.isItalic = z;
    }

    public SimpleEffect(String id, String resId, String str, String path, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(resId, "resId");
        Intrinsics.checkNotNullParameter(path, "path");
        this.id = id;
        this.resId = resId;
        this.name = str;
        this.path = path;
        this.isItalic = z;
        this.defaultColor = str2;
    }
}
