package com.ss.android.ugc.aweme.longvideoplus.abtest;

import X.C1GMN;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;

@ABKey("long_video_plus_feed_style_new_exp")
/* loaded from: classes48.dex */
public final class LongVideoExp {
    public static final Lazy LIZ;

    @Group(isDefault = true, value = "线上对照")
    public static final C1GMN LIZIZ;
    public static final boolean LIZJ;

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1GMN] */
    static {
        C1GMN c1gmn;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(204));
        LIZ = lazy;
        C1GMN c1gmn2 = (C1GMN) lazy.getValue();
        boolean zLIZIZ = false;
        if ((c1gmn2 == null || !c1gmn2.LIZ()) && (c1gmn = (C1GMN) lazy.getValue()) != null) {
            c1gmn.LIZIZ();
        }
        LIZIZ = new Object() { // from class: X.1GMN

            @SerializedName("show_cover")
            public boolean LIZ = true;

            @SerializedName("show_high_light_description")
            public final boolean LIZIZ = true;

            public final boolean LIZ() {
                return this.LIZ;
            }

            public final boolean LIZIZ() {
                return this.LIZIZ;
            }
        };
        lazy.getValue();
        C1GMN c1gmn3 = (C1GMN) lazy.getValue();
        if (c1gmn3 != null) {
            zLIZIZ = c1gmn3.LIZIZ();
        }
        LIZJ = zLIZIZ;
    }
}
