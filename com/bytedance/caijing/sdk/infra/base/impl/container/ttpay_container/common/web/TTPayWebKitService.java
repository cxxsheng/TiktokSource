package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.web;

import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate;
import com.bytedance.ies.bullet.service.webkit.IWebKitDelegateProvider;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class TTPayWebKitService extends WebKitService {
    public TTPayWebKitService(int i) {
        super(null, new IWebKitDelegateProvider() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.web.TTPayWebKitService.1
            @Override // com.bytedance.ies.bullet.service.webkit.IWebKitDelegateProvider
            public final AbsWebKitDelegate provideWebKitDelegate(WebKitService service, IServiceToken context) {
                Intrinsics.checkNotNullParameter(service, "service");
                Intrinsics.checkNotNullParameter(context, "context");
                return new TTPayWebKitDelegate(service);
            }
        });
    }
}
