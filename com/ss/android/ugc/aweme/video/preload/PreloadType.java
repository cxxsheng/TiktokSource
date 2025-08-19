package com.ss.android.ugc.aweme.video.preload;

import com.ss.android.ugc.playerkit.model.ExCacheDir;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class PreloadType {
    public final ExCacheDir LIZ;

    public static final class Normal extends PreloadType {
        public static final Normal INSTANCE = new Normal();

        public Normal() {
            super(ExCacheDir.Normal);
        }
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public PreloadType(ExCacheDir exCacheDir) {
        this.LIZ = exCacheDir;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.video.preload.PreloadType");
        if (this.LIZ == ((PreloadType) obj).LIZ) {
            return true;
        }
        return false;
    }
}
