package com.ss.android.ugc.aweme.services.camera;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;

/* loaded from: classes30.dex */
public interface IMomentCameraBeautyController {
    void applyBeauty();

    void clearBeauty();

    void setBeautyEffects(List<? extends Effect> list);
}
