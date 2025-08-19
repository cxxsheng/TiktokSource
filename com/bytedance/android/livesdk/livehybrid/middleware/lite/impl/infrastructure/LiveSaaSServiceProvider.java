package com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure;

import X.C1514770pPc;
import X.C468020IGv;
import android.app.Application;
import android.net.Uri;
import com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider;
import com.bytedance.android.anniex.base.service.AnnieXServiceProvider;
import com.bytedance.android.anniex.utils.IAnnieXLatchService;
import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.latch.AnnieXLatchServiceImpl;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.InitializeConfig;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LiveSaaSServiceProvider extends AnnieXServiceProvider {
    @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
    public final IAnnieXBizPropsProvider createIAnnieXBizPropsProvider() {
        return new IAnnieXBizPropsProvider() { // from class: com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure.LiveSaaSServiceProvider.createIAnnieXBizPropsProvider.1
            @Override // com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider
            public final Map<String, Object> LIZIZ(KitType kitType, String bid, Uri uri) {
                Intrinsics.checkNotNullParameter(kitType, "kitType");
                Intrinsics.checkNotNullParameter(bid, "bid");
                Intrinsics.checkNotNullParameter(uri, "uri");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("webcast_sdk_version", Integer.valueOf(C468020IGv.LIZ));
                return linkedHashMap;
            }

            @Override // com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider
            public final void LIZ(Map<String, Object> originProps, KitType kitType, String bid, Uri uri) {
                Intrinsics.checkNotNullParameter(originProps, "originProps");
                Intrinsics.checkNotNullParameter(kitType, "kitType");
                Intrinsics.checkNotNullParameter(bid, "bid");
                Intrinsics.checkNotNullParameter(uri, "uri");
                if (!originProps.containsKey("webcast_sdk_version")) {
                    originProps.put("webcast_sdk_version", Integer.valueOf(C468020IGv.LIZ));
                }
            }
        };
    }

    @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
    public final IAnnieXLatchService createIAnnieXLatchService() {
        return new AnnieXLatchServiceImpl(0);
    }

    public LiveSaaSServiceProvider(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        synchronized (C1514770pPc.LIZ) {
            InitializeConfig initializeConfig = new InitializeConfig(application, "liveSaaS");
            initializeConfig.addService(IWebGlobalConfigService.class, C1514770pPc.LIZJ);
            initializeConfig.addService(ILynxGlobalConfigService.class, C1514770pPc.LIZIZ);
            BulletSdk.INSTANCE.init(initializeConfig);
        }
    }
}
