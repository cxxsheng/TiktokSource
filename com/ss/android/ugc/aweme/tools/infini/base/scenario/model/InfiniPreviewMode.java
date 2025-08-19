package com.ss.android.ugc.aweme.tools.infini.base.scenario.model;

import java.io.Serializable;

/* loaded from: classes11.dex */
public abstract class InfiniPreviewMode implements Serializable {
    public final int mode;

    public final int getMode() {
        return this.mode;
    }

    public static final class FILL extends InfiniPreviewMode {
        public static final FILL INSTANCE = new FILL();

        public FILL() {
            super(2);
        }
    }

    public static final class FIT extends InfiniPreviewMode {
        public static final FIT INSTANCE = new FIT();

        public FIT() {
            super(1);
        }
    }

    public static final class STRETCH extends InfiniPreviewMode {
        public static final STRETCH INSTANCE = new STRETCH();

        public STRETCH() {
            super(0);
        }
    }

    public InfiniPreviewMode(int i) {
        this.mode = i;
    }
}
