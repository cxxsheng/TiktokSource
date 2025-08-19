package com.ss.ugc.android.editor.base.data;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MusicCollectionModel implements Serializable {
    public final List<MusicCollection> collections;

    private Object[] getObjects() {
        return new Object[]{this.collections};
    }

    public final MusicCollectionModel copy(List<MusicCollection> collections) {
        Intrinsics.checkNotNullParameter(collections, "collections");
        return new MusicCollectionModel(collections);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MusicCollectionModel) {
            return CheckNpe.checkEqual(((MusicCollectionModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MusicCollectionModel:%s", getObjects());
    }

    public final List<MusicCollection> getCollections() {
        return this.collections;
    }

    public MusicCollectionModel() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public MusicCollectionModel(List<MusicCollection> collections) {
        Intrinsics.checkNotNullParameter(collections, "collections");
        this.collections = collections;
    }
}
