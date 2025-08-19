package com.bytedance.novel.container;

import android.app.Application;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.InitializeConfig;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.schema.BulletGlobalSchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.ugc.aweme.novelapi.NovelServiceProxy;
import com.bytedance.novel.open_novel_api.container.INovelContainerGlobalConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class NovelContainerGlobalConfig implements INovelContainerGlobalConfig {
    public static volatile NovelContainerGlobalConfig LIZ;

    public static NovelContainerGlobalConfig LIZIZ() {
        if (LIZ == null) {
            synchronized (NovelContainerGlobalConfig.class) {
                if (LIZ == null) {
                    LIZ = new NovelContainerGlobalConfig();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.novel.open_novel_api.container.INovelContainerGlobalConfig
    public final List<Object> getBehaviors() {
        if (NovelServiceProxy.LIZ != null) {
            return NovelServiceProxy.LIZ().getBehaviors();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.novel.open_novel_api.container.INovelContainerGlobalConfig
    public final void LIZ(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        NovelGlobalConfigRegister.LIZ.getClass();
        SchemaService.Companion.getInstance().bindConfig("aweme_novel", new BulletGlobalSchemaConfig("aweme_novel"));
        ServiceCenter.Companion.instance().bind("aweme_novel", IWebGlobalConfigService.class, new NovelWebGlobalConfigService());
        BulletSdk bulletSdk = BulletSdk.INSTANCE;
        InitializeConfig initializeConfig = new InitializeConfig(application, "aweme_novel");
        initializeConfig.addService(IWebGlobalConfigService.class, new NovelWebGlobalConfigService());
        initializeConfig.setPageConfig(new PageConfig());
        bulletSdk.init(initializeConfig);
    }
}
