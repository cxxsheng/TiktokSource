package com.ss.android.ugc.aweme.scheduler;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class ForceRetryException extends Exception {

    public static final class TTNetError extends ForceRetryException {
        public static final TTNetError INSTANCE = new TTNetError();
    }

    public static final class VideoIdCheckError extends ForceRetryException {
        public static final VideoIdCheckError INSTANCE = new VideoIdCheckError();
    }

    public static final class MaterialTosCheckError extends ForceRetryException {
        public final int code;
        public final String scene;

        public final int getCode() {
            return this.code;
        }

        public final String getScene() {
            return this.scene;
        }

        public MaterialTosCheckError(int i, String scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            this.code = i;
            this.scene = scene;
        }
    }
}
