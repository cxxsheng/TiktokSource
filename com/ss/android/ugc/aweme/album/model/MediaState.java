package com.ss.android.ugc.aweme.album.model;

import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MediaState implements State {
    public final MyMediaModel media;
    public final long value;

    public final MediaState copy(MyMediaModel myMediaModel, long j) {
        return new MediaState(myMediaModel, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaState)) {
            return false;
        }
        MediaState mediaState = (MediaState) obj;
        return Intrinsics.areEqual(this.media, mediaState.media) && this.value == mediaState.value;
    }

    public int hashCode() {
        MyMediaModel myMediaModel = this.media;
        int iHashCode = myMediaModel == null ? 0 : myMediaModel.hashCode();
        long j = this.value;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaState(media=");
        sb.append(this.media);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MyMediaModel getMedia() {
        return this.media;
    }

    public final long getValue() {
        return this.value;
    }

    public MediaState(MyMediaModel myMediaModel, long j) {
        this.media = myMediaModel;
        this.value = j;
    }
}
