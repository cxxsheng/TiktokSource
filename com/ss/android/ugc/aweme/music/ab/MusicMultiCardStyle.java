package com.ss.android.ugc.aweme.music.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("AWEMusicMultiCardStyle")
/* loaded from: classes22.dex */
public final class MusicMultiCardStyle {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(412));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZIZ(MusicDetailFragmentData musicDetailFragmentData) {
        if (musicDetailFragmentData == null || !musicDetailFragmentData.isMultiDetail() || LIZ() != 2) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(MusicDetailFragmentData musicDetailFragmentData) {
        if (musicDetailFragmentData == null || !musicDetailFragmentData.isMultiDetail()) {
            return false;
        }
        if (LIZ() != 0 && LIZ() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(MusicDetailFragmentData musicDetailFragmentData) {
        if (musicDetailFragmentData == null || !musicDetailFragmentData.isMultiDetail()) {
            return false;
        }
        if (LIZ() != 0 && LIZ() != 2) {
            return false;
        }
        return true;
    }
}
