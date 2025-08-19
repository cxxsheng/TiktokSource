package com.ss.android.ugc.aweme.property.performance;

import X.C19903312nM;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("creative_tools_brightness_enhance_config")
/* loaded from: classes36.dex */
public final class BrightnessEnhanceAB {

    @Group(isDefault = true, value = "default")
    public static final C19903312nM LIZ = new Object() { // from class: X.12nM

        @SerializedName("enable")
        public boolean LIZ;

        @SerializedName("darkness")
        public int LIZIZ;

        @SerializedName(LiveAudienceAvatarConfig.DEFAULT)
        public int LIZJ;

        @SerializedName("bright")
        public int LIZLLL;

        @SerializedName("special")
        public int LJ;

        public final int LIZ() {
            return this.LIZLLL;
        }

        public final int LIZIZ() {
            return this.LIZIZ;
        }

        public final boolean LIZJ() {
            return this.LIZ;
        }

        public final int LIZLLL() {
            return this.LIZJ;
        }

        public final int LJ() {
            return this.LJ;
        }
    };
    public static final Lazy LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final int LJ;
    public static final int LJFF;
    public static final boolean LJI;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.12nM] */
    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(799));
        LIZIZ = lazy;
        LIZJ = ((C19903312nM) lazy.getValue()).LIZIZ();
        LIZLLL = ((C19903312nM) lazy.getValue()).LIZLLL();
        LJ = ((C19903312nM) lazy.getValue()).LIZ();
        LJFF = ((C19903312nM) lazy.getValue()).LJ();
        LJI = ((C19903312nM) lazy.getValue()).LIZJ();
    }
}
