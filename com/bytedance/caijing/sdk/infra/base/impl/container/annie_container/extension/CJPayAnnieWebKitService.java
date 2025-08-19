package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension;

import android.net.Uri;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate;
import com.bytedance.ies.bullet.service.webkit.IWebKitDelegateProvider;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJPayAnnieWebKitService extends WebKitService {
    public CJPayAnnieWebKitService(int i) {
        super(null, new IWebKitDelegateProvider() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieWebKitService.1
            @Override // com.bytedance.ies.bullet.service.webkit.IWebKitDelegateProvider
            public final AbsWebKitDelegate provideWebKitDelegate(WebKitService service, IServiceToken context) {
                ISchemaData schemaData;
                Uri originUrl;
                Intrinsics.checkNotNullParameter(service, "service");
                Intrinsics.checkNotNullParameter(context, "context");
                BulletContext bulletContext = (BulletContext) context.getDependency(BulletContext.class);
                String queryParameter = null;
                if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null && (originUrl = schemaData.getOriginUrl()) != null) {
                    queryParameter = originUrl.getQueryParameter("loader_name");
                }
                if (Intrinsics.areEqual(queryParameter, "forest")) {
                    ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
                    if (aLogService != null) {
                        aLogService.i("CJPayAnnieWebKitService", "use DefaultWebKitDelegate");
                    }
                    return new DefaultWebKitDelegate(service);
                }
                ALogService aLogService2 = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
                if (aLogService2 != null) {
                    aLogService2.i("CJPayAnnieWebKitService", "use CJPayAnnieWebKitDelegate");
                }
                return new CJPayAnnieWebKitDelegate(service);
            }
        });
    }
}
