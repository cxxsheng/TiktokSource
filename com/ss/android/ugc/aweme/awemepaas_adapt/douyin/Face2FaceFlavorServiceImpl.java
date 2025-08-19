package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IFace2FaceFlavorService;

/* loaded from: classes12.dex */
public final class Face2FaceFlavorServiceImpl implements IFace2FaceFlavorService {
    public static volatile Face2FaceFlavorServiceImpl LIZ;

    public static Face2FaceFlavorServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (Face2FaceFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new Face2FaceFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFace2FaceFlavorService
    public final void adaptLoadingAnimation(Context context, LottieAnimationView lottieAnimationView) {
    }
}
