package com.bytedance.ies.ugc.aweme.classroom.model;

import X.InterfaceC844280WxT;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LessonCategoryState implements Serializable, InterfaceC844280WxT {
    public final boolean current;
    public final String title;
    public final String uniqueId;
    public final long version;

    private Object[] getObjects() {
        return new Object[]{this.uniqueId, this.title, Long.valueOf(this.version), Boolean.valueOf(this.current)};
    }

    public final LessonCategoryState copy(String uniqueId, String title, long j, boolean z) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(title, "title");
        return new LessonCategoryState(uniqueId, title, j, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LessonCategoryState) {
            return CheckNpe.checkEqual(((LessonCategoryState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LessonCategoryState:%s,%s,%s,%s", getObjects());
    }

    public final boolean getCurrent() {
        return this.current;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // X.InterfaceC844280WxT
    public String getUniqueId() {
        return this.uniqueId;
    }

    public final long getVersion() {
        return this.version;
    }

    public LessonCategoryState() {
        this("", "", -1L, false);
    }

    public LessonCategoryState(String uniqueId, String title, long j, boolean z) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(title, "title");
        this.uniqueId = uniqueId;
        this.title = title;
        this.version = j;
        this.current = z;
    }
}
