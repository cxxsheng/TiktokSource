package com.ss.android.ugc.aweme.profile.tab.landing;

import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ProfileFeedAnchorFrameWorkExtImpl implements IFeedAnchorFrameworkExtension {
    public static volatile ProfileFeedAnchorFrameWorkExtImpl LIZ;

    public static ProfileFeedAnchorFrameWorkExtImpl LIZJ() {
        if (LIZ == null) {
            synchronized (ProfileFeedAnchorFrameWorkExtImpl.class) {
                if (LIZ == null) {
                    LIZ = new ProfileFeedAnchorFrameWorkExtImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkExtension
    public final void LIZ(Aweme aweme, QUIModuleBusinessScene businessScene) {
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        if (aweme != null) {
            QUIModuleBusinessScene qUIModuleBusinessScene = QUIModuleBusinessScene.UNINITIALIZE;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkExtension
    public final void LIZIZ(Aweme aweme, QUIModuleBusinessScene businessScene) {
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        if (aweme != null) {
            QUIModuleBusinessScene qUIModuleBusinessScene = QUIModuleBusinessScene.UNINITIALIZE;
        }
    }
}
