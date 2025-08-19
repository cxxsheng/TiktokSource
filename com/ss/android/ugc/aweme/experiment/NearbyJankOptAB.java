package com.ss.android.ugc.aweme.experiment;

import X.C198700is;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("nearby_jank_opt_ab")
/* loaded from: classes.dex */
public final class NearbyJankOptAB {

    @Group("default")
    public static final C198700is LIZ = new Object() { // from class: X.00is

        @SerializedName("report_opt")
        public boolean LIZ;

        @SerializedName("bind_opt")
        public boolean LIZIZ;

        @SerializedName("cache_opt")
        public boolean LIZJ;

        @SerializedName("anim_opt")
        public boolean LIZLLL;

        public final boolean LIZ() {
            return this.LIZIZ;
        }

        public final boolean LIZIZ() {
            return this.LIZLLL;
        }

        public final boolean LIZJ() {
            return this.LIZJ;
        }

        public final boolean LIZLLL() {
            return this.LIZ;
        }
    };
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.00is] */
    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((NearbyJankOptAB$config$2) new Function0<C198700is>() { // from class: com.ss.android.ugc.aweme.experiment.NearbyJankOptAB$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C198700is invoke() {
                try {
                    ABManager aBManager = ABManager.getInstance();
                    C198700is c198700is = NearbyJankOptAB.LIZ;
                    C198700is c198700is2 = (C198700is) aBManager.getValueSafely(true, "nearby_jank_opt_ab", 31744, C198700is.class, c198700is);
                    if (c198700is2 == null) {
                        C198700is c198700is3 = NearbyJankOptAB.LIZ;
                        return c198700is;
                    }
                    return c198700is2;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.NearbyJankOptAB$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    C198700is c198700is4 = NearbyJankOptAB.LIZ;
                    return NearbyJankOptAB.LIZ;
                }
            }
        });
        LIZIZ = lazy;
        LIZJ = ((C198700is) lazy.getValue()).LIZLLL();
        LIZLLL = ((C198700is) lazy.getValue()).LIZ();
        LJ = ((C198700is) lazy.getValue()).LIZJ();
        LJFF = ((C198700is) lazy.getValue()).LIZIZ();
    }
}
