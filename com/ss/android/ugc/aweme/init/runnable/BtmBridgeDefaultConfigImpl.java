package com.ss.android.ugc.aweme.init.runnable;

import X.C1507260pDV;
import android.view.View;
import com.bytedance.android.btm.bridge.IHybridContainerContext;
import com.bytedance.android.btm.bridge.provider.IBtmBridgeDefaultConfig;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes26.dex */
public final class BtmBridgeDefaultConfigImpl implements IBtmBridgeDefaultConfig {
    public static final BtmBridgeDefaultConfigImpl LIZ = new BtmBridgeDefaultConfigImpl();

    public static BtmBridgeDefaultConfigImpl LIZ() {
        return new BtmBridgeDefaultConfigImpl();
    }

    @Override // com.bytedance.android.btm.bridge.provider.IBtmBridgeDefaultConfig
    public final IHybridContainerContext getHybridContainerContext() {
        return new C1507260pDV();
    }

    @Override // com.bytedance.android.btm.bridge.provider.IBtmBridgeDefaultConfig
    public final List<Class<? extends View>> getHybridViewClasses() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(BulletContainerView.class);
        return arrayList;
    }
}
