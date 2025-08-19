package com.ss.ugc.android.editor.base.data;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MusicCollection implements Serializable {
    public final String id;
    public final String name;

    private Object[] getObjects() {
        return new Object[]{this.id, this.name};
    }

    public final MusicCollection copy(String id, String name) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        return new MusicCollection(id, name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MusicCollection) {
            return CheckNpe.checkEqual(((MusicCollection) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MusicCollection:%s,%s", getObjects());
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public MusicCollection(String id, String name) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = id;
        this.name = name;
    }
}
