package com.tt.miniapp.business.ui;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.tt.miniapp.WebViewManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class InnerConfigNaviToolStatusUiService extends ContextService<BdpAppContext> {
    public abstract void configCapsule(WebViewManager.IRender iRender, int i, boolean z);

    public abstract void configSystemBars(WebViewManager.IRender iRender, int i, boolean z);

    public abstract boolean isPageShouldFullScreen(Integer num);

    public abstract void onAppRoute(int i);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerConfigNaviToolStatusUiService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
