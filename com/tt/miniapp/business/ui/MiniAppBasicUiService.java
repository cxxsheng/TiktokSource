package com.tt.miniapp.business.ui;

import android.view.ViewGroup;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView;
import com.bytedance.bdp.appbase.ui.diyui.FloatingViewManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.monitor.performance.PerfDataPacker;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppView;
import com.tt.miniapp.page.MiniAppViewService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS362S0300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class MiniAppBasicUiService extends BasicUiService {
    public final Lazy floatingViewManager$delegate;

    private final FloatingViewManager getFloatingViewManager() {
        return (FloatingViewManager) this.floatingViewManager$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.ui.contextservice.BasicUiService
    public ViewGroup getContainerView() {
        AppbrandSinglePage currentPage;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            return currentPage;
        }
        return ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getMiniAppView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppBasicUiService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.floatingViewManager$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(520));
    }

    @Override // com.bytedance.bdp.appbase.ui.contextservice.BasicUiService
    public void showFloatingView(BdpFloatingView floatingView, FloatingViewManager.ShowFloatingViewCallback showFloatingViewCallback) {
        Intrinsics.checkNotNullParameter(floatingView, "floatingView");
        if (floatingView.getContainerView() == null) {
            floatingView.setContainerView(getContainerView());
        }
        getFloatingViewManager().showFloatingView(getAppContext().getCurrentActivity(), floatingView, showFloatingViewCallback);
    }

    @Override // com.bytedance.bdp.appbase.ui.contextservice.BasicUiService
    public BaseOperateResult showModal(BdpModalConfig modalConfig, BdpShowModalCallback callback) {
        Intrinsics.checkNotNullParameter(modalConfig, "modalConfig");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((PerformanceService) getAppContext().getService(PerformanceService.class)).recordDialogShow(new PerfDataPacker.DialogShowEntity("showModal"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("modal title = ");
        sb.append(modalConfig.title);
        sb.append(" content = ");
        sb.append(modalConfig.content);
        BdpLogger.i("DialogShowEntity TYPE_MODAL", StringBuilderCache.release(sb));
        MiniAppView miniAppView = ((MiniAppViewService) getContext().getService(MiniAppViewService.class)).getMiniAppView();
        if (miniAppView.getCanShowSplashView().get() == 2 && getAppContext().getCurrentActivity() != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("modal interrupt by splashAd, title = ");
            sb2.append(modalConfig.title);
            sb2.append(" content = ");
            sb2.append(modalConfig.content);
            BdpLogger.i("DialogShowEntity TYPE_MODAL", StringBuilderCache.release(sb2));
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.postOnIO();
            chainCreate.waitIfAbsent(miniAppView.getMSplashTimeout(), miniAppView.getMSplashDisplayTime()).certain(new ALambdaS362S0300000_11(this, modalConfig, callback, 4)).start();
            return BaseOperateResult.Companion.createOK();
        }
        return super.showModal(modalConfig, callback);
    }

    @Override // com.bytedance.bdp.appbase.ui.contextservice.BasicUiService
    public BaseOperateResult showActionSheet(String str, String[] strArr, BdpShowActionSheetCallback bdpShowActionSheetCallback) {
        ((PerformanceService) getAppContext().getService(PerformanceService.class)).recordDialogShow(new PerfDataPacker.DialogShowEntity("showActionSheet"));
        return super.showActionSheet(str, strArr, bdpShowActionSheetCallback);
    }
}
