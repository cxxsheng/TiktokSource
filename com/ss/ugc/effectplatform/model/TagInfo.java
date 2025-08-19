package com.ss.ugc.effectplatform.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TagInfo implements Serializable {
    public final String tag;

    private Object[] getObjects() {
        return new Object[]{this.tag};
    }

    public final TagInfo copy(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new TagInfo(tag);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TagInfo) {
            return CheckNpe.checkEqual(((TagInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TagInfo:%s", getObjects());
    }

    public final String getTag() {
        return this.tag;
    }

    public TagInfo(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
    }
}
