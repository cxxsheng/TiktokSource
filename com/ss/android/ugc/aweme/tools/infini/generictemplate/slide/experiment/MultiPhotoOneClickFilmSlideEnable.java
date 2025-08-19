package com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.property.EditPageSupportSlipGenericTemplateForMultiImage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

@ABKey("multi_photo_one_click_film_slide_enable")
/* loaded from: classes24.dex */
public final class MultiPhotoOneClickFilmSlideEnable {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(688));

    @JvmStatic
    public static final boolean LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (((Boolean) LIZ.getValue()).booleanValue() && EditPageSupportSlipGenericTemplateForMultiImage.LIZ(creationData) && !CreationReviewerExtKt.LIZIZ(creationData) && !CreationReviewerExtKt.LLLILZJ(creationData)) {
            return true;
        }
        return false;
    }
}
