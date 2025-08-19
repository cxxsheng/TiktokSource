package com.tt.miniapp.business.ui;

import android.app.Application;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.appstatus.PageCustomModel;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback;
import com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.cpapi.impl.handler.ui.im.JoinGroupType;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.util.NavigationBarUtil;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TitleBarServiceImpl extends TitleBarService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService
    public boolean isCustomTitleBar() {
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && topNormalViewWindow.getCurrentPage() != null && topNormalViewWindow.getCurrentPage().getTitleBar().getStyle() == BdpTitleBar.Style.CUSTOM) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService
    public boolean isLightBackground() {
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && topNormalViewWindow.getCurrentPage() != null) {
            return topNormalViewWindow.getCurrentPage().getTitleBar().isLightBackground();
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService
    public Rect getMenuButtonBoundingClientRect() throws Resources.NotFoundException {
        boolean z;
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Resources resources = hostApplication.getResources();
        BdpTitleBar topTitleBar = ((BdpTitleBarService) getAppContext().getService(BdpTitleBarService.class)).getTopTitleBar();
        if (topTitleBar != null) {
            z = topTitleBar.d;
        } else {
            z = true;
        }
        int originTitleBarHeight = UIUtils.getOriginTitleBarHeight(hostApplication);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f070781);
        if (!z) {
            dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f070780);
        }
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.__res_0x7f07077e) * 2;
        if (!z) {
            dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.__res_0x7f07077d) * 2;
        }
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.__res_0x7f070782);
        int titleBarHeight = (UIUtils.getTitleBarHeight(hostApplication) - originTitleBarHeight) + ((originTitleBarHeight - dimensionPixelSize) / 2);
        int i = dimensionPixelSize + titleBarHeight;
        int screenAvailableWidth = WindowAdapterUtil.getScreenAvailableWidth(getAppContext().getCurrentActivity()) - dimensionPixelSize3;
        return new Rect(NativeDimenUtil.convertPxToRx(screenAvailableWidth - dimensionPixelSize2), NativeDimenUtil.convertPxToRx(titleBarHeight), NativeDimenUtil.convertPxToRx(screenAvailableWidth), NativeDimenUtil.convertPxToRx(i));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService
    public ArrayList<Rect> getCustomButtonLayout() throws Resources.NotFoundException {
        boolean z;
        int iDip2px;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        if (TextUtils.equals("default", NavigationBarUtil.getNavigationStyle(getAppContext()))) {
            return null;
        }
        ArrayList<Rect> arrayList = new ArrayList<>();
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Resources resources = hostApplication.getResources();
        BdpTitleBar topTitleBar = ((BdpTitleBarService) getAppContext().getService(BdpTitleBarService.class)).getTopTitleBar();
        if (topTitleBar != null) {
            z = topTitleBar.d;
        } else {
            InnerEventHelper.mpCantGetCurrentRender(getAppContext(), ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow(), "getCustomButtonLayout");
            z = true;
        }
        int titleBarHeight = UIUtils.getTitleBarHeight(hostApplication);
        int originTitleBarHeight = UIUtils.getOriginTitleBarHeight(hostApplication);
        if (topTitleBar != null && topTitleBar.getLeftViewState() != BdpTitleBar.LeftViewState.NONE) {
            if (topTitleBar.getLeftViewState() == BdpTitleBar.LeftViewState.COMPANY) {
                dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.__res_0x7f070786);
            } else if (topTitleBar.getLeftViewState() == BdpTitleBar.LeftViewState.BACK) {
                dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.__res_0x7f07077c);
                if (!z) {
                    dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.__res_0x7f07077b);
                }
            } else {
                dimensionPixelSize2 = 0;
            }
            int i = (titleBarHeight - originTitleBarHeight) + ((originTitleBarHeight - dimensionPixelSize2) / 2);
            int iDip2px2 = DensityUtil.dip2px(hostApplication, 8.0f);
            arrayList.add(new Rect(NativeDimenUtil.convertPxToRx(iDip2px2), NativeDimenUtil.convertPxToRx(i), NativeDimenUtil.convertPxToRx(dimensionPixelSize2 + iDip2px2), NativeDimenUtil.convertPxToRx(i + dimensionPixelSize2)));
        } else {
            arrayList.add(null);
            if (topTitleBar == null) {
                arrayList.add(null);
                return arrayList;
            }
        }
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.__res_0x7f070781);
        if (!z) {
            dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.__res_0x7f070780);
        }
        int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.__res_0x7f07077e) * 2;
        if (!z) {
            dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.__res_0x7f07077d) * 2;
        }
        int i2 = (titleBarHeight - originTitleBarHeight) + ((originTitleBarHeight - dimensionPixelSize3) / 2);
        int i3 = dimensionPixelSize3 + i2;
        int screenAvailableWidth = WindowAdapterUtil.getScreenAvailableWidth(getAppContext().getCurrentActivity()) - resources.getDimensionPixelSize(R.dimen.__res_0x7f070782);
        int i4 = screenAvailableWidth - dimensionPixelSize4;
        if (topTitleBar.getRightViewFeedbackVisibility()) {
            if (topTitleBar.getFeedbackHasContact()) {
                iDip2px = i4 - resources.getDimensionPixelSize(R.dimen.__res_0x7f07078d);
                dimensionPixelSize = DensityUtil.dip2px(hostApplication, 6.0f);
            } else {
                iDip2px = i4 - DensityUtil.dip2px(hostApplication, 6.0f);
                if (z) {
                    dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f070790);
                } else {
                    dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f07078f);
                }
            }
            i4 = iDip2px - dimensionPixelSize;
        }
        arrayList.add(new Rect(NativeDimenUtil.convertPxToRx(i4), NativeDimenUtil.convertPxToRx(i2), NativeDimenUtil.convertPxToRx(screenAvailableWidth), NativeDimenUtil.convertPxToRx(i3)));
        return arrayList;
    }

    public TitleBarServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService
    public void hideHomeButton(final ResultCallback resultCallback) {
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.business.ui.TitleBarServiceImpl.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) TitleBarServiceImpl.this.getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
                if (topNormalViewWindow != null && topNormalViewWindow.getCurrentPage() != null) {
                    try {
                        topNormalViewWindow.getCurrentPage().setHideHomeButton(true);
                        resultCallback.onSucceed();
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.tt.m.bu.ui.TitleBarServiceImpl$6", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        resultCallback.onFailed(1, "Failed to set.");
                        return;
                    }
                }
                resultCallback.onFailed(3, "current api invoke too early, should be after page.onReady");
                InnerEventHelper.mpCantGetCurrentRender(TitleBarServiceImpl.this.getAppContext(), topNormalViewWindow, "hideHomeButton");
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService
    public void setMenuButtonVisibility(final boolean z) {
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.business.ui.TitleBarServiceImpl.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BdpTitleBarState state = ((BdpTitleBarService) TitleBarServiceImpl.this.getAppContext().getService(BdpTitleBarService.class)).getState();
                ((BdpTitleBarService) TitleBarServiceImpl.this.getAppContext().getService(BdpTitleBarService.class)).setState(new BdpTitleBarState(state.isShowStatusBar(), z, state.isForceWhiteResourceStatusBar(), state.isRadius(), true));
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService
    public void showMorePanel(final ResultCallback resultCallback) {
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.business.ui.TitleBarServiceImpl.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BdpTitleBar topTitleBar = ((BdpTitleBarService) TitleBarServiceImpl.this.getAppContext().getService(BdpTitleBarService.class)).getTopTitleBar();
                if (topTitleBar != null) {
                    topTitleBar.getMoreIcon().performClick();
                    resultCallback.onSucceed();
                } else {
                    resultCallback.onFailed(1, "Can't get title bar.");
                }
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService
    public void setTitleBarTitle(final String str, final ResultCallback resultCallback) {
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.business.ui.TitleBarServiceImpl.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) TitleBarServiceImpl.this.getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
                if (topNormalViewWindow != null && topNormalViewWindow.getCurrentPage() != null) {
                    BdpTitleBar titleBar = topNormalViewWindow.getCurrentPage().getTitleBar();
                    if (TitleBarServiceImpl.this.getAppContext().getAppInfo().isLiveInteractTool()) {
                        String str2 = str;
                        titleBar.getClass();
                        if (str2 != null) {
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(titleBar, R.id.btd);
                            textView.setText(str2);
                            textView.setVisibility(0);
                        }
                    } else {
                        titleBar.setTitle(str, true);
                    }
                    resultCallback.onSucceed();
                    return;
                }
                resultCallback.onFailed(3, "current api invoke too early, should be after page.onReady");
                InnerEventHelper.mpCantGetCurrentRender(TitleBarServiceImpl.this.getAppContext(), topNormalViewWindow, "setTitleBarTitle");
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService
    public void setNavigationBarLoadingVisibility(final boolean z, final ResultCallback resultCallback) {
        if (TextUtils.equals("custom", NavigationBarUtil.getNavigationStyle(getAppContext()))) {
            resultCallback.onFailed(2, "Can't use with custom navigation bar.");
        } else {
            BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.business.ui.TitleBarServiceImpl.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) TitleBarServiceImpl.this.getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
                    if (topNormalViewWindow != null && topNormalViewWindow.getCurrentPage() != null) {
                        try {
                            topNormalViewWindow.getCurrentPage().getTitleBar().setTitleBarLoading(z);
                            resultCallback.onSucceed();
                            return;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.tt.m.bu.ui.TitleBarServiceImpl$5", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            resultCallback.onFailed(1, "Failed to set.");
                            return;
                        }
                    }
                    resultCallback.onFailed(3, "current api invoke too early, should be after page.onReady");
                    InnerEventHelper.mpCantGetCurrentRender(TitleBarServiceImpl.this.getAppContext(), topNormalViewWindow, "setNavigationBarLoadingVisibility");
                }
            });
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService
    public void setJoinGroupButtonVisibility(String str, boolean z) {
        if (JoinGroupType.FANS.getType().equals(str)) {
            MiniAppStatusService miniAppStatusService = (MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class);
            String curPage = miniAppStatusService.getCurPage();
            PageCustomModel pageModal = miniAppStatusService.getPageModal(curPage);
            if (pageModal == null) {
                pageModal = new PageCustomModel();
            }
            pageModal.LJ = z;
            miniAppStatusService.setPageModel(curPage, pageModal);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService
    public void setShareMenuVisibility(String str, boolean z) {
        MiniAppStatusService miniAppStatusService = (MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class);
        String curPage = miniAppStatusService.getCurPage();
        PageCustomModel pageModal = miniAppStatusService.getPageModal(curPage);
        if (pageModal == null) {
            pageModal = new PageCustomModel();
        }
        if (TextUtils.equals(str, "normal_share_item")) {
            pageModal.LIZ = z;
            pageModal.LIZIZ = false;
        } else if (TextUtils.equals(str, "record_share_item")) {
            pageModal.LIZJ = z;
        } else if (TextUtils.equals(str, "screen_shot_item")) {
            pageModal.LIZLLL = z;
        }
        miniAppStatusService.setPageModel(curPage, pageModal);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService
    public void setNavigationBarColor(int i, int i2, final JSONObject jSONObject, final ResultCallback resultCallback) {
        final String str = String.format("#%06X", Integer.valueOf(i & ViewCompat.MEASURED_SIZE_MASK));
        final String str2 = String.format("#%06X", Integer.valueOf(i2 & ViewCompat.MEASURED_SIZE_MASK));
        if (!TextUtils.equals(str.toUpperCase(), "#ffffff".toUpperCase()) && !TextUtils.equals(str, "#000000")) {
            resultCallback.onFailed(2, "frontColor should pass #ffffff or #000000 string");
        } else {
            ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.business.ui.TitleBarServiceImpl.4
                public CallbackRunnable _d_p;

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                java.lang.NullPointerException
                 */
                /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() throws android.content.res.Resources.NotFoundException {
                    /*
                        Method dump skipped, instructions count: 280
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.business.ui.TitleBarServiceImpl.AnonymousClass4.run():void");
                }
            });
        }
    }
}
