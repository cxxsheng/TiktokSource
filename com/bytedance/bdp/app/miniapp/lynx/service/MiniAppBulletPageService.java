package com.bytedance.bdp.app.miniapp.lynx.service;

import android.app.Activity;
import com.bytedance.ies.bullet.service.base.IPageConfig;
import com.bytedance.ies.bullet.service.base.IPageService;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class MiniAppBulletPageService extends BaseBulletService implements IPageService {
    public static final Lazy<ConcurrentHashMap<String, IBulletUILifecycleListener>> c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS329S0000000_31.get$arr$(96));
    public final IPageConfig a;
    public final Class<? extends Activity> b;

    @Override // com.bytedance.ies.bullet.service.base.IPageService
    public final IPageConfig getPageConfig() {
        return this.a;
    }

    public MiniAppBulletPageService(IPageConfig pageConfig, Class<? extends Activity> cls) {
        Intrinsics.checkNotNullParameter(pageConfig, "pageConfig");
        this.a = pageConfig;
        this.b = cls;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0125  */
    @Override // com.bytedance.ies.bullet.service.base.api.IBulletUIService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean show(android.content.Context r10, android.net.Uri r11, com.bytedance.ies.bullet.service.base.api.UIShowConfig r12) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.lynx.service.MiniAppBulletPageService.show(android.content.Context, android.net.Uri, com.bytedance.ies.bullet.service.base.api.UIShowConfig):boolean");
    }
}
