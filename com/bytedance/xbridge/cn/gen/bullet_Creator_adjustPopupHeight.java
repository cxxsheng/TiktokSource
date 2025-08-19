package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.bullet.bridge.BulletPopupAdjustHeightEvent;

/* loaded from: classes5.dex */
public class bullet_Creator_adjustPopupHeight {
    public static BridgeMethod create(ContextProviderFactory contextProviderFactory) {
        return new BulletPopupAdjustHeightEvent(contextProviderFactory);
    }
}
