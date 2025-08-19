package com.ss.android.ugc.aweme.trends.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

@ABKey("AWETrendsLargeFontAdaptMusicDetail")
/* loaded from: classes22.dex */
public final class TrendsLargeFontAdaptMusicDetailAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(688));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(MusicDetailFragmentData pageData) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        if (pageData.isMultiDetail()) {
            return false;
        }
        return LIZ();
    }
}
