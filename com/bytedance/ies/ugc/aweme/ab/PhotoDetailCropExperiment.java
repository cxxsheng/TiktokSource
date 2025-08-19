package com.bytedance.ies.ugc.aweme.ab;

import X.C1664480tJ5;
import X.C21629519e6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.SpecialImageStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("photo_detail_crop")
/* loaded from: classes28.dex */
public final class PhotoDetailCropExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C1664480tJ5 LIZ = new C1664480tJ5(0, 0);
    public static final Lazy LIZIZ;

    static {
        new C1664480tJ5(1, 1);
        new C1664480tJ5(2, 1);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(18));
    }

    public static boolean LIZ(Aweme aweme) {
        if (((C1664480tJ5) LIZIZ.getValue()).LIZIZ() == 1 && LIZJ(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (((C1664480tJ5) LIZIZ.getValue()).LIZIZ() == 2 && LIZJ(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(Aweme aweme) {
        if (((C1664480tJ5) LIZIZ.getValue()).LIZ() == 1 && LIZJ(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Aweme aweme) {
        if (aweme == null || aweme.isAd() || C21629519e6.LJJJJJ(aweme) || C21629519e6.LJJIJIIJIL(aweme)) {
            return false;
        }
        if (C21629519e6.LJJJJ(aweme)) {
            SpecialImageStruct specialImageStruct = aweme.specialImageInfo;
            if (specialImageStruct.imageType == 2 && specialImageStruct.lifeEvaluationInfo != null) {
                return false;
            }
        }
        if (C21629519e6.LJJIIZ(aweme)) {
            return false;
        }
        return true;
    }
}
