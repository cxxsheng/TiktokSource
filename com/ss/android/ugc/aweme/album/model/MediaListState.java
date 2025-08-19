package com.ss.android.ugc.aweme.album.model;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MediaListState implements State {
    public final ArrayList<MyMediaModel> mediaList;
    public final long value;

    private Object[] getObjects() {
        return new Object[]{this.mediaList, Long.valueOf(this.value)};
    }

    public final MediaListState copy(ArrayList<MyMediaModel> mediaList, long j) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        return new MediaListState(mediaList, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaListState) {
            return CheckNpe.checkEqual(((MediaListState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MediaListState:%s,%s", getObjects());
    }

    public final ArrayList<MyMediaModel> getMediaList() {
        return this.mediaList;
    }

    public final long getValue() {
        return this.value;
    }

    public MediaListState(ArrayList<MyMediaModel> mediaList, long j) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        this.mediaList = mediaList;
        this.value = j;
    }
}
