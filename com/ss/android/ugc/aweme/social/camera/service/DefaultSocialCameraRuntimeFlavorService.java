package com.ss.android.ugc.aweme.social.camera.service;

import X.C689640Qud;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DefaultSocialCameraRuntimeFlavorService implements ISocialCameraRuntimeFlavorService {
    public static volatile DefaultSocialCameraRuntimeFlavorService LIZ;

    public static DefaultSocialCameraRuntimeFlavorService LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultSocialCameraRuntimeFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultSocialCameraRuntimeFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRuntimeFlavorService
    public final void LIZ(AttachOption attachOption, AlsComponentBuilder diContainer, C689640Qud parentScene, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(attachOption, "attachOption");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
    }
}
