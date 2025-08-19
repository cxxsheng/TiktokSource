package com.bytedance.ies.bullet.service.base.web;

import X.C1525790phO;
import android.content.Context;
import com.bytedance.ies.bullet.service.base.IKitService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;

/* loaded from: classes26.dex */
public interface IWebKitService extends IKitService {
    public static final C1525790phO Companion = new Object() { // from class: X.0phO
    };

    IKitViewService createKitViewWithSessionId(String str, IServiceToken iServiceToken);

    IWebViewDelegate createWebDelegate(WebViewDelegateConfig webViewDelegateConfig);

    void init(Context context, WebKitServiceConfig webKitServiceConfig);

    public static final class DefaultImpls {
        public static /* synthetic */ void init$default(IWebKitService iWebKitService, Context context, WebKitServiceConfig webKitServiceConfig, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    webKitServiceConfig = null;
                }
                iWebKitService.init(context, webKitServiceConfig);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
        }
    }
}
