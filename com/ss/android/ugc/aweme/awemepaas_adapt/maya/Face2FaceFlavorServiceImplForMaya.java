package com.ss.android.ugc.aweme.awemepaas_adapt.maya;

import android.content.Context;
import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IFace2FaceFlavorService;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public final class Face2FaceFlavorServiceImplForMaya implements IFace2FaceFlavorService {
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFace2FaceFlavorService
    public void adaptLoadingAnimation(Context context, LottieAnimationView lottieAnimationView) {
        ViewGroup.LayoutParams layoutParams;
        int iSqrt = (int) Math.sqrt(UIUtils.getScreenHeight(context) * UIUtils.getScreenWidth(context));
        if (lottieAnimationView != null && (layoutParams = lottieAnimationView.getLayoutParams()) != null) {
            layoutParams.height = RangesKt___RangesKt.coerceAtMost(layoutParams.height, iSqrt);
            layoutParams.width = RangesKt___RangesKt.coerceAtMost(layoutParams.width, iSqrt);
        }
    }
}
