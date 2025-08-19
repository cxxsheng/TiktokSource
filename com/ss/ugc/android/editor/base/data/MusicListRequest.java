package com.ss.ugc.android.editor.base.data;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MusicListRequest {
    public final String id;
    public final int pageIndex;
    public final int pageSize;

    private Object[] getObjects() {
        return new Object[]{this.id, Integer.valueOf(this.pageIndex), Integer.valueOf(this.pageSize)};
    }

    public final MusicListRequest copy(String id, int i, int i2) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new MusicListRequest(id, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MusicListRequest) {
            return CheckNpe.checkEqual(((MusicListRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MusicListRequest:%s,%s,%s", getObjects());
    }

    public final String getId() {
        return this.id;
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public MusicListRequest(String id, int i, int i2) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.pageIndex = i;
        this.pageSize = i2;
    }
}
