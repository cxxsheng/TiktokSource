package com.ss.android.ugc.aweme.experiment;

import X.C1398490mO4;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@SettingsKey("follow_bell_push_function_guide_settings")
/* loaded from: classes24.dex */
public final class FollowLittleBellGuideSettings {

    @Group(isDefault = true, value = "对照组：线上")
    public static final C1398490mO4 LIZ = new Object() { // from class: X.0mO4

        @SerializedName("bell_push_function_guide_close_times")
        public int LIZ = 3;

        @SerializedName("bell_push_function_guide_appear_time_min")
        public int LIZIZ = 120;

        @SerializedName("bell_push_function_guide_appear_time_max")
        public int LIZJ = ReportExperiment.MASK_REPORT;

        public final int LIZ() {
            return this.LIZJ;
        }

        public final int LIZIZ() {
            return this.LIZIZ;
        }

        public final int LIZJ() {
            return this.LIZ;
        }
    };
    public static final Lazy LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final int LJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0mO4] */
    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS327S0000000_29.get$arr$(267));
        LIZIZ = lazy;
        LIZJ = ((C1398490mO4) lazy.getValue()).LIZJ();
        LIZLLL = ((C1398490mO4) lazy.getValue()).LIZIZ();
        LJ = ((C1398490mO4) lazy.getValue()).LIZ();
    }
}
