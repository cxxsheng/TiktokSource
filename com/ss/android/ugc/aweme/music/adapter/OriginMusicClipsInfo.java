package com.ss.android.ugc.aweme.music.adapter;

import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class OriginMusicClipsInfo {
    public final int count;
    public final MDMediaStruct mediaStruct;

    private Object[] getObjects() {
        return new Object[]{this.mediaStruct, Integer.valueOf(this.count)};
    }

    public final OriginMusicClipsInfo copy(MDMediaStruct mediaStruct, int i) {
        Intrinsics.checkNotNullParameter(mediaStruct, "mediaStruct");
        return new OriginMusicClipsInfo(mediaStruct, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OriginMusicClipsInfo) {
            return CheckNpe.checkEqual(((OriginMusicClipsInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OriginMusicClipsInfo:%s,%s", getObjects());
    }

    public final int getCount() {
        return this.count;
    }

    public final MDMediaStruct getMediaStruct() {
        return this.mediaStruct;
    }

    public OriginMusicClipsInfo(MDMediaStruct mediaStruct, int i) {
        Intrinsics.checkNotNullParameter(mediaStruct, "mediaStruct");
        this.mediaStruct = mediaStruct;
        this.count = i;
    }
}
