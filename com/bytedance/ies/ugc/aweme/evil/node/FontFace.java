package com.bytedance.ies.ugc.aweme.evil.node;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FontFace {
    public final String name;
    public final List<FontResource> src;

    private Object[] getObjects() {
        return new Object[]{this.name, this.src};
    }

    public final FontFace copy(String name, List<FontResource> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new FontFace(name, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FontFace) {
            return CheckNpe.checkEqual(((FontFace) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FontFace:%s,%s", getObjects());
    }

    public final String getName() {
        return this.name;
    }

    public final List<FontResource> getSrc() {
        return this.src;
    }

    public FontFace() {
        this("", null);
    }

    public FontFace(String name, List<FontResource> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.src = list;
    }
}
