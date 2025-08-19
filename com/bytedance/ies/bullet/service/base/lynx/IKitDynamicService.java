package com.bytedance.ies.bullet.service.base.lynx;

import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.utils.KitType;

/* loaded from: classes26.dex */
public interface IKitDynamicService extends IBulletService {
    boolean checkInstalled(KitType kitType);

    void install(KitType kitType);
}
