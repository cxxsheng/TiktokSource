package com.tt.miniapp.guide.sidebar;

import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.guide.sidebar.RewardVideoAdSidebarRevisitService;
import com.tt.miniapp.guide.sidebar.view.RewardedVideoAdSidebarRevisitView;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.page.MiniAppViewService;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class RewardVideoAdSidebarRevisitService extends ContextService<BdpAppContext> {
    public CallBack callback;
    public final RewardVideoAdSidebarRevisitService$foreBackgroundListener$1 foreBackgroundListener;
    public boolean hasClickedConfirm;
    public final String tag;

    public interface CallBack {
        void error();

        void failed();

        void success();
    }

    public final boolean onBackPressed() {
        RewardedVideoAdSidebarRevisitView rewardedVideoAdSidebarRevisitViewFindExistSidebarRevisitView = findExistSidebarRevisitView();
        if (rewardedVideoAdSidebarRevisitViewFindExistSidebarRevisitView == null || !rewardedVideoAdSidebarRevisitViewFindExistSidebarRevisitView.handleBackPressed()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        BdpPool.runOnMain(new ALambdaS878S0100000_47(this, 305));
    }

    public final RewardedVideoAdSidebarRevisitView findExistSidebarRevisitView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot(), R.id.q6o);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RewardedVideoAdSidebarRevisitView) {
            return (RewardedVideoAdSidebarRevisitView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tt.miniapp.guide.sidebar.RewardVideoAdSidebarRevisitService$foreBackgroundListener$1] */
    public RewardVideoAdSidebarRevisitService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tag = "RewardVideoAdSidebarRevisitService";
        this.foreBackgroundListener = new ForeBackgroundService.ForeBackgroundListener() { // from class: com.tt.miniapp.guide.sidebar.RewardVideoAdSidebarRevisitService$foreBackgroundListener$1
            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onBackground() {
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onBackgroundOverLimitTime() {
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onForeground() {
                RewardVideoAdSidebarRevisitService rewardVideoAdSidebarRevisitService = this.this$0;
                if (rewardVideoAdSidebarRevisitService.hasClickedConfirm && RewardVideoAdSidebarRevisitHelper.INSTANCE.isSceneValid(rewardVideoAdSidebarRevisitService.getAppContext().getAppInfo().getSchemeInfo())) {
                    RewardVideoAdSidebarRevisitService.CallBack callBack = this.this$0.callback;
                    if (callBack != null) {
                        callBack.success();
                    }
                    this.this$0.removeSidebarRevisitView(true);
                } else {
                    RewardVideoAdSidebarRevisitService.CallBack callBack2 = this.this$0.callback;
                    if (callBack2 != null) {
                        callBack2.failed();
                    }
                }
                this.this$0.hasClickedConfirm = false;
            }
        };
    }

    public final void removeSidebarRevisitView(boolean z) {
        if (z) {
            ((ForeBackgroundService) getAppContext().getService(ForeBackgroundService.class)).unregisterForeBackgroundListener(this.foreBackgroundListener);
        }
        BdpPool.runOnMain(new ALambdaS878S0100000_47(this, 306));
    }

    public final void bindOrCreateView(Activity activity) {
        AppbrandViewWindowRoot viewWindowRoot = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot();
        RewardedVideoAdSidebarRevisitView rewardedVideoAdSidebarRevisitViewFindExistSidebarRevisitView = findExistSidebarRevisitView();
        if (rewardedVideoAdSidebarRevisitViewFindExistSidebarRevisitView == null) {
            rewardedVideoAdSidebarRevisitViewFindExistSidebarRevisitView = new RewardedVideoAdSidebarRevisitView(activity, null, 0);
        }
        rewardedVideoAdSidebarRevisitViewFindExistSidebarRevisitView.destroy();
        viewWindowRoot.addView(rewardedVideoAdSidebarRevisitViewFindExistSidebarRevisitView, -1, -1);
        rewardedVideoAdSidebarRevisitViewFindExistSidebarRevisitView.show(new RewardedVideoAdSidebarRevisitView.OnViewClickListener() { // from class: com.tt.miniapp.guide.sidebar.RewardVideoAdSidebarRevisitService.bindOrCreateView.1
            @Override // com.tt.miniapp.guide.sidebar.view.RewardedVideoAdSidebarRevisitView.OnViewClickListener
            public void onAnimFailed() {
                RewardVideoAdSidebarRevisitService.this.removeSidebarRevisitView(true);
                CallBack callBack = RewardVideoAdSidebarRevisitService.this.callback;
                if (callBack != null) {
                    callBack.error();
                }
            }

            @Override // com.tt.miniapp.guide.sidebar.view.RewardedVideoAdSidebarRevisitView.OnViewClickListener
            public void onClickClose() {
                RewardVideoAdSidebarRevisitService.this.removeSidebarRevisitView(true);
                CallBack callBack = RewardVideoAdSidebarRevisitService.this.callback;
                if (callBack != null) {
                    callBack.failed();
                }
                RewardVideoAdSidebarRevisitHelper.INSTANCE.mpSidebarEducationPageClick(RewardVideoAdSidebarRevisitService.this.getAppContext(), "mp_video_ad", "close");
            }

            @Override // com.tt.miniapp.guide.sidebar.view.RewardedVideoAdSidebarRevisitView.OnViewClickListener
            public void onClickConfirm(String str) {
                RewardVideoAdSidebarRevisitHelper.INSTANCE.mpSidebarEducationPageClick(RewardVideoAdSidebarRevisitService.this.getAppContext(), "mp_video_ad", "task");
                if (str != null && SchemaChecker.INSTANCE.isNormalUri(str)) {
                    RewardVideoAdSidebarRevisitService rewardVideoAdSidebarRevisitService = RewardVideoAdSidebarRevisitService.this;
                    rewardVideoAdSidebarRevisitService.hasClickedConfirm = true;
                    rewardVideoAdSidebarRevisitService.removeSidebarRevisitView(false);
                    ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(RewardVideoAdSidebarRevisitService.this.getAppContext().getApplicationContext(), str);
                    return;
                }
                BdpLogger.e(RewardVideoAdSidebarRevisitService.this.tag, "wrong schema, jump failed.");
            }
        });
    }

    public final void showRewardedVideoAdSidebarRevisitView(BdpAppContext appContext, CallBack cb) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.callback = cb;
        BdpPool.runOnMain(new ALambdaS572S0200000_47(appContext, this, 47));
        RewardVideoAdSidebarRevisitHelper.INSTANCE.mpSidebarEducationPageShow(appContext, "mp_video_ad");
        ((ForeBackgroundService) appContext.getService(ForeBackgroundService.class)).registerForeBackgroundListener(this.foreBackgroundListener);
    }
}
