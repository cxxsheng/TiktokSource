package com.ss.android.ugc.aweme.tools.infini.base.scenario.model;

import java.io.Serializable;

/* loaded from: classes11.dex */
public abstract class ImageResizeAlgorithm implements Serializable {
    public final int algro;

    public final int getAlgro() {
        return this.algro;
    }

    public static final class BILINEAR extends ImageResizeAlgorithm {
        public static final BILINEAR INSTANCE = new BILINEAR();

        public BILINEAR() {
            super(0);
        }
    }

    public static final class LANCZOS extends ImageResizeAlgorithm {
        public static final LANCZOS INSTANCE = new LANCZOS();

        public LANCZOS() {
            super(215);
        }
    }

    public ImageResizeAlgorithm(int i) {
        this.algro = i;
    }
}
