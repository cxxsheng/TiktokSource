package com.ss.android.ugc.aweme.services.camera;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DefaultMomentCameraBeautyController implements IMomentCameraBeautyController {
    public static final DefaultMomentCameraBeautyController INSTANCE = new DefaultMomentCameraBeautyController();

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraBeautyController
    public void applyBeauty() {
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraBeautyController
    public void clearBeauty() {
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraBeautyController
    public void setBeautyEffects(List<? extends Effect> effects) {
        Intrinsics.checkNotNullParameter(effects, "effects");
    }
}
