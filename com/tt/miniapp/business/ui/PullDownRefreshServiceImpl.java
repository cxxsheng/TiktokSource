package com.tt.miniapp.business.ui;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ui.PullDownRefreshService;
import com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;

/* loaded from: classes4.dex */
public class PullDownRefreshServiceImpl extends PullDownRefreshService {
    public final String TAG;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public PullDownRefreshServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.TAG = "PullDownRefreshServiceImpl";
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.PullDownRefreshService
    public void startPullDownRefresh(final ResultCallback resultCallback) {
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.business.ui.PullDownRefreshServiceImpl.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) PullDownRefreshServiceImpl.this.getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
                if (topNormalViewWindow != null && topNormalViewWindow.getCurrentPage() != null) {
                    topNormalViewWindow.getCurrentPage().startPullDownRefresh();
                    resultCallback.onSucceed();
                    return;
                }
                BdpAppContextLogger log = PullDownRefreshServiceImpl.this.getAppContext().getLog();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("topView is null:");
                if (topNormalViewWindow == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append("; appContext isDestroyed:");
                sb.append(PullDownRefreshServiceImpl.this.getAppContext().isDestroyed());
                log.i("PullDownRefreshServiceImpl", StringBuilderCache.release(sb));
                resultCallback.onFailed(3, "current api invoke too early, should be after page.onReady");
                InnerEventHelper.mpCantGetCurrentRender(PullDownRefreshServiceImpl.this.getAppContext(), topNormalViewWindow, "startPullDownRefresh");
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.PullDownRefreshService
    public void stopPullDownRefresh(final ResultCallback resultCallback) {
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.business.ui.PullDownRefreshServiceImpl.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) PullDownRefreshServiceImpl.this.getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
                if (topNormalViewWindow != null && topNormalViewWindow.getCurrentPage() != null) {
                    topNormalViewWindow.getCurrentPage().stopPullDownRefresh();
                    resultCallback.onSucceed();
                    return;
                }
                BdpAppContextLogger log = PullDownRefreshServiceImpl.this.getAppContext().getLog();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("topView is null:");
                if (topNormalViewWindow == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append("; appContext isDestroyed:");
                sb.append(PullDownRefreshServiceImpl.this.getAppContext().isDestroyed());
                log.i("PullDownRefreshServiceImpl", StringBuilderCache.release(sb));
                resultCallback.onFailed(3, "current api invoke too early, should be after page.onReady");
                InnerEventHelper.mpCantGetCurrentRender(PullDownRefreshServiceImpl.this.getAppContext(), topNormalViewWindow, "stopPullDownRefresh");
            }
        });
    }
}
