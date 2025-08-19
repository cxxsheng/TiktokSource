package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

/* loaded from: classes17.dex */
public final class ABHintColorReVerify {
    public static final HintColorConfig LIZ = new HintColorConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(685));

    public static final class HintColorConfig implements Serializable {

        @SerializedName("light_hint_color")
        public String lightHintColor = "FE2C55";

        @SerializedName("dark_hint_color")
        public String darkHintColor = "FE2C55";

        public final String getDarkHintColor() {
            return this.darkHintColor;
        }

        public final String getLightHintColor() {
            return this.lightHintColor;
        }

        public final void setDarkHintColor(String str) {
            this.darkHintColor = str;
        }

        public final void setLightHintColor(String str) {
            this.lightHintColor = str;
        }
    }

    public static int LIZ() {
        return ((Number) LIZIZ.getValue()).intValue();
    }
}
