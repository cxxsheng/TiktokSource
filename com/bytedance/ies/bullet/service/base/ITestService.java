package com.bytedance.ies.bullet.service.base;

import X.C0UW1;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import kotlin.Deprecated;

@Deprecated(message = "仅用于单元测试场景，线上业务请勿使用")
/* loaded from: classes26.dex */
public interface ITestService extends IBulletService {
    Object getTestConfig(String str);

    void onEvent(C0UW1 c0uw1);
}
