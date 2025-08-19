package com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet;

import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BdpBulletIpcProviderImpl implements BdpBulletIpcProvider {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet.BdpBulletIpcProvider
    public void onBulletCardActivityDestroy(String mpId, int i) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(mpId);
        if (appContextByAppId != null) {
            ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).onBulletCardActivityDestroy(appContextByAppId, i);
        }
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet.BdpBulletIpcProvider
    public void onReceiveBulletEvent(String mpId, String uniqueId, String eventName, String data) {
        List<BulletEventSubscriber> jsEventSubscribers;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        if (AppContextManager.getAppContextByAppId(mpId) != null && (jsEventSubscribers = ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).getJsEventSubscribers(uniqueId)) != null) {
            for (BulletEventSubscriber bulletEventSubscriber : jsEventSubscribers) {
                if (Intrinsics.areEqual(bulletEventSubscriber.getEventName(), eventName)) {
                    bulletEventSubscriber.getOnReceiveEvent().invoke(eventName, uniqueId, data);
                }
            }
        }
    }
}
