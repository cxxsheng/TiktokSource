package com.ss.ugc.android.editor.base.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MusicListModel implements Serializable {

    @SerializedName("has_more")
    public final boolean hasMore;
    public final List<MusicItem> list;
    public final int page;
    public final int size;
    public final int total;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.hasMore), Integer.valueOf(this.total), Integer.valueOf(this.page), Integer.valueOf(this.size), this.list};
    }

    public final MusicListModel copy(boolean z, int i, int i2, int i3, List<MusicItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return new MusicListModel(z, i, i2, i3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MusicListModel) {
            return CheckNpe.checkEqual(((MusicListModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MusicListModel:%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<MusicItem> getList() {
        return this.list;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getSize() {
        return this.size;
    }

    public final int getTotal() {
        return this.total;
    }

    public MusicListModel() {
        this(true, 0, 0, 0, CollectionsKt__CollectionsKt.emptyList());
    }

    public MusicListModel(boolean z, int i, int i2, int i3, List<MusicItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.hasMore = z;
        this.total = i;
        this.page = i2;
        this.size = i3;
        this.list = list;
    }
}
