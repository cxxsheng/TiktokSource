package com.ss.android.ugc.aweme.hotspot.service;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.bullet.BridgeMethodFactory;
import com.ss.android.ugc.aweme.hotspot.yellowbar.lynx.ShowSearchBubbleMethod;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class HotSpotBridgeMethodFactory implements BridgeMethodFactory {
    public static volatile HotSpotBridgeMethodFactory LIZ;

    public static HotSpotBridgeMethodFactory LIZIZ() {
        if (LIZ == null) {
            synchronized (HotSpotBridgeMethodFactory.class) {
                if (LIZ == null) {
                    LIZ = new HotSpotBridgeMethodFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bullet.BridgeMethodFactory
    public final String getName() {
        return "showSearchBubble";
    }

    @Override // com.ss.android.ugc.aweme.bullet.BridgeMethodFactory
    public final IBridgeMethod LIZ(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return new ShowSearchBubbleMethod(contextProviderFactory);
    }
}
