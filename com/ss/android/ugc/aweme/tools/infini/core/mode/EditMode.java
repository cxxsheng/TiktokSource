package com.ss.android.ugc.aweme.tools.infini.core.mode;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class EditMode {

    public static final class Unknown extends EditMode {
        static {
            new Unknown();
        }

        @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.EditMode
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Unknown);
        }

        public final int hashCode() {
            return -1688642727;
        }

        @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.EditMode
        public final String toString() {
            return "Unknown";
        }
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public static final class Images extends EditMode {
        public Images(CreationData creationData) {
            Intrinsics.checkNotNullParameter(creationData, "creationData");
        }
    }

    public static final class LivePhoto extends EditMode {
        public LivePhoto(CreationData creationData) {
            Intrinsics.checkNotNullParameter(creationData, "creationData");
        }
    }

    public static final class SingleImage extends EditMode {
        public SingleImage(CreationData creationData) {
            Intrinsics.checkNotNullParameter(creationData, "creationData");
        }
    }

    public static final class SingleVideo extends EditMode {
        public SingleVideo(CreationData creationData) {
            Intrinsics.checkNotNullParameter(creationData, "creationData");
        }
    }

    public static final class Slides extends EditMode {
        public Slides(CreationData creationData) {
            Intrinsics.checkNotNullParameter(creationData, "creationData");
        }
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return true;
    }
}
