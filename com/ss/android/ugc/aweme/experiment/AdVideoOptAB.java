package com.ss.android.ugc.aweme.experiment;

import X.C198600ir;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ad_video_opt")
/* loaded from: classes.dex */
public final class AdVideoOptAB {

    @Group("default")
    public static final C198600ir LIZ = new Object() { // from class: X.00ir

        @SerializedName("light_web_lazy_init")
        public boolean LIZ;

        @SerializedName("light_web_init_delay")
        public long LIZIZ;

        @SerializedName("ignore_blank_screen_detect")
        public boolean LIZJ;

        public final long LIZ() {
            return this.LIZIZ;
        }

        public final boolean LIZIZ() {
            return this.LIZ;
        }
    };
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final long LIZLLL;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.00ir] */
    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((AdVideoOptAB$config$2) new Function0<C198600ir>() { // from class: com.ss.android.ugc.aweme.experiment.AdVideoOptAB$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C198600ir invoke() {
                ABManager aBManager = ABManager.getInstance();
                C198600ir c198600ir = AdVideoOptAB.LIZ;
                C198600ir c198600ir2 = (C198600ir) aBManager.getValueSafely(true, "ad_video_opt", 31744, C198600ir.class, c198600ir);
                if (c198600ir2 == null) {
                    C198600ir c198600ir3 = AdVideoOptAB.LIZ;
                    return c198600ir;
                }
                return c198600ir2;
            }
        });
        LIZIZ = lazy;
        LIZJ = ((C198600ir) lazy.getValue()).LIZIZ();
        LIZLLL = ((C198600ir) lazy.getValue()).LIZ();
        lazy.getValue().getClass();
    }
}
