package com.ss.android.ugc.aweme.ml.video.channel.experiment;

import X.C2203811B6y;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("ml_video_banner_list")
/* loaded from: classes42.dex */
public final class MLVBannerListExp {

    @Group(isDefault = true, value = "关闭")
    public static final C2203811B6y LIZ = new C2203811B6y(0, 3, 3000, 0, 0, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(436));

    public static boolean LIZ() {
        if (LIZIZ().LIZIZ() == 0) {
            return true;
        }
        return false;
    }

    public static C2203811B6y LIZIZ() {
        return (C2203811B6y) LIZIZ.getValue();
    }

    public static boolean LIZJ() {
        if (LIZIZ().LIZLLL() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        if (LIZIZ().LJI() == 1) {
            return true;
        }
        return false;
    }
}
