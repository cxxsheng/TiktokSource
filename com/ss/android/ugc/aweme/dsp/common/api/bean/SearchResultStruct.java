package com.ss.android.ugc.aweme.dsp.common.api.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SearchResultStruct {
    public final MDMediaStruct media;
    public NetTrack track;

    public final SearchResultStruct copy(MDMediaStruct mDMediaStruct) {
        return new SearchResultStruct(mDMediaStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SearchResultStruct) && Intrinsics.areEqual(this.media, ((SearchResultStruct) obj).media);
    }

    public int hashCode() {
        MDMediaStruct mDMediaStruct = this.media;
        if (mDMediaStruct == null) {
            return 0;
        }
        return mDMediaStruct.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchResultStruct(media=");
        sb.append(this.media);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MDMediaStruct getMedia() {
        return this.media;
    }

    public final NetTrack getTrack() {
        return this.track;
    }

    public SearchResultStruct() {
        this(null);
    }

    public final void setTrack(NetTrack netTrack) {
        this.track = netTrack;
    }

    public SearchResultStruct(MDMediaStruct mDMediaStruct) {
        this.media = mDMediaStruct;
    }
}
