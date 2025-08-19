package com.ss.android.ugc.aweme.dependence.beauty.data;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BeautifyTag {
    public final String tag;
    public final float value;

    private Object[] getObjects() {
        return new Object[]{this.tag, Float.valueOf(this.value)};
    }

    public final BeautifyTag copy(String tag, float f) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new BeautifyTag(tag, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BeautifyTag) {
            return CheckNpe.checkEqual(((BeautifyTag) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BeautifyTag:%s,%s", getObjects());
    }

    public final String getTag() {
        return this.tag;
    }

    public final float getValue() {
        return this.value;
    }

    public BeautifyTag() {
        this("", 0.0f);
    }

    public BeautifyTag(String tag, float f) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
        this.value = f;
    }
}
