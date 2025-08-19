package com.ss.android.ugc.aweme.ml.video.channel.experiment;

import X.C2301921Ewl;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

@ABKey("ml_channel_big_font_config")
/* loaded from: classes47.dex */
public final class MLChannelBigFontModelExp {

    @Group(isDefault = true, value = "线上对照，无适配")
    public static final C2301921Ewl LIZ = new Object() { // from class: X.1Ewl

        @SerializedName("big_font_enable")
        public Integer LIZ = 0;

        @SerializedName("text_bold_enable")
        public Integer LIZIZ = 0;

        public final Integer LIZ() {
            return this.LIZ;
        }

        public final Integer LIZIZ() {
            return this.LIZIZ;
        }

        public final void LIZJ(Integer num) {
            this.LIZ = num;
        }
    };
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Ewl] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1Ewl] */
    static {
        boolean z = true;
        new Object() { // from class: X.1Ewl

            @SerializedName("big_font_enable")
            public Integer LIZ = 0;

            @SerializedName("text_bold_enable")
            public Integer LIZIZ = 0;

            public final Integer LIZ() {
                return this.LIZ;
            }

            public final Integer LIZIZ() {
                return this.LIZIZ;
            }

            public final void LIZJ(Integer num) {
                this.LIZ = num;
            }
        }.LIZJ(1);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(381));
        LIZIZ = lazy;
        Integer numLIZ = ((C2301921Ewl) lazy.getValue()).LIZ();
        if (numLIZ == null || numLIZ.intValue() != 1) {
            z = false;
        }
        LIZJ = z;
        Integer numLIZIZ = ((C2301921Ewl) lazy.getValue()).LIZIZ();
        if (numLIZIZ != null) {
            numLIZIZ.intValue();
        }
    }
}
