package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AdvKevaHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(206));

    public static Keva LIZJ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static float LIZIZ(String filterId) {
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        Keva kevaLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filter_intensity_");
        sb.append(filterId);
        return kevaLIZJ.getFloat(StringBuilderCache.release(sb), -1.0f);
    }

    public static void LIZLLL(float f, String filterId) {
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        Keva kevaLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filter_intensity_");
        sb.append(filterId);
        kevaLIZJ.storeFloat(StringBuilderCache.release(sb), f);
    }

    public static boolean LIZ(BottomBarLocalPosition position, CreationData creationData) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (ABManager.getInstance().getBooleanValue(true, "studio_show_advance_editor_guide", 31744, true)) {
            if (CreationReviewerExtKt.q(creationData)) {
                if (position == BottomBarLocalPosition.MUSIC && !LIZJ().getBoolean("show_music_new", false)) {
                    return true;
                }
                return false;
            }
            if (CreationReviewerExtKt.o(creationData)) {
                if (position == BottomBarLocalPosition.EFFECT && !LIZJ().getBoolean("show_effect_new", false)) {
                    return true;
                }
                return false;
            }
            if (CreationReviewerExtKt.p(creationData) && position == BottomBarLocalPosition.FILTER && !LIZJ().getBoolean("show_filter_new", false)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
