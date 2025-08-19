package com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet;

import android.app.Application;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.List;
import java.util.Map;

/* loaded from: classes26.dex */
public interface BdpBulletService extends IBdpService {
    List<BulletEventSubscriber> getJsEventSubscribers(String str);

    void init(Application application);

    void onBulletCardActivityDestroy(BdpAppContext bdpAppContext, int i);

    String open(BdpAppContext bdpAppContext, String str, Map<String, String> map, List<BulletEventSubscriber> list, int i);
}
