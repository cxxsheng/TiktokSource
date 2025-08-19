package com.ss.android.ugc.aweme.tools.infini.base.scenario.model;

import java.io.Serializable;

/* loaded from: classes11.dex */
public abstract class ImageFillMode implements Serializable {
    public final int mode;

    public final int getMode() {
        return this.mode;
    }

    public static final class ASPECT_FILL extends ImageFillMode {
        public static final ASPECT_FILL INSTANCE = new ASPECT_FILL();

        public ASPECT_FILL() {
            super(1);
        }
    }

    public static final class ASPECT_FIT extends ImageFillMode {
        public static final ASPECT_FIT INSTANCE = new ASPECT_FIT();

        public ASPECT_FIT() {
            super(3);
        }
    }

    public static final class ASPECT_WIDTH extends ImageFillMode {
        public static final ASPECT_WIDTH INSTANCE = new ASPECT_WIDTH();

        public ASPECT_WIDTH() {
            super(2);
        }
    }

    public static final class CENTER_ZOOM extends ImageFillMode {
        public static final CENTER_ZOOM INSTANCE = new CENTER_ZOOM();

        public CENTER_ZOOM() {
            super(5);
        }
    }

    public static final class CENTER_ZOOM_AND_ASPECT_WIDTH extends ImageFillMode {
        public static final CENTER_ZOOM_AND_ASPECT_WIDTH INSTANCE = new CENTER_ZOOM_AND_ASPECT_WIDTH();

        public CENTER_ZOOM_AND_ASPECT_WIDTH() {
            super(7);
        }
    }

    public static final class FREE_MODE extends ImageFillMode {
        public static final FREE_MODE INSTANCE = new FREE_MODE();

        public FREE_MODE() {
            super(4);
        }
    }

    public static final class FREE_MODE_ROT extends ImageFillMode {
        public static final FREE_MODE_ROT INSTANCE = new FREE_MODE_ROT();

        public FREE_MODE_ROT() {
            super(6);
        }
    }

    public static final class NONE extends ImageFillMode {
        public static final NONE INSTANCE = new NONE();

        public NONE() {
            super(0);
        }
    }

    public ImageFillMode(int i) {
        this.mode = i;
    }
}
