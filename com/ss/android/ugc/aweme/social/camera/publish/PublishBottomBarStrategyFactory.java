package com.ss.android.ugc.aweme.social.camera.publish;

import X.C747290TCy;
import X.InterfaceC747300TCz;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishScene;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishStrategyFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishBottomBarStrategyFactory implements QuickStoryPublishStrategyFactory {
    public static volatile PublishBottomBarStrategyFactory LIZ;

    public static PublishBottomBarStrategyFactory LIZIZ() {
        if (LIZ == null) {
            synchronized (PublishBottomBarStrategyFactory.class) {
                if (LIZ == null) {
                    LIZ = new PublishBottomBarStrategyFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishStrategyFactory
    public final QuickStoryPublishScene scene() {
        return QuickStoryPublishScene.PUBLISH_BOTTOM_BAR;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishStrategyFactory
    public final InterfaceC747300TCz LIZ(C747290TCy param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return new BottomBarPublishStrategy(param);
    }
}
