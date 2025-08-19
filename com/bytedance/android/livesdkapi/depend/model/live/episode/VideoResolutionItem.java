package com.bytedance.android.livesdkapi.depend.model.live.episode;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VideoResolutionItem {
    public final String LIZ;
    public final String LIZIZ;

    public final String getKey() {
        return this.LIZ;
    }

    public final String getName() {
        return this.LIZIZ;
    }

    public VideoResolutionItem() {
        this(null, null);
    }

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(VideoResolutionItem.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem");
        VideoResolutionItem videoResolutionItem = (VideoResolutionItem) obj;
        if (Intrinsics.areEqual(this.LIZ, videoResolutionItem.LIZ) && Intrinsics.areEqual(this.LIZIZ, videoResolutionItem.LIZIZ)) {
            return true;
        }
        return false;
    }

    public VideoResolutionItem(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
