package com.ss.android.ugc.aweme.tools.infini.core.mode;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public abstract class ModeChangeScene {
    public final String LIZ;

    public static final class AIGC extends ModeChangeScene {
        public static final AIGC LIZIZ = new AIGC();

        public AIGC() {
            super("AIGC_多模态");
        }
    }

    public static final class AIGC_LIVEPHOTO extends ModeChangeScene {
        public static final AIGC_LIVEPHOTO LIZIZ = new AIGC_LIVEPHOTO();

        public AIGC_LIVEPHOTO() {
            super("AIGC_LIVE_PHOTO_多模态");
        }
    }

    /* loaded from: classes10.dex */
    public static final class Any extends ModeChangeScene {
        public static final Any LIZIZ = new Any();

        public Any() {
            super("任意场景");
        }
    }

    public static final class HD_PHOTO extends ModeChangeScene {
        public static final HD_PHOTO LIZIZ = new HD_PHOTO();

        public HD_PHOTO() {
            super("高清拍照");
        }
    }

    /* loaded from: classes11.dex */
    public static final class LIVEPHOTO extends ModeChangeScene {
        public static final LIVEPHOTO LIZIZ = new LIVEPHOTO();

        public LIVEPHOTO() {
            super("LIVE_PHOTO");
        }
    }

    /* loaded from: classes11.dex */
    public static final class THUMB extends ModeChangeScene {
        public static final THUMB LIZIZ = new THUMB();

        public THUMB() {
            super("缩略图增删调序");
        }
    }

    public final String toString() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public ModeChangeScene(String str) {
        this.LIZ = str;
    }
}
