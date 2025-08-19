package com.ss.android.ugc.aweme.opt.ad;

import X.C334901Bo;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("preload_class")
/* loaded from: classes.dex */
public final class PreloadClassAB {
    public static final PreloadClassAB LIZ = new PreloadClassAB();

    @Group("default")
    public static final C334901Bo LIZIZ = new Object() { // from class: X.01Bo

        @SerializedName("preload_stage")
        public int LIZ;

        @SerializedName("preload_init_delay")
        public int LIZIZ;

        @SerializedName("split_load_count")
        public int LIZJ = CameraPositionSearchWaitTime.DEFAULT;

        @SerializedName("split_load_delay")
        public int LIZLLL = LivePhotoEditExperiments.DEFAULT;

        public final int LIZ() {
            return this.LIZIZ;
        }

        public final int LIZIZ() {
            return this.LIZ;
        }

        public final int LIZJ() {
            return this.LIZJ;
        }

        public final int LIZLLL() {
            return this.LIZLLL;
        }
    };
    public static final Lazy LIZJ;
    public static final int LIZLLL;
    public static final int LJ;
    public static final int LJFF;
    public static final int LJI;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.01Bo] */
    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((PreloadClassAB$config$2) new Function0<C334901Bo>() { // from class: com.ss.android.ugc.aweme.opt.ad.PreloadClassAB$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C334901Bo invoke() {
                ABManager aBManager = ABManager.getInstance();
                C334901Bo c334901Bo = PreloadClassAB.LIZIZ;
                C334901Bo c334901Bo2 = (C334901Bo) aBManager.getValueSafely(true, "preload_class", 31744, C334901Bo.class, c334901Bo);
                if (c334901Bo2 == null) {
                    PreloadClassAB.LIZ.getClass();
                    return c334901Bo;
                }
                return c334901Bo2;
            }
        });
        LIZJ = lazy;
        LIZLLL = ((C334901Bo) lazy.getValue()).LIZIZ();
        LJ = ((C334901Bo) lazy.getValue()).LIZ();
        LJFF = ((C334901Bo) lazy.getValue()).LIZJ();
        LJI = ((C334901Bo) lazy.getValue()).LIZLLL();
    }
}
