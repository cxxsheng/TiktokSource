package com.bytedance.kmp.live.common.ui.staticimage.config;

import X.C369060ESf;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class StyleBiz {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final ImageUIOption LIZIZ;
    public final boolean LIZJ;

    public StyleBiz() {
        this(0);
    }

    public static final class Companion {
        public final KSerializer<StyleBiz> serializer() {
            return C369060ESf.LIZ;
        }
    }

    public StyleBiz(int i) {
        ImageUIOption imageUIOption = new ImageUIOption();
        this.LIZ = "";
        this.LIZIZ = imageUIOption;
    }

    public StyleBiz(int i, String str, ImageUIOption imageUIOption, boolean z) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C369060ESf.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.LIZIZ = new ImageUIOption();
        } else {
            this.LIZIZ = imageUIOption;
        }
        if ((i & 4) == 0) {
            this.LIZJ = false;
        } else {
            this.LIZJ = z;
        }
    }
}
