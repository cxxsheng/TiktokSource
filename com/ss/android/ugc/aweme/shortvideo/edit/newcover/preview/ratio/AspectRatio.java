package com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes11.dex */
public abstract class AspectRatio implements Serializable {
    public final float value;

    public final float getValue() {
        return this.value;
    }

    public static final class Ratio16_10 extends AspectRatio {
        public static final Ratio16_10 INSTANCE = new Ratio16_10();

        public Ratio16_10() {
            super(1.3333334f, null);
        }
    }

    public static final class Ratio3_4 extends AspectRatio {
        public static final Ratio3_4 INSTANCE = new Ratio3_4();

        public Ratio3_4() {
            super(0.75f, null);
        }
    }

    public static final class RatioNone extends AspectRatio {
        public static final RatioNone INSTANCE = new RatioNone();

        public RatioNone() {
            super(0.1f, null);
        }
    }

    public AspectRatio(float f, DefaultConstructorMarker defaultConstructorMarker) {
        this.value = f;
    }
}
