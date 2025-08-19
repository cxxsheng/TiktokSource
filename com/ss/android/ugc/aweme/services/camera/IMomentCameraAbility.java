package com.ss.android.ugc.aweme.services.camera;

import com.ss.android.ugc.aweme.services.camera.effect.IMomentBeautyRepo;

/* loaded from: classes30.dex */
public interface IMomentCameraAbility {
    IMomentBeautyRepo createBeautyRepo(String str);

    IMomentEffectRepo createEffectRepo(MomentEffectRepoConfig momentEffectRepoConfig);
}
