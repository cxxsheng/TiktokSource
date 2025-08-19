package com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@ABKey("album_one_click_film_slide_enable")
/* loaded from: classes31.dex */
public final class AlbumOneClickFilmSlideEnable {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(820));

    @JvmStatic
    public static final boolean LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            if (CreationReviewerExtKt.LIZIZ(creationData) || CreationReviewerExtKt.LLLILZJ(creationData)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
