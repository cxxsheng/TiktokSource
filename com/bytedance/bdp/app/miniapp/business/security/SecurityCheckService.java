package com.bytedance.bdp.app.miniapp.business.security;

import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.page.AppbrandSinglePage;

/* loaded from: classes4.dex */
public interface SecurityCheckService extends IBdpService {
    void checkSecuritySceneLeavePage(MiniAppContext miniAppContext, AppbrandSinglePage appbrandSinglePage, long j);

    void onRenderViewReady(MiniAppContext miniAppContext);

    void requestSecurityRules(MiniAppContext miniAppContext, AppbrandSinglePage appbrandSinglePage, boolean z, boolean z2);

    void requestSecurityRulesOnRoute(MiniAppContext miniAppContext, PageRouteParams pageRouteParams);

    void setHadNotRequested();

    void uploadImage(Bitmap bitmap, BdpHostImageXUploadListener bdpHostImageXUploadListener);
}
