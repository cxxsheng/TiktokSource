package com.bytedance.ies.bullet.kit.web.export;

import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate;

/* loaded from: classes26.dex */
public class BulletWebChromeClient extends WebChromeClientDelegate {
    public IWebKitViewService webKitView;

    public final IWebKitViewService getWebKitView() {
        return this.webKitView;
    }

    public final void setWebKitView(IWebKitViewService iWebKitViewService) {
        this.webKitView = iWebKitViewService;
    }

    public void setWebKitViewService(IWebKitViewService iWebKitViewService) {
        this.webKitView = iWebKitViewService;
    }
}
